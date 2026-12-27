# Build and verification instructions

Source-only patch bundle, not a complete standalone server tree. The upstream project and local dependencies are not redistributed. The source preimages in this package and exact input SHA-256 checks in the builders are authoritative.

## Native Items 1.3 (Apache-2.0)

In a separate checkout of the exact Shalebloom 1.21.1 source base used by the private Linux candidate, verify each native source preimage against `apache-2.0/native/SOURCE-PREIMAGES.json` before applying `item-wire-767-abi-tested.patch` from the checkout root with `patch --fuzz=0 -p1`. Verify postimage hashes, including generated C interface/snapshot/conformance sources. Do not apply to a different engine version or overwrite a production server.

The tested engine was compiled offline using Rust 1.99.0, protocol 767 (`SHALEBLOOM_RUNTIME_767=1`), release-fast profile, locked dependencies and verified operator-local report cache. The two native wire tests require the local verified 1.21.1 report cache (`SHALEBLOOM_REPORT_CACHE`); they are ignored in general test suites and should be explicitly run with `--include-ignored`. Generic ABI layout/snapshot/header/C conformance tests do not need Minecraft data. The original Open Bukkit v0.1.37 ABI Java binding generator is provided under the upstream Apache license. Compile it against the patched `soulshale-abi` and regenerate/check the binding; exact generated `SoulItems.java` is included.

## Java layer (GPLv3 plus separately licensed Apache ABI adapter)

Use a local read-only Open Bukkit Layer 0.1.37 installation obtained from its official source/distribution, with verified local dependencies. Builders are offline and reject unknown input SHA-256. Tested compiler: JDK 27.0.1.1 with `javac --release 25`. Python 3.11+ and standard `patch` available. None of the following scripts writes to a live server or existing JAR.

1. `gpl-3.0/java/prerequisites/protocollib-v2/build_protocollib_767_v2.py`: use the included exact original sources directory, stock layer directory, javac and a new output file. Generates the earlier tested MAP_CHUNK/AddEntity767 prerequisite. See its --help.
2. `prerequisites/worldguard/build_worldguard_compat.py` and `prerequisites/coreprotect/build_coreprotect_compat.py`: exact upstream source preimages included in `prerequisites/upstream`. Generate WorldGuard from stock, CoreProtect from stock, and combined from the exact WorldGuard output. For the latter, use a temporary layer directory containing the WorldGuard output named openbukkit.jar, the original JVM jar and read-only libraries. Do not alter the original layer directory. Hashes required by final builder are pinned in `build_metadata767.py`.
3. Run `gpl-3.0/java/build_from_separated_sources.py --stock <stock.jar> --wg <wg.jar> --cp <cp.jar> --wg-cp <combined.jar> --jvm <stock-openbukkit-jvm.jar> --protocollib-v2 <previous-compat.jar> --layer-libraries <local-libraries-dir> --javac <jdk27-javac> --out <new-output-dir>`. The staging wrapper combines the GPL Java modifications with the separately licensed Apache-2.0 ItemWire767 adapter, compiles and verifies all six output hashes against `TESTED-ARTIFACTS.json` before delivering new local files.

Output variants:
- one of four openbukkit metadata JAR variants (stock, WG, CP, combined);
- generated openbukkit-jvm metadata JAR;
- ProtocolLib metadata compatibility JAR.

All three corresponding artifacts must be installed together only on an isolated QA fixture using an actual Items 1.3 host. Existing installer recognizes older layer hashes, and an atomic three-artifact updater plus Windows validation remain release gates. Do not install on live servers or publish any development binary on the basis of these instructions.

The JVM-only framing and exact QuickShop remap tests are in `gpl-3.0/java/tests`; the latter requires the unmodified locally obtained QuickShop-Hikari 6.3.0.6 JAR matching the pinned SHA. The actual host probe source is included without its compiled plugin. It exercises genuine native calls and exact metadata round-trip, not a fabricated reflection bridge. Integration scope and actual results are in `TESTED-SCOPE.json`.
