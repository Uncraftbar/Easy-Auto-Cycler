# Easy Auto Cycler

> Minecraft 26.4 / Fabric — version 3.1.3. Cycling with Trade Cycling 1.0.23+26.4 was
> verified in a headless client and tested in game by the maintainer.
> See [PORT-STATUS.md](PORT-STATUS.md).

[![CurseForge Downloads](https://cf.way2muchnoise.eu/full_1242344_downloads.svg?badge_style=flat)](https://curseforge.com/minecraft/mc-mods/easy-auto-cycler)
[![Modrinth](https://img.shields.io/badge/dynamic/json?labelColor=black&color=grey&label=&suffix=%20downloads&query=downloads&url=https://api.modrinth.com/v2/project/easy-auto-cycler&style=flat&logo=modrinth)](https://modrinth.com/mod/easy-auto-cycler)
[![GitHub license](https://img.shields.io/github/license/Uncraftbar/Easy-Auto-Cycler)](LICENSE)

> **Branch: `fabric-26.4`** — Fabric 26.4 with [Trade Cycling](https://www.curseforge.com/minecraft/mc-mods/trade-cycling) support.

A powerful client-side Minecraft mod that automates villager trade cycling. Set up filters for the trades you want, press a keybind, and the mod automatically re-rolls until it finds a match.

## Features

- **Advanced Filter System:** Multiple filters with enchantment, item, payment, and price criteria
- **Flexible Logic:** AND/OR mode for combining filters
- **Session Persistence:** Filters save and restore automatically between sessions
- **Auto-Stop:** Cycling stops when a matching trade is found
- **Toggle Keybind:** Start/stop with `Y` (configurable)
- **Config GUI:** Press `C` or click ⚙ in the trade screen to manage filters
- **Lightweight & Client-Side:** No server installation required

## Requirements

- **Minecraft:** 26.4
- **Mod Loader:** [Fabric](https://fabricmc.net/) + [Fabric API](https://modrinth.com/mod/fabric-api)
- **Java:** 25
- **[Trade Cycling](https://www.curseforge.com/minecraft/mc-mods/trade-cycling):** Required on the server (client-side only for Easy Auto Cycler)

> **Note:** Easy Villagers is Forge/NeoForge-only and is not supported on Fabric. For Minecraft 26.4 with Easy Villagers, use [`neoforge-26.4`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.4).

## Usage

1. **Open a villager trade screen** (Trade Cycling's cycle button must be available)
2. **Configure filters:** Press `C` or click ⚙ → Add Filter → set your criteria
3. **Start cycling:** Press `Y` or click ▶
4. **Stop:** Press `Y` again, or wait for auto-stop when a match is found

## Other Versions

| Branch | Loader | MC Version | Supported Mods |
|--------|--------|------------|----------------|
| **`fabric-26.4`** | **Fabric** | **26.4** | **Trade Cycling** |
| [`neoforge-26.4`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.4) | NeoForge | 26.4 | Easy Villagers, Trade Cycling |
| [`fabric-26.3`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.3) | Fabric | 26.3 | Trade Cycling |
| [`neoforge-26.3`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.3) | NeoForge | 26.3 | Easy Villagers, Trade Cycling |
| [`fabric-26.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-26.2) | Fabric | 26.2 | Trade Cycling |
| [`neoforge-26.2`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-26.2) | NeoForge | 26.2 | Easy Villagers, Trade Cycling |
| [`neoforge-1.21.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/neoforge-1.21.1) | NeoForge | 1.21.1 | Easy Villagers, Trade Cycling |
| [`fabric-1.21.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-1.21.1) | Fabric | 1.21.1 | Trade Cycling |
| [`forge-1.20.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/forge-1.20.1) | Forge | 1.20.1 | Easy Villagers, Trade Cycling |
| [`fabric-1.20.1`](https://github.com/Uncraftbar/Easy-Auto-Cycler/tree/fabric-1.20.1) | Fabric | 1.20.1 | Trade Cycling |
