/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.renderdoc;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class RenderDoc {

    static final FFMConfig LIBRARY_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("RENDERDOC_")
    public interface Binding {
        @FFMBooleanInt boolean GetAPI(MemorySegment __functionAddress, @FFMUnsigned int version, @FFMPointer long outPointers);
        @FFMBooleanInt boolean SetCaptureOptionU32(MemorySegment __functionAddress, @FFMUnsigned int option, @FFMUnsigned int value);
        @FFMBooleanInt boolean SetCaptureOptionF32(MemorySegment __functionAddress, @FFMUnsigned int option, float value);
        int GetCaptureOptionU32(MemorySegment __functionAddress, @FFMUnsigned int option);
        float GetCaptureOptionF32(MemorySegment __functionAddress, @FFMUnsigned int option);
        void SetFocusToggleKeys(MemorySegment __functionAddress, @FFMNullable @FFMPointer long keys, int num);
        void SetCaptureKeys(MemorySegment __functionAddress, @FFMNullable @FFMPointer long keys, int num);
        int GetOverlayBits(MemorySegment __functionAddress);
        void MaskOverlayBits(MemorySegment __functionAddress, @FFMUnsigned int and, @FFMUnsigned int or);
        void RemoveHooks(MemorySegment __functionAddress);
        void UnloadCrashHandler(MemorySegment __functionAddress);
        void SetCaptureFilePathTemplate(MemorySegment __functionAddress, @FFMPointer long filetemplate);
        @FFMPointer long GetCaptureFilePathTemplate(MemorySegment __functionAddress);
        int GetNumCaptures(MemorySegment __functionAddress);
        @FFMBooleanInt boolean GetCapture(MemorySegment __functionAddress, @FFMUnsigned int index, @FFMNullable @FFMPointer long filename, @FFMNullable @FFMPointer long pathlength, @FFMNullable @FFMPointer long timestamp);
        void SetCaptureFileComments(MemorySegment __functionAddress, @FFMNullable @FFMPointer long file, @FFMPointer long comments);
        @FFMBooleanInt boolean IsTargetControlConnected(MemorySegment __functionAddress);
        int LaunchReplayUI(MemorySegment __functionAddress, @FFMUnsigned int connectTargetControl, @FFMNullable @FFMPointer long cmdline);
        void GetAPIVersion(MemorySegment __functionAddress, @FFMNullable @FFMPointer long major, @FFMNullable @FFMPointer long minor, @FFMNullable @FFMPointer long patch);
        @FFMBooleanInt boolean ShowReplayUI(MemorySegment __functionAddress);
        void SetActiveWindow(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long wndHandle);
        void TriggerCapture(MemorySegment __functionAddress);
        void TriggerMultiFrameCapture(MemorySegment __functionAddress, @FFMUnsigned int numFrames);
        void StartFrameCapture(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long wndHandle);
        @FFMBooleanInt boolean IsFrameCapturing(MemorySegment __functionAddress);
        @FFMBooleanInt boolean EndFrameCapture(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long wndHandle);
        @FFMBooleanInt boolean DiscardFrameCapture(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long wndHandle);
        void SetCaptureTitle(MemorySegment __functionAddress, @FFMPointer long title);
        int SetObjectAnnotation(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMPointer long object, @FFMPointer long key, @FFMUnsigned int valueType, @FFMUnsigned int valueVectorWidth, @FFMNullable @FFMPointer long value);
        int SetCommandAnnotation(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long queueOrCommandBuffer, @FFMPointer long key, @FFMUnsigned int valueType, @FFMUnsigned int valueVectorWidth, @FFMNullable @FFMPointer long value);
    }

    public static final long
        RENDERDOC_ShaderDebugMagicValue_truncated = 0x48656670EAB25520L,
        RENDERDOC_APIObjectAnnotationHelper       = 0xFBB3B337B664D0ADL;

    public static final int
        eRENDERDOC_API_Version_1_0_0 = 10000,
        eRENDERDOC_API_Version_1_0_1 = 10001,
        eRENDERDOC_API_Version_1_0_2 = 10002,
        eRENDERDOC_API_Version_1_1_0 = 10100,
        eRENDERDOC_API_Version_1_1_1 = 10101,
        eRENDERDOC_API_Version_1_1_2 = 10102,
        eRENDERDOC_API_Version_1_2_0 = 10200,
        eRENDERDOC_API_Version_1_3_0 = 10300,
        eRENDERDOC_API_Version_1_4_0 = 10400,
        eRENDERDOC_API_Version_1_4_1 = 10401,
        eRENDERDOC_API_Version_1_4_2 = 10402,
        eRENDERDOC_API_Version_1_5_0 = 10500,
        eRENDERDOC_API_Version_1_6_0 = 10600,
        eRENDERDOC_API_Version_1_7_0 = 10700;

    public static final int
        eRENDERDOC_Option_AllowVSync                       = 0,
        eRENDERDOC_Option_AllowFullscreen                  = 1,
        eRENDERDOC_Option_APIValidation                    = 2,
        eRENDERDOC_Option_DebugDeviceMode                  = 2,
        eRENDERDOC_Option_CaptureCallstacks                = 3,
        eRENDERDOC_Option_CaptureCallstacksOnlyDraws       = 4,
        eRENDERDOC_Option_CaptureCallstacksOnlyActions     = 4,
        eRENDERDOC_Option_DelayForDebugger                 = 5,
        eRENDERDOC_Option_VerifyBufferAccess               = 6,
        eRENDERDOC_Option_VerifyMapWrites                  = eRENDERDOC_Option_VerifyBufferAccess,
        eRENDERDOC_Option_HookIntoChildren                 = 7,
        eRENDERDOC_Option_RefAllResources                  = 8,
        eRENDERDOC_Option_SaveAllInitials                  = 9,
        eRENDERDOC_Option_CaptureAllCmdLists               = 10,
        eRENDERDOC_Option_DebugOutputMute                  = 11,
        eRENDERDOC_Option_AllowUnsupportedVendorExtensions = 12,
        eRENDERDOC_Option_SoftMemoryLimit                  = 13;

    public static final int
        eRENDERDOC_Key_0            = 0x30,
        eRENDERDOC_Key_1            = 0x31,
        eRENDERDOC_Key_2            = 0x32,
        eRENDERDOC_Key_3            = 0x33,
        eRENDERDOC_Key_4            = 0x34,
        eRENDERDOC_Key_5            = 0x35,
        eRENDERDOC_Key_6            = 0x36,
        eRENDERDOC_Key_7            = 0x37,
        eRENDERDOC_Key_8            = 0x38,
        eRENDERDOC_Key_9            = 0x39,
        eRENDERDOC_Key_A            = 0x41,
        eRENDERDOC_Key_B            = 0x42,
        eRENDERDOC_Key_C            = 0x43,
        eRENDERDOC_Key_D            = 0x44,
        eRENDERDOC_Key_E            = 0x45,
        eRENDERDOC_Key_F            = 0x46,
        eRENDERDOC_Key_G            = 0x47,
        eRENDERDOC_Key_H            = 0x48,
        eRENDERDOC_Key_I            = 0x49,
        eRENDERDOC_Key_J            = 0x4A,
        eRENDERDOC_Key_K            = 0x4B,
        eRENDERDOC_Key_L            = 0x4C,
        eRENDERDOC_Key_M            = 0x4D,
        eRENDERDOC_Key_N            = 0x4E,
        eRENDERDOC_Key_O            = 0x4F,
        eRENDERDOC_Key_P            = 0x50,
        eRENDERDOC_Key_Q            = 0x51,
        eRENDERDOC_Key_R            = 0x52,
        eRENDERDOC_Key_S            = 0x53,
        eRENDERDOC_Key_T            = 0x54,
        eRENDERDOC_Key_U            = 0x55,
        eRENDERDOC_Key_V            = 0x56,
        eRENDERDOC_Key_W            = 0x57,
        eRENDERDOC_Key_X            = 0x58,
        eRENDERDOC_Key_Y            = 0x59,
        eRENDERDOC_Key_Z            = 0x5A,
        eRENDERDOC_Key_NonPrintable = 0x100,
        eRENDERDOC_Key_Divide       = 0x101,
        eRENDERDOC_Key_Multiply     = 0x102,
        eRENDERDOC_Key_Subtract     = 0x103,
        eRENDERDOC_Key_Plus         = 0x104,
        eRENDERDOC_Key_F1           = 0x105,
        eRENDERDOC_Key_F2           = 0x106,
        eRENDERDOC_Key_F3           = 0x107,
        eRENDERDOC_Key_F4           = 0x108,
        eRENDERDOC_Key_F5           = 0x109,
        eRENDERDOC_Key_F6           = 0x10A,
        eRENDERDOC_Key_F7           = 0x10B,
        eRENDERDOC_Key_F8           = 0x10C,
        eRENDERDOC_Key_F9           = 0x10D,
        eRENDERDOC_Key_F10          = 0x10E,
        eRENDERDOC_Key_F11          = 0x10F,
        eRENDERDOC_Key_F12          = 0x110,
        eRENDERDOC_Key_Home         = 0x111,
        eRENDERDOC_Key_End          = 0x112,
        eRENDERDOC_Key_Insert       = 0x113,
        eRENDERDOC_Key_Delete       = 0x114,
        eRENDERDOC_Key_PageUp       = 0x115,
        eRENDERDOC_Key_PageDn       = 0x116,
        eRENDERDOC_Key_Backspace    = 0x117,
        eRENDERDOC_Key_Tab          = 0x118,
        eRENDERDOC_Key_PrtScrn      = 0x119,
        eRENDERDOC_Key_Pause        = 0x11A,
        eRENDERDOC_Key_Max          = 0x11B;

    public static final int
        eRENDERDOC_Overlay_Enabled     = 0x1,
        eRENDERDOC_Overlay_FrameRate   = 0x2,
        eRENDERDOC_Overlay_FrameNumber = 0x4,
        eRENDERDOC_Overlay_CaptureList = 0x8,
        eRENDERDOC_Overlay_Default     = eRENDERDOC_Overlay_Enabled | eRENDERDOC_Overlay_FrameRate | eRENDERDOC_Overlay_FrameNumber | eRENDERDOC_Overlay_CaptureList,
        eRENDERDOC_Overlay_All         = 0x7FFFFFF,
        eRENDERDOC_Overlay_None        = 0;

    public static final int
        eRENDERDOC_Empty         = 0,
        eRENDERDOC_Bool          = 1,
        eRENDERDOC_Int32         = 2,
        eRENDERDOC_UInt32        = 3,
        eRENDERDOC_Int64         = 4,
        eRENDERDOC_UInt64        = 5,
        eRENDERDOC_Float         = 6,
        eRENDERDOC_Double        = 7,
        eRENDERDOC_String        = 8,
        eRENDERDOC_APIObject     = 9,
        eRENDERDOC_AnnotationMax = 0x7FFFFFFF;

    protected RenderDoc() {
        throw new UnsupportedOperationException();
    }

    // --- [ RENDERDOC_GetAPI ] ---

    /** {@code int RENDERDOC_GetAPI(RENDERDOC_Version version, void ** outPointers, void * __functionAddress)} */
    private static int nRENDERDOC_GetAPI(int version, long outPointers, long __functionAddress) {
        return $.GetAPI(MemorySegment.ofAddress(__functionAddress), version, outPointers) ? 1 : 0;
    }

    /** {@code int RENDERDOC_GetAPI(RENDERDOC_Version version, void ** outPointers, void * __functionAddress)} */
    private static @NativeType("int") boolean RENDERDOC_GetAPI(@NativeType("RENDERDOC_Version") int version, @NativeType("void **") PointerBuffer outPointers, @NativeType("void *") long __functionAddress) {
        return nRENDERDOC_GetAPI(version, memAddress(outPointers), __functionAddress) != 0;
    }

    // --- [ RENDERDOC_SetCaptureOptionU32 ] ---

    /** {@code int RENDERDOC_SetCaptureOptionU32(RENDERDOC_CaptureOption option, uint32_t value)} */
    public static @NativeType("int") boolean RENDERDOC_SetCaptureOptionU32(@NativeType("RENDERDOC_CaptureOption") int option, @NativeType("uint32_t") int value) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureOptionU32());
        return $.SetCaptureOptionU32(__functionAddress, option, value);
    }

    // --- [ RENDERDOC_SetCaptureOptionF32 ] ---

    /** {@code int RENDERDOC_SetCaptureOptionF32(RENDERDOC_CaptureOption option, float value)} */
    public static @NativeType("int") boolean RENDERDOC_SetCaptureOptionF32(@NativeType("RENDERDOC_CaptureOption") int option, float value) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureOptionF32());
        return $.SetCaptureOptionF32(__functionAddress, option, value);
    }

    // --- [ RENDERDOC_GetCaptureOptionU32 ] ---

    /** {@code uint32_t RENDERDOC_GetCaptureOptionU32(RENDERDOC_CaptureOption option)} */
    public static @NativeType("uint32_t") int RENDERDOC_GetCaptureOptionU32(@NativeType("RENDERDOC_CaptureOption") int option) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetCaptureOptionU32());
        return $.GetCaptureOptionU32(__functionAddress, option);
    }

    // --- [ RENDERDOC_GetCaptureOptionF32 ] ---

    /** {@code float RENDERDOC_GetCaptureOptionF32(RENDERDOC_CaptureOption option)} */
    public static float RENDERDOC_GetCaptureOptionF32(@NativeType("RENDERDOC_CaptureOption") int option) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetCaptureOptionF32());
        return $.GetCaptureOptionF32(__functionAddress, option);
    }

    // --- [ RENDERDOC_SetFocusToggleKeys ] ---

    /** {@code void RENDERDOC_SetFocusToggleKeys(RENDERDOC_InputButton * keys, int num)} */
    public static void nRENDERDOC_SetFocusToggleKeys(long keys, int num) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetFocusToggleKeys());
        $.SetFocusToggleKeys(__functionAddress, keys, num);
    }

    /** {@code void RENDERDOC_SetFocusToggleKeys(RENDERDOC_InputButton * keys, int num)} */
    public static void RENDERDOC_SetFocusToggleKeys(@Nullable @NativeType("RENDERDOC_InputButton *") IntBuffer keys) {
        nRENDERDOC_SetFocusToggleKeys(memAddressSafe(keys), remainingSafe(keys));
    }

    // --- [ RENDERDOC_SetCaptureKeys ] ---

    /** {@code void RENDERDOC_SetCaptureKeys(RENDERDOC_InputButton * keys, int num)} */
    public static void nRENDERDOC_SetCaptureKeys(long keys, int num) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureKeys());
        $.SetCaptureKeys(__functionAddress, keys, num);
    }

    /** {@code void RENDERDOC_SetCaptureKeys(RENDERDOC_InputButton * keys, int num)} */
    public static void RENDERDOC_SetCaptureKeys(@Nullable @NativeType("RENDERDOC_InputButton *") IntBuffer keys) {
        nRENDERDOC_SetCaptureKeys(memAddressSafe(keys), remainingSafe(keys));
    }

    // --- [ RENDERDOC_GetOverlayBits ] ---

    /** {@code uint32_t RENDERDOC_GetOverlayBits(void)} */
    public static @NativeType("uint32_t") int RENDERDOC_GetOverlayBits() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetOverlayBits());
        return $.GetOverlayBits(__functionAddress);
    }

    // --- [ RENDERDOC_MaskOverlayBits ] ---

    /** {@code void RENDERDOC_MaskOverlayBits(uint32_t and, uint32_t or)} */
    public static void RENDERDOC_MaskOverlayBits(@NativeType("uint32_t") int and, @NativeType("uint32_t") int or) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.MaskOverlayBits());
        $.MaskOverlayBits(__functionAddress, and, or);
    }

    // --- [ RENDERDOC_RemoveHooks ] ---

    /** {@code void RENDERDOC_RemoveHooks(void)} */
    public static void RENDERDOC_RemoveHooks() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.RemoveHooks());
        $.RemoveHooks(__functionAddress);
    }

    // --- [ RENDERDOC_UnloadCrashHandler ] ---

    /** {@code void RENDERDOC_UnloadCrashHandler(void)} */
    public static void RENDERDOC_UnloadCrashHandler() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.UnloadCrashHandler());
        $.UnloadCrashHandler(__functionAddress);
    }

    // --- [ RENDERDOC_SetCaptureFilePathTemplate ] ---

    /** {@code void RENDERDOC_SetCaptureFilePathTemplate(char const * filetemplate)} */
    public static void nRENDERDOC_SetCaptureFilePathTemplate(long filetemplate) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureFilePathTemplate());
        $.SetCaptureFilePathTemplate(__functionAddress, filetemplate);
    }

    /** {@code void RENDERDOC_SetCaptureFilePathTemplate(char const * filetemplate)} */
    public static void RENDERDOC_SetCaptureFilePathTemplate(@NativeType("char const *") ByteBuffer filetemplate) {
        if (CHECKS) {
            checkNT1(filetemplate);
        }
        nRENDERDOC_SetCaptureFilePathTemplate(memAddress(filetemplate));
    }

    /** {@code void RENDERDOC_SetCaptureFilePathTemplate(char const * filetemplate)} */
    public static void RENDERDOC_SetCaptureFilePathTemplate(@NativeType("char const *") CharSequence filetemplate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filetemplate, true);
            var filetemplateEncoded = stack.getPointerAddress();
            nRENDERDOC_SetCaptureFilePathTemplate(filetemplateEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ RENDERDOC_GetCaptureFilePathTemplate ] ---

    /** {@code char const * RENDERDOC_GetCaptureFilePathTemplate(void)} */
    public static long nRENDERDOC_GetCaptureFilePathTemplate() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetCaptureFilePathTemplate());
        return $.GetCaptureFilePathTemplate(__functionAddress);
    }

    /** {@code char const * RENDERDOC_GetCaptureFilePathTemplate(void)} */
    public static @Nullable @NativeType("char const *") String RENDERDOC_GetCaptureFilePathTemplate() {
        var __result = nRENDERDOC_GetCaptureFilePathTemplate();
        return memUTF8Safe(__result);
    }

    // --- [ RENDERDOC_GetNumCaptures ] ---

    /** {@code uint32_t RENDERDOC_GetNumCaptures(void)} */
    public static @NativeType("uint32_t") int RENDERDOC_GetNumCaptures() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetNumCaptures());
        return $.GetNumCaptures(__functionAddress);
    }

    // --- [ RENDERDOC_GetCapture ] ---

    /** {@code uint32_t RENDERDOC_GetCapture(uint32_t index, char * filename, uint32_t * pathlength, uint64_t * timestamp)} */
    public static int nRENDERDOC_GetCapture(int index, long filename, long pathlength, long timestamp) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetCapture());
        return $.GetCapture(__functionAddress, index, filename, pathlength, timestamp) ? 1 : 0;
    }

    /** {@code uint32_t RENDERDOC_GetCapture(uint32_t index, char * filename, uint32_t * pathlength, uint64_t * timestamp)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_GetCapture(@NativeType("uint32_t") int index, @Nullable @NativeType("char *") ByteBuffer filename, @Nullable @NativeType("uint32_t *") IntBuffer pathlength, @Nullable @NativeType("uint64_t *") LongBuffer timestamp) {
        if (CHECKS) {
            checkSafe(pathlength, 1);
            checkSafe(timestamp, 1);
        }
        return nRENDERDOC_GetCapture(index, memAddressSafe(filename), memAddressSafe(pathlength), memAddressSafe(timestamp)) != 0;
    }

    // --- [ RENDERDOC_SetCaptureFileComments ] ---

    /** {@code void RENDERDOC_SetCaptureFileComments(char const * file, char const * comments)} */
    public static void nRENDERDOC_SetCaptureFileComments(long file, long comments) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureFileComments());
        $.SetCaptureFileComments(__functionAddress, file, comments);
    }

    /** {@code void RENDERDOC_SetCaptureFileComments(char const * file, char const * comments)} */
    public static void RENDERDOC_SetCaptureFileComments(@Nullable @NativeType("char const *") ByteBuffer file, @NativeType("char const *") ByteBuffer comments) {
        if (CHECKS) {
            checkNT1Safe(file);
            checkNT1(comments);
        }
        nRENDERDOC_SetCaptureFileComments(memAddressSafe(file), memAddress(comments));
    }

    /** {@code void RENDERDOC_SetCaptureFileComments(char const * file, char const * comments)} */
    public static void RENDERDOC_SetCaptureFileComments(@Nullable @NativeType("char const *") CharSequence file, @NativeType("char const *") CharSequence comments) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(file, true);
            var fileEncoded = file == null ? NULL : stack.getPointerAddress();
            stack.nUTF8(comments, true);
            var commentsEncoded = stack.getPointerAddress();
            nRENDERDOC_SetCaptureFileComments(fileEncoded, commentsEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ RENDERDOC_IsTargetControlConnected ] ---

    /** {@code uint32_t RENDERDOC_IsTargetControlConnected(void)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_IsTargetControlConnected() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.IsTargetControlConnected());
        return $.IsTargetControlConnected(__functionAddress);
    }

    // --- [ RENDERDOC_LaunchReplayUI ] ---

    /** {@code uint32_t RENDERDOC_LaunchReplayUI(uint32_t connectTargetControl, char const * cmdline)} */
    public static int nRENDERDOC_LaunchReplayUI(int connectTargetControl, long cmdline) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.LaunchReplayUI());
        return $.LaunchReplayUI(__functionAddress, connectTargetControl, cmdline);
    }

    /** {@code uint32_t RENDERDOC_LaunchReplayUI(uint32_t connectTargetControl, char const * cmdline)} */
    public static @NativeType("uint32_t") int RENDERDOC_LaunchReplayUI(@NativeType("uint32_t") int connectTargetControl, @Nullable @NativeType("char const *") ByteBuffer cmdline) {
        if (CHECKS) {
            checkNT1Safe(cmdline);
        }
        return nRENDERDOC_LaunchReplayUI(connectTargetControl, memAddressSafe(cmdline));
    }

    /** {@code uint32_t RENDERDOC_LaunchReplayUI(uint32_t connectTargetControl, char const * cmdline)} */
    public static @NativeType("uint32_t") int RENDERDOC_LaunchReplayUI(@NativeType("uint32_t") int connectTargetControl, @Nullable @NativeType("char const *") CharSequence cmdline) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(cmdline, true);
            var cmdlineEncoded = cmdline == null ? NULL : stack.getPointerAddress();
            return nRENDERDOC_LaunchReplayUI(connectTargetControl, cmdlineEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ RENDERDOC_GetAPIVersion ] ---

    /** {@code void RENDERDOC_GetAPIVersion(int * major, int * minor, int * patch)} */
    public static void nRENDERDOC_GetAPIVersion(long major, long minor, long patch) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.GetAPIVersion());
        $.GetAPIVersion(__functionAddress, major, minor, patch);
    }

    /** {@code void RENDERDOC_GetAPIVersion(int * major, int * minor, int * patch)} */
    public static void RENDERDOC_GetAPIVersion(@Nullable @NativeType("int *") IntBuffer major, @Nullable @NativeType("int *") IntBuffer minor, @Nullable @NativeType("int *") IntBuffer patch) {
        if (CHECKS) {
            checkSafe(major, 1);
            checkSafe(minor, 1);
            checkSafe(patch, 1);
        }
        nRENDERDOC_GetAPIVersion(memAddressSafe(major), memAddressSafe(minor), memAddressSafe(patch));
    }

    // --- [ RENDERDOC_ShowReplayUI ] ---

    /** {@code uint32_t RENDERDOC_ShowReplayUI(void)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_ShowReplayUI() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.ShowReplayUI());
        return $.ShowReplayUI(__functionAddress);
    }

    // --- [ RENDERDOC_SetActiveWindow ] ---

    /** {@code void RENDERDOC_SetActiveWindow(RENDERDOC_DevicePointer device, RENDERDOC_WindowHandle wndHandle)} */
    public static void RENDERDOC_SetActiveWindow(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("RENDERDOC_WindowHandle") long wndHandle) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetActiveWindow());
        $.SetActiveWindow(__functionAddress, device, wndHandle);
    }

    // --- [ RENDERDOC_TriggerCapture ] ---

    /** {@code void RENDERDOC_TriggerCapture(void)} */
    public static void RENDERDOC_TriggerCapture() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.TriggerCapture());
        $.TriggerCapture(__functionAddress);
    }

    // --- [ RENDERDOC_TriggerMultiFrameCapture ] ---

    /** {@code void RENDERDOC_TriggerMultiFrameCapture(uint32_t numFrames)} */
    public static void RENDERDOC_TriggerMultiFrameCapture(@NativeType("uint32_t") int numFrames) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.TriggerMultiFrameCapture());
        $.TriggerMultiFrameCapture(__functionAddress, numFrames);
    }

    // --- [ RENDERDOC_StartFrameCapture ] ---

    /** {@code void RENDERDOC_StartFrameCapture(RENDERDOC_DevicePointer device, RENDERDOC_WindowHandle wndHandle)} */
    public static void RENDERDOC_StartFrameCapture(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("RENDERDOC_WindowHandle") long wndHandle) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.StartFrameCapture());
        $.StartFrameCapture(__functionAddress, device, wndHandle);
    }

    // --- [ RENDERDOC_IsFrameCapturing ] ---

    /** {@code uint32_t RENDERDOC_IsFrameCapturing(void)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_IsFrameCapturing() {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.IsFrameCapturing());
        return $.IsFrameCapturing(__functionAddress);
    }

    // --- [ RENDERDOC_EndFrameCapture ] ---

    /** {@code uint32_t RENDERDOC_EndFrameCapture(RENDERDOC_DevicePointer device, RENDERDOC_WindowHandle wndHandle)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_EndFrameCapture(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("RENDERDOC_WindowHandle") long wndHandle) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.EndFrameCapture());
        return $.EndFrameCapture(__functionAddress, device, wndHandle);
    }

    // --- [ RENDERDOC_DiscardFrameCapture ] ---

    /** {@code uint32_t RENDERDOC_DiscardFrameCapture(RENDERDOC_DevicePointer device, RENDERDOC_WindowHandle wndHandle)} */
    public static @NativeType("uint32_t") boolean RENDERDOC_DiscardFrameCapture(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("RENDERDOC_WindowHandle") long wndHandle) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.DiscardFrameCapture());
        return $.DiscardFrameCapture(__functionAddress, device, wndHandle);
    }

    // --- [ RENDERDOC_SetCaptureTitle ] ---

    /** {@code void RENDERDOC_SetCaptureTitle(char const * title)} */
    public static void nRENDERDOC_SetCaptureTitle(long title) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCaptureTitle());
        $.SetCaptureTitle(__functionAddress, title);
    }

    /** {@code void RENDERDOC_SetCaptureTitle(char const * title)} */
    public static void RENDERDOC_SetCaptureTitle(@NativeType("char const *") ByteBuffer title) {
        if (CHECKS) {
            checkNT1(title);
        }
        nRENDERDOC_SetCaptureTitle(memAddress(title));
    }

    /** {@code void RENDERDOC_SetCaptureTitle(char const * title)} */
    public static void RENDERDOC_SetCaptureTitle(@NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            nRENDERDOC_SetCaptureTitle(titleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ RENDERDOC_SetObjectAnnotation ] ---

    /** {@code uint32_t RENDERDOC_SetObjectAnnotation(RENDERDOC_DevicePointer device, void * object, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static int nRENDERDOC_SetObjectAnnotation(long device, long object, long key, int valueType, int valueVectorWidth, long value) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetObjectAnnotation());
        return $.SetObjectAnnotation(__functionAddress, device, object, key, valueType, valueVectorWidth, value);
    }

    /** {@code uint32_t RENDERDOC_SetObjectAnnotation(RENDERDOC_DevicePointer device, void * object, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static @NativeType("uint32_t") int RENDERDOC_SetObjectAnnotation(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("void *") long object, @NativeType("char const *") ByteBuffer key, @NativeType("RENDERDOC_AnnotationType") int valueType, @NativeType("uint32_t") int valueVectorWidth, @Nullable @NativeType("RENDERDOC_AnnotationValue const *") RENDERDOC_AnnotationValue value) {
        if (CHECKS) {
            checkNT1(key);
        }
        return nRENDERDOC_SetObjectAnnotation(device, object, memAddress(key), valueType, valueVectorWidth, memAddressSafe(value));
    }

    /** {@code uint32_t RENDERDOC_SetObjectAnnotation(RENDERDOC_DevicePointer device, void * object, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static @NativeType("uint32_t") int RENDERDOC_SetObjectAnnotation(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("void *") long object, @NativeType("char const *") CharSequence key, @NativeType("RENDERDOC_AnnotationType") int valueType, @NativeType("uint32_t") int valueVectorWidth, @Nullable @NativeType("RENDERDOC_AnnotationValue const *") RENDERDOC_AnnotationValue value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return nRENDERDOC_SetObjectAnnotation(device, object, keyEncoded, valueType, valueVectorWidth, memAddressSafe(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ RENDERDOC_SetCommandAnnotation ] ---

    /** {@code uint32_t RENDERDOC_SetCommandAnnotation(RENDERDOC_DevicePointer device, void * queueOrCommandBuffer, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static int nRENDERDOC_SetCommandAnnotation(long device, long queueOrCommandBuffer, long key, int valueType, int valueVectorWidth, long value) {
        var __functionAddress = MemorySegment.ofAddress(RENDERDOC.SetCommandAnnotation());
        return $.SetCommandAnnotation(__functionAddress, device, queueOrCommandBuffer, key, valueType, valueVectorWidth, value);
    }

    /** {@code uint32_t RENDERDOC_SetCommandAnnotation(RENDERDOC_DevicePointer device, void * queueOrCommandBuffer, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static @NativeType("uint32_t") int RENDERDOC_SetCommandAnnotation(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("void *") long queueOrCommandBuffer, @NativeType("char const *") ByteBuffer key, @NativeType("RENDERDOC_AnnotationType") int valueType, @NativeType("uint32_t") int valueVectorWidth, @Nullable @NativeType("RENDERDOC_AnnotationValue const *") RENDERDOC_AnnotationValue value) {
        if (CHECKS) {
            checkNT1(key);
        }
        return nRENDERDOC_SetCommandAnnotation(device, queueOrCommandBuffer, memAddress(key), valueType, valueVectorWidth, memAddressSafe(value));
    }

    /** {@code uint32_t RENDERDOC_SetCommandAnnotation(RENDERDOC_DevicePointer device, void * queueOrCommandBuffer, char const * key, RENDERDOC_AnnotationType valueType, uint32_t valueVectorWidth, RENDERDOC_AnnotationValue const * value)} */
    public static @NativeType("uint32_t") int RENDERDOC_SetCommandAnnotation(@NativeType("RENDERDOC_DevicePointer") long device, @NativeType("void *") long queueOrCommandBuffer, @NativeType("char const *") CharSequence key, @NativeType("RENDERDOC_AnnotationType") int valueType, @NativeType("uint32_t") int valueVectorWidth, @Nullable @NativeType("RENDERDOC_AnnotationValue const *") RENDERDOC_AnnotationValue value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return nRENDERDOC_SetCommandAnnotation(device, queueOrCommandBuffer, keyEncoded, valueType, valueVectorWidth, memAddressSafe(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    private static final RENDERDOC_API_1_7_0 RENDERDOC = RENDERDOC_API_1_7_0.create();

    public static RENDERDOC_API_1_7_0 getAPI() {
        return RENDERDOC;
    }

    /**
     * Loads the RenderDoc API pointers into the {@link RENDERDOC_API_1_7_0} struct returned by {@link #getAPI() getAPI}.
     *
     * <p>This method does not allocate resources that must be freed and may be called multiple times if necessary.</p>
     *
     * @throws IllegalStateException if the RenderDoc debugger is not attached to the process.
     */
    public static void create() {
        var libraryName = Configuration.RENDERDOC_LIBRARY_NAME.get(System.mapLibraryName("renderdoc"));

        var module = switch (Platform.get()) {
            case FREEBSD -> org.lwjgl.system.freebsd.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.freebsd.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.freebsd.DynamicLinkLoader.RTLD_NOLOAD
            );
            case LINUX -> org.lwjgl.system.linux.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.linux.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.linux.DynamicLinkLoader.RTLD_NOLOAD
            );
            case MACOSX -> org.lwjgl.system.macosx.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.macosx.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.macosx.DynamicLinkLoader.RTLD_NOLOAD
            );
            case WINDOWS -> org.lwjgl.system.windows.Kernel32.GetModuleHandle(null, libraryName);
        };

        if (module == NULL) {
            throw new IllegalStateException("Failed to load " + libraryName + ". Please make sure that RenderDoc is attached to the process.");
        }

        var GetAPI = switch (Platform.get()) {
            case FREEBSD -> org.lwjgl.system.freebsd.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case LINUX   -> org.lwjgl.system.linux.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case MACOSX  -> org.lwjgl.system.macosx.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case WINDOWS -> org.lwjgl.system.windows.Kernel32.GetProcAddress(null, module, "RENDERDOC_GetAPI");
        };

        if (GetAPI == NULL) {
            throw new IllegalStateException("Failed to retrieve the RENDERDOC_GetAPI function from " + libraryName + ".");
        }

        try (var stack = MemoryStack.stackPush()) {
            var pp = stack.callocPointer(1);

            if (!RENDERDOC_GetAPI(eRENDERDOC_API_Version_1_7_0, pp, GetAPI)) {
                throw new IllegalStateException("The RENDERDOC_GetAPI function failed.");
            }

            memCopy(pp.get(0), RENDERDOC.address(), RENDERDOC_API_1_7_0.SIZEOF);
        }
    }

}