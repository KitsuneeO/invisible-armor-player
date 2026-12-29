# Invisible Armor Player

A small **client-side** Fabric mod that lets you hide armor on your own player model without taking it off — for **Minecraft 1.21 through 26.4.1**.

Author: **KitsuneeO** — License: MIT — Repository: https://github.com/KitsuneeO/invisible-armor-player

## What it does

- Toggle armor visibility with a key bind (default **H**) or from the settings menu (default **I**).
- While enabled, the armor layer of **your local player** is skipped, so you see your skin instead of your helmet, chestplate, leggings and boots.
- Works in third-person view and in the inventory player preview.
- **Client-side only** — no packets are sent, no server changes are needed, and other players still see your armor normally. Your armor stats, protection and inventory are untouched.
- Armor on other players, armor stands and mobs is not affected. Hiding armor icons in the HUD/inventory is not touched either.
- Settings live in **SuneLib's liquid-glass config menu** instead of a separate screen of this mod. SuneLib also exposes the same menu in Mod Menu's config list.
- The choice is saved to `config/sunelib/invisiblearmorplayer.json` (off by default).

## Supported versions

| Minecraft | Jar | Java |
| --- | --- | --- |
| 1.21 – 1.21.1 | `invisible-armor-player-1.0.0+1.21-1.21.1.jar` | 21 |
| 1.21.2 – 1.21.3 | `invisible-armor-player-1.0.0+1.21.2-1.21.3.jar` | 21 |
| 1.21.4 | `invisible-armor-player-1.0.0+1.21.4.jar` | 21 |
| 1.21.5 | `invisible-armor-player-1.0.0+1.21.5.jar` | 21 |
| 1.21.6 | `invisible-armor-player-1.0.0+1.21.6.jar` | 21 |
| 1.21.7 – 1.21.8 | `invisible-armor-player-1.0.0+1.21.7-1.21.8.jar` | 21 |
| 1.21.9 – 1.21.10 | `invisible-armor-player-1.0.0+1.21.9-1.21.10.jar` | 21 |
| 1.21.11 | `invisible-armor-player-1.0.0+1.21.11.jar` | 21 |
| 26.1 – 26.1.2 | `invisible-armor-player-1.0.0+26.1-26.1.2.jar` | 25 |
| 26.2 | `invisible-armor-player-1.0.0+26.2.jar` | 25 |
| 26.3 | `invisible-armor-player-1.0.0+26.3.jar` | 25 |
| 26.4 – 26.4.1 | `invisible-armor-player-1.0.0+26.4-26.4.1.jar` | 25 |

## Requirements

- **Fabric Loader 0.19.5+** and **Fabric API**
- **SuneLib 1.0.0** for the matching Minecraft version — the prebuilt jars are vendored in [`libs/`](libs/) (`sunelib-1.0.0+<version>.jar`).
- **Mod Menu** for the matching Minecraft version (SuneLib requires it; the "Configure" button is provided through SuneLib).
- Java **21** for 1.21.x, Java **25** for 26.x.

## Installation

1. Pick the jar for your Minecraft version — built jars are in [`build/libs/`](build/libs/), or build them yourself (see below).
2. Put the mod jar, the matching SuneLib jar from `libs/`, Fabric API and Mod Menu into your `.minecraft/mods` folder.
3. Launch the game using a Fabric profile for that Minecraft version.

## Controls

| Default key | Action |
| --- | --- |
| `H` | Toggle Invisible Armor on/off |
| `I` | Open the SuneLib settings menu |

Both keys can be rebound in **Options → Controls → Key Binds** under the **Invisible Armor Player** category.

## Settings

- **Hide armor** — turns armor hiding on or off; saved when you close the menu or toggle with `H`.
- Config file: `config/sunelib/invisiblearmorplayer.json`

```json
{
  "_format": 1,
  "general.enabled": false
}
```

## For other mods (API)

Another client-side mod can drive the feature through the public API:

```java
import dev.kitsunee.invisiblearmor.api.InvisibleArmorPlayerApi;

boolean hidden = InvisibleArmorPlayerApi.isEnabled();
InvisibleArmorPlayerApi.setEnabled(true);   // saves to the SuneLib config immediately
boolean now = InvisibleArmorPlayerApi.toggle();
```

Call these on the client thread. For the SuneLib menu, the config is registered under the `invisiblearmorplayer` mod id (`general` page, `enabled` option).

## Building

Requires a JDK 25 for Gradle (the build uses Java toolchains: 21 for 1.21.x, 25 for 26.x). The Gradle wrapper downloads everything else. SuneLib is vendored in `libs/`, so no extra repository is needed.

```sh
JAVA_HOME=/usr/lib/jvm/java-25-openjdk ./gradlew collectJars
```

All 12 release jars land in `build/libs/`. To build a single version:

```sh
./gradlew -Piavp.versions=1.21.11 :1.21.11:build
```

The project mirrors SuneLib's layered multi-version layout: `versions/<bucket>/` overrides files from its parent chain and finally from the shared root `src/`. Version-specific bridges cover key mapping APIs (`KeyBindingHelper` vs `KeyMappingHelper`, string vs `KeyMapping.Category`, GLFW vs SDL scancodes), screen switching, the action bar method and the armor-layer mixin signature (1.21, 1.21.2–1.21.8, 1.21.9+).

## How it works

A single client mixin (`HumanoidArmorLayerMixin`) cancels the armor render layer when the player being rendered is the local player (`client.player.getId()`) and the toggle is on. The target method is `HumanoidArmorLayer.render` on 1.21–1.21.8 and `HumanoidArmorLayer.submit` on 1.21.9+. Since only the render layer is skipped, the armor item, its stats and all server-side behavior remain intact.

## License

MIT — Copyright (c) 2026 KitsuneeO. See [LICENSE](LICENSE).

made with <3 by KitsuneeO
