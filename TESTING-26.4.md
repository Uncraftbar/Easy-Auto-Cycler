# Testing the local NeoForge 26.4 build

Local-only instructions. Nothing here publishes, tags or uploads anything.

## What to test with

| Component | Version |
|---|---|
| Minecraft | 26.4 or 26.4.1 (same JAR) |
| NeoForge | `26.4.0.2-beta` on 26.4, `26.4.1.4-beta` on 26.4.1 |
| Easy Villagers | `1.1.50+26.4.1` (Modrinth `ME0bERhl`), listed for 26.4 and 26.4.1 |
| Trade Cycling | `1.0.24+26.4.1` (Modrinth `GdPn2s96`), listed for 26.4 and 26.4.1 |
| Java | 25 |

The two integration mods are **optional and mutually independent**; you need only one.
The mod detects which one is present. Test each separately so it is clear which path
is being exercised.

## Path A — PrismLauncher (normal user setup)

1. Create a Prism instance: **Minecraft 26.4.1** + **NeoForge 26.4.1.4-beta** (or 26.4 with
   26.4.0.2-beta), Java 25.
2. Build the jar (see below) and drop it into the instance's `minecraft/mods/`:

   ```
   build/libs/easyautocycler-neoforge-26.4-3.1.4.jar
   ```

3. Add **one** integration jar to the same `mods/` folder (gitignored local test
   copies, not bundled with the mod and not needed at build time):
   - `libs/easy-villagers-neoforge-1.1.50+26.4.1.jar`, or
   - `libs/trade-cycling-neoforge-1.0.24+26.4.1.jar`
4. Launch, open a villager trade screen, and press `Y`.

### Trade Cycling needs a claimed workstation

Trade Cycling **silently** drops a cycle request when the villager has no claimed
job-site block. A `/summon`ed villager with `NoAI:1` has no job site, so cycling with
Trade Cycling just times out. Easy Villagers does not check the job site. Fix it in-game (creative + cheats):

```
/setblock <x> <y> <z> minecraft:lectern
/data modify entity @e[type=minecraft:villager,limit=1,sort=nearest] \
  Brain.memories."minecraft:job_site" set value \
  {value:{dimension:"minecraft:overworld",pos:[I;<x>,<y>,<z>]}}
```

## Path B — Gradle dev client (developer loop)

```bash
# Easy Villagers only
./gradlew --no-daemon runClient -PruntimeEasyVillagers -PquickPlayWorld=cycworld

# Trade Cycling only
./gradlew --no-daemon runClient -PruntimeTradeCycling -PquickPlayWorld=cycworld
```

`-PquickPlayWorld=<world>` is a dev-only convenience that jumps straight into a world.
Add `-Pneo_version=26.4.1.4-beta` to run the dev client on Minecraft 26.4.1 instead of 26.4.
Each integration gets its own game directory under `runs/`, so filters and worlds do
not collide.

A quick test villager (librarian, cycles enchanted books):

```
/setblock 10 -60 14 minecraft:lectern
/summon minecraft:villager 10.5 -60 12.5 {NoAI:1b,VillagerData:{profession:"minecraft:librarian",level:1,type:"minecraft:plains"}}
/tp @s 10.5 -60 10.5 0 25
```

Headless machines: the 26.4 port was tested on a private Xvfb display.

```bash
Xvfb :97 -screen 0 1280x800x24 -nolisten tcp &
export DISPLAY=:97 LIBGL_ALWAYS_SOFTWARE=1
./gradlew --no-daemon runClient -PruntimeEasyVillagers -PquickPlayWorld=cycworld
```

With SDL input, `xdotool` must send real XTEST events (no `--window` option), and the
pointer must be over the game window.

## Building the jar

```bash
./gradlew --no-daemon clean build
```

## Reading the result

Cycling is only really proven by the acknowledgement line, logged at DEBUG:

```
Received merchant-offers acknowledgement for cycle N
```

The dev run configs log at `debug`, so it appears. A filter hit shows up as:

```
[CHAT] Target trade found: <filter name>
```

## Known caveats

- Rendering was only checked on llvmpipe (software GL). A real-GPU pass is still open.
- `Failed to open OpenAL device`, the MangoHud `ELFCLASS32` message and the
  `minecraft:end_of_frame` post-effect warning in headless runs are environmental.
- Inside the trade screen, `C` is Easy Villagers' own cycle key; use ⚙ to open the config.
