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

public class SDLTray {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long CreateTray(@FFMNullable @FFMPointer long icon, @FFMNullable @FFMPointer long tooltip);
        void SetTrayIcon(@FFMPointer long tray, @FFMNullable @FFMPointer long icon);
        void SetTrayTooltip(@FFMPointer long tray, @FFMNullable @FFMPointer long tooltip);
        @FFMPointer long CreateTrayMenu(@FFMPointer long tray);
        @FFMPointer long CreateTraySubmenu(@FFMPointer long entry);
        @FFMPointer long GetTrayMenu(@FFMPointer long tray);
        @FFMPointer long GetTraySubmenu(@FFMPointer long entry);
        @FFMPointer long GetTrayEntries(@FFMPointer long menu, @FFMPointer long count);
        void RemoveTrayEntry(@FFMPointer long entry);
        @FFMPointer long InsertTrayEntryAt(@FFMPointer long menu, int pos, @FFMNullable @FFMPointer long label, @FFMUnsigned int flags);
        void SetTrayEntryLabel(@FFMPointer long entry, @FFMNullable @FFMPointer long label);
        @FFMPointer long GetTrayEntryLabel(@FFMPointer long entry);
        void SetTrayEntryChecked(@FFMPointer long entry, boolean checked);
        boolean GetTrayEntryChecked(@FFMPointer long entry);
        void SetTrayEntryEnabled(@FFMPointer long entry, boolean enabled);
        boolean GetTrayEntryEnabled(@FFMPointer long entry);
        void SetTrayEntryCallback(@FFMPointer long entry, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        void ClickTrayEntry(@FFMPointer long entry);
        void DestroyTray(@FFMPointer long tray);
        @FFMPointer long GetTrayEntryParent(@FFMPointer long entry);
        @FFMPointer long GetTrayMenuParentEntry(@FFMPointer long menu);
        @FFMPointer long GetTrayMenuParentTray(@FFMPointer long menu);
        void UpdateTrays();
    }

    public static final int
        SDL_TRAYENTRY_BUTTON   = 0x00000001,
        SDL_TRAYENTRY_CHECKBOX = 0x00000002,
        SDL_TRAYENTRY_SUBMENU  = 0x00000004,
        SDL_TRAYENTRY_DISABLED = 0x80000000,
        SDL_TRAYENTRY_CHECKED  = 0x40000000;

