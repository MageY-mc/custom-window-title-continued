## 1.5.0+26.3

- Unofficial community continuation of **Custom Window Title** (originally by **chylex**, Unlicense) for **Minecraft 26.3 & 26.4** (Java 25).
- Migrated custom window icon loading from legacy GLFW (`glfwSetWindowIcon`) to MC 26.3+'s SDL3 backend (`NativeImage` + `SDLVideo.SDL_SetWindowIcon`).
- Updated MultiLoader build for unobfuscated MC 26.3/26.4 mappings on **Fabric** (zero Fabric API required) and **NeoForge** (`Dist.CLIENT`).
- Escaped `$` / `\` characters in token replacements in `TitleParser` and ensured config directories are created automatically.
