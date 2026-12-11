package chylex.customwindowtitle;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.sdl.SDLError;
import org.lwjgl.sdl.SDLSurface;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.sdl.SDL_Surface;

public final class IconChanger {
	private static final Logger LOGGER = LogManager.getLogger("CustomWindowTitle");
	// Matches vanilla Window#createIconSurface pixel format (SDL_PIXELFORMAT_ABGR8888 / RGBA32)
	private static final int SDL_PIXELFORMAT_RGBA32 = 376840196;

	private IconChanger() {}

	public static void setIcon(Path iconPath) {
		long windowHandle = Minecraft.getInstance().getWindow().handle();
		setWindowIcon(windowHandle, iconPath);
	}

	private static void setWindowIcon(long windowHandle, Path iconPath) {
		try (InputStream stream = Files.newInputStream(iconPath);
		     NativeImage image = NativeImage.read(stream)) {
			int pitch = image.getWidth() * 4;
			SDL_Surface surface = SDLSurface.SDL_CreateSurfaceFrom(
				image.getWidth(),
				image.getHeight(),
				SDL_PIXELFORMAT_RGBA32,
				image.getPixelBytes(),
				pitch
			);
			if (surface == null) {
				LOGGER.error("Failed to create SDL surface for icon {}: {}", iconPath, SDLError.SDL_GetError());
				return;
			}
			try {
				if (!SDLVideo.SDL_SetWindowIcon(windowHandle, surface)) {
					LOGGER.error("Failed to set window icon from path {}: {}", iconPath, SDLError.SDL_GetError());
				}
			} finally {
				SDLSurface.SDL_DestroySurface(surface);
			}
		} catch (Exception e) {
			LOGGER.error("Failed to set window icon from path: {}", iconPath, e);
		}
	}
}
