# Custom Window Title (Continued) — Minecraft 26.3 / 26.4 (Fabric & NeoForge)

**Unofficial community continuation** of [Custom Window Title](https://www.curseforge.com/minecraft/mc-mods/custom-window-title) by **chylex** (released into the public domain under `Unlicense`), updated for **Minecraft 26.3 & 26.4** on **Java 25** for both **Fabric** and **NeoForge** with **no Fabric API dependency**.

## Features

Built for modpack creators and multi-instance players who want a clean, recognizable game window title and taskbar icon:

- **Custom window title** that stays consistent across the main menu, singleplayer worlds, and multiplayer servers (suppresses vanilla's dynamic title overwrites).
- **Dynamic title tokens** resolved at launch:
  - `{mcversion}` — active Minecraft version (e.g. `26.3` or `26.4`)
  - `{modversion:mod_id}` — installed version of any loaded mod by its mod ID
  - `{username}` — active Minecraft account username
- **Custom PNG window icon** loaded via Minecraft 26.3+'s native **SDL3** windowing backend (`NativeImage` + `SDLSurface` + `SDL_SetWindowIcon`) from a path relative to your `.minecraft/config` folder.
- **Client-side only** — safe to leave in client modpacks; NeoForge builds explicitly restrict registration to `Dist.CLIENT`.

## Configuration

Launch Minecraft once to generate `.minecraft/config/customwindowtitle-client.toml`:

```toml
title = 'Minecraft {mcversion}'
icon = ''
```

### Example Modpack Configuration

```toml
title = 'My Pack v1.2 — Minecraft {mcversion} ({username})'
icon = 'customwindowtitle/pack-icon.png'
```

Place your square RGBA PNG icon (e.g. `32x32` or `64x64`, saved with an alpha channel) inside `.minecraft/config/customwindowtitle/pack-icon.png`.

## Changes in This 26.3 / 26.4 Continuation

- Migrated window icon loading from legacy **GLFW** (`glfwSetWindowIcon`) to Minecraft 26.3+'s new **SDL3** backend (`NativeImage` + `SDLSurface.SDL_CreateSurfaceFrom` + `SDLVideo.SDL_SetWindowIcon`), fixing full compatibility on Windows, Linux, and macOS.
- Upgraded the MultiLoader build to **Java 25**, **Minecraft 26.3 / 26.4** unobfuscated Mojang mappings, Fabric Loader `0.20+`, and NeoForge `26.3+`.
- Restricted NeoForge `@Mod` entrypoint to `Dist.CLIENT` so the JAR will not crash if placed in a dedicated server folder by mistake.
- Escaped regex replacement characters in `TitleParser` so usernames or mod versions containing `$` or `\` never throw exceptions.
- Ensured parent config directories are created automatically on fresh instances.

## Credits & License

- **Original Mod & Author**: [Custom Window Title](https://github.com/chylex/Minecraft-Window-Title) by **chylex**
- **License**: `Unlicense` (Public Domain) — original `LICENSE` preserved verbatim.
- **Continuation Source & Issue Tracker**: https://github.com/MageY-mc/custom-window-title-continued
- *Notice*: This is an independent community continuation not affiliated with or endorsed by the original author.