    protected SDLTray() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_CreateTray ] ---

    /** {@code SDL_Tray * SDL_CreateTray(SDL_Surface * icon, char const * tooltip)} */
    public static @NativeType("SDL_Tray *") long SDL_CreateTray(@NativeType("SDL_Surface *") SDL_Surface.@Nullable Buffer icon, @Nullable @NativeType("char const *") ByteBuffer tooltip) {
        if (CHECKS) {
            checkSafe(icon, 1);
            checkNT1Safe(tooltip);
        }
        return $.CreateTray(memAddressSafe(icon), memAddressSafe(tooltip));
    }

    /** {@code SDL_Tray * SDL_CreateTray(SDL_Surface * icon, char const * tooltip)} */
    public static @NativeType("SDL_Tray *") long SDL_CreateTray(@NativeType("SDL_Surface *") SDL_Surface.@Nullable Buffer icon, @Nullable @NativeType("char const *") CharSequence tooltip) {
        if (CHECKS) {
            checkSafe(icon, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(tooltip, true);
            var tooltipEncoded = tooltip == null ? NULL : stack.getPointerAddress();
            return $.CreateTray(memAddressSafe(icon), tooltipEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetTrayIcon ] ---

    /** {@code void SDL_SetTrayIcon(SDL_Tray * tray, SDL_Surface * icon)} */
    public static void SDL_SetTrayIcon(@NativeType("SDL_Tray *") long tray, @Nullable @NativeType("SDL_Surface *") SDL_Surface icon) {
        $.SetTrayIcon(tray, memAddressSafe(icon));
    }

    // --- [ SDL_SetTrayTooltip ] ---

    /** {@code void SDL_SetTrayTooltip(SDL_Tray * tray, char const * tooltip)} */
    public static void SDL_SetTrayTooltip(@NativeType("SDL_Tray *") long tray, @Nullable @NativeType("char const *") ByteBuffer tooltip) {
        if (CHECKS) {
            checkNT1Safe(tooltip);
        }
        $.SetTrayTooltip(tray, memAddressSafe(tooltip));
    }

    /** {@code void SDL_SetTrayTooltip(SDL_Tray * tray, char const * tooltip)} */
    public static void SDL_SetTrayTooltip(@NativeType("SDL_Tray *") long tray, @Nullable @NativeType("char const *") CharSequence tooltip) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(tooltip, true);
            var tooltipEncoded = tooltip == null ? NULL : stack.getPointerAddress();
            $.SetTrayTooltip(tray, tooltipEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreateTrayMenu ] ---

    /** {@code SDL_TrayMenu * SDL_CreateTrayMenu(SDL_Tray * tray)} */
    public static @NativeType("SDL_TrayMenu *") long SDL_CreateTrayMenu(@NativeType("SDL_Tray *") long tray) {
        return $.CreateTrayMenu(tray);
    }

    // --- [ SDL_CreateTraySubmenu ] ---

    /** {@code SDL_TrayMenu * SDL_CreateTraySubmenu(SDL_TrayEntry * entry)} */
    public static @NativeType("SDL_TrayMenu *") long SDL_CreateTraySubmenu(@NativeType("SDL_TrayEntry *") long entry) {
        return $.CreateTraySubmenu(entry);
    }

    // --- [ SDL_GetTrayMenu ] ---

    /** {@code SDL_TrayMenu * SDL_GetTrayMenu(SDL_Tray * tray)} */
    public static @NativeType("SDL_TrayMenu *") long SDL_GetTrayMenu(@NativeType("SDL_Tray *") long tray) {
        return $.GetTrayMenu(tray);
    }

    // --- [ SDL_GetTraySubmenu ] ---

    /** {@code SDL_TrayMenu * SDL_GetTraySubmenu(SDL_TrayEntry * entry)} */
    public static @NativeType("SDL_TrayMenu *") long SDL_GetTraySubmenu(@NativeType("SDL_TrayEntry *") long entry) {
        return $.GetTraySubmenu(entry);
    }

    // --- [ SDL_GetTrayEntries ] ---

    /** {@code SDL_TrayEntry const ** SDL_GetTrayEntries(SDL_TrayMenu * menu, int * count)} */
    public static @Nullable @NativeType("SDL_TrayEntry const **") PointerBuffer SDL_GetTrayEntries(@NativeType("SDL_TrayMenu *") long menu) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetTrayEntries(menu, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RemoveTrayEntry ] ---

    /** {@code void SDL_RemoveTrayEntry(SDL_TrayEntry * entry)} */
    public static void SDL_RemoveTrayEntry(@NativeType("SDL_TrayEntry *") long entry) {
        $.RemoveTrayEntry(entry);
    }

    // --- [ SDL_InsertTrayEntryAt ] ---

    /** {@code SDL_TrayEntry * SDL_InsertTrayEntryAt(SDL_TrayMenu * menu, int pos, char const * label, SDL_TrayEntryFlags flags)} */
    public static @NativeType("SDL_TrayEntry *") long SDL_InsertTrayEntryAt(@NativeType("SDL_TrayMenu *") long menu, int pos, @Nullable @NativeType("char const *") ByteBuffer label, @NativeType("SDL_TrayEntryFlags") int flags) {
        if (CHECKS) {
            checkNT1Safe(label);
        }
        return $.InsertTrayEntryAt(menu, pos, memAddressSafe(label), flags);
    }

    /** {@code SDL_TrayEntry * SDL_InsertTrayEntryAt(SDL_TrayMenu * menu, int pos, char const * label, SDL_TrayEntryFlags flags)} */
    public static @NativeType("SDL_TrayEntry *") long SDL_InsertTrayEntryAt(@NativeType("SDL_TrayMenu *") long menu, int pos, @Nullable @NativeType("char const *") CharSequence label, @NativeType("SDL_TrayEntryFlags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(label, true);
            var labelEncoded = label == null ? NULL : stack.getPointerAddress();
            return $.InsertTrayEntryAt(menu, pos, labelEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetTrayEntryLabel ] ---

    /** {@code void SDL_SetTrayEntryLabel(SDL_TrayEntry * entry, char const * label)} */
    public static void SDL_SetTrayEntryLabel(@NativeType("SDL_TrayEntry *") long entry, @Nullable @NativeType("char const *") ByteBuffer label) {
        if (CHECKS) {
            checkNT1Safe(label);
        }
        $.SetTrayEntryLabel(entry, memAddressSafe(label));
    }

    /** {@code void SDL_SetTrayEntryLabel(SDL_TrayEntry * entry, char const * label)} */
    public static void SDL_SetTrayEntryLabel(@NativeType("SDL_TrayEntry *") long entry, @Nullable @NativeType("char const *") CharSequence label) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(label, true);
            var labelEncoded = label == null ? NULL : stack.getPointerAddress();
            $.SetTrayEntryLabel(entry, labelEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetTrayEntryLabel ] ---

    /** {@code char const * SDL_GetTrayEntryLabel(SDL_TrayEntry * entry)} */
    public static @Nullable @NativeType("char const *") String SDL_GetTrayEntryLabel(@NativeType("SDL_TrayEntry *") long entry) {
        var __result = $.GetTrayEntryLabel(entry);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_SetTrayEntryChecked ] ---

    /** {@code void SDL_SetTrayEntryChecked(SDL_TrayEntry * entry, bool checked)} */
    public static void SDL_SetTrayEntryChecked(@NativeType("SDL_TrayEntry *") long entry, @NativeType("bool") boolean checked) {
        $.SetTrayEntryChecked(entry, checked);
    }

    // --- [ SDL_GetTrayEntryChecked ] ---

    /** {@code bool SDL_GetTrayEntryChecked(SDL_TrayEntry * entry)} */
    public static @NativeType("bool") boolean SDL_GetTrayEntryChecked(@NativeType("SDL_TrayEntry *") long entry) {
        return $.GetTrayEntryChecked(entry);
    }

    // --- [ SDL_SetTrayEntryEnabled ] ---

    /** {@code void SDL_SetTrayEntryEnabled(SDL_TrayEntry * entry, bool enabled)} */
    public static void SDL_SetTrayEntryEnabled(@NativeType("SDL_TrayEntry *") long entry, @NativeType("bool") boolean enabled) {
        $.SetTrayEntryEnabled(entry, enabled);
    }

    // --- [ SDL_GetTrayEntryEnabled ] ---

    /** {@code bool SDL_GetTrayEntryEnabled(SDL_TrayEntry * entry)} */
    public static @NativeType("bool") boolean SDL_GetTrayEntryEnabled(@NativeType("SDL_TrayEntry *") long entry) {
        return $.GetTrayEntryEnabled(entry);
    }

    // --- [ SDL_SetTrayEntryCallback ] ---

    /** {@code void SDL_SetTrayEntryCallback(SDL_TrayEntry * entry, SDL_TrayCallback callback, void * userdata)} */
    public static void SDL_SetTrayEntryCallback(@NativeType("SDL_TrayEntry *") long entry, @Nullable SDL_TrayCallback callback, @NativeType("void *") long userdata) {
        $.SetTrayEntryCallback(entry, memAddressSafe(callback), userdata);
    }

    // --- [ SDL_ClickTrayEntry ] ---

    /** {@code void SDL_ClickTrayEntry(SDL_TrayEntry * entry)} */
    public static void SDL_ClickTrayEntry(@NativeType("SDL_TrayEntry *") long entry) {
        $.ClickTrayEntry(entry);
    }

    // --- [ SDL_DestroyTray ] ---

    /** {@code void SDL_DestroyTray(SDL_Tray * tray)} */
    public static void SDL_DestroyTray(@NativeType("SDL_Tray *") long tray) {
        $.DestroyTray(tray);
    }

    // --- [ SDL_GetTrayEntryParent ] ---

    /** {@code SDL_TrayMenu * SDL_GetTrayEntryParent(SDL_TrayEntry * entry)} */
    public static @NativeType("SDL_TrayMenu *") long SDL_GetTrayEntryParent(@NativeType("SDL_TrayEntry *") long entry) {
        return $.GetTrayEntryParent(entry);
    }

    // --- [ SDL_GetTrayMenuParentEntry ] ---

    /** {@code SDL_TrayEntry * SDL_GetTrayMenuParentEntry(SDL_TrayMenu * menu)} */
    public static @NativeType("SDL_TrayEntry *") long SDL_GetTrayMenuParentEntry(@NativeType("SDL_TrayMenu *") long menu) {
        return $.GetTrayMenuParentEntry(menu);
    }

    // --- [ SDL_GetTrayMenuParentTray ] ---

    /** {@code SDL_Tray * SDL_GetTrayMenuParentTray(SDL_TrayMenu * menu)} */
    public static @NativeType("SDL_Tray *") long SDL_GetTrayMenuParentTray(@NativeType("SDL_TrayMenu *") long menu) {
        return $.GetTrayMenuParentTray(menu);
    }

    // --- [ SDL_UpdateTrays ] ---

    /** {@code void SDL_UpdateTrays(void)} */
    public static void SDL_UpdateTrays() {
        $.UpdateTrays();
    }

}