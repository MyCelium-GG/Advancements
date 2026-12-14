![Advancements](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/advancement"><img src="https://img.shields.io/curseforge/dt/1785352?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/advancement/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20only-8E44AD?style=flat-square" alt="Client only">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/advancements/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Advancements/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Advancements?style=flat-square&color=F2C14E" alt="MIT license"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/advancements/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![The window over the advancements screen: Adventuring Time, how to get it, 29 of 56 done, and the biomes still needed](docs/img/page/window.png)

![What it does](docs/img/page/h-what-it-does.png)

Minecraft tells you an advancement exists, but not how to get it or what you still need. You have visited 29 of 56 biomes, and the game won't say which 27 are left. This mod shows you.

Open your advancements with L and click any of them. A small window opens in the same style as the rest of the screen and explains it.

![How to get it](docs/img/page/h-how-to-get-it.png)

All 126 of Minecraft's advancements have a short explanation: what to do, where to go, and a tip where it helps. Advancements from other mods and data packs work too.

![Zombie Doctor: hit a Zombie Villager with a Splash Potion of Weakness, then right-click it with a Golden Apple](docs/img/page/explain.png)

![What is still missing](docs/img/page/h-what-is-still-missing.png)

Below that you see your progress and everything that's left: each biome for Adventuring Time, each food for A Balanced Diet, each mob for Monsters Hunted, and every cat, wolf and frog variant. Hover a part you already have to see when you got it.

![Track one while you play](docs/img/page/h-track-one-while-you-play.png)

Press **Overlay: On** in the window and that advancement sits right above your hearts and food, with a progress bar. Every new part gives a small burst and a chime that gets higher the closer you are to the end.

If that's in your way, put it in a corner instead. There it looks like an advancement toast, with the next missing parts listed below it.

![The overlay above the hotbar tracking A Balanced Diet, 23 of 40](docs/img/page/overlay.png)

![How to install](docs/img/page/h-how-to-install.png)

Put Advancements and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. It runs only in your own game, so it works on every server.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/advancements.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set advancements`.

| Setting | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch for the whole mod. |
| `showTracker` | `true` | Show the tracked advancement on screen. |
| `trackerPosition` | `above_hotbar` | Where the overlay sits: `above_hotbar`, `top_left` or `top_right`. |
| `untrackWhenDone` | `true` | Drop the overlay a few seconds after the advancement is done. |
| `clickForDetails` | `true` | Clicking an advancement in the advancements screen opens its window. |
| `sounds` | `true` | Play a sound when the tracked advancement makes progress or gets done, and when the window opens. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Advancements can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-advancements)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/advancements/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/snowman"><img src="docs/img/page/b-snowman.png" alt="Snowman" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/bread-fps"><img src="docs/img/page/b-bread.png" alt="Bread" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/f3-keybinds"><img src="docs/img/page/b-f3-keybinds.png" alt="F3 Keybinds" height="45"></a>
</p>
