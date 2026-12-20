# Fabric 26.4 — port status (3.1.3)

Port started 2026-12-09, one day after the Minecraft 26.4 release
(2026-12-08T09:55:40Z). Base: `origin/fabric-26.3` (`66a4548`, published as 3.1.2).
The 26.3 development notes remain on the `fabric-26.3` branch.


## Pinned dependencies (verified 2026-12-09)

- Minecraft 26.4 release, official unobfuscated classes.
- Fabric Loader 0.20.1 (stable).
- Fabric API reference aggregate 0.169.3+26.4; selected modules:
  base 2.1.2+59cb0b3b72, key mapping 2.1.4+4382210272,
  screen 6.0.8+766e951b72, networking 6.4.9+baf6b6fc72,
  resource loader v1 3.1.8+3a27814372.
- Loom 1.19.7 (non-remapping `net.fabricmc.fabric-loom` plugin), Gradle 9.8.2, Java 25.
- Trade Cycling `1.0.23+26.4`, released 2026-12-10 (Modrinth `H1ITEXvW`), kept as the
  gitignored local test jar `libs/trade-cycling-fabric-1.0.23+26.4.jar`,
  SHA-1 `f2cd147775c4ef4ca28e1985c4d5da0a9f7cf076`. It needs Loader >= 0.20.1 and breaks
  Fabric API < 0.169.2+26.4. Integration stays reflection-based, so the jar is neither a
  compile nor a published dependency.

Sources queried on 2026-12-09:
- https://piston-meta.mojang.com/mc/game/version_manifest_v2.json
- https://meta.fabricmc.net/v2/versions/loader/26.4
- https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/0.169.3+26.4/fabric-api-0.169.3+26.4.pom
- https://api.modrinth.com/v2/project/trade-cycling/version?game_versions=%5B%2226.4%22%5D
  (empty on 2026-12-09; 1.0.23+26.4 on 2026-12-13)

## Build changes

- **Loom plugin switched** from `fabric-loom` 1.17.0-alpha.5 with an identity Tiny
  mapping to the non-remapping `net.fabricmc.fabric-loom` 1.19.7. With the old setup the
  26.4 dev client crashed before the main menu:
  `Failed to read classTweaker file from mod fabric-key-mapping-api-v1:
  Namespace (named) does not match current runtime namespace (official)`.
  Loom rewrote Fabric API's class tweakers to `named`, but Loader 0.20 runs the
  unobfuscated game in `official`. `mappings/mappings.tiny` is removed,
  `modImplementation`/`modRuntimeOnly` became `implementation`/`runtimeOnly`, and
  publishing uses `jar` (there is no `remapJar` task any more). The release jar
  name is unchanged: `build/libs/easyautocycler-fabric-26.4-3.1.3.jar`.
- Gradle wrapper 9.4.0 → 9.8.2, because Loom 1.19.7 requires at least Gradle 9.8.0.

## Source changes for 26.4

- Widget and screen render methods lost their mouse and partial-tick parameters:
  `AbstractButton#extractContents(GuiGraphicsExtractor)`,
  `Screen#extractRenderState(GuiGraphicsExtractor)`,
  `AbstractSelectionList.Entry#extractContent(GuiGraphicsExtractor, boolean)`, and
  `AbstractWidget#extractRenderState(GuiGraphicsExtractor)`. The mouse position now
  comes from `GuiGraphicsExtractor#mouseX()`/`mouseY()`.
- `RenderPipelines.GUI_TEXTURED` → `GuiPipeline.TEXTURED`.
- `SimpleSoundInstance.forUI(sound, pitch)` was removed. `forUI(sound)` uses pitch 1.0
  and volume 0.25, identical to the previous `forUI(sound, 1.0F)`.
- **Resize handling.** `MerchantScreen` now overrides `repositionElements()` instead of
  `init()`: resizing the window, or showing the screen again, only moves its own trade list
  and no longer clears and re-adds widgets. Fabric fires `AFTER_INIT` on every resize, so each
  step added another set of buttons while the old ones stayed at their old positions. The
  merchant buttons now re-place themselves from the screen size every frame, and the init
  handler removes the previous init's buttons before adding new ones. Found by the
  maintainer's desktop test on 2026-12-13. Trade Cycling's own cycle button still shows the
  duplicate trail (upstream).
- Test only: the `KeyEvent` record gained a `repeat` component.

