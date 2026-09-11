/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.tinyfd;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class TinyFileDialogs {

    private static final SharedLibrary TINYFD = Library.loadNative(TinyFileDialogs.class, "org.lwjgl.tinyfd", Configuration.TINYFD_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_tinyfd")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(TINYFD, MethodHandles.lookup());

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("tinyfd_")
    public interface Binding {
        @FFMPointer long getGlobalChar(@FFMPointer long aCharVariableName);
        int getGlobalInt(@FFMPointer long aIntVariableName);
        int setGlobalInt(@FFMPointer long aIntVariableName, int aValue);
        void beep();
        int notifyPopup(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aMessage, @FFMPointer long aIconType);
        int messageBox(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aMessage, @FFMPointer long aDialogType, @FFMPointer long aIconType, int aDefaultButton);
        @FFMPointer long inputBox(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aMessage, @FFMNullable @FFMPointer long aDefaultInput);
        @FFMPointer long saveFileDialog(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aDefaultPathAndOrFile, int aNumOfFilterPatterns, @FFMNullable @FFMPointer long aFilterPatterns, @FFMNullable @FFMPointer long aSingleFilterDescription);
        @FFMPointer long openFileDialog(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aDefaultPathAndOrFile, int aNumOfFilterPatterns, @FFMNullable @FFMPointer long aFilterPatterns, @FFMNullable @FFMPointer long aSingleFilterDescription, @FFMBooleanInt boolean aAllowMultipleSelects);
        @FFMPointer long selectFolderDialog(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aDefaultPath);
        @FFMPointer long colorChooser(@FFMNullable @FFMPointer long aTitle, @FFMNullable @FFMPointer long aDefaultHexRGB, @FFMNullable @FFMPointer long aDefaultRGB, @FFMPointer long aoResultRGB);
    }

    /** Returns the tinyfd {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return TINYFD;
    }

    public static final String
        tinyfd_version            = "tinyfd_version",
        tinyfd_needs              = "tinyfd_needs",
        tinyfd_response           = "tinyfd_response",
        tinyfd_verbose            = "tinyfd_verbose",
        tinyfd_silent             = "tinyfd_silent",
        tinyfd_allowCursesDialogs = "tinyfd_allowCursesDialogs",
        tinyfd_forceConsole       = "tinyfd_forceConsole",
        tinyfd_winUtf8            = "tinyfd_winUtf8";

    static {
        if (Platform.get() == Platform.WINDOWS) {
            tinyfd_setGlobalInt("tinyfd_winUtf8", 1);
        }
    }

    protected TinyFileDialogs() {
        throw new UnsupportedOperationException();
    }

    // --- [ tinyfd_getGlobalChar ] ---

    /** {@code char const * tinyfd_getGlobalChar(char const * aCharVariableName)} */
    public static @Nullable @NativeType("char const *") String tinyfd_getGlobalChar(@NativeType("char const *") ByteBuffer aCharVariableName) {
        if (CHECKS) {
            checkNT1(aCharVariableName);
        }
        var __result = $.getGlobalChar(memAddress(aCharVariableName));
        return memASCIISafe(__result);
    }

    /** {@code char const * tinyfd_getGlobalChar(char const * aCharVariableName)} */
    public static @Nullable @NativeType("char const *") String tinyfd_getGlobalChar(@NativeType("char const *") CharSequence aCharVariableName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(aCharVariableName, true);
            var aCharVariableNameEncoded = stack.getPointerAddress();
            var __result = $.getGlobalChar(aCharVariableNameEncoded);
            return memASCIISafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_getGlobalInt ] ---

    /** {@code int tinyfd_getGlobalInt(char const * aIntVariableName)} */
    public static int tinyfd_getGlobalInt(@NativeType("char const *") ByteBuffer aIntVariableName) {
        if (CHECKS) {
            checkNT1(aIntVariableName);
        }
        return $.getGlobalInt(memAddress(aIntVariableName));
    }

    /** {@code int tinyfd_getGlobalInt(char const * aIntVariableName)} */
    public static int tinyfd_getGlobalInt(@NativeType("char const *") CharSequence aIntVariableName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(aIntVariableName, true);
            var aIntVariableNameEncoded = stack.getPointerAddress();
            return $.getGlobalInt(aIntVariableNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_setGlobalInt ] ---

    /** {@code int tinyfd_setGlobalInt(char const * aIntVariableName, int aValue)} */
    public static int tinyfd_setGlobalInt(@NativeType("char const *") ByteBuffer aIntVariableName, int aValue) {
        if (CHECKS) {
            checkNT1(aIntVariableName);
        }
        return $.setGlobalInt(memAddress(aIntVariableName), aValue);
    }

    /** {@code int tinyfd_setGlobalInt(char const * aIntVariableName, int aValue)} */
    public static int tinyfd_setGlobalInt(@NativeType("char const *") CharSequence aIntVariableName, int aValue) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(aIntVariableName, true);
            var aIntVariableNameEncoded = stack.getPointerAddress();
            return $.setGlobalInt(aIntVariableNameEncoded, aValue);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_beep ] ---

    /** {@code void tinyfd_beep(void)} */
    public static void tinyfd_beep() {
        $.beep();
    }

    // --- [ tinyfd_notifyPopup ] ---

    /** {@code int tinyfd_notifyPopup(char const * aTitle, char const * aMessage, char const * aIconType)} */
    public static int tinyfd_notifyPopup(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aMessage, @NativeType("char const *") ByteBuffer aIconType) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aMessage);
            checkNT1(aIconType);
        }
        return $.notifyPopup(memAddressSafe(aTitle), memAddressSafe(aMessage), memAddress(aIconType));
    }

    /** {@code int tinyfd_notifyPopup(char const * aTitle, char const * aMessage, char const * aIconType)} */
    public static int tinyfd_notifyPopup(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aMessage, @NativeType("char const *") CharSequence aIconType) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aMessage, true);
            var aMessageEncoded = aMessage == null ? NULL : stack.getPointerAddress();
            stack.nASCII(aIconType, true);
            var aIconTypeEncoded = stack.getPointerAddress();
            return $.notifyPopup(aTitleEncoded, aMessageEncoded, aIconTypeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_messageBox ] ---

    /** {@code int tinyfd_messageBox(char const * aTitle, char const * aMessage, char const * aDialogType, char const * aIconType, int aDefaultButton)} */
    public static int tinyfd_messageBox(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aMessage, @NativeType("char const *") ByteBuffer aDialogType, @NativeType("char const *") ByteBuffer aIconType, int aDefaultButton) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aMessage);
            checkNT1(aDialogType);
            checkNT1(aIconType);
        }
        return $.messageBox(memAddressSafe(aTitle), memAddressSafe(aMessage), memAddress(aDialogType), memAddress(aIconType), aDefaultButton);
    }

    /** {@code int tinyfd_messageBox(char const * aTitle, char const * aMessage, char const * aDialogType, char const * aIconType, int aDefaultButton)} */
    public static int tinyfd_messageBox(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aMessage, @NativeType("char const *") CharSequence aDialogType, @NativeType("char const *") CharSequence aIconType, int aDefaultButton) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aMessage, true);
            var aMessageEncoded = aMessage == null ? NULL : stack.getPointerAddress();
            stack.nASCII(aDialogType, true);
            var aDialogTypeEncoded = stack.getPointerAddress();
            stack.nASCII(aIconType, true);
            var aIconTypeEncoded = stack.getPointerAddress();
            return $.messageBox(aTitleEncoded, aMessageEncoded, aDialogTypeEncoded, aIconTypeEncoded, aDefaultButton);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_inputBox ] ---

    /** {@code char const * tinyfd_inputBox(char const * aTitle, char const * aMessage, char const * aDefaultInput)} */
    public static @Nullable @NativeType("char const *") String tinyfd_inputBox(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aMessage, @Nullable @NativeType("char const *") ByteBuffer aDefaultInput) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aMessage);
            checkNT1Safe(aDefaultInput);
        }
        var __result = $.inputBox(memAddressSafe(aTitle), memAddressSafe(aMessage), memAddressSafe(aDefaultInput));
        return memUTF8Safe(__result);
    }

    /** {@code char const * tinyfd_inputBox(char const * aTitle, char const * aMessage, char const * aDefaultInput)} */
    public static @Nullable @NativeType("char const *") String tinyfd_inputBox(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aMessage, @Nullable @NativeType("char const *") CharSequence aDefaultInput) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aMessage, true);
            var aMessageEncoded = aMessage == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aDefaultInput, true);
            var aDefaultInputEncoded = aDefaultInput == null ? NULL : stack.getPointerAddress();
            var __result = $.inputBox(aTitleEncoded, aMessageEncoded, aDefaultInputEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_saveFileDialog ] ---

    /** {@code char const * tinyfd_saveFileDialog(char const * aTitle, char const * aDefaultPathAndOrFile, int aNumOfFilterPatterns, char const * const * aFilterPatterns, char const * aSingleFilterDescription)} */
    public static @Nullable @NativeType("char const *") String tinyfd_saveFileDialog(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aDefaultPathAndOrFile, @Nullable @NativeType("char const * const *") PointerBuffer aFilterPatterns, @Nullable @NativeType("char const *") ByteBuffer aSingleFilterDescription) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aDefaultPathAndOrFile);
            checkNT1Safe(aSingleFilterDescription);
        }
        var __result = $.saveFileDialog(memAddressSafe(aTitle), memAddressSafe(aDefaultPathAndOrFile), remainingSafe(aFilterPatterns), memAddressSafe(aFilterPatterns), memAddressSafe(aSingleFilterDescription));
        return memUTF8Safe(__result);
    }

    /** {@code char const * tinyfd_saveFileDialog(char const * aTitle, char const * aDefaultPathAndOrFile, int aNumOfFilterPatterns, char const * const * aFilterPatterns, char const * aSingleFilterDescription)} */
    public static @Nullable @NativeType("char const *") String tinyfd_saveFileDialog(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aDefaultPathAndOrFile, @Nullable @NativeType("char const * const *") PointerBuffer aFilterPatterns, @Nullable @NativeType("char const *") CharSequence aSingleFilterDescription) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aDefaultPathAndOrFile, true);
            var aDefaultPathAndOrFileEncoded = aDefaultPathAndOrFile == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aSingleFilterDescription, true);
            var aSingleFilterDescriptionEncoded = aSingleFilterDescription == null ? NULL : stack.getPointerAddress();
            var __result = $.saveFileDialog(aTitleEncoded, aDefaultPathAndOrFileEncoded, remainingSafe(aFilterPatterns), memAddressSafe(aFilterPatterns), aSingleFilterDescriptionEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_openFileDialog ] ---

    /** {@code char const * tinyfd_openFileDialog(char const * aTitle, char const * aDefaultPathAndOrFile, int aNumOfFilterPatterns, char const * const * aFilterPatterns, char const * aSingleFilterDescription, int aAllowMultipleSelects)} */
    public static @Nullable @NativeType("char const *") String tinyfd_openFileDialog(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aDefaultPathAndOrFile, @Nullable @NativeType("char const * const *") PointerBuffer aFilterPatterns, @Nullable @NativeType("char const *") ByteBuffer aSingleFilterDescription, @NativeType("int") boolean aAllowMultipleSelects) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aDefaultPathAndOrFile);
            checkNT1Safe(aSingleFilterDescription);
        }
        var __result = $.openFileDialog(memAddressSafe(aTitle), memAddressSafe(aDefaultPathAndOrFile), remainingSafe(aFilterPatterns), memAddressSafe(aFilterPatterns), memAddressSafe(aSingleFilterDescription), aAllowMultipleSelects);
        return memUTF8Safe(__result);
    }

    /** {@code char const * tinyfd_openFileDialog(char const * aTitle, char const * aDefaultPathAndOrFile, int aNumOfFilterPatterns, char const * const * aFilterPatterns, char const * aSingleFilterDescription, int aAllowMultipleSelects)} */
    public static @Nullable @NativeType("char const *") String tinyfd_openFileDialog(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aDefaultPathAndOrFile, @Nullable @NativeType("char const * const *") PointerBuffer aFilterPatterns, @Nullable @NativeType("char const *") CharSequence aSingleFilterDescription, @NativeType("int") boolean aAllowMultipleSelects) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aDefaultPathAndOrFile, true);
            var aDefaultPathAndOrFileEncoded = aDefaultPathAndOrFile == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aSingleFilterDescription, true);
            var aSingleFilterDescriptionEncoded = aSingleFilterDescription == null ? NULL : stack.getPointerAddress();
            var __result = $.openFileDialog(aTitleEncoded, aDefaultPathAndOrFileEncoded, remainingSafe(aFilterPatterns), memAddressSafe(aFilterPatterns), aSingleFilterDescriptionEncoded, aAllowMultipleSelects);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_selectFolderDialog ] ---

    /** {@code char const * tinyfd_selectFolderDialog(char const * aTitle, char const * aDefaultPath)} */
    public static @Nullable @NativeType("char const *") String tinyfd_selectFolderDialog(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aDefaultPath) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aDefaultPath);
        }
        var __result = $.selectFolderDialog(memAddressSafe(aTitle), memAddressSafe(aDefaultPath));
        return memUTF8Safe(__result);
    }

    /** {@code char const * tinyfd_selectFolderDialog(char const * aTitle, char const * aDefaultPath)} */
    public static @Nullable @NativeType("char const *") String tinyfd_selectFolderDialog(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aDefaultPath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(aDefaultPath, true);
            var aDefaultPathEncoded = aDefaultPath == null ? NULL : stack.getPointerAddress();
            var __result = $.selectFolderDialog(aTitleEncoded, aDefaultPathEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ tinyfd_colorChooser ] ---

    /** {@code char const * tinyfd_colorChooser(char const * aTitle, char const * aDefaultHexRGB, unsigned char * aDefaultRGB, unsigned char * aoResultRGB)} */
    public static @Nullable @NativeType("char const *") String tinyfd_colorChooser(@Nullable @NativeType("char const *") ByteBuffer aTitle, @Nullable @NativeType("char const *") ByteBuffer aDefaultHexRGB, @Nullable @NativeType("unsigned char *") ByteBuffer aDefaultRGB, @NativeType("unsigned char *") ByteBuffer aoResultRGB) {
        if (CHECKS) {
            checkNT1Safe(aTitle);
            checkNT1Safe(aDefaultHexRGB);
            checkSafe(aDefaultRGB, 3);
            check(aoResultRGB, 3);
        }
        var __result = $.colorChooser(memAddressSafe(aTitle), memAddressSafe(aDefaultHexRGB), memAddressSafe(aDefaultRGB), memAddress(aoResultRGB));
        return memUTF8Safe(__result);
    }

    /** {@code char const * tinyfd_colorChooser(char const * aTitle, char const * aDefaultHexRGB, unsigned char * aDefaultRGB, unsigned char * aoResultRGB)} */
    public static @Nullable @NativeType("char const *") String tinyfd_colorChooser(@Nullable @NativeType("char const *") CharSequence aTitle, @Nullable @NativeType("char const *") CharSequence aDefaultHexRGB, @Nullable @NativeType("unsigned char *") ByteBuffer aDefaultRGB, @NativeType("unsigned char *") ByteBuffer aoResultRGB) {
        if (CHECKS) {
            checkSafe(aDefaultRGB, 3);
            check(aoResultRGB, 3);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(aTitle, true);
            var aTitleEncoded = aTitle == null ? NULL : stack.getPointerAddress();
            stack.nASCIISafe(aDefaultHexRGB, true);
            var aDefaultHexRGBEncoded = aDefaultHexRGB == null ? NULL : stack.getPointerAddress();
            var __result = $.colorChooser(aTitleEncoded, aDefaultHexRGBEncoded, memAddressSafe(aDefaultRGB), memAddress(aoResultRGB));
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}