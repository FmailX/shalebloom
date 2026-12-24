// Modified for the Shalebloom Minecraft Java Edition 1.21.1 port by Noxar (@FmailX), with AI assistance.
// Modified for Shalebloom's Minecraft Java Edition 1.21.1 port.
//! Chunk sections: 16³ block states, 16³ biomes and a summary.
//!
//! Vanilla: `net.minecraft.world.level.chunk.LevelChunkSection`.

use crate::container::{Biomes, BlockBiomes, BlockStates, ContainerData, PalettedContainer};
use crate::facts::{self, BiomeId, BlockStateId};
use crate::wire::{self, DecodeError};

/// Counts kept up to date on every block change, so systems can skip sections.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq)]
pub struct SectionSummary {
    /// Non-air blocks (`nonEmptyBlockCount`).
    pub non_air: u16,
    /// Non-air blocks with a fluid (`fluidCount`).
    pub fluids: u16,
    /// Randomly ticking blocks (`tickingBlockCount`).
    pub ticking_blocks: u16,
    /// Randomly ticking fluids (`tickingFluidCount`).
    pub ticking_fluids: u16,
    /// Blocks with a special collision shape (not empty, not a full cube, or dynamic).
    pub special_collision: u16,
    /// Redstone conductors (`isRedstoneConductor`).
    pub conductors: u16,
}

impl SectionSummary {
    /// Summary of `count` blocks with the given flags.
    #[inline]
    fn add(&mut self, flags: u8, count: u16) {
        if flags & facts::AIR != 0 {
            return;
        }
        self.non_air = self.non_air.wrapping_add(count);
        if flags & facts::RANDOM_TICKING != 0 {
            self.ticking_blocks = self.ticking_blocks.wrapping_add(count);
        }
        if flags & facts::FLUID != 0 {
            self.fluids = self.fluids.wrapping_add(count);
            if flags & facts::FLUID_RANDOM_TICKING != 0 {
                self.ticking_fluids = self.ticking_fluids.wrapping_add(count);
            }
        }
        if flags & facts::SPECIAL_COLLISION != 0 {
            self.special_collision = self.special_collision.wrapping_add(count);
        }
        if flags & facts::CONDUCTOR != 0 {
            self.conductors = self.conductors.wrapping_add(count);
        }
    }

    #[inline]
    fn remove(&mut self, flags: u8) {
        // Subtracting one is adding `u16::MAX` in wrapping arithmetic.
        self.add(flags, u16::MAX);
    }

    /// Only air in the section (`hasOnlyAir`).
    #[inline]
    pub fn is_empty(&self) -> bool {
        self.non_air == 0
    }

    /// Every block of the section is a redstone conductor.
    #[inline]
    pub fn all_conductors(&self) -> bool {
        usize::from(self.conductors) == 4096
    }

    /// Any randomly ticking block or fluid (`isRandomlyTicking`).
    #[inline]
    pub fn is_randomly_ticking(&self) -> bool {
        self.ticking_blocks > 0 || self.ticking_fluids > 0
    }
}

/// One 16×16×16 section.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Section {
    blocks: PalettedContainer<BlockStates>,
    biomes: PalettedContainer<BlockBiomes>,
    summary: SectionSummary,
}

impl Section {
    /// A section from parts this crate took from a section itself (cold chunks): not checked,
    /// the summary not counted again.
    pub(crate) fn from_trusted(
        blocks: PalettedContainer<BlockStates>,
        biomes: PalettedContainer<BlockBiomes>,
        summary: SectionSummary,
    ) -> Self {
        Self {
            blocks,
            biomes,
            summary,
        }
    }

    /// Heap bytes of the section with its containers (`/soulshale memory`).
    pub fn heap_bytes(&self) -> usize {
        size_of::<Section>() + self.blocks.heap_bytes() + self.biomes.heap_bytes()
    }

    /// A section filled with one block state and one biome.
    pub fn new(block: BlockStateId, biome: BiomeId) -> Self {
        Self::from_containers(PalettedContainer::new(block), PalettedContainer::new(biome))
    }