Checked and unchanged in 26.4: the mixin targets `Minecraft#tick()` and
`ClientPacketListener#handleMerchantOffers(ClientboundMerchantOffersPacket)`, the
`InputConstants` key and mouse codes, and the reflection contract in upstream Trade
Cycling's 26.4 source (`CycleTradesButton.canCycle(MerchantMenu)` is still public static
and `CycleTradesPacket` still has a no-argument constructor).

## Validation (2026-12-09)

`./gradlew --no-daemon clean build` passes in about 20 seconds, including the 8
`SuggestingEditBoxTest` regression tests.

Dev client on a private headless Xvfb display (llvmpipe), world `cycworld_fabtest`:

| Check | Result |
|---|---|
| Startup | 10 mods loaded, 2 filters loaded, key mappings and screen handlers registered |
| Mixins | both are required mixins; the world loaded and ran without a mixin error |
| `C` in game | opens the configuration screen (exercises the tick mixin) |
| Filter editor | autocomplete popup for `mend`; Tab accepts `minecraft:mending` |
| Merchant screen | opens; mod buttons stay hidden because no cycling mod is present |
| `R` in merchant screen | chat reports `Error: Trade Cycling mod not detected.` (expected) |

### With Trade Cycling 1.0.23+26.4 (2026-12-13)

Same headless setup, a summoned novice librarian whose `job_site` memory points at a
lectern (Trade Cycling ignores villagers without one):

| Check | Result |
|---|---|
| Startup | `Trade Cycling support enabled` |
| Merchant screen | Trade Cycling's cycle button, ⚙ and ▶ render |
| Cycling until `unbreaking` ≥ Lv. 1, ≤64 emeralds | 120 acknowledged cycles in 12 s (2-tick pacing floor), then found and stopped |
| Offer already matches when `R` is pressed | match reported, no cycle request sent |
| Resize with the trade screen open (4 resize steps) | ⚙ and ▶ follow the panel, one set; `debug.log` shows the old set replaced on each of the 8 resize events; one `R` press still toggles once |

Fabric's console prints INFO only; the acknowledgement lines are in
`runs/client-trade-cycling/logs/debug.log`.

Logs and screenshots are kept outside the worktree in `../_logs/` and `../_evidence-26.4/`.

## Changes shipped on every branch with 3.1.3

- **Toggle key default `R` → `Y`.** Minecraft 26.4 binds its new Repeat Recipe/Trade key
  (`key.repeatRecipeOrTrade`) to `R`. `Y` is not used by vanilla (including F3 combos),
  Trade Cycling or Easy Villagers. Open Config stays on `C`. Saved bindings in existing
  `options.txt` files are kept; only fresh installs or **Reset** pick up `Y`.
- **Max-cycles safety limit removed** (issue #43). Cycling runs until a filter matches,
  the player stops it, the screen closes, or an offer update times out.

## Release sign-off (2026-12-13)

The maintainer tested the NeoForge + Easy Villagers, NeoForge + Trade Cycling and
Fabric + Trade Cycling desktop clients on a real GPU, reported the resize issue (fixed
above) and confirmed the new `Y` toggle key. Released as `3.1.3`.

## Minecraft 26.4.1 (2026-12-20, release 3.1.4)

Minecraft 26.4.1 came out on 2026-12-17. One JAR covers 26.4 and 26.4.1:

- Compiled against 26.4 and against 26.4.1, every class file is byte-for-byte identical, and
  the unit tests pass against 26.4.1. The mixin targets `Minecraft#tick()` and
  `ClientPacketListener#handleMerchantOffers(...)`, and the `MerchantScreen#repositionElements()`
  override behind the resize fix, are unchanged.
- `fabric.mod.json` now depends on `"minecraft": "26.4.x"`. The exact `26.4` it declared
  before would make Fabric Loader refuse the JAR on 26.4.1.
- The build still targets 26.4, the lowest supported version. Test jar: Trade Cycling
  `1.0.24+26.4.1` (Modrinth `cfZH2Q9g`, SHA-1 `63d0b7dad82ac3998c5c6becc5cca702cc83389e`),
  which its author lists for 26.4 and 26.4.1.

Headless client on 26.4.1 (`./gradlew runClient -Pminecraft_version=26.4.1`), default key `Y`:
Trade Cycling 1.0.24 cycled 4 acknowledged times until `unbreaking` matched, then stopped; a
second press reported the match without cycling. The trade screen renders the cycle, ⚙ and ▶
buttons as on 26.4.
