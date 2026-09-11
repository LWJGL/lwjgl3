/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.yoga;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Yoga {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary YOGA = Library.loadNative(Yoga.class, "org.lwjgl.yoga", Configuration.YOGA_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_yoga")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(YOGA, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("YG")
    public interface Binding {
        @FFMPointer long ConfigNew();
        void ConfigFree(@FFMPointer long config);
        @FFMPointer long ConfigGetDefault();
        void ConfigSetUseWebDefaults(@FFMPointer long config, boolean enabled);
        boolean ConfigGetUseWebDefaults(@FFMPointer long config);
        void ConfigSetPointScaleFactor(@FFMPointer long config, float pixelsInPoint);
        float ConfigGetPointScaleFactor(@FFMPointer long config);
        void ConfigSetErrata(@FFMPointer long config, @FFMUnsigned int errata);
        int ConfigGetErrata(@FFMPointer long config);
        void ConfigSetLogger(@FFMPointer long config, @FFMNullable @FFMPointer long logger);
        void ConfigSetContext(@FFMPointer long config, @FFMNullable @FFMPointer long context);
        @FFMPointer long ConfigGetContext(@FFMPointer long config);
        void ConfigSetExperimentalFeatureEnabled(@FFMPointer long config, @FFMUnsigned int feature, boolean enabled);
        boolean ConfigIsExperimentalFeatureEnabled(@FFMPointer long config, @FFMUnsigned int feature);
        void ConfigSetCloneNodeFunc(@FFMPointer long config, @FFMNullable @FFMPointer long callback);
        @FFMPointer long NodeNew();
        @FFMPointer long NodeNewWithConfig(@FFMPointer long config);
        @FFMPointer long NodeClone(@FFMPointer long node);
        void NodeFree(@FFMPointer long node);
        void NodeFreeRecursive(@FFMPointer long node);
        void NodeFinalize(@FFMPointer long node);
        void NodeReset(@FFMPointer long node);
        void NodeCalculateLayout(@FFMPointer long node, float availableWidth, float availableHeight, @FFMUnsigned int ownerDirection);
        boolean NodeGetHasNewLayout(@FFMPointer long node);
        void NodeSetHasNewLayout(@FFMPointer long node, boolean hasNewLayout);
        boolean NodeIsDirty(@FFMPointer long node);
        void NodeMarkDirty(@FFMPointer long node);
        void NodeSetDirtiedFunc(@FFMPointer long node, @FFMNullable @FFMPointer long dirtiedFunc);
        @FFMPointer long NodeGetDirtiedFunc(@FFMPointer long node);
        void NodeInsertChild(@FFMPointer long node, @FFMPointer long child, long index);
        void NodeSwapChild(@FFMPointer long node, @FFMPointer long child, long index);
        void NodeRemoveChild(@FFMPointer long node, @FFMPointer long child);
        void NodeRemoveAllChildren(@FFMPointer long node);
        void NodeSetChildren(@FFMPointer long owner, @FFMPointer long children, long count);
        @FFMPointer long NodeGetChild(@FFMPointer long node, long index);
        long NodeGetChildCount(@FFMPointer long node);
        @FFMPointer long NodeGetOwner(@FFMPointer long node);
        @FFMPointer long NodeGetParent(@FFMPointer long node);
        void NodeSetConfig(@FFMPointer long node, @FFMPointer long config);
        @FFMPointer long NodeGetConfig(@FFMPointer long node);
        void NodeSetContext(@FFMPointer long node, @FFMNullable @FFMPointer long context);
        @FFMPointer long NodeGetContext(@FFMPointer long node);
        void NodeSetMeasureFunc(@FFMPointer long node, @FFMNullable @FFMPointer long measureFunc);
        boolean NodeHasMeasureFunc(@FFMPointer long node);
        void NodeSetBaselineFunc(@FFMPointer long node, @FFMNullable @FFMPointer long baselineFunc);
        boolean NodeHasBaselineFunc(@FFMPointer long node);
        void NodeSetIsReferenceBaseline(@FFMPointer long node, boolean isReferenceBaseline);
        boolean NodeIsReferenceBaseline(@FFMPointer long node);
        void NodeSetNodeType(@FFMPointer long node, @FFMUnsigned int nodeType);
        int NodeGetNodeType(@FFMPointer long node);
        void NodeSetAlwaysFormsContainingBlock(@FFMPointer long node, boolean alwaysFormsContainingBlock);
        boolean NodeGetAlwaysFormsContainingBlock(@FFMPointer long node);
        float NodeLayoutGetLeft(@FFMPointer long node);
        float NodeLayoutGetTop(@FFMPointer long node);
        float NodeLayoutGetRight(@FFMPointer long node);
        float NodeLayoutGetBottom(@FFMPointer long node);
        float NodeLayoutGetWidth(@FFMPointer long node);
        float NodeLayoutGetHeight(@FFMPointer long node);
        int NodeLayoutGetDirection(@FFMPointer long node);
        boolean NodeLayoutGetHadOverflow(@FFMPointer long node);
        float NodeLayoutGetMargin(@FFMPointer long node, @FFMUnsigned int edge);
        float NodeLayoutGetBorder(@FFMPointer long node, @FFMUnsigned int edge);
        float NodeLayoutGetPadding(@FFMPointer long node, @FFMUnsigned int edge);
        void NodeCopyStyle(@FFMPointer long dstNode, @FFMPointer long srcNode);
        void NodeStyleSetDirection(@FFMPointer long node, @FFMUnsigned int direction);
        int NodeStyleGetDirection(@FFMPointer long node);
        void NodeStyleSetFlexDirection(@FFMPointer long node, @FFMUnsigned int flexDirection);
        int NodeStyleGetFlexDirection(@FFMPointer long node);
        void NodeStyleSetJustifyContent(@FFMPointer long node, @FFMUnsigned int justifyContent);
        int NodeStyleGetJustifyContent(@FFMPointer long node);
        void NodeStyleSetAlignContent(@FFMPointer long node, @FFMUnsigned int alignContent);
        int NodeStyleGetAlignContent(@FFMPointer long node);
        void NodeStyleSetAlignItems(@FFMPointer long node, @FFMUnsigned int alignItems);
        int NodeStyleGetAlignItems(@FFMPointer long node);
        void NodeStyleSetAlignSelf(@FFMPointer long node, @FFMUnsigned int alignSelf);
        int NodeStyleGetAlignSelf(@FFMPointer long node);
        void NodeStyleSetPositionType(@FFMPointer long node, @FFMUnsigned int positionType);
        int NodeStyleGetPositionType(@FFMPointer long node);
        void NodeStyleSetPositionAuto(@FFMPointer long node, @FFMUnsigned int edge);
        void NodeStyleSetFlexWrap(@FFMPointer long node, @FFMUnsigned int flexWrap);
        int NodeStyleGetFlexWrap(@FFMPointer long node);
        void NodeStyleSetOverflow(@FFMPointer long node, @FFMUnsigned int overflow);
        int NodeStyleGetOverflow(@FFMPointer long node);
        void NodeStyleSetDisplay(@FFMPointer long node, @FFMUnsigned int display);
        int NodeStyleGetDisplay(@FFMPointer long node);
        void NodeStyleSetFlex(@FFMPointer long node, float flex);
        float NodeStyleGetFlex(@FFMPointer long node);
        void NodeStyleSetFlexGrow(@FFMPointer long node, float flexGrow);
        float NodeStyleGetFlexGrow(@FFMPointer long node);
        void NodeStyleSetFlexShrink(@FFMPointer long node, float flexShrink);
        float NodeStyleGetFlexShrink(@FFMPointer long node);
        void NodeStyleSetFlexBasis(@FFMPointer long node, float flexBasis);
        void NodeStyleSetFlexBasisPercent(@FFMPointer long node, float flexBasis);
        void NodeStyleSetFlexBasisAuto(@FFMPointer long node);
        @FFMByValue YGValue.FFM NodeStyleGetFlexBasis(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetPosition(@FFMPointer long node, @FFMUnsigned int edge, float position);
        void NodeStyleSetPositionPercent(@FFMPointer long node, @FFMUnsigned int edge, float position);
        @FFMByValue YGValue.FFM NodeStyleGetPosition(SegmentAllocator __allocator, @FFMPointer long node, @FFMUnsigned int edge);
        void NodeStyleSetMargin(@FFMPointer long node, @FFMUnsigned int edge, float margin);
        void NodeStyleSetMarginPercent(@FFMPointer long node, @FFMUnsigned int edge, float margin);
        void NodeStyleSetMarginAuto(@FFMPointer long node, @FFMUnsigned int edge);
        @FFMByValue YGValue.FFM NodeStyleGetMargin(SegmentAllocator __allocator, @FFMPointer long node, @FFMUnsigned int edge);
        void NodeStyleSetPadding(@FFMPointer long node, @FFMUnsigned int edge, float padding);
        void NodeStyleSetPaddingPercent(@FFMPointer long node, @FFMUnsigned int edge, float padding);
        @FFMByValue YGValue.FFM NodeStyleGetPadding(SegmentAllocator __allocator, @FFMPointer long node, @FFMUnsigned int edge);
        void NodeStyleSetBorder(@FFMPointer long node, @FFMUnsigned int edge, float border);
        float NodeStyleGetBorder(@FFMPointer long node, @FFMUnsigned int edge);
        void NodeStyleSetGap(@FFMPointer long node, @FFMUnsigned int gutter, float gapLength);
        void NodeStyleSetGapPercent(@FFMPointer long node, @FFMUnsigned int gutter, float gapLength);
        float NodeStyleGetGap(@FFMPointer long node, @FFMUnsigned int gutter);
        void NodeStyleSetBoxSizing(@FFMPointer long node, @FFMUnsigned int boxSizing);
        int NodeStyleGetBoxSizing(@FFMPointer long node);
        void NodeStyleSetWidth(@FFMPointer long node, float width);
        void NodeStyleSetWidthPercent(@FFMPointer long node, float width);
        void NodeStyleSetWidthAuto(@FFMPointer long node);
        @FFMByValue YGValue.FFM NodeStyleGetWidth(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetHeight(@FFMPointer long node, float height);
        void NodeStyleSetHeightPercent(@FFMPointer long node, float height);
        void NodeStyleSetHeightAuto(@FFMPointer long node);
        @FFMByValue YGValue.FFM NodeStyleGetHeight(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetMinWidth(@FFMPointer long node, float minWidth);
        void NodeStyleSetMinWidthPercent(@FFMPointer long node, float minWidth);
        @FFMByValue YGValue.FFM NodeStyleGetMinWidth(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetMinHeight(@FFMPointer long node, float minHeight);
        void NodeStyleSetMinHeightPercent(@FFMPointer long node, float minHeight);
        @FFMByValue YGValue.FFM NodeStyleGetMinHeight(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetMaxWidth(@FFMPointer long node, float maxWidth);
        void NodeStyleSetMaxWidthPercent(@FFMPointer long node, float maxWidth);
        @FFMByValue YGValue.FFM NodeStyleGetMaxWidth(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetMaxHeight(@FFMPointer long node, float maxHeight);
        void NodeStyleSetMaxHeightPercent(@FFMPointer long node, float maxHeight);
        @FFMByValue YGValue.FFM NodeStyleGetMaxHeight(SegmentAllocator __allocator, @FFMPointer long node);
        void NodeStyleSetAspectRatio(@FFMPointer long node, float aspectRatio);
        float NodeStyleGetAspectRatio(@FFMPointer long node);
        float RoundValueToPixelGrid(double value, double pointScaleFactor, boolean forceCeil, boolean forceFloor);
        boolean FloatIsUndefined(float value);
        @FFMPointer long AlignToString(@FFMUnsigned int value);
        @FFMPointer long DimensionToString(@FFMUnsigned int value);
        @FFMPointer long DirectionToString(@FFMUnsigned int value);
        @FFMPointer long DisplayToString(@FFMUnsigned int value);
        @FFMPointer long EdgeToString(@FFMUnsigned int value);
        @FFMPointer long ErrataToString(@FFMUnsigned int value);
        @FFMPointer long ExperimentalFeatureToString(@FFMUnsigned int value);
        @FFMPointer long FlexDirectionToString(@FFMUnsigned int value);
        @FFMPointer long GutterToString(@FFMUnsigned int value);
        @FFMPointer long JustifyToString(@FFMUnsigned int value);
        @FFMPointer long LogLevelToString(@FFMUnsigned int value);
        @FFMPointer long MeasureModeToString(@FFMUnsigned int value);
        @FFMPointer long NodeTypeToString(@FFMUnsigned int value);
        @FFMPointer long OverflowToString(@FFMUnsigned int value);
        @FFMPointer long PositionTypeToString(@FFMUnsigned int value);
        @FFMPointer long UnitToString(@FFMUnsigned int value);
        @FFMPointer long WrapToString(@FFMUnsigned int value);
    }

    /** Returns the yoga {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return YOGA;
    }

    public static final int
        YGAlignAuto         = 0,
        YGAlignFlexStart    = 1,
        YGAlignCenter       = 2,
        YGAlignFlexEnd      = 3,
        YGAlignStretch      = 4,
        YGAlignBaseline     = 5,
        YGAlignSpaceBetween = 6,
        YGAlignSpaceAround  = 7,
        YGAlignSpaceEvenly  = 8;

    public static final int
        YGBoxSizingBorderBox  = 0,
        YGBoxSizingContentBox = 1;

    public static final int
        YGDimensionWidth  = 0,
        YGDimensionHeight = 1;

    public static final int
        YGDirectionInherit = 0,
        YGDirectionLTR     = 1,
        YGDirectionRTL     = 2;

    public static final int
        YGDisplayFlex     = 0,
        YGDisplayNone     = 1,
        YGDisplayContents = 2;

    public static final int
        YGEdgeLeft       = 0,
        YGEdgeTop        = 1,
        YGEdgeRight      = 2,
        YGEdgeBottom     = 3,
        YGEdgeStart      = 4,
        YGEdgeEnd        = 5,
        YGEdgeHorizontal = 6,
        YGEdgeVertical   = 7,
        YGEdgeAll        = 8;

    public static final int
        YGErrataNone                                         = 0,
        YGErrataStretchFlexBasis                             = 1,
        YGErrataAbsolutePositionWithoutInsetsExcludesPadding = 2,
        YGErrataAbsolutePercentAgainstInnerSize              = 4,
        YGErrataAll                                          = 2147483647,
        YGErrataClassic                                      = 2147483646;

    public static final int YGExperimentalFeatureWebFlexBasis = 0;

    public static final int
        YGFlexDirectionColumn        = 0,
        YGFlexDirectionColumnReverse = 1,
        YGFlexDirectionRow           = 2,
        YGFlexDirectionRowReverse    = 3;

    public static final int
        YGGutterColumn = 0,
        YGGutterRow    = 1,
        YGGutterAll    = 2;

    public static final int
        YGJustifyFlexStart    = 0,
        YGJustifyCenter       = 1,
        YGJustifyFlexEnd      = 2,
        YGJustifySpaceBetween = 3,
        YGJustifySpaceAround  = 4,
        YGJustifySpaceEvenly  = 5;

    public static final int
        YGLogLevelError   = 0,
        YGLogLevelWarn    = 1,
        YGLogLevelInfo    = 2,
        YGLogLevelDebug   = 3,
        YGLogLevelVerbose = 4,
        YGLogLevelFatal   = 5;

    public static final int
        YGMeasureModeUndefined = 0,
        YGMeasureModeExactly   = 1,
        YGMeasureModeAtMost    = 2;

    public static final int
        YGNodeTypeDefault = 0,
        YGNodeTypeText    = 1;

    public static final int
        YGOverflowVisible = 0,
        YGOverflowHidden  = 1,
        YGOverflowScroll  = 2;

    public static final int
        YGPositionTypeStatic   = 0,
        YGPositionTypeRelative = 1,
        YGPositionTypeAbsolute = 2;

    public static final int
        YGUnitUndefined = 0,
        YGUnitPoint     = 1,
        YGUnitPercent   = 2,
        YGUnitAuto      = 3;

    public static final int
        YGWrapNoWrap  = 0,
        YGWrapWrap    = 1,
        YGWrapReverse = 2;

    public static final float YGUndefined = Float.NaN;

    protected Yoga() {
        throw new UnsupportedOperationException();
    }

    // --- [ YGConfigNew ] ---

    /** {@code YGConfigRef YGConfigNew(void)} */
    public static @NativeType("YGConfigRef") long YGConfigNew() {
        return $.ConfigNew();
    }

    // --- [ YGConfigFree ] ---

    /** {@code void YGConfigFree(YGConfigRef config)} */
    public static void YGConfigFree(@NativeType("YGConfigRef") long config) {
        $.ConfigFree(config);
    }

    // --- [ YGConfigGetDefault ] ---

    /** {@code YGConfigConstRef YGConfigGetDefault(void)} */
    public static @NativeType("YGConfigConstRef") long YGConfigGetDefault() {
        return $.ConfigGetDefault();
    }

    // --- [ YGConfigSetUseWebDefaults ] ---

    /** {@code void YGConfigSetUseWebDefaults(YGConfigRef config, bool enabled)} */
    public static void YGConfigSetUseWebDefaults(@NativeType("YGConfigRef") long config, @NativeType("bool") boolean enabled) {
        $.ConfigSetUseWebDefaults(config, enabled);
    }

    // --- [ YGConfigGetUseWebDefaults ] ---

    /** {@code bool YGConfigGetUseWebDefaults(YGConfigConstRef config)} */
    public static @NativeType("bool") boolean YGConfigGetUseWebDefaults(@NativeType("YGConfigConstRef") long config) {
        return $.ConfigGetUseWebDefaults(config);
    }

    // --- [ YGConfigSetPointScaleFactor ] ---

    /** {@code void YGConfigSetPointScaleFactor(YGConfigRef config, float pixelsInPoint)} */
    public static void YGConfigSetPointScaleFactor(@NativeType("YGConfigRef") long config, float pixelsInPoint) {
        $.ConfigSetPointScaleFactor(config, pixelsInPoint);
    }

    // --- [ YGConfigGetPointScaleFactor ] ---

    /** {@code float YGConfigGetPointScaleFactor(YGConfigConstRef config)} */
    public static float YGConfigGetPointScaleFactor(@NativeType("YGConfigConstRef") long config) {
        return $.ConfigGetPointScaleFactor(config);
    }

    // --- [ YGConfigSetErrata ] ---

    /** {@code void YGConfigSetErrata(YGConfigRef config, YGErrata errata)} */
    public static void YGConfigSetErrata(@NativeType("YGConfigRef") long config, @NativeType("YGErrata") int errata) {
        $.ConfigSetErrata(config, errata);
    }

    // --- [ YGConfigGetErrata ] ---

    /** {@code YGErrata YGConfigGetErrata(YGConfigConstRef config)} */
    public static @NativeType("YGErrata") int YGConfigGetErrata(@NativeType("YGConfigConstRef") long config) {
        return $.ConfigGetErrata(config);
    }

    // --- [ YGConfigSetLogger ] ---

    /** {@code void YGConfigSetLogger(YGConfigRef config, YGLogger logger)} */
    public static void YGConfigSetLogger(@NativeType("YGConfigRef") long config, @Nullable YGLogger logger) {
        $.ConfigSetLogger(config, memAddressSafe(logger));
    }

    // --- [ YGConfigSetContext ] ---

    /** {@code void YGConfigSetContext(YGConfigRef config, void * context)} */
    public static void YGConfigSetContext(@NativeType("YGConfigRef") long config, @NativeType("void *") long context) {
        $.ConfigSetContext(config, context);
    }

    // --- [ YGConfigGetContext ] ---

    /** {@code void * YGConfigGetContext(YGConfigConstRef config)} */
    public static @NativeType("void *") long YGConfigGetContext(@NativeType("YGConfigConstRef") long config) {
        return $.ConfigGetContext(config);
    }

    // --- [ YGConfigSetExperimentalFeatureEnabled ] ---

    /** {@code void YGConfigSetExperimentalFeatureEnabled(YGConfigRef config, YGExperimentalFeature feature, bool enabled)} */
    public static void YGConfigSetExperimentalFeatureEnabled(@NativeType("YGConfigRef") long config, @NativeType("YGExperimentalFeature") int feature, @NativeType("bool") boolean enabled) {
        $.ConfigSetExperimentalFeatureEnabled(config, feature, enabled);
    }

    // --- [ YGConfigIsExperimentalFeatureEnabled ] ---

    /** {@code bool YGConfigIsExperimentalFeatureEnabled(YGConfigConstRef config, YGExperimentalFeature feature)} */
    public static @NativeType("bool") boolean YGConfigIsExperimentalFeatureEnabled(@NativeType("YGConfigConstRef") long config, @NativeType("YGExperimentalFeature") int feature) {
        return $.ConfigIsExperimentalFeatureEnabled(config, feature);
    }

    // --- [ YGConfigSetCloneNodeFunc ] ---

    /** {@code void YGConfigSetCloneNodeFunc(YGConfigRef config, YGCloneNodeFunc callback)} */
    public static void YGConfigSetCloneNodeFunc(@NativeType("YGConfigRef") long config, @Nullable YGCloneNodeFunc callback) {
        $.ConfigSetCloneNodeFunc(config, memAddressSafe(callback));
    }

    // --- [ YGNodeNew ] ---

    /** {@code YGNodeRef YGNodeNew(void)} */
    public static @NativeType("YGNodeRef") long YGNodeNew() {
        return $.NodeNew();
    }

    // --- [ YGNodeNewWithConfig ] ---

    /** {@code YGNodeRef YGNodeNewWithConfig(YGConfigConstRef config)} */
    public static @NativeType("YGNodeRef") long YGNodeNewWithConfig(@NativeType("YGConfigConstRef") long config) {
        return $.NodeNewWithConfig(config);
    }

    // --- [ YGNodeClone ] ---

    /** {@code YGNodeRef YGNodeClone(YGNodeConstRef node)} */
    public static @NativeType("YGNodeRef") long YGNodeClone(@NativeType("YGNodeConstRef") long node) {
        return $.NodeClone(node);
    }

    // --- [ YGNodeFree ] ---

    /** {@code void YGNodeFree(YGNodeRef node)} */
    public static void YGNodeFree(@NativeType("YGNodeRef") long node) {
        $.NodeFree(node);
    }

    // --- [ YGNodeFreeRecursive ] ---

    /** {@code void YGNodeFreeRecursive(YGNodeRef node)} */
    public static void YGNodeFreeRecursive(@NativeType("YGNodeRef") long node) {
        $.NodeFreeRecursive(node);
    }

    // --- [ YGNodeFinalize ] ---

    /** {@code void YGNodeFinalize(YGNodeRef node)} */
    public static void YGNodeFinalize(@NativeType("YGNodeRef") long node) {
        $.NodeFinalize(node);
    }

    // --- [ YGNodeReset ] ---

    /** {@code void YGNodeReset(YGNodeRef node)} */
    public static void YGNodeReset(@NativeType("YGNodeRef") long node) {
        $.NodeReset(node);
    }

    // --- [ YGNodeCalculateLayout ] ---

    /** {@code void YGNodeCalculateLayout(YGNodeRef node, float availableWidth, float availableHeight, YGDirection ownerDirection)} */
    public static void YGNodeCalculateLayout(@NativeType("YGNodeRef") long node, float availableWidth, float availableHeight, @NativeType("YGDirection") int ownerDirection) {
        $.NodeCalculateLayout(node, availableWidth, availableHeight, ownerDirection);
    }

    // --- [ YGNodeGetHasNewLayout ] ---

    /** {@code bool YGNodeGetHasNewLayout(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeGetHasNewLayout(@NativeType("YGNodeConstRef") long node) {
        return $.NodeGetHasNewLayout(node);
    }

    // --- [ YGNodeSetHasNewLayout ] ---

    /** {@code void YGNodeSetHasNewLayout(YGNodeRef node, bool hasNewLayout)} */
    public static void YGNodeSetHasNewLayout(@NativeType("YGNodeRef") long node, @NativeType("bool") boolean hasNewLayout) {
        $.NodeSetHasNewLayout(node, hasNewLayout);
    }

    // --- [ YGNodeIsDirty ] ---

    /** {@code bool YGNodeIsDirty(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeIsDirty(@NativeType("YGNodeConstRef") long node) {
        return $.NodeIsDirty(node);
    }

    // --- [ YGNodeMarkDirty ] ---

    /** {@code void YGNodeMarkDirty(YGNodeRef node)} */
    public static void YGNodeMarkDirty(@NativeType("YGNodeRef") long node) {
        $.NodeMarkDirty(node);
    }

    // --- [ YGNodeSetDirtiedFunc ] ---

    /** {@code void YGNodeSetDirtiedFunc(YGNodeRef node, YGDirtiedFunc dirtiedFunc)} */
    public static void YGNodeSetDirtiedFunc(@NativeType("YGNodeRef") long node, @Nullable YGDirtiedFunc dirtiedFunc) {
        $.NodeSetDirtiedFunc(node, memAddressSafe(dirtiedFunc));
    }

    // --- [ YGNodeGetDirtiedFunc ] ---

    /** {@code YGDirtiedFunc YGNodeGetDirtiedFunc(YGNodeConstRef node)} */
    public static @Nullable YGDirtiedFunc YGNodeGetDirtiedFunc(@NativeType("YGNodeConstRef") long node) {
        return YGDirtiedFunc.createSafe($.NodeGetDirtiedFunc(node));
    }

    // --- [ YGNodeInsertChild ] ---

    /** {@code void YGNodeInsertChild(YGNodeRef node, YGNodeRef child, size_t index)} */
    public static void YGNodeInsertChild(@NativeType("YGNodeRef") long node, @NativeType("YGNodeRef") long child, @NativeType("size_t") long index) {
        $.NodeInsertChild(node, child, index);
    }

    // --- [ YGNodeSwapChild ] ---

    /** {@code void YGNodeSwapChild(YGNodeRef node, YGNodeRef child, size_t index)} */
    public static void YGNodeSwapChild(@NativeType("YGNodeRef") long node, @NativeType("YGNodeRef") long child, @NativeType("size_t") long index) {
        $.NodeSwapChild(node, child, index);
    }

    // --- [ YGNodeRemoveChild ] ---

    /** {@code void YGNodeRemoveChild(YGNodeRef node, YGNodeRef child)} */
    public static void YGNodeRemoveChild(@NativeType("YGNodeRef") long node, @NativeType("YGNodeRef") long child) {
        $.NodeRemoveChild(node, child);
    }

    // --- [ YGNodeRemoveAllChildren ] ---

    /** {@code void YGNodeRemoveAllChildren(YGNodeRef node)} */
    public static void YGNodeRemoveAllChildren(@NativeType("YGNodeRef") long node) {
        $.NodeRemoveAllChildren(node);
    }

    // --- [ YGNodeSetChildren ] ---

    /** {@code void YGNodeSetChildren(YGNodeRef owner, YGNodeRef const * children, size_t count)} */
    public static void YGNodeSetChildren(@NativeType("YGNodeRef") long owner, @NativeType("YGNodeRef const *") PointerBuffer children) {
        $.NodeSetChildren(owner, memAddress(children), (long)children.remaining());
    }

    // --- [ YGNodeGetChild ] ---

    /** {@code YGNodeRef YGNodeGetChild(YGNodeRef node, size_t index)} */
    public static @NativeType("YGNodeRef") long YGNodeGetChild(@NativeType("YGNodeRef") long node, @NativeType("size_t") long index) {
        return $.NodeGetChild(node, index);
    }

    // --- [ YGNodeGetChildCount ] ---

    /** {@code size_t YGNodeGetChildCount(YGNodeConstRef node)} */
    public static @NativeType("size_t") long YGNodeGetChildCount(@NativeType("YGNodeConstRef") long node) {
        return $.NodeGetChildCount(node);
    }

    // --- [ YGNodeGetOwner ] ---

    /** {@code YGNodeRef YGNodeGetOwner(YGNodeRef node)} */
    public static @NativeType("YGNodeRef") long YGNodeGetOwner(@NativeType("YGNodeRef") long node) {
        return $.NodeGetOwner(node);
    }

    // --- [ YGNodeGetParent ] ---

    /** {@code YGNodeRef YGNodeGetParent(YGNodeRef node)} */
    public static @NativeType("YGNodeRef") long YGNodeGetParent(@NativeType("YGNodeRef") long node) {
        return $.NodeGetParent(node);
    }

    // --- [ YGNodeSetConfig ] ---

    /** {@code void YGNodeSetConfig(YGNodeRef node, YGConfigRef config)} */
    public static void YGNodeSetConfig(@NativeType("YGNodeRef") long node, @NativeType("YGConfigRef") long config) {
        $.NodeSetConfig(node, config);
    }

    // --- [ YGNodeGetConfig ] ---

    /** {@code YGConfigRef YGNodeGetConfig(YGNodeRef node)} */
    public static @NativeType("YGConfigRef") long YGNodeGetConfig(@NativeType("YGNodeRef") long node) {
        return $.NodeGetConfig(node);
    }

    // --- [ YGNodeSetContext ] ---

    /** {@code void YGNodeSetContext(YGNodeRef node, void * context)} */
    public static void YGNodeSetContext(@NativeType("YGNodeRef") long node, @NativeType("void *") long context) {
        $.NodeSetContext(node, context);
    }

    // --- [ YGNodeGetContext ] ---

    /** {@code void * YGNodeGetContext(YGNodeRef node)} */
    public static @NativeType("void *") long YGNodeGetContext(@NativeType("YGNodeRef") long node) {
        return $.NodeGetContext(node);
    }

    // --- [ YGNodeSetMeasureFunc ] ---

    /** {@code void YGNodeSetMeasureFunc(YGNodeRef node, YGMeasureFunc measureFunc)} */
    public static void YGNodeSetMeasureFunc(@NativeType("YGNodeRef") long node, @Nullable YGMeasureFunc measureFunc) {
        $.NodeSetMeasureFunc(node, memAddressSafe(measureFunc));
    }

    // --- [ YGNodeHasMeasureFunc ] ---

    /** {@code bool YGNodeHasMeasureFunc(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeHasMeasureFunc(@NativeType("YGNodeConstRef") long node) {
        return $.NodeHasMeasureFunc(node);
    }

    // --- [ YGNodeSetBaselineFunc ] ---

    /** {@code void YGNodeSetBaselineFunc(YGNodeRef node, YGBaselineFunc baselineFunc)} */
    public static void YGNodeSetBaselineFunc(@NativeType("YGNodeRef") long node, @Nullable YGBaselineFunc baselineFunc) {
        $.NodeSetBaselineFunc(node, memAddressSafe(baselineFunc));
    }

    // --- [ YGNodeHasBaselineFunc ] ---

    /** {@code bool YGNodeHasBaselineFunc(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeHasBaselineFunc(@NativeType("YGNodeConstRef") long node) {
        return $.NodeHasBaselineFunc(node);
    }

    // --- [ YGNodeSetIsReferenceBaseline ] ---

    /** {@code void YGNodeSetIsReferenceBaseline(YGNodeRef node, bool isReferenceBaseline)} */
    public static void YGNodeSetIsReferenceBaseline(@NativeType("YGNodeRef") long node, @NativeType("bool") boolean isReferenceBaseline) {
        $.NodeSetIsReferenceBaseline(node, isReferenceBaseline);
    }

    // --- [ YGNodeIsReferenceBaseline ] ---

    /** {@code bool YGNodeIsReferenceBaseline(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeIsReferenceBaseline(@NativeType("YGNodeConstRef") long node) {
        return $.NodeIsReferenceBaseline(node);
    }

    // --- [ YGNodeSetNodeType ] ---

    /** {@code void YGNodeSetNodeType(YGNodeRef node, YGNodeType nodeType)} */
    public static void YGNodeSetNodeType(@NativeType("YGNodeRef") long node, @NativeType("YGNodeType") int nodeType) {
        $.NodeSetNodeType(node, nodeType);
    }

    // --- [ YGNodeGetNodeType ] ---

    /** {@code YGNodeType YGNodeGetNodeType(YGNodeConstRef node)} */
    public static @NativeType("YGNodeType") int YGNodeGetNodeType(@NativeType("YGNodeConstRef") long node) {
        return $.NodeGetNodeType(node);
    }

    // --- [ YGNodeSetAlwaysFormsContainingBlock ] ---

    /** {@code void YGNodeSetAlwaysFormsContainingBlock(YGNodeRef node, bool alwaysFormsContainingBlock)} */
    public static void YGNodeSetAlwaysFormsContainingBlock(@NativeType("YGNodeRef") long node, @NativeType("bool") boolean alwaysFormsContainingBlock) {
        $.NodeSetAlwaysFormsContainingBlock(node, alwaysFormsContainingBlock);
    }

    // --- [ YGNodeGetAlwaysFormsContainingBlock ] ---

    /** {@code bool YGNodeGetAlwaysFormsContainingBlock(YGNodeConstRef node)} */
    public static @NativeType("bool") boolean YGNodeGetAlwaysFormsContainingBlock(@NativeType("YGNodeConstRef") long node) {
        return $.NodeGetAlwaysFormsContainingBlock(node);
    }

    // --- [ YGNodeLayoutGetLeft ] ---

    /** {@code float YGNodeLayoutGetLeft(YGNodeRef node)} */
    public static float YGNodeLayoutGetLeft(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetLeft(node);
    }

    // --- [ YGNodeLayoutGetTop ] ---

    /** {@code float YGNodeLayoutGetTop(YGNodeRef node)} */
    public static float YGNodeLayoutGetTop(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetTop(node);
    }

    // --- [ YGNodeLayoutGetRight ] ---

    /** {@code float YGNodeLayoutGetRight(YGNodeRef node)} */
    public static float YGNodeLayoutGetRight(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetRight(node);
    }

    // --- [ YGNodeLayoutGetBottom ] ---

    /** {@code float YGNodeLayoutGetBottom(YGNodeRef node)} */
    public static float YGNodeLayoutGetBottom(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetBottom(node);
    }

    // --- [ YGNodeLayoutGetWidth ] ---

    /** {@code float YGNodeLayoutGetWidth(YGNodeRef node)} */
    public static float YGNodeLayoutGetWidth(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetWidth(node);
    }

    // --- [ YGNodeLayoutGetHeight ] ---

    /** {@code float YGNodeLayoutGetHeight(YGNodeRef node)} */
    public static float YGNodeLayoutGetHeight(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetHeight(node);
    }

    // --- [ YGNodeLayoutGetDirection ] ---

    /** {@code YGDirection YGNodeLayoutGetDirection(YGNodeRef node)} */
    public static @NativeType("YGDirection") int YGNodeLayoutGetDirection(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetDirection(node);
    }

    // --- [ YGNodeLayoutGetHadOverflow ] ---

    /** {@code bool YGNodeLayoutGetHadOverflow(YGNodeRef node)} */
    public static @NativeType("bool") boolean YGNodeLayoutGetHadOverflow(@NativeType("YGNodeRef") long node) {
        return $.NodeLayoutGetHadOverflow(node);
    }

    // --- [ YGNodeLayoutGetMargin ] ---

    /** {@code float YGNodeLayoutGetMargin(YGNodeRef node, YGEdge edge)} */
    public static float YGNodeLayoutGetMargin(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge) {
        return $.NodeLayoutGetMargin(node, edge);
    }

    // --- [ YGNodeLayoutGetBorder ] ---

    /** {@code float YGNodeLayoutGetBorder(YGNodeRef node, YGEdge edge)} */
    public static float YGNodeLayoutGetBorder(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge) {
        return $.NodeLayoutGetBorder(node, edge);
    }

    // --- [ YGNodeLayoutGetPadding ] ---

    /** {@code float YGNodeLayoutGetPadding(YGNodeRef node, YGEdge edge)} */
    public static float YGNodeLayoutGetPadding(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge) {
        return $.NodeLayoutGetPadding(node, edge);
    }

    // --- [ YGNodeCopyStyle ] ---

    /** {@code void YGNodeCopyStyle(YGNodeRef dstNode, YGNodeConstRef srcNode)} */
    public static void YGNodeCopyStyle(@NativeType("YGNodeRef") long dstNode, @NativeType("YGNodeConstRef") long srcNode) {
        $.NodeCopyStyle(dstNode, srcNode);
    }

    // --- [ YGNodeStyleSetDirection ] ---

    /** {@code void YGNodeStyleSetDirection(YGNodeRef node, YGDirection direction)} */
    public static void YGNodeStyleSetDirection(@NativeType("YGNodeRef") long node, @NativeType("YGDirection") int direction) {
        $.NodeStyleSetDirection(node, direction);
    }

    // --- [ YGNodeStyleGetDirection ] ---

    /** {@code YGDirection YGNodeStyleGetDirection(YGNodeConstRef node)} */
    public static @NativeType("YGDirection") int YGNodeStyleGetDirection(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetDirection(node);
    }

    // --- [ YGNodeStyleSetFlexDirection ] ---

    /** {@code void YGNodeStyleSetFlexDirection(YGNodeRef node, YGFlexDirection flexDirection)} */
    public static void YGNodeStyleSetFlexDirection(@NativeType("YGNodeRef") long node, @NativeType("YGFlexDirection") int flexDirection) {
        $.NodeStyleSetFlexDirection(node, flexDirection);
    }

    // --- [ YGNodeStyleGetFlexDirection ] ---

    /** {@code YGFlexDirection YGNodeStyleGetFlexDirection(YGNodeConstRef node)} */
    public static @NativeType("YGFlexDirection") int YGNodeStyleGetFlexDirection(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetFlexDirection(node);
    }

    // --- [ YGNodeStyleSetJustifyContent ] ---

    /** {@code void YGNodeStyleSetJustifyContent(YGNodeRef node, YGJustify justifyContent)} */
    public static void YGNodeStyleSetJustifyContent(@NativeType("YGNodeRef") long node, @NativeType("YGJustify") int justifyContent) {
        $.NodeStyleSetJustifyContent(node, justifyContent);
    }

    // --- [ YGNodeStyleGetJustifyContent ] ---

    /** {@code YGJustify YGNodeStyleGetJustifyContent(YGNodeConstRef node)} */
    public static @NativeType("YGJustify") int YGNodeStyleGetJustifyContent(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetJustifyContent(node);
    }

    // --- [ YGNodeStyleSetAlignContent ] ---

    /** {@code void YGNodeStyleSetAlignContent(YGNodeRef node, YGAlign alignContent)} */
    public static void YGNodeStyleSetAlignContent(@NativeType("YGNodeRef") long node, @NativeType("YGAlign") int alignContent) {
        $.NodeStyleSetAlignContent(node, alignContent);
    }

    // --- [ YGNodeStyleGetAlignContent ] ---

    /** {@code YGAlign YGNodeStyleGetAlignContent(YGNodeConstRef node)} */
    public static @NativeType("YGAlign") int YGNodeStyleGetAlignContent(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetAlignContent(node);
    }

    // --- [ YGNodeStyleSetAlignItems ] ---

    /** {@code void YGNodeStyleSetAlignItems(YGNodeRef node, YGAlign alignItems)} */
    public static void YGNodeStyleSetAlignItems(@NativeType("YGNodeRef") long node, @NativeType("YGAlign") int alignItems) {
        $.NodeStyleSetAlignItems(node, alignItems);
    }

    // --- [ YGNodeStyleGetAlignItems ] ---

    /** {@code YGAlign YGNodeStyleGetAlignItems(YGNodeConstRef node)} */
    public static @NativeType("YGAlign") int YGNodeStyleGetAlignItems(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetAlignItems(node);
    }

    // --- [ YGNodeStyleSetAlignSelf ] ---

    /** {@code void YGNodeStyleSetAlignSelf(YGNodeRef node, YGAlign alignSelf)} */
    public static void YGNodeStyleSetAlignSelf(@NativeType("YGNodeRef") long node, @NativeType("YGAlign") int alignSelf) {
        $.NodeStyleSetAlignSelf(node, alignSelf);
    }

    // --- [ YGNodeStyleGetAlignSelf ] ---

    /** {@code YGAlign YGNodeStyleGetAlignSelf(YGNodeConstRef node)} */
    public static @NativeType("YGAlign") int YGNodeStyleGetAlignSelf(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetAlignSelf(node);
    }

    // --- [ YGNodeStyleSetPositionType ] ---

    /** {@code void YGNodeStyleSetPositionType(YGNodeRef node, YGPositionType positionType)} */
    public static void YGNodeStyleSetPositionType(@NativeType("YGNodeRef") long node, @NativeType("YGPositionType") int positionType) {
        $.NodeStyleSetPositionType(node, positionType);
    }

    // --- [ YGNodeStyleGetPositionType ] ---

    /** {@code YGPositionType YGNodeStyleGetPositionType(YGNodeConstRef node)} */
    public static @NativeType("YGPositionType") int YGNodeStyleGetPositionType(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetPositionType(node);
    }

    // --- [ YGNodeStyleSetPositionAuto ] ---

    /** {@code void YGNodeStyleSetPositionAuto(YGNodeRef node, YGEdge edge)} */
    public static void YGNodeStyleSetPositionAuto(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge) {
        $.NodeStyleSetPositionAuto(node, edge);
    }

    // --- [ YGNodeStyleSetFlexWrap ] ---

    /** {@code void YGNodeStyleSetFlexWrap(YGNodeRef node, YGWrap flexWrap)} */
    public static void YGNodeStyleSetFlexWrap(@NativeType("YGNodeRef") long node, @NativeType("YGWrap") int flexWrap) {
        $.NodeStyleSetFlexWrap(node, flexWrap);
    }

    // --- [ YGNodeStyleGetFlexWrap ] ---

    /** {@code YGWrap YGNodeStyleGetFlexWrap(YGNodeConstRef node)} */
    public static @NativeType("YGWrap") int YGNodeStyleGetFlexWrap(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetFlexWrap(node);
    }

    // --- [ YGNodeStyleSetOverflow ] ---

    /** {@code void YGNodeStyleSetOverflow(YGNodeRef node, YGOverflow overflow)} */
    public static void YGNodeStyleSetOverflow(@NativeType("YGNodeRef") long node, @NativeType("YGOverflow") int overflow) {
        $.NodeStyleSetOverflow(node, overflow);
    }

    // --- [ YGNodeStyleGetOverflow ] ---

    /** {@code YGOverflow YGNodeStyleGetOverflow(YGNodeConstRef node)} */
    public static @NativeType("YGOverflow") int YGNodeStyleGetOverflow(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetOverflow(node);
    }

    // --- [ YGNodeStyleSetDisplay ] ---

    /** {@code void YGNodeStyleSetDisplay(YGNodeRef node, YGDisplay display)} */
    public static void YGNodeStyleSetDisplay(@NativeType("YGNodeRef") long node, @NativeType("YGDisplay") int display) {
        $.NodeStyleSetDisplay(node, display);
    }

    // --- [ YGNodeStyleGetDisplay ] ---

    /** {@code YGDisplay YGNodeStyleGetDisplay(YGNodeConstRef node)} */
    public static @NativeType("YGDisplay") int YGNodeStyleGetDisplay(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetDisplay(node);
    }

    // --- [ YGNodeStyleSetFlex ] ---

    /** {@code void YGNodeStyleSetFlex(YGNodeRef node, float flex)} */
    public static void YGNodeStyleSetFlex(@NativeType("YGNodeRef") long node, float flex) {
        $.NodeStyleSetFlex(node, flex);
    }

    // --- [ YGNodeStyleGetFlex ] ---

    /** {@code float YGNodeStyleGetFlex(YGNodeConstRef node)} */
    public static float YGNodeStyleGetFlex(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetFlex(node);
    }

    // --- [ YGNodeStyleSetFlexGrow ] ---

    /** {@code void YGNodeStyleSetFlexGrow(YGNodeRef node, float flexGrow)} */
    public static void YGNodeStyleSetFlexGrow(@NativeType("YGNodeRef") long node, float flexGrow) {
        $.NodeStyleSetFlexGrow(node, flexGrow);
    }

    // --- [ YGNodeStyleGetFlexGrow ] ---

    /** {@code float YGNodeStyleGetFlexGrow(YGNodeConstRef node)} */
    public static float YGNodeStyleGetFlexGrow(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetFlexGrow(node);
    }

    // --- [ YGNodeStyleSetFlexShrink ] ---

    /** {@code void YGNodeStyleSetFlexShrink(YGNodeRef node, float flexShrink)} */
    public static void YGNodeStyleSetFlexShrink(@NativeType("YGNodeRef") long node, float flexShrink) {
        $.NodeStyleSetFlexShrink(node, flexShrink);
    }

    // --- [ YGNodeStyleGetFlexShrink ] ---

    /** {@code float YGNodeStyleGetFlexShrink(YGNodeConstRef node)} */
    public static float YGNodeStyleGetFlexShrink(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetFlexShrink(node);
    }

    // --- [ YGNodeStyleSetFlexBasis ] ---

    /** {@code void YGNodeStyleSetFlexBasis(YGNodeRef node, float flexBasis)} */
    public static void YGNodeStyleSetFlexBasis(@NativeType("YGNodeRef") long node, float flexBasis) {
        $.NodeStyleSetFlexBasis(node, flexBasis);
    }

    // --- [ YGNodeStyleSetFlexBasisPercent ] ---

    /** {@code void YGNodeStyleSetFlexBasisPercent(YGNodeRef node, float flexBasis)} */
    public static void YGNodeStyleSetFlexBasisPercent(@NativeType("YGNodeRef") long node, float flexBasis) {
        $.NodeStyleSetFlexBasisPercent(node, flexBasis);
    }

    // --- [ YGNodeStyleSetFlexBasisAuto ] ---

    /** {@code void YGNodeStyleSetFlexBasisAuto(YGNodeRef node)} */
    public static void YGNodeStyleSetFlexBasisAuto(@NativeType("YGNodeRef") long node) {
        $.NodeStyleSetFlexBasisAuto(node);
    }

    // --- [ YGNodeStyleGetFlexBasis ] ---

    /** {@code YGValue YGNodeStyleGetFlexBasis(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetFlexBasis(long node, long __result) {
        $.NodeStyleGetFlexBasis((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetFlexBasis(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetFlexBasis(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetFlexBasis(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetPosition ] ---

    /** {@code void YGNodeStyleSetPosition(YGNodeRef node, YGEdge edge, float position)} */
    public static void YGNodeStyleSetPosition(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float position) {
        $.NodeStyleSetPosition(node, edge, position);
    }

    // --- [ YGNodeStyleSetPositionPercent ] ---

    /** {@code void YGNodeStyleSetPositionPercent(YGNodeRef node, YGEdge edge, float position)} */
    public static void YGNodeStyleSetPositionPercent(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float position) {
        $.NodeStyleSetPositionPercent(node, edge, position);
    }

    // --- [ YGNodeStyleGetPosition ] ---

    /** {@code YGValue YGNodeStyleGetPosition(YGNodeConstRef node, YGEdge edge)} */
    public static void nYGNodeStyleGetPosition(long node, int edge, long __result) {
        $.NodeStyleGetPosition((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node, edge);
    }

    /** {@code YGValue YGNodeStyleGetPosition(YGNodeConstRef node, YGEdge edge)} */
    public static YGValue YGNodeStyleGetPosition(@NativeType("YGNodeConstRef") long node, @NativeType("YGEdge") int edge, YGValue __result) {
        nYGNodeStyleGetPosition(node, edge, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetMargin ] ---

    /** {@code void YGNodeStyleSetMargin(YGNodeRef node, YGEdge edge, float margin)} */
    public static void YGNodeStyleSetMargin(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float margin) {
        $.NodeStyleSetMargin(node, edge, margin);
    }

    // --- [ YGNodeStyleSetMarginPercent ] ---

    /** {@code void YGNodeStyleSetMarginPercent(YGNodeRef node, YGEdge edge, float margin)} */
    public static void YGNodeStyleSetMarginPercent(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float margin) {
        $.NodeStyleSetMarginPercent(node, edge, margin);
    }

    // --- [ YGNodeStyleSetMarginAuto ] ---

    /** {@code void YGNodeStyleSetMarginAuto(YGNodeRef node, YGEdge edge)} */
    public static void YGNodeStyleSetMarginAuto(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge) {
        $.NodeStyleSetMarginAuto(node, edge);
    }

    // --- [ YGNodeStyleGetMargin ] ---

    /** {@code YGValue YGNodeStyleGetMargin(YGNodeConstRef node, YGEdge edge)} */
    public static void nYGNodeStyleGetMargin(long node, int edge, long __result) {
        $.NodeStyleGetMargin((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node, edge);
    }

    /** {@code YGValue YGNodeStyleGetMargin(YGNodeConstRef node, YGEdge edge)} */
    public static YGValue YGNodeStyleGetMargin(@NativeType("YGNodeConstRef") long node, @NativeType("YGEdge") int edge, YGValue __result) {
        nYGNodeStyleGetMargin(node, edge, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetPadding ] ---

    /** {@code void YGNodeStyleSetPadding(YGNodeRef node, YGEdge edge, float padding)} */
    public static void YGNodeStyleSetPadding(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float padding) {
        $.NodeStyleSetPadding(node, edge, padding);
    }

    // --- [ YGNodeStyleSetPaddingPercent ] ---

    /** {@code void YGNodeStyleSetPaddingPercent(YGNodeRef node, YGEdge edge, float padding)} */
    public static void YGNodeStyleSetPaddingPercent(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float padding) {
        $.NodeStyleSetPaddingPercent(node, edge, padding);
    }

    // --- [ YGNodeStyleGetPadding ] ---

    /** {@code YGValue YGNodeStyleGetPadding(YGNodeConstRef node, YGEdge edge)} */
    public static void nYGNodeStyleGetPadding(long node, int edge, long __result) {
        $.NodeStyleGetPadding((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node, edge);
    }

    /** {@code YGValue YGNodeStyleGetPadding(YGNodeConstRef node, YGEdge edge)} */
    public static YGValue YGNodeStyleGetPadding(@NativeType("YGNodeConstRef") long node, @NativeType("YGEdge") int edge, YGValue __result) {
        nYGNodeStyleGetPadding(node, edge, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetBorder ] ---

    /** {@code void YGNodeStyleSetBorder(YGNodeRef node, YGEdge edge, float border)} */
    public static void YGNodeStyleSetBorder(@NativeType("YGNodeRef") long node, @NativeType("YGEdge") int edge, float border) {
        $.NodeStyleSetBorder(node, edge, border);
    }

    // --- [ YGNodeStyleGetBorder ] ---

    /** {@code float YGNodeStyleGetBorder(YGNodeConstRef node, YGEdge edge)} */
    public static float YGNodeStyleGetBorder(@NativeType("YGNodeConstRef") long node, @NativeType("YGEdge") int edge) {
        return $.NodeStyleGetBorder(node, edge);
    }

    // --- [ YGNodeStyleSetGap ] ---

    /** {@code void YGNodeStyleSetGap(YGNodeRef node, YGGutter gutter, float gapLength)} */
    public static void YGNodeStyleSetGap(@NativeType("YGNodeRef") long node, @NativeType("YGGutter") int gutter, float gapLength) {
        $.NodeStyleSetGap(node, gutter, gapLength);
    }

    // --- [ YGNodeStyleSetGapPercent ] ---

    /** {@code void YGNodeStyleSetGapPercent(YGNodeRef node, YGGutter gutter, float gapLength)} */
    public static void YGNodeStyleSetGapPercent(@NativeType("YGNodeRef") long node, @NativeType("YGGutter") int gutter, float gapLength) {
        $.NodeStyleSetGapPercent(node, gutter, gapLength);
    }

    // --- [ YGNodeStyleGetGap ] ---

    /** {@code float YGNodeStyleGetGap(YGNodeConstRef node, YGGutter gutter)} */
    public static float YGNodeStyleGetGap(@NativeType("YGNodeConstRef") long node, @NativeType("YGGutter") int gutter) {
        return $.NodeStyleGetGap(node, gutter);
    }

    // --- [ YGNodeStyleSetBoxSizing ] ---

    /** {@code void YGNodeStyleSetBoxSizing(YGNodeRef node, YGBoxSizing boxSizing)} */
    public static void YGNodeStyleSetBoxSizing(@NativeType("YGNodeRef") long node, @NativeType("YGBoxSizing") int boxSizing) {
        $.NodeStyleSetBoxSizing(node, boxSizing);
    }

    // --- [ YGNodeStyleGetBoxSizing ] ---

    /** {@code YGBoxSizing YGNodeStyleGetBoxSizing(YGNodeConstRef node)} */
    public static @NativeType("YGBoxSizing") int YGNodeStyleGetBoxSizing(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetBoxSizing(node);
    }

    // --- [ YGNodeStyleSetWidth ] ---

    /** {@code void YGNodeStyleSetWidth(YGNodeRef node, float width)} */
    public static void YGNodeStyleSetWidth(@NativeType("YGNodeRef") long node, float width) {
        $.NodeStyleSetWidth(node, width);
    }

    // --- [ YGNodeStyleSetWidthPercent ] ---

    /** {@code void YGNodeStyleSetWidthPercent(YGNodeRef node, float width)} */
    public static void YGNodeStyleSetWidthPercent(@NativeType("YGNodeRef") long node, float width) {
        $.NodeStyleSetWidthPercent(node, width);
    }

    // --- [ YGNodeStyleSetWidthAuto ] ---

    /** {@code void YGNodeStyleSetWidthAuto(YGNodeRef node)} */
    public static void YGNodeStyleSetWidthAuto(@NativeType("YGNodeRef") long node) {
        $.NodeStyleSetWidthAuto(node);
    }

    // --- [ YGNodeStyleGetWidth ] ---

    /** {@code YGValue YGNodeStyleGetWidth(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetWidth(long node, long __result) {
        $.NodeStyleGetWidth((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetWidth(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetWidth(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetWidth(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetHeight ] ---

    /** {@code void YGNodeStyleSetHeight(YGNodeRef node, float height)} */
    public static void YGNodeStyleSetHeight(@NativeType("YGNodeRef") long node, float height) {
        $.NodeStyleSetHeight(node, height);
    }

    // --- [ YGNodeStyleSetHeightPercent ] ---

    /** {@code void YGNodeStyleSetHeightPercent(YGNodeRef node, float height)} */
    public static void YGNodeStyleSetHeightPercent(@NativeType("YGNodeRef") long node, float height) {
        $.NodeStyleSetHeightPercent(node, height);
    }

    // --- [ YGNodeStyleSetHeightAuto ] ---

    /** {@code void YGNodeStyleSetHeightAuto(YGNodeRef node)} */
    public static void YGNodeStyleSetHeightAuto(@NativeType("YGNodeRef") long node) {
        $.NodeStyleSetHeightAuto(node);
    }

    // --- [ YGNodeStyleGetHeight ] ---

    /** {@code YGValue YGNodeStyleGetHeight(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetHeight(long node, long __result) {
        $.NodeStyleGetHeight((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetHeight(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetHeight(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetHeight(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetMinWidth ] ---

    /** {@code void YGNodeStyleSetMinWidth(YGNodeRef node, float minWidth)} */
    public static void YGNodeStyleSetMinWidth(@NativeType("YGNodeRef") long node, float minWidth) {
        $.NodeStyleSetMinWidth(node, minWidth);
    }

    // --- [ YGNodeStyleSetMinWidthPercent ] ---

    /** {@code void YGNodeStyleSetMinWidthPercent(YGNodeRef node, float minWidth)} */
    public static void YGNodeStyleSetMinWidthPercent(@NativeType("YGNodeRef") long node, float minWidth) {
        $.NodeStyleSetMinWidthPercent(node, minWidth);
    }

    // --- [ YGNodeStyleGetMinWidth ] ---

    /** {@code YGValue YGNodeStyleGetMinWidth(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetMinWidth(long node, long __result) {
        $.NodeStyleGetMinWidth((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetMinWidth(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetMinWidth(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetMinWidth(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetMinHeight ] ---

    /** {@code void YGNodeStyleSetMinHeight(YGNodeRef node, float minHeight)} */
    public static void YGNodeStyleSetMinHeight(@NativeType("YGNodeRef") long node, float minHeight) {
        $.NodeStyleSetMinHeight(node, minHeight);
    }

    // --- [ YGNodeStyleSetMinHeightPercent ] ---

    /** {@code void YGNodeStyleSetMinHeightPercent(YGNodeRef node, float minHeight)} */
    public static void YGNodeStyleSetMinHeightPercent(@NativeType("YGNodeRef") long node, float minHeight) {
        $.NodeStyleSetMinHeightPercent(node, minHeight);
    }

    // --- [ YGNodeStyleGetMinHeight ] ---

    /** {@code YGValue YGNodeStyleGetMinHeight(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetMinHeight(long node, long __result) {
        $.NodeStyleGetMinHeight((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetMinHeight(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetMinHeight(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetMinHeight(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetMaxWidth ] ---

    /** {@code void YGNodeStyleSetMaxWidth(YGNodeRef node, float maxWidth)} */
    public static void YGNodeStyleSetMaxWidth(@NativeType("YGNodeRef") long node, float maxWidth) {
        $.NodeStyleSetMaxWidth(node, maxWidth);
    }

    // --- [ YGNodeStyleSetMaxWidthPercent ] ---

    /** {@code void YGNodeStyleSetMaxWidthPercent(YGNodeRef node, float maxWidth)} */
    public static void YGNodeStyleSetMaxWidthPercent(@NativeType("YGNodeRef") long node, float maxWidth) {
        $.NodeStyleSetMaxWidthPercent(node, maxWidth);
    }

    // --- [ YGNodeStyleGetMaxWidth ] ---

    /** {@code YGValue YGNodeStyleGetMaxWidth(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetMaxWidth(long node, long __result) {
        $.NodeStyleGetMaxWidth((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetMaxWidth(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetMaxWidth(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetMaxWidth(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetMaxHeight ] ---

    /** {@code void YGNodeStyleSetMaxHeight(YGNodeRef node, float maxHeight)} */
    public static void YGNodeStyleSetMaxHeight(@NativeType("YGNodeRef") long node, float maxHeight) {
        $.NodeStyleSetMaxHeight(node, maxHeight);
    }

    // --- [ YGNodeStyleSetMaxHeightPercent ] ---

    /** {@code void YGNodeStyleSetMaxHeightPercent(YGNodeRef node, float maxHeight)} */
    public static void YGNodeStyleSetMaxHeightPercent(@NativeType("YGNodeRef") long node, float maxHeight) {
        $.NodeStyleSetMaxHeightPercent(node, maxHeight);
    }

    // --- [ YGNodeStyleGetMaxHeight ] ---

    /** {@code YGValue YGNodeStyleGetMaxHeight(YGNodeConstRef node)} */
    public static void nYGNodeStyleGetMaxHeight(long node, long __result) {
        $.NodeStyleGetMaxHeight((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), node);
    }

    /** {@code YGValue YGNodeStyleGetMaxHeight(YGNodeConstRef node)} */
    public static YGValue YGNodeStyleGetMaxHeight(@NativeType("YGNodeConstRef") long node, YGValue __result) {
        nYGNodeStyleGetMaxHeight(node, __result.address());
        return __result;
    }

    // --- [ YGNodeStyleSetAspectRatio ] ---

    /** {@code void YGNodeStyleSetAspectRatio(YGNodeRef node, float aspectRatio)} */
    public static void YGNodeStyleSetAspectRatio(@NativeType("YGNodeRef") long node, float aspectRatio) {
        $.NodeStyleSetAspectRatio(node, aspectRatio);
    }

    // --- [ YGNodeStyleGetAspectRatio ] ---

    /** {@code float YGNodeStyleGetAspectRatio(YGNodeConstRef node)} */
    public static float YGNodeStyleGetAspectRatio(@NativeType("YGNodeConstRef") long node) {
        return $.NodeStyleGetAspectRatio(node);
    }

    // --- [ YGRoundValueToPixelGrid ] ---

    /** {@code float YGRoundValueToPixelGrid(double value, double pointScaleFactor, bool forceCeil, bool forceFloor)} */
    public static float YGRoundValueToPixelGrid(double value, double pointScaleFactor, @NativeType("bool") boolean forceCeil, @NativeType("bool") boolean forceFloor) {
        return $.RoundValueToPixelGrid(value, pointScaleFactor, forceCeil, forceFloor);
    }

    // --- [ YGValueAuto ] ---

    private static YGValue YGValueAuto(YGValue __result) {
        memCopy(YOGA.getFunctionAddress("YGValueAuto"), __result.address(), YGValue.SIZEOF);
        return __result;
    }

    /** {@code YGValue YGValueAuto(void)} */
    public static final YGValue YGValueAuto = YGValueAuto(YGValue.create());

    // --- [ YGValueUndefined ] ---

    private static YGValue YGValueUndefined(YGValue __result) {
        memCopy(YOGA.getFunctionAddress("YGValueUndefined"), __result.address(), YGValue.SIZEOF);
        return __result;
    }

    /** {@code YGValue YGValueUndefined(void)} */
    public static final YGValue YGValueUndefined = YGValueUndefined(YGValue.create());

    // --- [ YGValueZero ] ---

    private static YGValue YGValueZero(YGValue __result) {
        memCopy(YOGA.getFunctionAddress("YGValueZero"), __result.address(), YGValue.SIZEOF);
        return __result;
    }

    /** {@code YGValue YGValueZero(void)} */
    public static final YGValue YGValueZero = YGValueZero(YGValue.create());

    // --- [ YGFloatIsUndefined ] ---

    /** {@code bool YGFloatIsUndefined(float value)} */
    public static @NativeType("bool") boolean YGFloatIsUndefined(float value) {
        return $.FloatIsUndefined(value);
    }

    // --- [ YGAlignToString ] ---

    /** {@code char const * YGAlignToString(YGAlign value)} */
    public static @NativeType("char const *") String YGAlignToString(@NativeType("YGAlign") int value) {
        var __result = $.AlignToString(value);
        return memASCII(__result);
    }

    // --- [ YGDimensionToString ] ---

    /** {@code char const * YGDimensionToString(YGDimension value)} */
    public static @NativeType("char const *") String YGDimensionToString(@NativeType("YGDimension") int value) {
        var __result = $.DimensionToString(value);
        return memASCII(__result);
    }

    // --- [ YGDirectionToString ] ---

    /** {@code char const * YGDirectionToString(YGDirection value)} */
    public static @NativeType("char const *") String YGDirectionToString(@NativeType("YGDirection") int value) {
        var __result = $.DirectionToString(value);
        return memASCII(__result);
    }

    // --- [ YGDisplayToString ] ---

    /** {@code char const * YGDisplayToString(YGDisplay value)} */
    public static @NativeType("char const *") String YGDisplayToString(@NativeType("YGDisplay") int value) {
        var __result = $.DisplayToString(value);
        return memASCII(__result);
    }

    // --- [ YGEdgeToString ] ---

    /** {@code char const * YGEdgeToString(YGEdge value)} */
    public static @NativeType("char const *") String YGEdgeToString(@NativeType("YGEdge") int value) {
        var __result = $.EdgeToString(value);
        return memASCII(__result);
    }

    // --- [ YGErrataToString ] ---

    /** {@code char const * YGErrataToString(YGErrata value)} */
    public static @NativeType("char const *") String YGErrataToString(@NativeType("YGErrata") int value) {
        var __result = $.ErrataToString(value);
        return memASCII(__result);
    }

    // --- [ YGExperimentalFeatureToString ] ---

    /** {@code char const * YGExperimentalFeatureToString(YGExperimentalFeature value)} */
    public static @NativeType("char const *") String YGExperimentalFeatureToString(@NativeType("YGExperimentalFeature") int value) {
        var __result = $.ExperimentalFeatureToString(value);
        return memASCII(__result);
    }

    // --- [ YGFlexDirectionToString ] ---

    /** {@code char const * YGFlexDirectionToString(YGFlexDirection value)} */
    public static @NativeType("char const *") String YGFlexDirectionToString(@NativeType("YGFlexDirection") int value) {
        var __result = $.FlexDirectionToString(value);
        return memASCII(__result);
    }

    // --- [ YGGutterToString ] ---

    /** {@code char const * YGGutterToString(YGGutter value)} */
    public static @NativeType("char const *") String YGGutterToString(@NativeType("YGGutter") int value) {
        var __result = $.GutterToString(value);
        return memASCII(__result);
    }

    // --- [ YGJustifyToString ] ---

    /** {@code char const * YGJustifyToString(YGJustify value)} */
    public static @NativeType("char const *") String YGJustifyToString(@NativeType("YGJustify") int value) {
        var __result = $.JustifyToString(value);
        return memASCII(__result);
    }

    // --- [ YGLogLevelToString ] ---

    /** {@code char const * YGLogLevelToString(YGLogLevel value)} */
    public static @NativeType("char const *") String YGLogLevelToString(@NativeType("YGLogLevel") int value) {
        var __result = $.LogLevelToString(value);
        return memASCII(__result);
    }

    // --- [ YGMeasureModeToString ] ---

    /** {@code char const * YGMeasureModeToString(YGMeasureMode value)} */
    public static @NativeType("char const *") String YGMeasureModeToString(@NativeType("YGMeasureMode") int value) {
        var __result = $.MeasureModeToString(value);
        return memASCII(__result);
    }

    // --- [ YGNodeTypeToString ] ---

    /** {@code char const * YGNodeTypeToString(YGNodeType value)} */
    public static @NativeType("char const *") String YGNodeTypeToString(@NativeType("YGNodeType") int value) {
        var __result = $.NodeTypeToString(value);
        return memASCII(__result);
    }

    // --- [ YGOverflowToString ] ---

    /** {@code char const * YGOverflowToString(YGOverflow value)} */
    public static @NativeType("char const *") String YGOverflowToString(@NativeType("YGOverflow") int value) {
        var __result = $.OverflowToString(value);
        return memASCII(__result);
    }

    // --- [ YGPositionTypeToString ] ---

    /** {@code char const * YGPositionTypeToString(YGPositionType value)} */
    public static @NativeType("char const *") String YGPositionTypeToString(@NativeType("YGPositionType") int value) {
        var __result = $.PositionTypeToString(value);
        return memASCII(__result);
    }

    // --- [ YGUnitToString ] ---

    /** {@code char const * YGUnitToString(YGUnit value)} */
    public static @NativeType("char const *") String YGUnitToString(@NativeType("YGUnit") int value) {
        var __result = $.UnitToString(value);
        return memASCII(__result);
    }

    // --- [ YGWrapToString ] ---

    /** {@code char const * YGWrapToString(YGWrap value)} */
    public static @NativeType("char const *") String YGWrapToString(@NativeType("YGWrap") int value) {
        var __result = $.WrapToString(value);
        return memASCII(__result);
    }

}