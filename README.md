<div align="center">

<img src="https://cdn.modrinth.com/data/L1k78Y2G/acbdefb8d3bfcf4ee747142da8c7d20bead9f34c.png" width="112" alt="Easy Auto Cycler icon">

# Easy Auto Cycler

**Pick the trade you want. Press <kbd>Y</kbd>. Let the librarian do the work.**

<a href="https://modrinth.com/mod/easy-auto-cycler"><img alt="Get it on Modrinth" height="48" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/modrinth_vector.svg"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/easy-auto-cycler"><img alt="Get it on CurseForge" height="48" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/curseforge_vector.svg"></a>
<a href="https://github.com/Uncraftbar/Easy-Auto-Cycler/releases/latest"><img alt="Get it on GitHub" height="48" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/github_vector.svg"></a>

<img alt="Fabric" height="32" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/compact/supported/fabric_vector.svg"> <img alt="NeoForge" height="32" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/compact/supported/neoforge_vector.svg"> <img alt="Forge" height="32" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/compact/supported/forge_vector.svg">

[![Modrinth downloads](https://img.shields.io/modrinth/dt/easy-auto-cycler?logo=modrinth&label=Modrinth&color=00AF5C)](https://modrinth.com/mod/easy-auto-cycler)
[![CurseForge downloads](https://img.shields.io/curseforge/dt/1242344?logo=curseforge&label=CurseForge&color=F16436)](https://www.curseforge.com/minecraft/mc-mods/easy-auto-cycler)
[![Latest release](https://img.shields.io/github/v/release/Uncraftbar/Easy-Auto-Cycler?label=latest&color=7C5CFF)](https://github.com/Uncraftbar/Easy-Auto-Cycler/releases/latest)
[![MIT license](https://img.shields.io/github/license/Uncraftbar/Easy-Auto-Cycler?color=lightgrey)](LICENSE)

</div>

Librarians are slot machines. You want Mending, they offer Bane of Arthropods for 38 emeralds, and you click the reroll button until your finger files a complaint.

Easy Auto Cycler clicks it for you. Write a shopping list of trades, press <kbd>Y</kbd> in the trading screen, and it rerolls until something on the list shows up. Then it stops with a note-block *pling*, so you can go do literally anything else in the meantime.

## What you need

| Mod | Install it on |
| :-- | :-- |
| **Easy Auto Cycler** (this mod) | Your game only |
| **[Easy Villagers](https://modrinth.com/mod/easy-villagers)** *or* **[Trade Cycling](https://modrinth.com/mod/trade-cycling)** | Your game **and** the server |

> [!IMPORTANT]
> Easy Auto Cycler doesn't reroll anything on its own. It presses the cycle button that Easy Villagers or Trade Cycling adds, and that button only works when the server runs one of them. On a vanilla, Paper or Spigot server it will sit there doing nothing. In singleplayer, having the base mod in your mods folder is enough.

On Fabric only Trade Cycling exists, since Easy Villagers is Forge and NeoForge only.

## How it works

1. Open a villager's trading screen. Two small buttons appear next to the trades: ⚙ and ▶.
2. Hit ⚙ (or <kbd>C</kbd>) and add a filter, like "Mending, any level, 20 emeralds tops".
3. Hit ▶ (or <kbd>Y</kbd>). The mod rerolls the trades again and again.
4. The moment a trade matches, it stops. Buy your book. Feel smug.

```mermaid
flowchart LR
    A([Open the trades]) --> B{Anything on your list?}
    B -- nope --> C[Reroll] --> B
    B -- yes! --> D([Stop. Pling!])
```

<table>
<tr>
<td width="33%"><img src="https://cdn.modrinth.com/data/L1k78Y2G/images/ba542a81c690a5f40c1316bc10c14485acf63c3f.png" alt="The trading screen with the cycler buttons"></td>
<td width="33%"><img src="https://cdn.modrinth.com/data/L1k78Y2G/images/e89da18ba53b6bf7ee50c9d2fd5fef3a6ac3c744.png" alt="The filter list"></td>
<td width="33%"><img src="https://cdn.modrinth.com/data/L1k78Y2G/images/ed619150e3ee6e7d833c6e4dd07a39f7b1f924f8.png" alt="The filter editor"></td>
</tr>
<tr>
<td align="center"><sub>The trading screen</sub></td>
<td align="center"><sub>Your filters</sub></td>
<td align="center"><sub>Editing a filter</sub></td>
</tr>
</table>

## Filters

Each filter can check any mix of these:

| Field | What it checks | Example |
| :-- | :-- | :-- |
| Enchantment | The enchantment you're after, at this level or higher | `minecraft:mending`, level 1 |
| Item | The item on sale, with a minimum stack size | `minecraft:iron_sword` |
| Payment item | What you pay with. Leave it empty for emeralds | `minecraft:book` |
| Max price | The most you'll pay | `20` |

Stack as many filters as you like and decide whether **any** of them or **all** of them have to match. Switch filters off without deleting them. They're saved to `config/easyautocycler-filters.json`, so they survive restarts.

The ID boxes autocomplete as you type. Modded enchantments work too, including Apotheosis-style levels above vanilla.

## Controls

| Key | What it does |
| :-: | :-- |
| <kbd>Y</kbd> | Start or stop cycling |
| <kbd>C</kbd> | Open the filter screen |

Rebind both under **Options → Controls**. Coming from an older version? Your old toggle key (<kbd>R</kbd>) sticks around until you press **Reset** next to it. The default moved to <kbd>Y</kbd> because Minecraft 26.4 took <kbd>R</kbd> for its Repeat Trade key.

Buttons in the way? `config/easyautocycler-client.json` moves them (`TOP_LEFT`, `TOP_RIGHT`) or hides them (`NONE`), with `buttonOffsetX` and `buttonOffsetY` for pixel nudging. The keys keep working either way.

## Versions

Every Minecraft version lives on its own branch:

| Minecraft | Fabric | NeoForge | Forge |
| :-- | :-: | :-: | :-: |
| **26.4, 26.4.1** | [`fabric-26.4`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.4) | [`neoforge-26.4`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.4) | · |
| **26.3** | [`fabric-26.3`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.3) | [`neoforge-26.3`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.3) | · |
| **26.2** | [`fabric-26.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.2) | [`neoforge-26.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.2) | · |
| **26.1.2** | [`fabric-26.1.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.1.2) | [`neoforge-26.1.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.1.2) | · |
| **1.21.11** | [`fabric-1.21.11`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-1.21.11) | [`neoforge-1.21.11`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-1.21.11) | · |
| **1.21.1** | [`fabric-1.21.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-1.21.1) | [`neoforge-1.21.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-1.21.1) | · |
| **1.20.1** | [`fabric-1.20.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-1.20.1) | · | [`forge-1.20.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/forge-1.20.1) |

Fabric builds work with Trade Cycling. NeoForge and Forge builds work with Easy Villagers or Trade Cycling. Downloads for all of them are on [Modrinth](https://modrinth.com/mod/easy-auto-cycler/versions), [CurseForge](https://www.curseforge.com/minecraft/mc-mods/easy-auto-cycler/files/all) and [GitHub Releases](https://github.com/Uncraftbar/Easy-Auto-Cycler/releases).

## FAQ

<details>
<summary><b>It does nothing on my server.</b></summary>

The server needs Easy Villagers or Trade Cycling, ideally the same version you have. Easy Auto Cycler only presses their reroll button, so without them there's no button to press. Vanilla, Paper and Spigot servers can't run them.
</details>

<details>
<summary><b>Can it find Expert or Master trades?</b></summary>

No. It only sees what a villager offers right now, and higher-level trades stay hidden until the villager levels up. Mods that reveal locked trades aren't supported yet.
</details>

<details>
<summary><b>Does it work with modded enchantments?</b></summary>

Yes. Anything a villager can sell is fair game, including levels above vanilla.
</details>

<details>
<summary><b>How long does it keep going?</b></summary>

Until a filter matches, you press <kbd>Y</kbd>, or you close the trading screen. There's no cycle cap since 3.1.3, so rare finds like a cheap level-5 book don't get cut off halfway.
</details>

<details>
<summary><b>Can I put it in my modpack?</b></summary>

Please do. It's MIT licensed and already ships in over a hundred packs.
</details>

## For contributors

<details>
<summary><b>How this repo is laid out</b></summary>

`main` only holds the release tooling. Each `<loader>-<minecraft>` branch is a complete mod project of its own. Fix a bug on the branch where it lives, then carry it over to the others that need it.
</details>

<details>
<summary><b>Publishing a release</b></summary>

The **Publish release** workflow (Actions → Publish release → Run workflow) builds the selected targets and uploads them to Modrinth, CurseForge and GitHub Releases in one go. It defaults to a safe dry run of the two 3.1.4 targets (Fabric and NeoForge for 26.4 and 26.4.1). Target sets, recovery steps and the local commands are in [`release/README.md`](release/README.md).
</details>

## Thanks

- [henkelmax](https://github.com/henkelmax) for Easy Villagers and Trade Cycling, which do the actual rerolling. Easy Auto Cycler is an independent project and isn't affiliated with or endorsed by either mod.
- Everyone who opened an issue. Most of the features above started as one.

<div align="center">
<sub>MIT licensed · made by <a href="https://github.com/Uncraftbar">Uncraftbar</a> · <a href="https://github.com/Uncraftbar/Easy-Auto-Cycler/issues">report a bug or ask for a feature</a></sub>
</div>
