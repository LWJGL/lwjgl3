/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.nfd;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NativeFileDialog {

    private static final SharedLibrary NFD = Library.loadNative(NativeFileDialog.class, "org.lwjgl.nfd", Configuration.NFD_LIBRARY_NAME.get(Platform.mapLibraryNameBundled((Platform.get() == Platform.FREEBSD || Platform.get() == Platform.LINUX) && Configuration.NFD_LINUX_PORTAL.get(false) ? "lwjgl_nfd_portal" : "lwjgl_nfd")), true);

    static { apiSetupAllocator(NFD); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(NFD, MethodHandles.lookup());

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("NFD_")
    public interface Binding {
        @FFMName("NFD_FreePathU8")
        void FreePath(@FFMNullable @FFMPointer long filePath);
        int Init();
        void Quit();
        int SetWaylandDisplay(@FFMNullable @FFMPointer long display);
        @FFMName("NFD_OpenDialogU8")
        int OpenDialog(@FFMPointer long outPath, @FFMNullable @FFMPointer long filterList, @FFMUnsigned int filterCount, @FFMNullable @FFMPointer long defaultPath);
        @FFMName("NFD_OpenDialogU8_With_Impl")
        int OpenDialog_With(long version, @FFMPointer long outPath, @FFMPointer long args);
        @FFMName("NFD_OpenDialogMultipleU8")
        int OpenDialogMultiple(@FFMPointer long outPath, @FFMNullable @FFMPointer long filterList, @FFMUnsigned int filterCount, @FFMNullable @FFMPointer long defaultPath);
        @FFMName("NFD_OpenDialogMultipleU8_With_Impl")
        int OpenDialogMultiple_With(long version, @FFMPointer long outPath, @FFMPointer long args);
        @FFMName("NFD_SaveDialogU8")
        int SaveDialog(@FFMPointer long outPath, @FFMNullable @FFMPointer long filterList, @FFMUnsigned int filterCount, @FFMNullable @FFMPointer long defaultPath, @FFMNullable @FFMPointer long defaultName);
        @FFMName("NFD_SaveDialogU8_With_Impl")
        int SaveDialog_With(long version, @FFMPointer long outPath, @FFMPointer long args);
        @FFMName("NFD_PickFolderU8")
        int PickFolder(@FFMPointer long outPath, @FFMNullable @FFMPointer long defaultPath);
        @FFMName("NFD_PickFolderU8_With_Impl")
        int PickFolder_With(long version, @FFMPointer long outPath, @FFMPointer long args);
        @FFMName("NFD_PickFolderMultipleU8")
        int PickFolderMultiple(@FFMPointer long outPaths, @FFMNullable @FFMPointer long defaultPath);
        @FFMName("NFD_PickFolderMultipleU8_With_Impl")
        int PickFolderMultiple_With(long version, @FFMPointer long outPaths, @FFMPointer long args);
        @FFMPointer long GetError();
        void ClearError();
        int PathSet_GetCount(@FFMPointer long pathSet, @FFMPointer long count);
        @FFMName("NFD_PathSet_GetPathU8")
        int PathSet_GetPath(@FFMPointer long pathSet, @FFMUnsigned int index, @FFMPointer long outPath);
        @FFMName("NFD_PathSet_FreePathU8")
        void PathSet_FreePath(@FFMNullable @FFMPointer long filePath);
        int PathSet_GetEnum(@FFMPointer long pathSet, @FFMPointer long outEnumerator);
        void PathSet_FreeEnum(@FFMPointer long enumerator);
        @FFMName("NFD_PathSet_EnumNextU8")
        int PathSet_EnumNext(@FFMPointer long enumerator, @FFMPointer long outPath);
        void PathSet_Free(@FFMPointer long pathSet);
    }

    /** Returns the nfd {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return NFD;
    }

    public static final int
        NFD_ERROR  = 0,
        NFD_OKAY   = 1,
        NFD_CANCEL = 2;

    public static final int
        NFD_WINDOW_HANDLE_TYPE_UNSET   = 0,
        NFD_WINDOW_HANDLE_TYPE_WINDOWS = 1,
        NFD_WINDOW_HANDLE_TYPE_COCOA   = 2,
        NFD_WINDOW_HANDLE_TYPE_X11     = 3,
        NFD_WINDOW_HANDLE_TYPE_WAYLAND = 4;

    public static final int NFD_INTERFACE_VERSION = 2;

    protected NativeFileDialog() {
        throw new UnsupportedOperationException();
    }

    // --- [ NFD_FreePath ] ---

    /** {@code void NFD_FreePath(nfdchar_t * filePath)} */
    public static void NFD_FreePath(@NativeType("nfdchar_t *") ByteBuffer filePath) {
        if (CHECKS) {
            checkNT1(filePath);
        }
        $.FreePath(memAddress(filePath));
    }

    /** {@code void NFD_FreePath(nfdchar_t * filePath)} */
    public static void NFD_FreePath(@NativeType("nfdchar_t *") long filePath) {
        $.FreePath(filePath);
    }

    // --- [ NFD_Init ] ---

    /** {@code nfdresult_t NFD_Init(void)} */
    public static @NativeType("nfdresult_t") int NFD_Init() {
        return $.Init();
    }

    // --- [ NFD_Quit ] ---

    /** {@code void NFD_Quit(void)} */
    public static void NFD_Quit() {
        $.Quit();
    }

    // --- [ NFD_SetWaylandDisplay ] ---

    /** {@code nfdresult_t NFD_SetWaylandDisplay(struct wl_display * display)} */
    public static @NativeType("nfdresult_t") int NFD_SetWaylandDisplay(@NativeType("struct wl_display *") long display) {
        return $.SetWaylandDisplay(display);
    }

    // --- [ NFD_OpenDialog ] ---

    /** {@code nfdresult_t NFD_OpenDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static int nNFD_OpenDialog(long outPath, long filterList, int filterCount, long defaultPath) {
        if (CHECKS) {
            if (filterList != NULL) {
                Struct.validate(filterList, filterCount, NFDFilterItem.SIZEOF, NFDFilterItem::validate);
            }
        }
        return $.OpenDialog(outPath, filterList, filterCount, defaultPath);
    }

    /** {@code nfdresult_t NFD_OpenDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
            checkNT1Safe(defaultPath);
        }
        return nNFD_OpenDialog(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), memAddressSafe(defaultPath));
    }

    /** {@code nfdresult_t NFD_OpenDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(defaultPath, true);
            var defaultPathEncoded = defaultPath == null ? NULL : stack.getPointerAddress();
            return nNFD_OpenDialog(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), defaultPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_OpenDialog_With ] ---

    /** {@code nfdresult_t NFD_OpenDialog_With(size_t version, nfdchar_t ** outPath, nfdopendialogu8args_t const * args)} */
    public static int nNFD_OpenDialog_With(long version, long outPath, long args) {
        if (CHECKS) {
            NFDOpenDialogArgs.validate(args);
        }
        return $.OpenDialog_With(version, outPath, args);
    }

    /** {@code nfdresult_t NFD_OpenDialog_With(size_t version, nfdchar_t ** outPath, nfdopendialogu8args_t const * args)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialog_With(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdopendialogu8args_t const *") NFDOpenDialogArgs args) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return nNFD_OpenDialog_With(NFD_INTERFACE_VERSION, memAddress(outPath), args.address());
    }

    // --- [ NFD_OpenDialogMultiple ] ---

    /** {@code nfdresult_t NFD_OpenDialogMultiple(nfdpathset_t const ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static int nNFD_OpenDialogMultiple(long outPath, long filterList, int filterCount, long defaultPath) {
        if (CHECKS) {
            if (filterList != NULL) {
                Struct.validate(filterList, filterCount, NFDFilterItem.SIZEOF, NFDFilterItem::validate);
            }
        }
        return $.OpenDialogMultiple(outPath, filterList, filterCount, defaultPath);
    }

    /** {@code nfdresult_t NFD_OpenDialogMultiple(nfdpathset_t const ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialogMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
            checkNT1Safe(defaultPath);
        }
        return nNFD_OpenDialogMultiple(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), memAddressSafe(defaultPath));
    }

    /** {@code nfdresult_t NFD_OpenDialogMultiple(nfdpathset_t const ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialogMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(defaultPath, true);
            var defaultPathEncoded = defaultPath == null ? NULL : stack.getPointerAddress();
            return nNFD_OpenDialogMultiple(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), defaultPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_OpenDialogMultiple_With ] ---

    /** {@code nfdresult_t NFD_OpenDialogMultiple_With(size_t version, nfdpathset_t const ** outPath, nfdopendialogu8args_t const * args)} */
    public static int nNFD_OpenDialogMultiple_With(long version, long outPath, long args) {
        if (CHECKS) {
            NFDOpenDialogArgs.validate(args);
        }
        return $.OpenDialogMultiple_With(version, outPath, args);
    }

    /** {@code nfdresult_t NFD_OpenDialogMultiple_With(size_t version, nfdpathset_t const ** outPath, nfdopendialogu8args_t const * args)} */
    public static @NativeType("nfdresult_t") int NFD_OpenDialogMultiple_With(@NativeType("nfdpathset_t const **") PointerBuffer outPath, @NativeType("nfdopendialogu8args_t const *") NFDOpenDialogArgs args) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return nNFD_OpenDialogMultiple_With(NFD_INTERFACE_VERSION, memAddress(outPath), args.address());
    }

    // --- [ NFD_SaveDialog ] ---

    /** {@code nfdresult_t NFD_SaveDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath, nfdchar_t const * defaultName)} */
    public static int nNFD_SaveDialog(long outPath, long filterList, int filterCount, long defaultPath, long defaultName) {
        if (CHECKS) {
            if (filterList != NULL) {
                Struct.validate(filterList, filterCount, NFDFilterItem.SIZEOF, NFDFilterItem::validate);
            }
        }
        return $.SaveDialog(outPath, filterList, filterCount, defaultPath, defaultName);
    }

    /** {@code nfdresult_t NFD_SaveDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath, nfdchar_t const * defaultName)} */
    public static @NativeType("nfdresult_t") int NFD_SaveDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultName) {
        if (CHECKS) {
            check(outPath, 1);
            checkNT1Safe(defaultPath);
            checkNT1Safe(defaultName);
        }
        return nNFD_SaveDialog(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), memAddressSafe(defaultPath), memAddressSafe(defaultName));
    }

    /** {@code nfdresult_t NFD_SaveDialog(nfdchar_t ** outPath, nfdfilteritem_t const * filterList, nfdfiltersize_t filterCount, nfdchar_t const * defaultPath, nfdchar_t const * defaultName)} */
    public static @NativeType("nfdresult_t") int NFD_SaveDialog(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdfilteritem_t const *") NFDFilterItem.@Nullable Buffer filterList, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultName) {
        if (CHECKS) {
            check(outPath, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(defaultPath, true);
            var defaultPathEncoded = defaultPath == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(defaultName, true);
            var defaultNameEncoded = defaultName == null ? NULL : stack.getPointerAddress();
            return nNFD_SaveDialog(memAddress(outPath), memAddressSafe(filterList), remainingSafe(filterList), defaultPathEncoded, defaultNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_SaveDialog_With ] ---

    /** {@code nfdresult_t NFD_SaveDialog_With(size_t version, nfdchar_t ** outPath, nfdsavedialogu8args_t const * args)} */
    public static int nNFD_SaveDialog_With(long version, long outPath, long args) {
        if (CHECKS) {
            NFDSaveDialogArgs.validate(args);
        }
        return $.SaveDialog_With(version, outPath, args);
    }

    /** {@code nfdresult_t NFD_SaveDialog_With(size_t version, nfdchar_t ** outPath, nfdsavedialogu8args_t const * args)} */
    public static @NativeType("nfdresult_t") int NFD_SaveDialog_With(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdsavedialogu8args_t const *") NFDSaveDialogArgs args) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return nNFD_SaveDialog_With(NFD_INTERFACE_VERSION, memAddress(outPath), args.address());
    }

    // --- [ NFD_PickFolder ] ---

    /** {@code nfdresult_t NFD_PickFolder(nfdchar_t ** outPath, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolder(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
            checkNT1Safe(defaultPath);
        }
        return $.PickFolder(memAddress(outPath), memAddressSafe(defaultPath));
    }

    /** {@code nfdresult_t NFD_PickFolder(nfdchar_t ** outPath, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolder(@NativeType("nfdchar_t **") PointerBuffer outPath, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
        if (CHECKS) {
            check(outPath, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(defaultPath, true);
            var defaultPathEncoded = defaultPath == null ? NULL : stack.getPointerAddress();
            return $.PickFolder(memAddress(outPath), defaultPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_PickFolder_With ] ---

    /** {@code nfdresult_t NFD_PickFolder_With(size_t version, nfdchar_t ** outPath, nfdpickfolderu8args_t const * args)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolder_With(@NativeType("nfdchar_t **") PointerBuffer outPath, @NativeType("nfdpickfolderu8args_t const *") NFDPickFolderArgs args) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return $.PickFolder_With(NFD_INTERFACE_VERSION, memAddress(outPath), args.address());
    }

    // --- [ NFD_PickFolderMultiple ] ---

    /** {@code nfdresult_t NFD_PickFolderMultiple(nfdpathset_t const ** outPaths, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolderMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPaths, @Nullable @NativeType("nfdchar_t const *") ByteBuffer defaultPath) {
        if (CHECKS) {
            check(outPaths, 1);
            checkNT1Safe(defaultPath);
        }
        return $.PickFolderMultiple(memAddress(outPaths), memAddressSafe(defaultPath));
    }

    /** {@code nfdresult_t NFD_PickFolderMultiple(nfdpathset_t const ** outPaths, nfdchar_t const * defaultPath)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolderMultiple(@NativeType("nfdpathset_t const **") PointerBuffer outPaths, @Nullable @NativeType("nfdchar_t const *") CharSequence defaultPath) {
        if (CHECKS) {
            check(outPaths, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(defaultPath, true);
            var defaultPathEncoded = defaultPath == null ? NULL : stack.getPointerAddress();
            return $.PickFolderMultiple(memAddress(outPaths), defaultPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_PickFolderMultiple_With ] ---

    /** {@code nfdresult_t NFD_PickFolderMultiple_With(size_t version, nfdpathset_t const ** outPaths, nfdpickfolderu8args_t const * args)} */
    public static @NativeType("nfdresult_t") int NFD_PickFolderMultiple_With(@NativeType("nfdpathset_t const **") PointerBuffer outPaths, @NativeType("nfdpickfolderu8args_t const *") NFDPickFolderArgs args) {
        if (CHECKS) {
            check(outPaths, 1);
        }
        return $.PickFolderMultiple_With(NFD_INTERFACE_VERSION, memAddress(outPaths), args.address());
    }

    // --- [ NFD_GetError ] ---

    /** {@code char const * NFD_GetError(void)} */
    public static @Nullable @NativeType("char const *") String NFD_GetError() {
        var __result = $.GetError();
        return memUTF8Safe(__result);
    }

    // --- [ NFD_ClearError ] ---

    /** {@code void NFD_ClearError(void)} */
    public static void NFD_ClearError() {
        $.ClearError();
    }

    // --- [ NFD_PathSet_GetCount ] ---

    /** {@code nfdresult_t NFD_PathSet_GetCount(nfdpathset_t const * pathSet, nfdpathsetsize_t * count)} */
    public static @NativeType("nfdresult_t") int NFD_PathSet_GetCount(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetsize_t *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.PathSet_GetCount(pathSet, memAddress(count));
    }

    // --- [ NFD_PathSet_GetPath ] ---

    /** {@code nfdresult_t NFD_PathSet_GetPath(nfdpathset_t const * pathSet, nfdpathsetsize_t index, nfdchar_t ** outPath)} */
    public static @NativeType("nfdresult_t") int NFD_PathSet_GetPath(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetsize_t") int index, @NativeType("nfdchar_t **") PointerBuffer outPath) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return $.PathSet_GetPath(pathSet, index, memAddress(outPath));
    }

    // --- [ NFD_PathSet_FreePath ] ---

    /** {@code void NFD_PathSet_FreePath(nfdchar_t const * filePath)} */
    public static void NFD_PathSet_FreePath(@NativeType("nfdchar_t const *") ByteBuffer filePath) {
        if (CHECKS) {
            checkNT1(filePath);
        }
        $.PathSet_FreePath(memAddress(filePath));
    }

    /** {@code void NFD_PathSet_FreePath(nfdchar_t const * filePath)} */
    public static void NFD_PathSet_FreePath(@NativeType("nfdchar_t const *") long filePath) {
        $.PathSet_FreePath(filePath);
    }

    /** {@code void NFD_PathSet_FreePath(nfdchar_t const * filePath)} */
    public static void NFD_PathSet_FreePath(@NativeType("nfdchar_t const *") CharSequence filePath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filePath, true);
            var filePathEncoded = stack.getPointerAddress();
            $.PathSet_FreePath(filePathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ NFD_PathSet_GetEnum ] ---

    /** {@code nfdresult_t NFD_PathSet_GetEnum(nfdpathset_t const * pathSet, nfdpathsetenum_t * outEnumerator)} */
    public static @NativeType("nfdresult_t") int NFD_PathSet_GetEnum(@NativeType("nfdpathset_t const *") long pathSet, @NativeType("nfdpathsetenum_t *") NFDPathSetEnum outEnumerator) {
        return $.PathSet_GetEnum(pathSet, outEnumerator.address());
    }

    // --- [ NFD_PathSet_FreeEnum ] ---

    /** {@code void NFD_PathSet_FreeEnum(nfdpathsetenum_t * enumerator)} */
    public static void NFD_PathSet_FreeEnum(@NativeType("nfdpathsetenum_t *") NFDPathSetEnum enumerator) {
        $.PathSet_FreeEnum(enumerator.address());
    }

    // --- [ NFD_PathSet_EnumNext ] ---

    /** {@code nfdresult_t NFD_PathSet_EnumNext(nfdpathsetenum_t * enumerator, nfdchar_t ** outPath)} */
    public static @NativeType("nfdresult_t") int NFD_PathSet_EnumNext(@NativeType("nfdpathsetenum_t *") NFDPathSetEnum enumerator, @NativeType("nfdchar_t **") PointerBuffer outPath) {
        if (CHECKS) {
            check(outPath, 1);
        }
        return $.PathSet_EnumNext(enumerator.address(), memAddress(outPath));
    }

    // --- [ NFD_PathSet_Free ] ---

    /** {@code void NFD_PathSet_Free(nfdpathset_t const * pathSet)} */
    public static void NFD_PathSet_Free(@NativeType("nfdpathset_t const *") long pathSet) {
        $.PathSet_Free(pathSet);
    }

}