    /// A section from stored parts: block palette and packed data as on the wire (validated
    /// like [`PalettedContainer::from_parts`]) and the biomes. The summary is counted in the
    /// same pass that checks the block indices.
    pub fn from_parts(
        bits: u8,
        palette: &[u16],
        data: &[crate::bits::Word],
        biomes: PalettedContainer<BlockBiomes>,
    ) -> Result<Self, DecodeError> {
        let mut counts = [0u32; 256];
        let blocks = PalettedContainer::from_parts_counted(bits, palette, data, &mut counts)?;
        let mut section = Self {
            blocks,
            biomes,
            summary: SectionSummary::default(),
        };
        match section.blocks.data() {
            ContainerData::Indirect { palette, .. } => {
                for (&state, &count) in palette.iter().zip(&counts) {
                    if count > 0 {
                        section.summary.add(
                            facts::block_flags(state),
                            u16::try_from(count).unwrap_or(u16::MAX),
                        );
                    }
                }
            }
            _ => section.recalculate_summary(),
        }
        Ok(section)
    }

    /// A section from containers; the summary is computed.
    pub fn from_containers(
        blocks: PalettedContainer<BlockStates>,
        biomes: PalettedContainer<BlockBiomes>,
    ) -> Self {
        let mut section = Self {
            blocks,
            biomes,
            summary: SectionSummary::default(),
        };
        section.recalculate_summary();
        section
    }

    /// Block states.
    #[inline]
    pub fn blocks(&self) -> &PalettedContainer<BlockStates> {
        &self.blocks
    }

    /// Biomes, one per block (Vanilla 26.4 `LevelChunkSection.biomes`).
    #[inline]
    pub fn biomes(&self) -> &PalettedContainer<BlockBiomes> {
        &self.biomes
    }

    /// Biomes, mutable (biomes do not affect the summary).
    #[inline]
    pub fn biomes_mut(&mut self) -> &mut PalettedContainer<BlockBiomes> {
        &mut self.biomes
    }

    /// The summary.
    #[inline]
    pub fn summary(&self) -> SectionSummary {
        self.summary
    }

    /// Block state at local coordinates (0..16).
    #[inline(always)]
    pub fn block(&self, x: u32, y: u32, z: u32) -> BlockStateId {
        self.blocks.get_at(x, y, z)
    }

    /// Prefetch hint for the block at local coordinates (0..16).
    #[inline(always)]
    pub fn prefetch_block(&self, x: u32, y: u32, z: u32) {
        self.blocks.prefetch_at(x, y, z);
    }

    /// Sets a block state and returns the previous one; the summary follows.
    #[inline]
    pub fn set_block(&mut self, x: u32, y: u32, z: u32, state: BlockStateId) -> BlockStateId {
        let old = self.blocks.set_at(x, y, z, state);
        if old != state {
            let (old_flags, new_flags) = (facts::block_flags(old), facts::block_flags(state));
            if old_flags != new_flags {
                self.summary.remove(old_flags);
                self.summary.add(new_flags, 1);
            }
        }
        old
    }

    /// Fills the section with one block state.
    pub fn fill_blocks(&mut self, state: BlockStateId) {
        self.blocks.fill(state);
        self.recalculate_summary();
    }

    /// Biome at local block coordinates (0..16).
    #[inline]
    pub fn biome(&self, x: u32, y: u32, z: u32) -> BiomeId {
        self.biomes.get_at(x, y, z)
    }

    /// Recomputes the summary from the block states (`recalcBlockCounts`).
    pub fn recalculate_summary(&mut self) {
        let mut summary = SectionSummary::default();
        self.blocks.for_each_count(|state, count| {
            summary.add(
                facts::block_flags(state),
                u16::try_from(count).unwrap_or(u16::MAX),
            );
        });
        self.summary = summary;
    }

    /// Converts the internal block volume into the 4³ biome palette used by 1.21.1.
    pub fn quart_biomes(&self) -> PalettedContainer<Biomes> {
        if let Some(biome) = self.biomes.single() {
            return PalettedContainer::new(biome);
        }
        let mut values = [0; 64];
        for y in 0..4 {
            for z in 0..4 {
                for x in 0..4 {
                    values[((y << 4) | (z << 2) | x) as usize] = self.biome(x * 4, y * 4, z * 4);
                }
            }
        }
        PalettedContainer::from_values(&values)
    }

    /// Expands a 1.21.1 quart palette to the engine's block-volume representation.
    pub fn expand_quart_biomes(quarts: &PalettedContainer<Biomes>) -> PalettedContainer<BlockBiomes> {
        if let Some(biome) = quarts.single() {
            return PalettedContainer::new(biome);
        }
        let mut values = [0; 4096];
        for y in 0..16 {
            for z in 0..16 {
                for x in 0..16 {
                    values[((y << 8) | (z << 4) | x) as usize] = quarts.get_at(x / 4, y / 4, z / 4);
                }
            }
        }
        PalettedContainer::from_values(&values)
    }

