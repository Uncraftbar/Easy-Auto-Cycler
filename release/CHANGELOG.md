# v3.1.3 — Minecraft 26.4, new toggle key, no cycle limit

## New: Minecraft 26.4

- Added **NeoForge 26.4** support for **Easy Villagers** and **Trade Cycling**.
- Added **Fabric 26.4** support for **Trade Cycling**. Easy Villagers has no Fabric version.
- Updated the trade-screen buttons, configuration screens, and sounds for Minecraft 26.4's GUI rendering and sound APIs.
- The ⚙ and ▶ buttons stay next to the trade panel when the window is resized while the trade screen is open.

Use **Java 25** for Minecraft 26.4. Tested with NeoForge **26.4.0.2-beta**, Easy Villagers **1.1.49+26.4**, Trade Cycling **1.0.23+26.4**, Fabric Loader **0.20.1**, and Fabric API **0.169.3+26.4**. Install the matching 26.4 integration mod; Fabric also requires Fabric API. The integration mod's own server requirements still apply.

## All versions

- **Toggle Auto Trade Cycling now defaults to `Y`** instead of `R`, because Minecraft 26.4 uses `R` for its new Repeat Recipe/Trade key. Every version uses the same default. Existing installs keep their saved key: press **Reset** next to it in Controls to switch to `Y`, or bind any key you like. Open Config stays on `C`.
- **Removed the 3000-cycle safety limit** (#43). Cycling now continues until a filter matches, you stop it, or you close the trade screen, so rare trades such as a cheap level-5 book are no longer cut off after about five minutes.

## Release scope

This release contains **fourteen JARs**, one Fabric and one Forge/NeoForge JAR for each of **1.20.1, 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3, and 26.4** (Forge on 1.20.1, NeoForge on the others). Choose the JAR matching your Minecraft version and loader.
