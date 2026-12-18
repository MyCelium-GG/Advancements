# Changelog

All notable changes to Advancements are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Advancements is versioned semantically (`MAJOR.MINOR.PATCH`).
It runs on Minecraft 26.4 (Fabric only for now), 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.2.4] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- NeoForge 26.4: no more crash at startup on NeoForge 26.4.0.6-beta and newer (NeoForge renamed the HUD event the mod draws with).
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.2.3] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.2.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.2.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.2.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.1.0] - 2026-11-19

### Added
- Installed without Mycel, the game still starts: the mod stays off and tells you in chat that Mycel is missing, with a download link.

### Changed
- Needs Mycel 1.7.0.

## [1.0.0] - 2026-11-05

### Added
- Click any advancement in the advancements screen for a small window: how to get it, your progress and every part that is still missing (each biome, food, mob, cat, wolf and frog variant, armor trim). Hover a part you have to see when you got it.
- How to get it: a written explanation for every one of Minecraft's 126 advancements.
- An overlay above the hotbar for one advancement per world or server, with an animation and a chime for every new part and a celebration when it is done. It can also sit in a top corner.
- Works on any server, vanilla ones included: only your game needs the mod.
- Anonymous stats (how often windows are opened, which advancements get the overlay) so we know what to improve. They follow your answer on Mycel's stats screen; nothing else is asked. What is sent: https://wiki.mycelium-gg.org/privacy#stats-advancements