    /// Bytes [`write`](Self::write) appends.
    #[inline]
    pub fn serialized_size(&self) -> usize {
        let header = if soulshale_data::version::PROTOCOL_VERSION == 767 { 2 } else { 4 };
        let biomes = if soulshale_data::version::PROTOCOL_VERSION == 767 {
            self.quart_biomes().serialized_size()
        } else {
            self.biomes.serialized_size()
        };
        header + self.blocks.serialized_size() + biomes
    }

    /// Appends the wire form (`LevelChunkSection.write`).
    pub fn write(&self, out: &mut Vec<u8>) {
        out.extend_from_slice(&self.summary.non_air.to_be_bytes());
        if soulshale_data::version::PROTOCOL_VERSION != 767 {
            out.extend_from_slice(&self.summary.fluids.to_be_bytes());
        }
        self.blocks.write(out);
        if soulshale_data::version::PROTOCOL_VERSION == 767 {
            self.quart_biomes().write(out);
        } else {
            self.biomes.write(out);
        }
    }

    /// Reads the wire form; the summary is recomputed, the sent counts are ignored.
    pub fn read(input: &mut &[u8]) -> Result<Self, DecodeError> {
        wire::read_array::<2>(input)?;
        if soulshale_data::version::PROTOCOL_VERSION != 767 {
            wire::read_array::<2>(input)?;
        }
        let blocks = PalettedContainer::read(input)?;
        let biomes = if soulshale_data::version::PROTOCOL_VERSION == 767 {
            Self::expand_quart_biomes(&PalettedContainer::<Biomes>::read(input)?)
        } else {
            PalettedContainer::read(input)?
        };
        Ok(Self::from_containers(blocks, biomes))
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::test_support::{self, AIR, STONE, TICKING, WATER};

    #[test]
    fn native_767_biomes_use_quart_palette() {
        if soulshale_data::version::PROTOCOL_VERSION != 767 {
            return;
        }
        test_support::install();
        let quarts = PalettedContainer::<Biomes>::from_values(
            &(0..64).map(|i| (i / 9) % 8).collect::<Vec<_>>(),
        );
        let section = Section::from_containers(
            PalettedContainer::new(STONE),
            Section::expand_quart_biomes(&quarts),
        );
        let mut packet = vec![];
        section.write(&mut packet);
        assert_eq!(section.serialized_size(), packet.len());
        let mut input = &packet[2..];
        PalettedContainer::<BlockStates>::read(&mut input).unwrap();
        let wire_biomes = PalettedContainer::<Biomes>::read(&mut input).unwrap();
        assert_eq!(wire_biomes, quarts);
        assert!(input.is_empty());
        assert_eq!(Section::read(&mut packet.as_slice()).unwrap().quart_biomes(), quarts);
    }

    #[test]
    fn summary_follows_changes() {
        test_support::install();
        let mut section = Section::new(AIR, 0);
        assert!(section.summary().is_empty());
        section.set_block(0, 0, 0, STONE);
        section.set_block(1, 0, 0, WATER);
        section.set_block(2, 0, 0, TICKING);
        section.set_block(2, 0, 0, TICKING);
        section.set_block(3, 0, 0, STONE);
        section.set_block(3, 0, 0, AIR);
        let summary = section.summary();
        assert_eq!(summary.non_air, 3);
        assert_eq!(summary.fluids, 1);
        assert_eq!(summary.ticking_fluids, 1);
        assert_eq!(summary.ticking_blocks, 1);
        assert!(summary.is_randomly_ticking());
        let mut copy = section.clone();
        copy.recalculate_summary();
        assert_eq!(copy.summary(), summary);
    }

    #[test]
    fn wire_form() {
        test_support::install();
        let mut out = vec![];
        Section::new(AIR, 5).write(&mut out);
        assert_eq!(out, [0, 0, 0, 0, 0, 0, 0, 5]);

        let mut section = Section::new(STONE, 1);
        section.set_block(4, 5, 6, WATER);
        out.clear();
        section.write(&mut out);
        assert_eq!(out.len(), section.serialized_size());
        assert_eq!(&out[..4], [0x10, 0x00, 0, 1]);
        let read = Section::read(&mut out.as_slice()).unwrap();
        assert_eq!(read, section);
    }
}
