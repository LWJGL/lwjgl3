/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLVideo {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetNumVideoDrivers();
        @FFMPointer long GetVideoDriver(int index);
        @FFMPointer long GetCurrentVideoDriver();
        int GetSystemTheme();
        @FFMPointer long GetDisplays(@FFMPointer long count);
        int GetPrimaryDisplay();
        int GetDisplayProperties(@FFMUnsigned int displayID);
        @FFMPointer long GetDisplayName(@FFMUnsigned int displayID);
        boolean GetDisplayBounds(@FFMUnsigned int displayID, @FFMPointer long rect);
        boolean GetDisplayUsableBounds(@FFMUnsigned int displayID, @FFMPointer long rect);
        int GetNaturalDisplayOrientation(@FFMUnsigned int displayID);
        int GetCurrentDisplayOrientation(@FFMUnsigned int displayID);
        float GetDisplayContentScale(@FFMUnsigned int displayID);
        @FFMPointer long GetFullscreenDisplayModes(@FFMUnsigned int displayID, @FFMPointer long count);
        boolean GetClosestFullscreenDisplayMode(@FFMUnsigned int displayID, int w, int h, float refresh_rate, boolean include_high_density_modes, @FFMPointer long closest);
        @FFMPointer long GetDesktopDisplayMode(@FFMUnsigned int displayID);
        @FFMPointer long GetCurrentDisplayMode(@FFMUnsigned int displayID);
        int GetDisplayForPoint(@FFMPointer long point);
        int GetDisplayForRect(@FFMPointer long rect);
        int GetDisplayForWindow(@FFMPointer long window);
        float GetWindowPixelDensity(@FFMPointer long window);
        float GetWindowDisplayScale(@FFMPointer long window);
        boolean SetWindowFullscreenMode(@FFMPointer long window, @FFMNullable @FFMPointer long mode);
        @FFMPointer long GetWindowFullscreenMode(@FFMPointer long window);
        @FFMPointer long GetWindowICCProfile(@FFMPointer long window, @FFMPointer long size);
        int GetWindowPixelFormat(@FFMPointer long window);
        @FFMPointer long GetWindows(@FFMPointer long count);
        @FFMPointer long CreateWindow(@FFMNullable @FFMPointer long title, int w, int h, long flags);
        @FFMPointer long CreatePopupWindow(@FFMPointer long parent, int offset_x, int offset_y, int w, int h, long flags);
        @FFMPointer long CreateWindowWithProperties(@FFMUnsigned int props);
        int GetWindowID(@FFMPointer long window);
        @FFMPointer long GetWindowFromID(@FFMUnsigned int id);
        @FFMPointer long GetWindowParent(@FFMPointer long window);
        int GetWindowProperties(@FFMPointer long window);
        long GetWindowFlags(@FFMPointer long window);
        boolean SetWindowTitle(@FFMPointer long window, @FFMNullable @FFMPointer long title);
        @FFMPointer long GetWindowTitle(@FFMPointer long window);
        boolean SetWindowIcon(@FFMPointer long window, @FFMPointer long icon);
        boolean SetWindowPosition(@FFMPointer long window, int x, int y);
        boolean GetWindowPosition(@FFMPointer long window, @FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y);
        boolean SetWindowSize(@FFMPointer long window, int w, int h);
        boolean GetWindowSize(@FFMPointer long window, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean GetWindowSafeArea(@FFMPointer long window, @FFMPointer long rect);
        boolean SetWindowAspectRatio(@FFMPointer long window, float min_aspect, float max_aspect);
        boolean GetWindowAspectRatio(@FFMPointer long window, @FFMNullable @FFMPointer long min_aspect, @FFMNullable @FFMPointer long max_aspect);
        boolean GetWindowBordersSize(@FFMPointer long window, @FFMNullable @FFMPointer long top, @FFMNullable @FFMPointer long left, @FFMNullable @FFMPointer long bottom, @FFMNullable @FFMPointer long right);
        boolean GetWindowSizeInPixels(@FFMPointer long window, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean SetWindowMinimumSize(@FFMPointer long window, int min_w, int min_h);
        boolean GetWindowMinimumSize(@FFMPointer long window, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean SetWindowMaximumSize(@FFMPointer long window, int max_w, int max_h);
        boolean GetWindowMaximumSize(@FFMPointer long window, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean SetWindowBordered(@FFMPointer long window, boolean bordered);
        boolean SetWindowResizable(@FFMPointer long window, boolean resizable);
        boolean SetWindowAlwaysOnTop(@FFMPointer long window, boolean on_top);
        boolean SetWindowFillDocument(@FFMPointer long window, boolean fill);
        boolean ShowWindow(@FFMPointer long window);
        boolean HideWindow(@FFMPointer long window);
        boolean RaiseWindow(@FFMPointer long window);
        boolean MaximizeWindow(@FFMPointer long window);
        boolean MinimizeWindow(@FFMPointer long window);
        boolean RestoreWindow(@FFMPointer long window);
        boolean SetWindowFullscreen(@FFMPointer long window, boolean fullscreen);
        boolean SyncWindow(@FFMPointer long window);
        boolean WindowHasSurface(@FFMPointer long window);
        @FFMPointer long GetWindowSurface(@FFMPointer long window);
        boolean SetWindowSurfaceVSync(@FFMPointer long window, int vsync);
        boolean GetWindowSurfaceVSync(@FFMPointer long window, @FFMPointer long vsync);
        boolean UpdateWindowSurface(@FFMPointer long window);
        boolean UpdateWindowSurfaceRects(@FFMPointer long window, @FFMPointer long rects, int numrects);
        boolean DestroyWindowSurface(@FFMPointer long window);
        boolean SetWindowKeyboardGrab(@FFMPointer long window, boolean grabbed);
        boolean SetWindowMouseGrab(@FFMPointer long window, boolean grabbed);
        boolean GetWindowKeyboardGrab(@FFMPointer long window);
        boolean GetWindowMouseGrab(@FFMPointer long window);
        @FFMPointer long GetGrabbedWindow();
        boolean SetWindowMouseRect(@FFMPointer long window, @FFMPointer long rect);
        @FFMPointer long GetWindowMouseRect(@FFMPointer long window);
        boolean SetWindowOpacity(@FFMPointer long window, float opacity);
        float GetWindowOpacity(@FFMPointer long window);
        boolean SetWindowParent(@FFMPointer long window, @FFMNullable @FFMPointer long parent);
        boolean SetWindowModal(@FFMPointer long window, boolean modal);
        boolean SetWindowFocusable(@FFMPointer long window, boolean focusable);
        boolean ShowWindowSystemMenu(@FFMPointer long window, int x, int y);
        boolean SetWindowHitTest(@FFMPointer long window, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long callback_data);
        boolean SetWindowShape(@FFMPointer long window, @FFMNullable @FFMPointer long shape);
        boolean FlashWindow(@FFMPointer long window, @FFMUnsigned int operation);
        boolean SetWindowProgressState(@FFMPointer long window, int state);
        int GetWindowProgressState(@FFMPointer long window);
        boolean SetWindowProgressValue(@FFMPointer long window, float value);
        float GetWindowProgressValue(@FFMPointer long window);
        void DestroyWindow(@FFMPointer long window);
        boolean ScreenSaverEnabled();
        boolean EnableScreenSaver();
        boolean DisableScreenSaver();
        boolean GL_LoadLibrary(@FFMNullable @FFMPointer long path);
        @FFMPointer long GL_GetProcAddress(@FFMPointer long proc);
        @FFMPointer long EGL_GetProcAddress(@FFMPointer long proc);
        void GL_UnloadLibrary();
        boolean GL_ExtensionSupported(@FFMPointer long extension);
        void GL_ResetAttributes();
        boolean GL_SetAttribute(@FFMUnsigned int attr, int value);
        boolean GL_GetAttribute(@FFMUnsigned int attr, @FFMPointer long value);
        @FFMPointer long GL_CreateContext(@FFMPointer long window);
        boolean GL_MakeCurrent(@FFMNullable @FFMPointer long window, @FFMNullable @FFMPointer long context);
        @FFMPointer long GL_GetCurrentWindow();
        @FFMPointer long GL_GetCurrentContext();
        @FFMPointer long EGL_GetCurrentDisplay();
        @FFMPointer long EGL_GetCurrentConfig();
        @FFMPointer long EGL_GetWindowSurface(@FFMPointer long window);
        void EGL_SetAttributeCallbacks(@FFMNullable @FFMPointer long platformAttribCallback, @FFMNullable @FFMPointer long surfaceAttribCallback, @FFMNullable @FFMPointer long contextAttribCallback, @FFMNullable @FFMPointer long userdata);
        boolean GL_SetSwapInterval(int interval);
        boolean GL_GetSwapInterval(@FFMPointer long interval);
        boolean GL_SwapWindow(@FFMPointer long window);
        boolean GL_DestroyContext(@FFMPointer long context);
    }

    public static final String SDL_PROP_GLOBAL_VIDEO_WAYLAND_WL_DISPLAY_POINTER = "SDL.video.wayland.wl_display";

    public static final int
        SDL_SYSTEM_THEME_UNKNOWN = 0,
        SDL_SYSTEM_THEME_LIGHT   = 1,
        SDL_SYSTEM_THEME_DARK    = 2;

    public static final int
        SDL_ORIENTATION_UNKNOWN           = 0,
        SDL_ORIENTATION_LANDSCAPE         = 1,
        SDL_ORIENTATION_LANDSCAPE_FLIPPED = 2,
        SDL_ORIENTATION_PORTRAIT          = 3,
        SDL_ORIENTATION_PORTRAIT_FLIPPED  = 4;

    public static final long
        SDL_WINDOW_FULLSCREEN          = 0x0000000000000001L,
        SDL_WINDOW_OPENGL              = 0x0000000000000002L,
        SDL_WINDOW_OCCLUDED            = 0x0000000000000004L,
        SDL_WINDOW_HIDDEN              = 0x0000000000000008L,
        SDL_WINDOW_BORDERLESS          = 0x0000000000000010L,
        SDL_WINDOW_RESIZABLE           = 0x0000000000000020L,
        SDL_WINDOW_MINIMIZED           = 0x0000000000000040L,
        SDL_WINDOW_MAXIMIZED           = 0x0000000000000080L,
        SDL_WINDOW_MOUSE_GRABBED       = 0x0000000000000100L,
        SDL_WINDOW_INPUT_FOCUS         = 0x0000000000000200L,
        SDL_WINDOW_MOUSE_FOCUS         = 0x0000000000000400L,
        SDL_WINDOW_EXTERNAL            = 0x0000000000000800L,
        SDL_WINDOW_MODAL               = 0x0000000000001000L,
        SDL_WINDOW_HIGH_PIXEL_DENSITY  = 0x0000000000002000L,
        SDL_WINDOW_MOUSE_CAPTURE       = 0x0000000000004000L,
        SDL_WINDOW_MOUSE_RELATIVE_MODE = 0x0000000000008000L,
        SDL_WINDOW_ALWAYS_ON_TOP       = 0x0000000000010000L,
        SDL_WINDOW_UTILITY             = 0x0000000000020000L,
        SDL_WINDOW_TOOLTIP             = 0x0000000000040000L,
        SDL_WINDOW_POPUP_MENU          = 0x0000000000080000L,
        SDL_WINDOW_KEYBOARD_GRABBED    = 0x0000000000100000L,
        SDL_WINDOW_FILL_DOCUMENT       = 0x0000000000200000L,
        SDL_WINDOW_VULKAN              = 0x0000000010000000L,
        SDL_WINDOW_METAL               = 0x0000000020000000L,
        SDL_WINDOW_TRANSPARENT         = 0x0000000040000000L,
        SDL_WINDOW_NOT_FOCUSABLE       = 0x0000000080000000L;

    public static final int
        SDL_WINDOWPOS_UNDEFINED_MASK = 0x1FFF0000,
        SDL_WINDOWPOS_UNDEFINED      = SDL_WINDOWPOS_UNDEFINED_DISPLAY(0),
        SDL_WINDOWPOS_CENTERED_MASK  = 0x2FFF0000,
        SDL_WINDOWPOS_CENTERED       = SDL_WINDOWPOS_CENTERED_DISPLAY(0);

    public static final int
        SDL_FLASH_CANCEL        = 0,
        SDL_FLASH_BRIEFLY       = 1,
        SDL_FLASH_UNTIL_FOCUSED = 2;

    public static final int
        SDL_PROGRESS_STATE_INVALID       = -1,
        SDL_PROGRESS_STATE_NONE          = 0,
        SDL_PROGRESS_STATE_INDETERMINATE = 1,
        SDL_PROGRESS_STATE_NORMAL        = 2,
        SDL_PROGRESS_STATE_PAUSED        = 3,
        SDL_PROGRESS_STATE_ERROR         = 4;

    public static final int
        SDL_GL_RED_SIZE                   = 0,
        SDL_GL_GREEN_SIZE                 = 1,
        SDL_GL_BLUE_SIZE                  = 2,
        SDL_GL_ALPHA_SIZE                 = 3,
        SDL_GL_BUFFER_SIZE                = 4,
        SDL_GL_DOUBLEBUFFER               = 5,
        SDL_GL_DEPTH_SIZE                 = 6,
        SDL_GL_STENCIL_SIZE               = 7,
        SDL_GL_ACCUM_RED_SIZE             = 8,
        SDL_GL_ACCUM_GREEN_SIZE           = 9,
        SDL_GL_ACCUM_BLUE_SIZE            = 10,
        SDL_GL_ACCUM_ALPHA_SIZE           = 11,
        SDL_GL_STEREO                     = 12,
        SDL_GL_MULTISAMPLEBUFFERS         = 13,
        SDL_GL_MULTISAMPLESAMPLES         = 14,
        SDL_GL_ACCELERATED_VISUAL         = 15,
        SDL_GL_RETAINED_BACKING           = 16,
        SDL_GL_CONTEXT_MAJOR_VERSION      = 17,
        SDL_GL_CONTEXT_MINOR_VERSION      = 18,
        SDL_GL_CONTEXT_FLAGS              = 19,
        SDL_GL_CONTEXT_PROFILE_MASK       = 20,
        SDL_GL_SHARE_WITH_CURRENT_CONTEXT = 21,
        SDL_GL_FRAMEBUFFER_SRGB_CAPABLE   = 22,
        SDL_GL_CONTEXT_RELEASE_BEHAVIOR   = 23,
        SDL_GL_CONTEXT_RESET_NOTIFICATION = 24,
        SDL_GL_CONTEXT_NO_ERROR           = 25,
        SDL_GL_FLOATBUFFERS               = 26,
        SDL_GL_EGL_PLATFORM               = 27;

    public static final int
        SDL_GL_CONTEXT_PROFILE_CORE          = 0x0001,
        SDL_GL_CONTEXT_PROFILE_COMPATIBILITY = 0x0002,
        SDL_GL_CONTEXT_PROFILE_ES            = 0x0004;

    public static final int
        SDL_GL_CONTEXT_DEBUG_FLAG              = 0x0001,
        SDL_GL_CONTEXT_FORWARD_COMPATIBLE_FLAG = 0x0002,
        SDL_GL_CONTEXT_ROBUST_ACCESS_FLAG      = 0x0004,
        SDL_GL_CONTEXT_RESET_ISOLATION_FLAG    = 0x0008;

    public static final int
        SDL_GL_CONTEXT_RELEASE_BEHAVIOR_NONE  = 0x0000,
        SDL_GL_CONTEXT_RELEASE_BEHAVIOR_FLUSH = 0x0001;

    public static final int
        SDL_GL_CONTEXT_RESET_NO_NOTIFICATION = 0x0000,
        SDL_GL_CONTEXT_RESET_LOSE_CONTEXT    = 0x0001;

    public static final String
        SDL_PROP_DISPLAY_HDR_ENABLED_BOOLEAN             = "SDL.display.HDR_enabled",
        SDL_PROP_DISPLAY_KMSDRM_PANEL_ORIENTATION_NUMBER = "SDL.display.KMSDRM.panel_orientation",
        SDL_PROP_DISPLAY_WAYLAND_WL_OUTPUT_POINTER       = "SDL.display.wayland.wl_output",
        SDL_PROP_DISPLAY_WINDOWS_HMONITOR_POINTER        = "SDL.display.windows.hmonitor";

    public static final String
        SDL_PROP_WINDOW_CREATE_ALWAYS_ON_TOP_BOOLEAN               = "SDL.window.create.always_on_top",
        SDL_PROP_WINDOW_CREATE_BORDERLESS_BOOLEAN                  = "SDL.window.create.borderless",
        SDL_PROP_WINDOW_CREATE_CONSTRAIN_POPUP_BOOLEAN             = "SDL.window.create.constrain_popup",
        SDL_PROP_WINDOW_CREATE_FOCUSABLE_BOOLEAN                   = "SDL.window.create.focusable",
        SDL_PROP_WINDOW_CREATE_EXTERNAL_GRAPHICS_CONTEXT_BOOLEAN   = "SDL.window.create.external_graphics_context",
        SDL_PROP_WINDOW_CREATE_FLAGS_NUMBER                        = "SDL.window.create.flags",
        SDL_PROP_WINDOW_CREATE_FULLSCREEN_BOOLEAN                  = "SDL.window.create.fullscreen",
        SDL_PROP_WINDOW_CREATE_HEIGHT_NUMBER                       = "SDL.window.create.height",
        SDL_PROP_WINDOW_CREATE_HIDDEN_BOOLEAN                      = "SDL.window.create.hidden",
        SDL_PROP_WINDOW_CREATE_HIGH_PIXEL_DENSITY_BOOLEAN          = "SDL.window.create.high_pixel_density",
        SDL_PROP_WINDOW_CREATE_MAXIMIZED_BOOLEAN                   = "SDL.window.create.maximized",
        SDL_PROP_WINDOW_CREATE_MENU_BOOLEAN                        = "SDL.window.create.menu",
        SDL_PROP_WINDOW_CREATE_METAL_BOOLEAN                       = "SDL.window.create.metal",
        SDL_PROP_WINDOW_CREATE_MINIMIZED_BOOLEAN                   = "SDL.window.create.minimized",
        SDL_PROP_WINDOW_CREATE_MODAL_BOOLEAN                       = "SDL.window.create.modal",
        SDL_PROP_WINDOW_CREATE_MOUSE_GRABBED_BOOLEAN               = "SDL.window.create.mouse_grabbed",
        SDL_PROP_WINDOW_CREATE_OPENGL_BOOLEAN                      = "SDL.window.create.opengl",
        SDL_PROP_WINDOW_CREATE_PARENT_POINTER                      = "SDL.window.create.parent",
        SDL_PROP_WINDOW_CREATE_RESIZABLE_BOOLEAN                   = "SDL.window.create.resizable",
        SDL_PROP_WINDOW_CREATE_TITLE_STRING                        = "SDL.window.create.title",
        SDL_PROP_WINDOW_CREATE_TRANSPARENT_BOOLEAN                 = "SDL.window.create.transparent",
        SDL_PROP_WINDOW_CREATE_TOOLTIP_BOOLEAN                     = "SDL.window.create.tooltip",
        SDL_PROP_WINDOW_CREATE_UTILITY_BOOLEAN                     = "SDL.window.create.utility",
        SDL_PROP_WINDOW_CREATE_VULKAN_BOOLEAN                      = "SDL.window.create.vulkan",
        SDL_PROP_WINDOW_CREATE_WIDTH_NUMBER                        = "SDL.window.create.width",
        SDL_PROP_WINDOW_CREATE_X_NUMBER                            = "SDL.window.create.x",
        SDL_PROP_WINDOW_CREATE_Y_NUMBER                            = "SDL.window.create.y",
        SDL_PROP_WINDOW_CREATE_COCOA_WINDOW_POINTER                = "SDL.window.create.cocoa.window",
        SDL_PROP_WINDOW_CREATE_COCOA_VIEW_POINTER                  = "SDL.window.create.cocoa.view",
        SDL_PROP_WINDOW_CREATE_WINDOWSCENE_POINTER                 = "SDL.window.create.uikit.windowscene",
        SDL_PROP_WINDOW_CREATE_WAYLAND_SURFACE_ROLE_CUSTOM_BOOLEAN = "SDL.window.create.wayland.surface_role_custom",
        SDL_PROP_WINDOW_CREATE_WAYLAND_CREATE_EGL_WINDOW_BOOLEAN   = "SDL.window.create.wayland.create_egl_window",
        SDL_PROP_WINDOW_CREATE_WAYLAND_WL_SURFACE_POINTER          = "SDL.window.create.wayland.wl_surface",
        SDL_PROP_WINDOW_CREATE_WIN32_HWND_POINTER                  = "SDL.window.create.win32.hwnd",
        SDL_PROP_WINDOW_CREATE_WIN32_PIXEL_FORMAT_HWND_POINTER     = "SDL.window.create.win32.pixel_format_hwnd",
        SDL_PROP_WINDOW_CREATE_X11_WINDOW_NUMBER                   = "SDL.window.create.x11.window",
        SDL_PROP_WINDOW_CREATE_EMSCRIPTEN_CANVAS_ID_STRING         = "SDL.window.create.emscripten.canvas_id",
        SDL_PROP_WINDOW_CREATE_EMSCRIPTEN_KEYBOARD_ELEMENT_STRING  = "SDL.window.create.emscripten.keyboard_element";

    public static final String
        SDL_PROP_WINDOW_SHAPE_POINTER                             = "SDL.window.shape",
        SDL_PROP_WINDOW_HDR_ENABLED_BOOLEAN                       = "SDL.window.HDR_enabled",
        SDL_PROP_WINDOW_SDR_WHITE_LEVEL_FLOAT                     = "SDL.window.SDR_white_level",
        SDL_PROP_WINDOW_HDR_HEADROOM_FLOAT                        = "SDL.window.HDR_headroom",
        SDL_PROP_WINDOW_ANDROID_WINDOW_POINTER                    = "SDL.window.android.window",
        SDL_PROP_WINDOW_ANDROID_SURFACE_POINTER                   = "SDL.window.android.surface",
        SDL_PROP_WINDOW_UIKIT_WINDOW_POINTER                      = "SDL.window.uikit.window",
        SDL_PROP_WINDOW_UIKIT_METAL_VIEW_TAG_NUMBER               = "SDL.window.uikit.metal_view_tag",
        SDL_PROP_WINDOW_UIKIT_OPENGL_FRAMEBUFFER_NUMBER           = "SDL.window.uikit.opengl.framebuffer",
        SDL_PROP_WINDOW_UIKIT_OPENGL_RENDERBUFFER_NUMBER          = "SDL.window.uikit.opengl.renderbuffer",
        SDL_PROP_WINDOW_UIKIT_OPENGL_RESOLVE_FRAMEBUFFER_NUMBER   = "SDL.window.uikit.opengl.resolve_framebuffer",
        SDL_PROP_WINDOW_KMSDRM_DEVICE_INDEX_NUMBER                = "SDL.window.kmsdrm.dev_index",
        SDL_PROP_WINDOW_KMSDRM_DRM_FD_NUMBER                      = "SDL.window.kmsdrm.drm_fd",
        SDL_PROP_WINDOW_KMSDRM_GBM_DEVICE_POINTER                 = "SDL.window.kmsdrm.gbm_dev",
        SDL_PROP_WINDOW_COCOA_WINDOW_POINTER                      = "SDL.window.cocoa.window",
        SDL_PROP_WINDOW_COCOA_METAL_VIEW_TAG_NUMBER               = "SDL.window.cocoa.metal_view_tag",
        SDL_PROP_WINDOW_OPENVR_OVERLAY_ID_NUMBER                  = "SDL.window.openvr.overlay_id",
        SDL_PROP_WINDOW_VIVANTE_DISPLAY_POINTER                   = "SDL.window.vivante.display",
        SDL_PROP_WINDOW_VIVANTE_WINDOW_POINTER                    = "SDL.window.vivante.window",
        SDL_PROP_WINDOW_VIVANTE_SURFACE_POINTER                   = "SDL.window.vivante.surface",
        SDL_PROP_WINDOW_WIN32_HWND_POINTER                        = "SDL.window.win32.hwnd",
        SDL_PROP_WINDOW_WIN32_HDC_POINTER                         = "SDL.window.win32.hdc",
        SDL_PROP_WINDOW_WIN32_INSTANCE_POINTER                    = "SDL.window.win32.instance",
        SDL_PROP_WINDOW_WAYLAND_DISPLAY_POINTER                   = "SDL.window.wayland.display",
        SDL_PROP_WINDOW_WAYLAND_SURFACE_POINTER                   = "SDL.window.wayland.surface",
        SDL_PROP_WINDOW_WAYLAND_VIEWPORT_POINTER                  = "SDL.window.wayland.viewport",
        SDL_PROP_WINDOW_WAYLAND_EGL_WINDOW_POINTER                = "SDL.window.wayland.egl_window",
        SDL_PROP_WINDOW_WAYLAND_XDG_SURFACE_POINTER               = "SDL.window.wayland.xdg_surface",
        SDL_PROP_WINDOW_WAYLAND_XDG_TOPLEVEL_POINTER              = "SDL.window.wayland.xdg_toplevel",
        SDL_PROP_WINDOW_WAYLAND_XDG_TOPLEVEL_EXPORT_HANDLE_STRING = "SDL.window.wayland.xdg_toplevel_export_handle",
        SDL_PROP_WINDOW_WAYLAND_XDG_POPUP_POINTER                 = "SDL.window.wayland.xdg_popup",
        SDL_PROP_WINDOW_WAYLAND_XDG_POSITIONER_POINTER            = "SDL.window.wayland.xdg_positioner",
        SDL_PROP_WINDOW_X11_DISPLAY_POINTER                       = "SDL.window.x11.display",
        SDL_PROP_WINDOW_X11_SCREEN_NUMBER                         = "SDL.window.x11.screen",
        SDL_PROP_WINDOW_X11_WINDOW_NUMBER                         = "SDL.window.x11.window",
        SDL_PROP_WINDOW_EMSCRIPTEN_CANVAS_ID_STRING               = "SDL.window.emscripten.canvas_id",
        SDL_PROP_WINDOW_EMSCRIPTEN_KEYBOARD_ELEMENT_STRING        = "SDL.window.emscripten.keyboard_element";

    public static final int
        SDL_WINDOW_SURFACE_VSYNC_DISABLED = 0,
        SDL_WINDOW_SURFACE_VSYNC_ADAPTIVE = -1;

    public static final int
        SDL_HITTEST_NORMAL             = 0,
        SDL_HITTEST_DRAGGABLE          = 1,
        SDL_HITTEST_RESIZE_TOPLEFT     = 2,
        SDL_HITTEST_RESIZE_TOP         = 3,
        SDL_HITTEST_RESIZE_TOPRIGHT    = 4,
        SDL_HITTEST_RESIZE_RIGHT       = 5,
        SDL_HITTEST_RESIZE_BOTTOMRIGHT = 6,
        SDL_HITTEST_RESIZE_BOTTOM      = 7,
        SDL_HITTEST_RESIZE_BOTTOMLEFT  = 8,
        SDL_HITTEST_RESIZE_LEFT        = 9;

    protected SDLVideo() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetNumVideoDrivers ] ---

    /** {@code int SDL_GetNumVideoDrivers(void)} */
    public static int SDL_GetNumVideoDrivers() {
        return $.GetNumVideoDrivers();
    }

    // --- [ SDL_GetVideoDriver ] ---

    /** {@code char const * SDL_GetVideoDriver(int index)} */
    public static @Nullable @NativeType("char const *") String SDL_GetVideoDriver(int index) {
        var __result = $.GetVideoDriver(index);
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetCurrentVideoDriver ] ---

    /** {@code char const * SDL_GetCurrentVideoDriver(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetCurrentVideoDriver() {
        var __result = $.GetCurrentVideoDriver();
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetSystemTheme ] ---

    /** {@code SDL_SystemTheme SDL_GetSystemTheme(void)} */
    public static @NativeType("SDL_SystemTheme") int SDL_GetSystemTheme() {
        return $.GetSystemTheme();
    }

    // --- [ SDL_GetDisplays ] ---

    /** {@code SDL_DisplayID * SDL_GetDisplays(int * count)} */
    public static @Nullable @NativeType("SDL_DisplayID *") IntBuffer SDL_GetDisplays() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetDisplays(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetPrimaryDisplay ] ---

    /** {@code SDL_DisplayID SDL_GetPrimaryDisplay(void)} */
    public static @NativeType("SDL_DisplayID") int SDL_GetPrimaryDisplay() {
        return $.GetPrimaryDisplay();
    }

    // --- [ SDL_GetDisplayProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetDisplayProperties(SDL_DisplayID displayID)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetDisplayProperties(@NativeType("SDL_DisplayID") int displayID) {
        return $.GetDisplayProperties(displayID);
    }

    // --- [ SDL_GetDisplayName ] ---

    /** {@code char const * SDL_GetDisplayName(SDL_DisplayID displayID)} */
    public static @Nullable @NativeType("char const *") String SDL_GetDisplayName(@NativeType("SDL_DisplayID") int displayID) {
        var __result = $.GetDisplayName(displayID);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetDisplayBounds ] ---

    /** {@code bool SDL_GetDisplayBounds(SDL_DisplayID displayID, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetDisplayBounds(@NativeType("SDL_DisplayID") int displayID, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetDisplayBounds(displayID, rect.address());
    }

    // --- [ SDL_GetDisplayUsableBounds ] ---

    /** {@code bool SDL_GetDisplayUsableBounds(SDL_DisplayID displayID, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetDisplayUsableBounds(@NativeType("SDL_DisplayID") int displayID, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetDisplayUsableBounds(displayID, rect.address());
    }

    // --- [ SDL_GetNaturalDisplayOrientation ] ---

    /** {@code SDL_DisplayOrientation SDL_GetNaturalDisplayOrientation(SDL_DisplayID displayID)} */
    public static @NativeType("SDL_DisplayOrientation") int SDL_GetNaturalDisplayOrientation(@NativeType("SDL_DisplayID") int displayID) {
        return $.GetNaturalDisplayOrientation(displayID);
    }

    // --- [ SDL_GetCurrentDisplayOrientation ] ---

    /** {@code SDL_DisplayOrientation SDL_GetCurrentDisplayOrientation(SDL_DisplayID displayID)} */
    public static @NativeType("SDL_DisplayOrientation") int SDL_GetCurrentDisplayOrientation(@NativeType("SDL_DisplayID") int displayID) {
        return $.GetCurrentDisplayOrientation(displayID);
    }

    // --- [ SDL_GetDisplayContentScale ] ---

    /** {@code float SDL_GetDisplayContentScale(SDL_DisplayID displayID)} */
    public static float SDL_GetDisplayContentScale(@NativeType("SDL_DisplayID") int displayID) {
        return $.GetDisplayContentScale(displayID);
    }

    // --- [ SDL_GetFullscreenDisplayModes ] ---

    /** {@code SDL_DisplayMode ** SDL_GetFullscreenDisplayModes(SDL_DisplayID displayID, int * count)} */
    public static @Nullable @NativeType("SDL_DisplayMode **") PointerBuffer SDL_GetFullscreenDisplayModes(@NativeType("SDL_DisplayID") int displayID) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetFullscreenDisplayModes(displayID, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetClosestFullscreenDisplayMode ] ---

    /** {@code bool SDL_GetClosestFullscreenDisplayMode(SDL_DisplayID displayID, int w, int h, float refresh_rate, bool include_high_density_modes, SDL_DisplayMode * closest)} */
    public static @NativeType("bool") boolean SDL_GetClosestFullscreenDisplayMode(@NativeType("SDL_DisplayID") int displayID, int w, int h, float refresh_rate, @NativeType("bool") boolean include_high_density_modes, @NativeType("SDL_DisplayMode *") SDL_DisplayMode closest) {
        return $.GetClosestFullscreenDisplayMode(displayID, w, h, refresh_rate, include_high_density_modes, closest.address());
    }

    // --- [ SDL_GetDesktopDisplayMode ] ---

    /** {@code SDL_DisplayMode const * SDL_GetDesktopDisplayMode(SDL_DisplayID displayID)} */
    public static @Nullable @NativeType("SDL_DisplayMode const *") SDL_DisplayMode SDL_GetDesktopDisplayMode(@NativeType("SDL_DisplayID") int displayID) {
        var __result = $.GetDesktopDisplayMode(displayID);
        return SDL_DisplayMode.createSafe(__result);
    }

    // --- [ SDL_GetCurrentDisplayMode ] ---

    /** {@code SDL_DisplayMode const * SDL_GetCurrentDisplayMode(SDL_DisplayID displayID)} */
    public static @Nullable @NativeType("SDL_DisplayMode const *") SDL_DisplayMode SDL_GetCurrentDisplayMode(@NativeType("SDL_DisplayID") int displayID) {
        var __result = $.GetCurrentDisplayMode(displayID);
        return SDL_DisplayMode.createSafe(__result);
    }

    // --- [ SDL_GetDisplayForPoint ] ---

    /** {@code SDL_DisplayID SDL_GetDisplayForPoint(SDL_Point const * point)} */
    public static @NativeType("SDL_DisplayID") int SDL_GetDisplayForPoint(@NativeType("SDL_Point const *") SDL_Point point) {
        return $.GetDisplayForPoint(point.address());
    }

    // --- [ SDL_GetDisplayForRect ] ---

    /** {@code SDL_DisplayID SDL_GetDisplayForRect(SDL_Rect const * rect)} */
    public static @NativeType("SDL_DisplayID") int SDL_GetDisplayForRect(@NativeType("SDL_Rect const *") SDL_Rect rect) {
        return $.GetDisplayForRect(rect.address());
    }

    // --- [ SDL_GetDisplayForWindow ] ---

    /** {@code SDL_DisplayID SDL_GetDisplayForWindow(SDL_Window * window)} */
    public static @NativeType("SDL_DisplayID") int SDL_GetDisplayForWindow(@NativeType("SDL_Window *") long window) {
        return $.GetDisplayForWindow(window);
    }

    // --- [ SDL_GetWindowPixelDensity ] ---

    /** {@code float SDL_GetWindowPixelDensity(SDL_Window * window)} */
    public static float SDL_GetWindowPixelDensity(@NativeType("SDL_Window *") long window) {
        return $.GetWindowPixelDensity(window);
    }

    // --- [ SDL_GetWindowDisplayScale ] ---

    /** {@code float SDL_GetWindowDisplayScale(SDL_Window * window)} */
    public static float SDL_GetWindowDisplayScale(@NativeType("SDL_Window *") long window) {
        return $.GetWindowDisplayScale(window);
    }

    // --- [ SDL_SetWindowFullscreenMode ] ---

    /** {@code bool SDL_SetWindowFullscreenMode(SDL_Window * window, SDL_DisplayMode const * mode)} */
    public static @NativeType("bool") boolean SDL_SetWindowFullscreenMode(@NativeType("SDL_Window *") long window, @Nullable @NativeType("SDL_DisplayMode const *") SDL_DisplayMode mode) {
        return $.SetWindowFullscreenMode(window, memAddressSafe(mode));
    }

    // --- [ SDL_GetWindowFullscreenMode ] ---

    /** {@code SDL_DisplayMode const * SDL_GetWindowFullscreenMode(SDL_Window * window)} */
    public static @Nullable @NativeType("SDL_DisplayMode const *") SDL_DisplayMode SDL_GetWindowFullscreenMode(@NativeType("SDL_Window *") long window) {
        var __result = $.GetWindowFullscreenMode(window);
        return SDL_DisplayMode.createSafe(__result);
    }

    // --- [ SDL_GetWindowICCProfile ] ---

    /** {@code void * SDL_GetWindowICCProfile(SDL_Window * window, size_t * size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_GetWindowICCProfile(@NativeType("SDL_Window *") long window) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var size = stack.callocPointer(1);
        try {
            var __result = $.GetWindowICCProfile(window, memAddress(size));
            return memByteBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetWindowPixelFormat ] ---

    /** {@code SDL_PixelFormat SDL_GetWindowPixelFormat(SDL_Window * window)} */
    public static @NativeType("SDL_PixelFormat") int SDL_GetWindowPixelFormat(@NativeType("SDL_Window *") long window) {
        return $.GetWindowPixelFormat(window);
    }

    // --- [ SDL_GetWindows ] ---

    /** {@code SDL_Window ** SDL_GetWindows(int * count)} */
    public static @Nullable @NativeType("SDL_Window **") PointerBuffer SDL_GetWindows() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetWindows(memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreateWindow ] ---

    /** {@code SDL_Window * SDL_CreateWindow(char const * title, int w, int h, SDL_WindowFlags flags)} */
    public static @NativeType("SDL_Window *") long SDL_CreateWindow(@Nullable @NativeType("char const *") ByteBuffer title, int w, int h, @NativeType("SDL_WindowFlags") long flags) {
        if (CHECKS) {
            checkNT1Safe(title);
        }
        return $.CreateWindow(memAddressSafe(title), w, h, flags);
    }

    /** {@code SDL_Window * SDL_CreateWindow(char const * title, int w, int h, SDL_WindowFlags flags)} */
    public static @NativeType("SDL_Window *") long SDL_CreateWindow(@Nullable @NativeType("char const *") CharSequence title, int w, int h, @NativeType("SDL_WindowFlags") long flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(title, true);
            var titleEncoded = title == null ? NULL : stack.getPointerAddress();
            return $.CreateWindow(titleEncoded, w, h, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreatePopupWindow ] ---

    /** {@code SDL_Window * SDL_CreatePopupWindow(SDL_Window * parent, int offset_x, int offset_y, int w, int h, SDL_WindowFlags flags)} */
    public static @NativeType("SDL_Window *") long SDL_CreatePopupWindow(@NativeType("SDL_Window *") long parent, int offset_x, int offset_y, int w, int h, @NativeType("SDL_WindowFlags") long flags) {
        return $.CreatePopupWindow(parent, offset_x, offset_y, w, h, flags);
    }

    // --- [ SDL_CreateWindowWithProperties ] ---

    /** {@code SDL_Window * SDL_CreateWindowWithProperties(SDL_PropertiesID props)} */
    public static @NativeType("SDL_Window *") long SDL_CreateWindowWithProperties(@NativeType("SDL_PropertiesID") int props) {
        return $.CreateWindowWithProperties(props);
    }

    // --- [ SDL_GetWindowID ] ---

    /** {@code SDL_WindowID SDL_GetWindowID(SDL_Window * window)} */
    public static @NativeType("SDL_WindowID") int SDL_GetWindowID(@NativeType("SDL_Window *") long window) {
        return $.GetWindowID(window);
    }

    // --- [ SDL_GetWindowFromID ] ---

    /** {@code SDL_Window * SDL_GetWindowFromID(SDL_WindowID id)} */
    public static @NativeType("SDL_Window *") long SDL_GetWindowFromID(@NativeType("SDL_WindowID") int id) {
        return $.GetWindowFromID(id);
    }

    // --- [ SDL_GetWindowParent ] ---

    /** {@code SDL_Window * SDL_GetWindowParent(SDL_Window * window)} */
    public static @NativeType("SDL_Window *") long SDL_GetWindowParent(@NativeType("SDL_Window *") long window) {
        return $.GetWindowParent(window);
    }

    // --- [ SDL_GetWindowProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetWindowProperties(SDL_Window * window)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetWindowProperties(@NativeType("SDL_Window *") long window) {
        return $.GetWindowProperties(window);
    }

    // --- [ SDL_GetWindowFlags ] ---

    /** {@code SDL_WindowFlags SDL_GetWindowFlags(SDL_Window * window)} */
    public static @NativeType("SDL_WindowFlags") long SDL_GetWindowFlags(@NativeType("SDL_Window *") long window) {
        return $.GetWindowFlags(window);
    }

    // --- [ SDL_SetWindowTitle ] ---

    /** {@code bool SDL_SetWindowTitle(SDL_Window * window, char const * title)} */
    public static @NativeType("bool") boolean SDL_SetWindowTitle(@NativeType("SDL_Window *") long window, @Nullable @NativeType("char const *") ByteBuffer title) {
        if (CHECKS) {
            checkNT1Safe(title);
        }
        return $.SetWindowTitle(window, memAddressSafe(title));
    }

    /** {@code bool SDL_SetWindowTitle(SDL_Window * window, char const * title)} */
    public static @NativeType("bool") boolean SDL_SetWindowTitle(@NativeType("SDL_Window *") long window, @Nullable @NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(title, true);
            var titleEncoded = title == null ? NULL : stack.getPointerAddress();
            return $.SetWindowTitle(window, titleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetWindowTitle ] ---

    /** {@code char const * SDL_GetWindowTitle(SDL_Window * window)} */
    public static @Nullable @NativeType("char const *") String SDL_GetWindowTitle(@NativeType("SDL_Window *") long window) {
        var __result = $.GetWindowTitle(window);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_SetWindowIcon ] ---

    /** {@code bool SDL_SetWindowIcon(SDL_Window * window, SDL_Surface * icon)} */
    public static @NativeType("bool") boolean SDL_SetWindowIcon(@NativeType("SDL_Window *") long window, @NativeType("SDL_Surface *") SDL_Surface icon) {
        return $.SetWindowIcon(window, icon.address());
    }

    // --- [ SDL_SetWindowPosition ] ---

    /** {@code bool SDL_SetWindowPosition(SDL_Window * window, int x, int y)} */
    public static @NativeType("bool") boolean SDL_SetWindowPosition(@NativeType("SDL_Window *") long window, int x, int y) {
        return $.SetWindowPosition(window, x, y);
    }

    // --- [ SDL_GetWindowPosition ] ---

    /** {@code bool SDL_GetWindowPosition(SDL_Window * window, int * x, int * y)} */
    public static @NativeType("bool") boolean SDL_GetWindowPosition(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer x, @Nullable @NativeType("int *") IntBuffer y) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
        }
        return $.GetWindowPosition(window, memAddressSafe(x), memAddressSafe(y));
    }

    // --- [ SDL_SetWindowSize ] ---

    /** {@code bool SDL_SetWindowSize(SDL_Window * window, int w, int h)} */
    public static @NativeType("bool") boolean SDL_SetWindowSize(@NativeType("SDL_Window *") long window, int w, int h) {
        return $.SetWindowSize(window, w, h);
    }

    // --- [ SDL_GetWindowSize ] ---

    /** {@code bool SDL_GetWindowSize(SDL_Window * window, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetWindowSize(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetWindowSize(window, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_GetWindowSafeArea ] ---

    /** {@code bool SDL_GetWindowSafeArea(SDL_Window * window, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetWindowSafeArea(@NativeType("SDL_Window *") long window, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetWindowSafeArea(window, rect.address());
    }

    // --- [ SDL_SetWindowAspectRatio ] ---

    /** {@code bool SDL_SetWindowAspectRatio(SDL_Window * window, float min_aspect, float max_aspect)} */
    public static @NativeType("bool") boolean SDL_SetWindowAspectRatio(@NativeType("SDL_Window *") long window, float min_aspect, float max_aspect) {
        return $.SetWindowAspectRatio(window, min_aspect, max_aspect);
    }

    // --- [ SDL_GetWindowAspectRatio ] ---

    /** {@code bool SDL_GetWindowAspectRatio(SDL_Window * window, float * min_aspect, float * max_aspect)} */
    public static @NativeType("bool") boolean SDL_GetWindowAspectRatio(@NativeType("SDL_Window *") long window, @Nullable @NativeType("float *") FloatBuffer min_aspect, @Nullable @NativeType("float *") FloatBuffer max_aspect) {
        if (CHECKS) {
            checkSafe(min_aspect, 1);
            checkSafe(max_aspect, 1);
        }
        return $.GetWindowAspectRatio(window, memAddressSafe(min_aspect), memAddressSafe(max_aspect));
    }

    // --- [ SDL_GetWindowBordersSize ] ---

    /** {@code bool SDL_GetWindowBordersSize(SDL_Window * window, int * top, int * left, int * bottom, int * right)} */
    public static @NativeType("bool") boolean SDL_GetWindowBordersSize(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer top, @Nullable @NativeType("int *") IntBuffer left, @Nullable @NativeType("int *") IntBuffer bottom, @Nullable @NativeType("int *") IntBuffer right) {
        if (CHECKS) {
            checkSafe(top, 1);
            checkSafe(left, 1);
            checkSafe(bottom, 1);
            checkSafe(right, 1);
        }
        return $.GetWindowBordersSize(window, memAddressSafe(top), memAddressSafe(left), memAddressSafe(bottom), memAddressSafe(right));
    }

    // --- [ SDL_GetWindowSizeInPixels ] ---

    /** {@code bool SDL_GetWindowSizeInPixels(SDL_Window * window, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetWindowSizeInPixels(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetWindowSizeInPixels(window, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_SetWindowMinimumSize ] ---

    /** {@code bool SDL_SetWindowMinimumSize(SDL_Window * window, int min_w, int min_h)} */
    public static @NativeType("bool") boolean SDL_SetWindowMinimumSize(@NativeType("SDL_Window *") long window, int min_w, int min_h) {
        return $.SetWindowMinimumSize(window, min_w, min_h);
    }

    // --- [ SDL_GetWindowMinimumSize ] ---

    /** {@code bool SDL_GetWindowMinimumSize(SDL_Window * window, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetWindowMinimumSize(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetWindowMinimumSize(window, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_SetWindowMaximumSize ] ---

    /** {@code bool SDL_SetWindowMaximumSize(SDL_Window * window, int max_w, int max_h)} */
    public static @NativeType("bool") boolean SDL_SetWindowMaximumSize(@NativeType("SDL_Window *") long window, int max_w, int max_h) {
        return $.SetWindowMaximumSize(window, max_w, max_h);
    }

    // --- [ SDL_GetWindowMaximumSize ] ---

    /** {@code bool SDL_GetWindowMaximumSize(SDL_Window * window, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetWindowMaximumSize(@NativeType("SDL_Window *") long window, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetWindowMaximumSize(window, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_SetWindowBordered ] ---

    /** {@code bool SDL_SetWindowBordered(SDL_Window * window, bool bordered)} */
    public static @NativeType("bool") boolean SDL_SetWindowBordered(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean bordered) {
        return $.SetWindowBordered(window, bordered);
    }

    // --- [ SDL_SetWindowResizable ] ---

    /** {@code bool SDL_SetWindowResizable(SDL_Window * window, bool resizable)} */
    public static @NativeType("bool") boolean SDL_SetWindowResizable(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean resizable) {
        return $.SetWindowResizable(window, resizable);
    }

    // --- [ SDL_SetWindowAlwaysOnTop ] ---

    /** {@code bool SDL_SetWindowAlwaysOnTop(SDL_Window * window, bool on_top)} */
    public static @NativeType("bool") boolean SDL_SetWindowAlwaysOnTop(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean on_top) {
        return $.SetWindowAlwaysOnTop(window, on_top);
    }

    // --- [ SDL_SetWindowFillDocument ] ---

    /** {@code bool SDL_SetWindowFillDocument(SDL_Window * window, bool fill)} */
    public static @NativeType("bool") boolean SDL_SetWindowFillDocument(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean fill) {
        return $.SetWindowFillDocument(window, fill);
    }

    // --- [ SDL_ShowWindow ] ---

    /** {@code bool SDL_ShowWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_ShowWindow(@NativeType("SDL_Window *") long window) {
        return $.ShowWindow(window);
    }

    // --- [ SDL_HideWindow ] ---

    /** {@code bool SDL_HideWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_HideWindow(@NativeType("SDL_Window *") long window) {
        return $.HideWindow(window);
    }

    // --- [ SDL_RaiseWindow ] ---

    /** {@code bool SDL_RaiseWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_RaiseWindow(@NativeType("SDL_Window *") long window) {
        return $.RaiseWindow(window);
    }

    // --- [ SDL_MaximizeWindow ] ---

    /** {@code bool SDL_MaximizeWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_MaximizeWindow(@NativeType("SDL_Window *") long window) {
        return $.MaximizeWindow(window);
    }

    // --- [ SDL_MinimizeWindow ] ---

    /** {@code bool SDL_MinimizeWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_MinimizeWindow(@NativeType("SDL_Window *") long window) {
        return $.MinimizeWindow(window);
    }

    // --- [ SDL_RestoreWindow ] ---

    /** {@code bool SDL_RestoreWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_RestoreWindow(@NativeType("SDL_Window *") long window) {
        return $.RestoreWindow(window);
    }

    // --- [ SDL_SetWindowFullscreen ] ---

    /** {@code bool SDL_SetWindowFullscreen(SDL_Window * window, bool fullscreen)} */
    public static @NativeType("bool") boolean SDL_SetWindowFullscreen(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean fullscreen) {
        return $.SetWindowFullscreen(window, fullscreen);
    }

    // --- [ SDL_SyncWindow ] ---

    /** {@code bool SDL_SyncWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_SyncWindow(@NativeType("SDL_Window *") long window) {
        return $.SyncWindow(window);
    }

    // --- [ SDL_WindowHasSurface ] ---

    /** {@code bool SDL_WindowHasSurface(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_WindowHasSurface(@NativeType("SDL_Window *") long window) {
        return $.WindowHasSurface(window);
    }

    // --- [ SDL_GetWindowSurface ] ---

    /** {@code SDL_Surface * SDL_GetWindowSurface(SDL_Window * window)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_GetWindowSurface(@NativeType("SDL_Window *") long window) {
        var __result = $.GetWindowSurface(window);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_SetWindowSurfaceVSync ] ---

    /** {@code bool SDL_SetWindowSurfaceVSync(SDL_Window * window, int vsync)} */
    public static @NativeType("bool") boolean SDL_SetWindowSurfaceVSync(@NativeType("SDL_Window *") long window, int vsync) {
        return $.SetWindowSurfaceVSync(window, vsync);
    }

    // --- [ SDL_GetWindowSurfaceVSync ] ---

    /** {@code bool SDL_GetWindowSurfaceVSync(SDL_Window * window, int * vsync)} */
    public static @NativeType("bool") boolean SDL_GetWindowSurfaceVSync(@NativeType("SDL_Window *") long window, @NativeType("int *") IntBuffer vsync) {
        if (CHECKS) {
            check(vsync, 1);
        }
        return $.GetWindowSurfaceVSync(window, memAddress(vsync));
    }

    // --- [ SDL_UpdateWindowSurface ] ---

    /** {@code bool SDL_UpdateWindowSurface(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_UpdateWindowSurface(@NativeType("SDL_Window *") long window) {
        return $.UpdateWindowSurface(window);
    }

    // --- [ SDL_UpdateWindowSurfaceRects ] ---

    /** {@code bool SDL_UpdateWindowSurfaceRects(SDL_Window * window, SDL_Rect const * rects, int numrects)} */
    public static @NativeType("bool") boolean SDL_UpdateWindowSurfaceRects(@NativeType("SDL_Window *") long window, @NativeType("SDL_Rect const *") SDL_Rect.Buffer rects) {
        return $.UpdateWindowSurfaceRects(window, rects.address(), rects.remaining());
    }

    // --- [ SDL_DestroyWindowSurface ] ---

    /** {@code bool SDL_DestroyWindowSurface(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_DestroyWindowSurface(@NativeType("SDL_Window *") long window) {
        return $.DestroyWindowSurface(window);
    }

    // --- [ SDL_SetWindowKeyboardGrab ] ---

    /** {@code bool SDL_SetWindowKeyboardGrab(SDL_Window * window, bool grabbed)} */
    public static @NativeType("bool") boolean SDL_SetWindowKeyboardGrab(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean grabbed) {
        return $.SetWindowKeyboardGrab(window, grabbed);
    }

    // --- [ SDL_SetWindowMouseGrab ] ---

    /** {@code bool SDL_SetWindowMouseGrab(SDL_Window * window, bool grabbed)} */
    public static @NativeType("bool") boolean SDL_SetWindowMouseGrab(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean grabbed) {
        return $.SetWindowMouseGrab(window, grabbed);
    }

    // --- [ SDL_GetWindowKeyboardGrab ] ---

    /** {@code bool SDL_GetWindowKeyboardGrab(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_GetWindowKeyboardGrab(@NativeType("SDL_Window *") long window) {
        return $.GetWindowKeyboardGrab(window);
    }

    // --- [ SDL_GetWindowMouseGrab ] ---

    /** {@code bool SDL_GetWindowMouseGrab(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_GetWindowMouseGrab(@NativeType("SDL_Window *") long window) {
        return $.GetWindowMouseGrab(window);
    }

    // --- [ SDL_GetGrabbedWindow ] ---

    /** {@code SDL_Window * SDL_GetGrabbedWindow(void)} */
    public static @NativeType("SDL_Window *") long SDL_GetGrabbedWindow() {
        return $.GetGrabbedWindow();
    }

    // --- [ SDL_SetWindowMouseRect ] ---

    /** {@code bool SDL_SetWindowMouseRect(SDL_Window * window, SDL_Rect const * rect)} */
    public static @NativeType("bool") boolean SDL_SetWindowMouseRect(@NativeType("SDL_Window *") long window, @NativeType("SDL_Rect const *") SDL_Rect rect) {
        return $.SetWindowMouseRect(window, rect.address());
    }

    // --- [ SDL_GetWindowMouseRect ] ---

    /** {@code SDL_Rect const * SDL_GetWindowMouseRect(SDL_Window * window)} */
    public static @Nullable @NativeType("SDL_Rect const *") SDL_Rect SDL_GetWindowMouseRect(@NativeType("SDL_Window *") long window) {
        var __result = $.GetWindowMouseRect(window);
        return SDL_Rect.createSafe(__result);
    }

    // --- [ SDL_SetWindowOpacity ] ---

    /** {@code bool SDL_SetWindowOpacity(SDL_Window * window, float opacity)} */
    public static @NativeType("bool") boolean SDL_SetWindowOpacity(@NativeType("SDL_Window *") long window, float opacity) {
        return $.SetWindowOpacity(window, opacity);
    }

    // --- [ SDL_GetWindowOpacity ] ---

    /** {@code float SDL_GetWindowOpacity(SDL_Window * window)} */
    public static float SDL_GetWindowOpacity(@NativeType("SDL_Window *") long window) {
        return $.GetWindowOpacity(window);
    }

    // --- [ SDL_SetWindowParent ] ---

    /** {@code bool SDL_SetWindowParent(SDL_Window * window, SDL_Window * parent)} */
    public static @NativeType("bool") boolean SDL_SetWindowParent(@NativeType("SDL_Window *") long window, @NativeType("SDL_Window *") long parent) {
        return $.SetWindowParent(window, parent);
    }

    // --- [ SDL_SetWindowModal ] ---

    /** {@code bool SDL_SetWindowModal(SDL_Window * window, bool modal)} */
    public static @NativeType("bool") boolean SDL_SetWindowModal(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean modal) {
        return $.SetWindowModal(window, modal);
    }

    // --- [ SDL_SetWindowFocusable ] ---

    /** {@code bool SDL_SetWindowFocusable(SDL_Window * window, bool focusable)} */
    public static @NativeType("bool") boolean SDL_SetWindowFocusable(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean focusable) {
        return $.SetWindowFocusable(window, focusable);
    }

    // --- [ SDL_ShowWindowSystemMenu ] ---

    /** {@code bool SDL_ShowWindowSystemMenu(SDL_Window * window, int x, int y)} */
    public static @NativeType("bool") boolean SDL_ShowWindowSystemMenu(@NativeType("SDL_Window *") long window, int x, int y) {
        return $.ShowWindowSystemMenu(window, x, y);
    }

    // --- [ SDL_SetWindowHitTest ] ---

    /** {@code bool SDL_SetWindowHitTest(SDL_Window * window, SDL_HitTest callback, void * callback_data)} */
    public static @NativeType("bool") boolean SDL_SetWindowHitTest(@NativeType("SDL_Window *") long window, @Nullable SDL_HitTest callback, @NativeType("void *") long callback_data) {
        return $.SetWindowHitTest(window, memAddressSafe(callback), callback_data);
    }

    // --- [ SDL_SetWindowShape ] ---

    /** {@code bool SDL_SetWindowShape(SDL_Window * window, SDL_Surface * shape)} */
    public static @NativeType("bool") boolean SDL_SetWindowShape(@NativeType("SDL_Window *") long window, @Nullable @NativeType("SDL_Surface *") SDL_Surface shape) {
        return $.SetWindowShape(window, memAddressSafe(shape));
    }

    // --- [ SDL_FlashWindow ] ---

    /** {@code bool SDL_FlashWindow(SDL_Window * window, SDL_FlashOperation operation)} */
    public static @NativeType("bool") boolean SDL_FlashWindow(@NativeType("SDL_Window *") long window, @NativeType("SDL_FlashOperation") int operation) {
        return $.FlashWindow(window, operation);
    }

    // --- [ SDL_SetWindowProgressState ] ---

    /** {@code bool SDL_SetWindowProgressState(SDL_Window * window, SDL_ProgressState state)} */
    public static @NativeType("bool") boolean SDL_SetWindowProgressState(@NativeType("SDL_Window *") long window, @NativeType("SDL_ProgressState") int state) {
        return $.SetWindowProgressState(window, state);
    }

    // --- [ SDL_GetWindowProgressState ] ---

    /** {@code SDL_ProgressState SDL_GetWindowProgressState(SDL_Window * window)} */
    public static @NativeType("SDL_ProgressState") int SDL_GetWindowProgressState(@NativeType("SDL_Window *") long window) {
        return $.GetWindowProgressState(window);
    }

    // --- [ SDL_SetWindowProgressValue ] ---

    /** {@code bool SDL_SetWindowProgressValue(SDL_Window * window, float value)} */
    public static @NativeType("bool") boolean SDL_SetWindowProgressValue(@NativeType("SDL_Window *") long window, float value) {
        return $.SetWindowProgressValue(window, value);
    }

    // --- [ SDL_GetWindowProgressValue ] ---

    /** {@code float SDL_GetWindowProgressValue(SDL_Window * window)} */
    public static float SDL_GetWindowProgressValue(@NativeType("SDL_Window *") long window) {
        return $.GetWindowProgressValue(window);
    }

    // --- [ SDL_DestroyWindow ] ---

    /** {@code void SDL_DestroyWindow(SDL_Window * window)} */
    public static void SDL_DestroyWindow(@NativeType("SDL_Window *") long window) {
        $.DestroyWindow(window);
    }

    // --- [ SDL_ScreenSaverEnabled ] ---

    /** {@code bool SDL_ScreenSaverEnabled(void)} */
    public static @NativeType("bool") boolean SDL_ScreenSaverEnabled() {
        return $.ScreenSaverEnabled();
    }

    // --- [ SDL_EnableScreenSaver ] ---

    /** {@code bool SDL_EnableScreenSaver(void)} */
    public static @NativeType("bool") boolean SDL_EnableScreenSaver() {
        return $.EnableScreenSaver();
    }

    // --- [ SDL_DisableScreenSaver ] ---

    /** {@code bool SDL_DisableScreenSaver(void)} */
    public static @NativeType("bool") boolean SDL_DisableScreenSaver() {
        return $.DisableScreenSaver();
    }

    // --- [ SDL_GL_LoadLibrary ] ---

    /** {@code bool SDL_GL_LoadLibrary(char const * path)} */
    public static @NativeType("bool") boolean SDL_GL_LoadLibrary(@Nullable @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1Safe(path);
        }
        return $.GL_LoadLibrary(memAddressSafe(path));
    }

    /** {@code bool SDL_GL_LoadLibrary(char const * path)} */
    public static @NativeType("bool") boolean SDL_GL_LoadLibrary(@Nullable @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(path, true);
            var pathEncoded = path == null ? NULL : stack.getPointerAddress();
            return $.GL_LoadLibrary(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GL_GetProcAddress ] ---

    /** {@code SDL_FunctionPointer SDL_GL_GetProcAddress(char const * proc)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_GL_GetProcAddress(@NativeType("char const *") ByteBuffer proc) {
        if (CHECKS) {
            checkNT1(proc);
        }
        return $.GL_GetProcAddress(memAddress(proc));
    }

    /** {@code SDL_FunctionPointer SDL_GL_GetProcAddress(char const * proc)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_GL_GetProcAddress(@NativeType("char const *") CharSequence proc) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(proc, true);
            var procEncoded = stack.getPointerAddress();
            return $.GL_GetProcAddress(procEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_EGL_GetProcAddress ] ---

    /** {@code SDL_FunctionPointer SDL_EGL_GetProcAddress(char const * proc)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_EGL_GetProcAddress(@NativeType("char const *") ByteBuffer proc) {
        if (CHECKS) {
            checkNT1(proc);
        }
        return $.EGL_GetProcAddress(memAddress(proc));
    }

    /** {@code SDL_FunctionPointer SDL_EGL_GetProcAddress(char const * proc)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_EGL_GetProcAddress(@NativeType("char const *") CharSequence proc) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(proc, true);
            var procEncoded = stack.getPointerAddress();
            return $.EGL_GetProcAddress(procEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GL_UnloadLibrary ] ---

    /** {@code void SDL_GL_UnloadLibrary(void)} */
    public static void SDL_GL_UnloadLibrary() {
        $.GL_UnloadLibrary();
    }

    // --- [ SDL_GL_ExtensionSupported ] ---

    /** {@code bool SDL_GL_ExtensionSupported(char const * extension)} */
    public static @NativeType("bool") boolean SDL_GL_ExtensionSupported(@NativeType("char const *") ByteBuffer extension) {
        if (CHECKS) {
            checkNT1(extension);
        }
        return $.GL_ExtensionSupported(memAddress(extension));
    }

    /** {@code bool SDL_GL_ExtensionSupported(char const * extension)} */
    public static @NativeType("bool") boolean SDL_GL_ExtensionSupported(@NativeType("char const *") CharSequence extension) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(extension, true);
            var extensionEncoded = stack.getPointerAddress();
            return $.GL_ExtensionSupported(extensionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GL_ResetAttributes ] ---

    /** {@code void SDL_GL_ResetAttributes(void)} */
    public static void SDL_GL_ResetAttributes() {
        $.GL_ResetAttributes();
    }

    // --- [ SDL_GL_SetAttribute ] ---

    /** {@code bool SDL_GL_SetAttribute(SDL_GLAttr attr, int value)} */
    public static @NativeType("bool") boolean SDL_GL_SetAttribute(@NativeType("SDL_GLAttr") int attr, int value) {
        return $.GL_SetAttribute(attr, value);
    }

    // --- [ SDL_GL_GetAttribute ] ---

    /** {@code bool SDL_GL_GetAttribute(SDL_GLAttr attr, int * value)} */
    public static @NativeType("bool") boolean SDL_GL_GetAttribute(@NativeType("SDL_GLAttr") int attr, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.GL_GetAttribute(attr, memAddress(value));
    }

    // --- [ SDL_GL_CreateContext ] ---

    /** {@code SDL_GLContext SDL_GL_CreateContext(SDL_Window * window)} */
    public static @NativeType("SDL_GLContext") long SDL_GL_CreateContext(@NativeType("SDL_Window *") long window) {
        return $.GL_CreateContext(window);
    }

    // --- [ SDL_GL_MakeCurrent ] ---

    /** {@code bool SDL_GL_MakeCurrent(SDL_Window * window, SDL_GLContext context)} */
    public static @NativeType("bool") boolean SDL_GL_MakeCurrent(@NativeType("SDL_Window *") long window, @NativeType("SDL_GLContext") long context) {
        return $.GL_MakeCurrent(window, context);
    }

    // --- [ SDL_GL_GetCurrentWindow ] ---

    /** {@code SDL_Window * SDL_GL_GetCurrentWindow(void)} */
    public static @NativeType("SDL_Window *") long SDL_GL_GetCurrentWindow() {
        return $.GL_GetCurrentWindow();
    }

    // --- [ SDL_GL_GetCurrentContext ] ---

    /** {@code SDL_GLContext SDL_GL_GetCurrentContext(void)} */
    public static @NativeType("SDL_GLContext") long SDL_GL_GetCurrentContext() {
        return $.GL_GetCurrentContext();
    }

    // --- [ SDL_EGL_GetCurrentDisplay ] ---

    /** {@code SDL_EGLDisplay SDL_EGL_GetCurrentDisplay(void)} */
    public static @NativeType("SDL_EGLDisplay") long SDL_EGL_GetCurrentDisplay() {
        return $.EGL_GetCurrentDisplay();
    }

    // --- [ SDL_EGL_GetCurrentConfig ] ---

    /** {@code SDL_EGLConfig SDL_EGL_GetCurrentConfig(void)} */
    public static @NativeType("SDL_EGLConfig") long SDL_EGL_GetCurrentConfig() {
        return $.EGL_GetCurrentConfig();
    }

    // --- [ SDL_EGL_GetWindowSurface ] ---

    /** {@code SDL_EGLSurface SDL_EGL_GetWindowSurface(SDL_Window * window)} */
    public static @NativeType("SDL_EGLSurface") long SDL_EGL_GetWindowSurface(@NativeType("SDL_Window *") long window) {
        return $.EGL_GetWindowSurface(window);
    }

    // --- [ SDL_EGL_SetAttributeCallbacks ] ---

    /** {@code void SDL_EGL_SetAttributeCallbacks(SDL_EGLAttribArrayCallback platformAttribCallback, SDL_EGLIntArrayCallback surfaceAttribCallback, SDL_EGLIntArrayCallback contextAttribCallback, void * userdata)} */
    public static void SDL_EGL_SetAttributeCallbacks(@Nullable SDL_EGLAttribArrayCallback platformAttribCallback, @Nullable SDL_EGLIntArrayCallback surfaceAttribCallback, @Nullable SDL_EGLIntArrayCallback contextAttribCallback, @NativeType("void *") long userdata) {
        $.EGL_SetAttributeCallbacks(memAddressSafe(platformAttribCallback), memAddressSafe(surfaceAttribCallback), memAddressSafe(contextAttribCallback), userdata);
    }

    // --- [ SDL_GL_SetSwapInterval ] ---

    /** {@code bool SDL_GL_SetSwapInterval(int interval)} */
    public static @NativeType("bool") boolean SDL_GL_SetSwapInterval(int interval) {
        return $.GL_SetSwapInterval(interval);
    }

    // --- [ SDL_GL_GetSwapInterval ] ---

    /** {@code bool SDL_GL_GetSwapInterval(int * interval)} */
    public static @NativeType("bool") boolean SDL_GL_GetSwapInterval(@NativeType("int *") IntBuffer interval) {
        if (CHECKS) {
            check(interval, 1);
        }
        return $.GL_GetSwapInterval(memAddress(interval));
    }

    // --- [ SDL_GL_SwapWindow ] ---

    /** {@code bool SDL_GL_SwapWindow(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_GL_SwapWindow(@NativeType("SDL_Window *") long window) {
        return $.GL_SwapWindow(window);
    }

    // --- [ SDL_GL_DestroyContext ] ---

    /** {@code bool SDL_GL_DestroyContext(SDL_GLContext context)} */
    public static @NativeType("bool") boolean SDL_GL_DestroyContext(@NativeType("SDL_GLContext") long context) {
        return $.GL_DestroyContext(context);
    }

    // --- [ SDL_WINDOWPOS_UNDEFINED_DISPLAY ] ---

    /** {@code uint32_t SDL_WINDOWPOS_UNDEFINED_DISPLAY(SDL_DisplayID X)} */
    public static @NativeType("uint32_t") int SDL_WINDOWPOS_UNDEFINED_DISPLAY(@NativeType("SDL_DisplayID") int X) {
        return SDL_WINDOWPOS_UNDEFINED_MASK | X;
    }

    // --- [ SDL_WINDOWPOS_ISUNDEFINED ] ---

    /** {@code bool SDL_WINDOWPOS_ISUNDEFINED(uint32_t X)} */
    public static @NativeType("bool") boolean SDL_WINDOWPOS_ISUNDEFINED(@NativeType("uint32_t") int X) {
        return (X & 0xFFFF0000) == SDL_WINDOWPOS_UNDEFINED_MASK;
    }

    // --- [ SDL_WINDOWPOS_CENTERED_DISPLAY ] ---

    /** {@code uint32_t SDL_WINDOWPOS_CENTERED_DISPLAY(SDL_DisplayID X)} */
    public static @NativeType("uint32_t") int SDL_WINDOWPOS_CENTERED_DISPLAY(@NativeType("SDL_DisplayID") int X) {
        return SDL_WINDOWPOS_CENTERED_MASK | X;
    }

    // --- [ SDL_WINDOWPOS_ISCENTERED ] ---

    /** {@code bool SDL_WINDOWPOS_ISCENTERED(uint32_t X)} */
    public static @NativeType("bool") boolean SDL_WINDOWPOS_ISCENTERED(@NativeType("uint32_t") int X) {
        return (X & 0xFFFF0000) == SDL_WINDOWPOS_CENTERED_MASK;
    }

}