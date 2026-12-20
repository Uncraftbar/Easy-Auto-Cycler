# NeoForge 26.4 — port status (3.1.3)

Port started 2026-12-09, one day after the Minecraft 26.4 release
(2026-12-08T09:55:40Z). Base: `origin/neoforge-26.3` (`148f087`, published as 3.1.2).
The 26.3 development notes remain on the `neoforge-26.3` branch.


## Pinned dependencies (verified 2026-12-09)

- Minecraft 26.4 release.
- NeoForge `26.4.0.2-beta`, the latest 26.4 entry in
  `https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml`.
  The declared range starts at the tested build: `[26.4.0.2-beta,)`.
- NeoGradle `7.1.39` (unchanged from 26.3; NeoForge's own `MDK-26.4-NeoGradle` uses the
  same version), Gradle 9.3.0, Java 25.
- Optional integrations stay **reflection-based**, so they are not compile or published
  dependencies. Local test jars live in the gitignored `libs/` folder:

| Jar | Source | SHA-1 |
|---|---|---|
| `easy-villagers-neoforge-1.1.49+26.4.jar` | Modrinth `7341v2RE` | `b1277656f7ee308693911174c7e12dc86a8c8ab4` |
| `trade-cycling-neoforge-1.0.23+26.4.jar` (released 2026-12-10) | Modrinth `VOsCBdoq` | `31c59bcbaab8bb0799b60ef9e64a1970f8e0d427` |

Trade Cycling 1.0.23+26.4 requires NeoForge `[26.4.0.0-beta,)`.

The Easy Villagers 26.4 jar still has the reflected API:
`CycleTradesButton.canCycle(MerchantMenu)` (public static) and a no-argument
`MessageCycleTrades` constructor.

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
  and no longer clears and re-adds widgets. NeoForge fires `ScreenEvent.Init` only for a first init or a
  full rebuild, so the buttons kept their init position after a resize. They now re-place
  themselves from the screen size every frame. Found by the maintainer's desktop test on
  2026-12-13. Trade Cycling's and Easy Villagers' own cycle buttons still stay behind
  (upstream).
- Test only: the `KeyEvent` record gained a `repeat` component.
- `build.gradle`/`gradle.properties`: 26.4 versions and test-jar names.

The mixin target `ClientPacketListener#handleMerchantOffers(ClientboundMerchantOffersPacket)`
and the `InputConstants` key and mouse codes are unchanged.

## Validation (2026-12-09)

`./gradlew --no-daemon clean build` passes, including NeoForm's first full 26.4
decompile and recompile and the 8 `SuggestingEditBoxTest` regression tests.

Dev client with Easy Villagers 1.1.49+26.4 only (`-PruntimeEasyVillagers`), private
headless Xvfb display (llvmpipe), world `cycworld`, a summoned novice librarian with a
lectern:

| Check | Result |
|---|---|
| Startup | Easy Villagers support enabled; `ClientPacketListenerMixin` applied |
| Merchant screen | Easy Villagers' cycle button, ⚙ and ▶ render; ▶ tooltip follows the cursor |
| No-match cycling (`diamond` ×64, ≤1 emerald) | 86 acknowledged cycles in about 8.5 s (2-tick pacing floor), no false match, `R` stops |
| Find-and-stop (`unbreaking` ≥ Lv. 1, ≤64 emeralds) | stopped after 47 cycles on Enchanted Book *Unbreaking II* for 31 emeralds |
| Offer already matches when `R` is pressed | match reported, no cycle request sent |
| Configuration screens | ⚙ opens config; new filter through the editor; popup click accepts `minecraft:unbreaking`; saved to `config/easyautocycler-filters.json` |
| `C` in game | opens the configuration screen |
| Dedicated server (`runServer`) | reaches `Done`; logs the client-only no-op; no `NoClassDefFoundError` |

No errors from the mod in the client log.

### Both integrations, 2026-12-13

Each integration alone, same headless setup, a summoned novice librarian whose
`job_site` memory points at a lectern (Trade Cycling ignores villagers without one):

| Check | Trade Cycling 1.0.23+26.4 | Easy Villagers 1.1.49+26.4 (re-run) |
|---|---|---|
| Startup | `Trade Cycling support enabled` | `Easy Villagers support enabled` |
| Merchant screen | Trade Cycling's cycle button, ⚙ and ▶ render | Easy Villagers' cycle button, ⚙ and ▶ render |
| Cycling until `unbreaking` ≥ Lv. 1, ≤64 emeralds | 99 acknowledged cycles in 11 s, then found and stopped | 99 acknowledged cycles in 10 s, then found and stopped |
| Offer already matches when `R` is pressed | match reported, no cycle sent | match reported, no cycle sent |
| Resize with the trade screen open (4 resize steps) | ⚙ and ▶ follow the panel; one `R` press still toggles once | same handler |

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
- The declared `[26.4,26.5)` range already covered 26.4.1; no code change was needed.
- The build still targets NeoForge 26.4.0.2-beta. Test jars, both listed by their author for
  26.4 and 26.4.1: Easy Villagers `1.1.50+26.4.1` (Modrinth `ME0bERhl`, SHA-1
  `b8d909d34e7bf332e74d9ee1a514a0ca4dd19a91`) and Trade Cycling `1.0.24+26.4.1` (Modrinth
  `GdPn2s96`, SHA-1 `954be7d3386ee417d9e9a68ac4ab9dd68451d721`).

Headless clients on NeoForge 26.4.1.4-beta (`-Pneo_version=26.4.1.4-beta`), default key `Y`:

| Integration | Result |
|---|---|
| Trade Cycling 1.0.24 | 7 acknowledged cycles until `unbreaking` matched, then stopped; a second press reported the match without cycling |
| Easy Villagers 1.1.50 | 15 acknowledged cycles until `unbreaking` matched, then stopped; same second-press result |

## Existing behaviour, not caused by 26.4

Easy Villagers' own **Cycle Trades** key defaults to `C` (key code 6 in both its 26.3 and
26.4 builds), the same default as Easy Auto Cycler's **Open Config** key. Inside the trade
screen, `C` therefore performs one Easy Villagers re-roll and does not open the config;
use ⚙ there, or `C` outside screens.
