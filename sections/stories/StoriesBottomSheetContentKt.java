package com.moneyfarm.sections.stories;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import com.moneyfarm.R;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.stories.StoriesContentUIModel;
import com.moneyfarm.ui.models.ImageModel;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import com.rudderstack.android.sdk.core.MessageType;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StoriesBottomSheetContent.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\u001a\u0080\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001f\u001a=\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010#\u001a)\u0010$\u001a\u00020\u00052\b\b\u0001\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010(\u001a3\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020-H\u0003¢\u0006\u0004\b.\u0010/\u001a\r\u00100\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\u001a\u0015\u00102\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u00103\u001a\r\u00104\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\u001a\r\u00105\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\u001a\r\u00106\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\u001a\r\u00107\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\u001a\r\u00108\u001a\u00020\u0005H\u0003¢\u0006\u0002\u00101\"\u0015\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u00069²\u0006\n\u0010\u001e\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002"}, d2 = {"MaxBgImageSize", "Landroidx/compose/ui/unit/Dp;", "getMaxBgImageSize", "()F", "StoriesBottomSheetContent", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "hint", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Hint;", "onClose", "Lkotlin/Function0;", "onTrackStep", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", AnalyticsPropertyKeys.STEP, "onTrackNext", "onTrackPrev", "modifier", "Landroidx/compose/ui/Modifier;", "selectedIndex", "(Lcom/moneyfarm/sections/stories/StoriesContentUIModel;Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Hint;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/Composer;II)V", "PageImage", "image", "Lcom/moneyfarm/ui/models/ImageModel;", "(Lcom/moneyfarm/ui/models/ImageModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Indicator", "itemsCount", "currentIndex", "(IILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Content", MessageType.PAGE, "Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Page;", "(Lcom/moneyfarm/sections/stories/StoriesContentUIModel;Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Page;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HintColumn", "imageRes", "text", "", "(ILjava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Hint", "prevLabel", "nextLabel", "dividerColor", "Landroidx/compose/ui/graphics/Color;", "Hint-ww6aTOc", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "IndicatorPreview", "(Landroidx/compose/runtime/Composer;I)V", "Preview", "(Lcom/moneyfarm/sections/stories/StoriesContentUIModel;Landroidx/compose/runtime/Composer;I)V", "StoriesBottomSheetContentPreview", "StoriesBottomSheetContentWithFooterPreview", "StoriesBottomSheetContentWithScoreBoxPreview", "StoriesBottomSheetContentWithFooterAndScoreBoxPreview", "HintPreview", "app_playStoreRelease", "isHintEnabled", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesBottomSheetContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$25(StoriesContentUIModel storiesContentUIModel, StoriesContentUIModel.Page page, int i, Function0 function0, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        Content(storiesContentUIModel, page, i, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HintColumn$lambda$27(int i, String str, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        HintColumn(i, str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HintPreview$lambda$47(int i, Composer composer, int i2) {
        HintPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hint_ww6aTOc$lambda$31(String str, String str2, Modifier modifier, long j, int i, int i2, Composer composer, int i3) {
        m20888Hintww6aTOc(str, str2, modifier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Indicator$lambda$17(int i, int i2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        Indicator(i, i2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndicatorPreview$lambda$32(int i, Composer composer, int i2) {
        IndicatorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageImage$lambda$15(ImageModel imageModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PageImage(imageModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$42(StoriesContentUIModel storiesContentUIModel, int i, Composer composer, int i2) {
        Preview(storiesContentUIModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContent$lambda$13(StoriesContentUIModel storiesContentUIModel, StoriesContentUIModel.Hint hint, Function0 function0, Function1 function1, Function0 function02, Function0 function03, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        StoriesBottomSheetContent(storiesContentUIModel, hint, function0, function1, function02, function03, modifier, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContentPreview$lambda$43(int i, Composer composer, int i2) {
        StoriesBottomSheetContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContentWithFooterAndScoreBoxPreview$lambda$46(int i, Composer composer, int i2) {
        StoriesBottomSheetContentWithFooterAndScoreBoxPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContentWithFooterPreview$lambda$44(int i, Composer composer, int i2) {
        StoriesBottomSheetContentWithFooterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContentWithScoreBoxPreview$lambda$45(int i, Composer composer, int i2) {
        StoriesBottomSheetContentWithScoreBoxPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StoriesBottomSheetContent(final StoriesContentUIModel model, final StoriesContentUIModel.Hint hint, final Function0<Unit> onClose, final Function1<? super Integer, Unit> onTrackStep, final Function0<Unit> onTrackNext, final Function0<Unit> onTrackPrev, Modifier modifier, int i, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Composer composer2;
        final int i7;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onTrackStep, "onTrackStep");
        Intrinsics.checkNotNullParameter(onTrackNext, "onTrackNext");
        Intrinsics.checkNotNullParameter(onTrackPrev, "onTrackPrev");
        Composer startRestartGroup = composer.startRestartGroup(-454392401);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoriesBottomSheetContent)N(model,hint,onClose,onTrackStep,onTrackNext,onTrackPrev,modifier,selectedIndex)77@3197L71,77@3180L88,78@3311L32,78@3294L49,81@3419L73,81@3390L102,89@3684L6,91@3754L1729,85@3498L1985:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(model) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(hint) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(onTrackStep) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(onTrackNext) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(onTrackPrev) ? 131072 : 65536;
        }
        int i8 = i3 & 64;
        if (i8 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 1048576 : 524288;
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
                i6 = i;
            } else {
                i6 = i;
                if ((i2 & 12582912) == 0) {
                    i4 |= startRestartGroup.changed(i6) ? 8388608 : 4194304;
                }
            }
            if (startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                i7 = i6;
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                final int i9 = i5 != 0 ? 0 : i6;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-454392401, i4, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContent (StoriesBottomSheetContent.kt:76)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1415577910, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
                boolean changedInstance = ((29360128 & i4) == 8388608) | startRestartGroup.changedInstance(model);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableIntState StoriesBottomSheetContent$lambda$1$lambda$0;
                            StoriesBottomSheetContent$lambda$1$lambda$0 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$1$lambda$0(i9, model);
                            return StoriesBottomSheetContent$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
                Object[] objArr2 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1415581519, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
                boolean z = (i4 & b.p) == 32;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState StoriesBottomSheetContent$lambda$5$lambda$4;
                            StoriesBottomSheetContent$lambda$5$lambda$4 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$5$lambda$4(StoriesContentUIModel.Hint.this);
                            return StoriesBottomSheetContent$lambda$5$lambda$4;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 0);
                final StoriesContentUIModel.Page page = model.getPages().get(StoriesBottomSheetContent$lambda$2(mutableIntState));
                Integer valueOf = Integer.valueOf(StoriesBottomSheetContent$lambda$2(mutableIntState));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1415585016, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
                boolean changed = ((i4 & 7168) == 2048) | startRestartGroup.changed(mutableIntState);
                StoriesBottomSheetContentKt$StoriesBottomSheetContent$1$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new StoriesBottomSheetContentKt$StoriesBottomSheetContent$1$1(onTrackStep, mutableIntState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                float f = 16;
                composer2 = startRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(WindowInsetsPadding_androidKt.safeDrawingPadding(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null), RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), 0.0f, 0.0f, 12, null)), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), null, 2, null)), null, false, ComposableLambdaKt.rememberComposableLambda(1580345989, true, new Function3() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit StoriesBottomSheetContent$lambda$12;
                        StoriesBottomSheetContent$lambda$12 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$12(StoriesContentUIModel.Page.this, model, onClose, mutableIntState, onTrackNext, onTrackPrev, mutableState, hint, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return StoriesBottomSheetContent$lambda$12;
                    }
                }, startRestartGroup, 54), composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i7 = i9;
            }
            final Modifier modifier3 = modifier2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StoriesBottomSheetContent$lambda$13;
                        StoriesBottomSheetContent$lambda$13 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$13(StoriesContentUIModel.this, hint, onClose, onTrackStep, onTrackNext, onTrackPrev, modifier3, i7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return StoriesBottomSheetContent$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
        }
        final Modifier modifier32 = modifier2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState StoriesBottomSheetContent$lambda$1$lambda$0(int i, StoriesContentUIModel storiesContentUIModel) {
        return SnapshotIntStateKt.mutableIntStateOf(RangesKt.coerceIn(i, (ClosedRange<Integer>) new IntRange(0, CollectionsKt.getLastIndex(storiesContentUIModel.getPages()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int StoriesBottomSheetContent$lambda$2(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState StoriesBottomSheetContent$lambda$5$lambda$4(StoriesContentUIModel.Hint hint) {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(hint != null), null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean StoriesBottomSheetContent$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StoriesBottomSheetContent$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContent$lambda$12(StoriesContentUIModel.Page page, StoriesContentUIModel storiesContentUIModel, Function0 function0, MutableIntState mutableIntState, Function0 function02, Function0 function03, final MutableState mutableState, final StoriesContentUIModel.Hint hint, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C92@3764L253,107@4259L574,100@4027L816,128@5025L452,124@4853L624:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1580345989, i2, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContent.<anonymous> (StoriesBottomSheetContent.kt:92)");
            }
            float f = 360;
            PageImage(page.getImage(), BoxWithConstraints.align(PaddingKt.m1221padding3ABfNKs(SizeKt.m1277sizeInqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), 3, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), Alignment.INSTANCE.getBottomCenter()), composer, 0, 0);
            int StoriesBottomSheetContent$lambda$2 = StoriesBottomSheetContent$lambda$2(mutableIntState);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1705910621, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
            boolean changed = ((i2 & 14) == 4) | composer.changed(mutableIntState) | composer.changedInstance(storiesContentUIModel) | composer.changed(function02) | composer.changed(function03);
            StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1 rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1(BoxWithConstraints, storiesContentUIModel, function02, function03, mutableIntState);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Content(storiesContentUIModel, page, StoriesBottomSheetContent$lambda$2, function0, SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue), composer, 0, 0);
            AnimatedVisibilityKt.AnimatedVisibility(StoriesBottomSheetContent$lambda$6(mutableState), (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(0, 0, null, 7, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(0, 0, null, 7, null), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-432801443, true, new Function3() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit StoriesBottomSheetContent$lambda$12$lambda$11;
                    StoriesBottomSheetContent$lambda$12$lambda$11 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$12$lambda$11(StoriesContentUIModel.Hint.this, mutableState, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return StoriesBottomSheetContent$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesBottomSheetContent$lambda$12$lambda$11(StoriesContentUIModel.Hint hint, MutableState mutableState, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        String nextLabel;
        String prevLabel;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C134@5258L195,129@5039L428:StoriesBottomSheetContent.kt#xgrwfc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-432801443, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContent.<anonymous>.<anonymous> (StoriesBottomSheetContent.kt:129)");
        }
        String str = (hint == null || (prevLabel = hint.getPrevLabel()) == null) ? "" : prevLabel;
        String str2 = (hint == null || (nextLabel = hint.getNextLabel()) == null) ? "" : nextLabel;
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 689648640, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
        boolean changed = composer.changed(hint) | composer.changed(mutableState);
        StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1 rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1(hint, mutableState);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        m20888Hintww6aTOc(str, str2, SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue), 0L, composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void PageImage(final ImageModel imageModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1877402137);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageImage)N(image,modifier):StoriesBottomSheetContent.kt#xgrwfc");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(imageModel) : startRestartGroup.changedInstance(imageModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1877402137, i3, -1, "com.moneyfarm.sections.stories.PageImage (StoriesBottomSheetContent.kt:151)");
                }
                if (imageModel instanceof ImageModel.Drawable) {
                    startRestartGroup.startReplaceGroup(-297184956);
                    ComposerKt.sourceInformation(startRestartGroup, "153@5791L28,152@5776L157");
                    ImageKt.Image(PainterResources_androidKt.painterResource(((ImageModel.Drawable) imageModel).m21355unboximpl(), startRestartGroup, 0), (String) null, modifier2, (Alignment) null, ContentScale.INSTANCE.getInside(), 0.0f, (ColorFilter) null, startRestartGroup, ((i3 << 3) & 896) | 24624, 104);
                    startRestartGroup.endReplaceGroup();
                } else if (imageModel instanceof ImageModel.Remote) {
                    startRestartGroup.startReplaceGroup(-297178602);
                    ComposerKt.sourceInformation(startRestartGroup, "160@6025L7,159@5963L527");
                    startRestartGroup.startReplaceGroup(-297175263);
                    ComposerKt.sourceInformation(startRestartGroup, "163@6124L7");
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ImageRequest.Builder data = new ImageRequest.Builder((Context) consume).data(((ImageModel.Remote) imageModel).m21362unboximpl());
                    ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localInspectionMode);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (((Boolean) consume2).booleanValue()) {
                        ImageRequests_androidKt.placeholder(data, R.drawable.story_illustration_preview_placeholder);
                        ImageRequests_androidKt.error(data, R.drawable.story_illustration_preview_placeholder);
                    }
                    startRestartGroup.endReplaceGroup();
                    SingletonAsyncImageKt.m9925AsyncImage10Xjiaw(ImageRequestsKt.crossfade(data, true).build(), null, modifier2, null, null, null, ContentScale.INSTANCE.getInside(), 0.0f, null, 0, false, startRestartGroup, ((i3 << 3) & 896) | 1572912, 0, 1976);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (imageModel != null) {
                        startRestartGroup.startReplaceGroup(-297185774);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-297161813);
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageImage$lambda$15;
                        PageImage$lambda$15 = StoriesBottomSheetContentKt.PageImage$lambda$15(ImageModel.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PageImage$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Indicator(final int i, final int i2, Modifier modifier, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        long m12585getLight0d7_KjU;
        Composer startRestartGroup = composer.startRestartGroup(-1154503020);
        ComposerKt.sourceInformation(startRestartGroup, "C(Indicator)N(itemsCount,currentIndex,modifier)186@6868L679:StoriesBottomSheetContent.kt#xgrwfc");
        int i5 = (i3 & 6) == 0 ? (startRestartGroup.changed(i) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changed(i2) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            modifier2 = modifier;
            i5 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i5 & 147) == 146, i5 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1154503020, i5, -1, "com.moneyfarm.sections.stories.Indicator (StoriesBottomSheetContent.kt:185)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -666666548, "C:StoriesBottomSheetContent.kt#xgrwfc");
                startRestartGroup.startReplaceGroup(-437147369);
                ComposerKt.sourceInformation(startRestartGroup, "*191@7038L493");
                for (int i7 = 0; i7 < i; i7++) {
                    Modifier clip = ClipKt.clip(RowScope.weight$default(rowScopeInstance, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(2)), 1.0f, false, 2, null), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(1)));
                    if (i7 <= i2) {
                        startRestartGroup.startReplaceGroup(-666391703);
                        ComposerKt.sourceInformation(startRestartGroup, "198@7326L6");
                        m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU();
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(-666281653);
                        ComposerKt.sourceInformation(startRestartGroup, "200@7437L6");
                        m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU();
                        startRestartGroup.endReplaceGroup();
                    }
                    BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(clip, m12585getLight0d7_KjU, null, 2, null), startRestartGroup, 0);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final Modifier modifier3 = companion;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Indicator$lambda$17;
                        Indicator$lambda$17 = StoriesBottomSheetContentKt.Indicator$lambda$17(i, i2, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        return Indicator$lambda$17;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i5 & 147) == 146, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Content(StoriesContentUIModel storiesContentUIModel, StoriesContentUIModel.Page page, final int i, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i2, final int i3) {
        final StoriesContentUIModel storiesContentUIModel2;
        int i4;
        StoriesContentUIModel.Page page2;
        Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        float m12346getXsD9Ej5fM;
        Composer startRestartGroup = composer.startRestartGroup(-1618008153);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(model,page,currentIndex,onClose,modifier)217@7943L2377:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i2 & 6) == 0) {
            storiesContentUIModel2 = storiesContentUIModel;
            i4 = (startRestartGroup.changedInstance(storiesContentUIModel2) ? 4 : 2) | i2;
        } else {
            storiesContentUIModel2 = storiesContentUIModel;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            page2 = page;
            i4 |= startRestartGroup.changedInstance(page2) ? 32 : 16;
        } else {
            page2 = page;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1618008153, i4, -1, "com.moneyfarm.sections.stories.Content (StoriesBottomSheetContent.kt:216)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2031825527, "C218@7981L346,232@8425L13,230@8337L390,242@8737L181:StoriesBottomSheetContent.kt#xgrwfc");
                Modifier modifier3 = companion;
                Indicator(storiesContentUIModel2.getPages().size(), i, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), startRestartGroup, (i4 >> 3) & b.p, 0);
                Modifier align = columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042847786, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
                boolean z = (i4 & 7168) == 2048;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Content$lambda$24$lambda$19$lambda$18;
                            Content$lambda$24$lambda$19$lambda$18 = StoriesBottomSheetContentKt.Content$lambda$24$lambda$19$lambda$18(Function0.this);
                            return Content$lambda$24$lambda$19$lambda$18;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                IconButtonKt.IconButton((Function0) rememberedValue, align, false, null, ComposableSingletons$StoriesBottomSheetContentKt.INSTANCE.m20876getLambda$1398870471$app_playStoreRelease(), startRestartGroup, 24576, 12);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(page2.getMarkdown(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, 0, 0, 0, 0, startRestartGroup, 0, 124);
                startRestartGroup = startRestartGroup;
                Function2<Composer, Integer, Unit> customContent = page2.getCustomContent();
                if (customContent == null) {
                    startRestartGroup.startReplaceGroup(-2030934775);
                } else {
                    startRestartGroup.startReplaceGroup(-2030934774);
                    ComposerKt.sourceInformation(startRestartGroup, "*250@8983L50,251@9046L15");
                    SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), startRestartGroup, 0);
                    customContent.invoke(startRestartGroup, 0);
                }
                startRestartGroup.endReplaceGroup();
                String footer = page2.getFooter();
                if (footer == null) {
                    startRestartGroup.startReplaceGroup(-2030782255);
                } else {
                    startRestartGroup.startReplaceGroup(-2030782254);
                    ComposerKt.sourceInformation(startRestartGroup, "*255@9122L50,261@9359L10,262@9418L6,257@9186L269");
                    SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), startRestartGroup, 0);
                    TextKt.m2626Text4IGK_g(footer, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65528);
                    startRestartGroup = startRestartGroup;
                }
                startRestartGroup.endReplaceGroup();
                startRestartGroup.startReplaceGroup(1042882801);
                ComposerKt.sourceInformation(startRestartGroup, "*267@9529L38");
                List<StoriesContentUIModel.CTA> callToActions = page2.getCallToActions();
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                startRestartGroup.startReplaceGroup(1042885922);
                ComposerKt.sourceInformation(startRestartGroup, "*270@9642L648");
                int i6 = 0;
                for (Object obj : callToActions) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    StoriesContentUIModel.CTA cta = (StoriesContentUIModel.CTA) obj;
                    String label = cta.getLabel();
                    ButtonSimpleStyle style = cta.getStyle();
                    Function0<Unit> callback = cta.getCallback();
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    float m12343getMD9Ej5fM = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    float m12343getMD9Ej5fM2 = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    if (i6 == CollectionsKt.getLastIndex(callToActions)) {
                        m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                    } else {
                        m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                    }
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(fillMaxWidth$default, m12343getMD9Ej5fM, 0.0f, m12343getMD9Ej5fM2, m12346getXsD9Ej5fM, 2, null);
                    Composer composer2 = startRestartGroup;
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(label, m1225paddingqDBjuR0$default, style, null, null, null, false, false, callback, composer2, 0, 248);
                    startRestartGroup = composer2;
                    i6 = i7;
                }
                startRestartGroup.endReplaceGroup();
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final StoriesContentUIModel.Page page3 = page2;
                final Modifier modifier4 = modifier2;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit Content$lambda$25;
                        Content$lambda$25 = StoriesBottomSheetContentKt.Content$lambda$25(StoriesContentUIModel.this, page3, i, function0, modifier4, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        return Content$lambda$25;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i4 & 9363) == 9362, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$24$lambda$19$lambda$18(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void HintColumn(final int i, final String str, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        String str2;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(1948538868);
        ComposerKt.sourceInformation(startRestartGroup, "C(HintColumn)N(imageRes,text,modifier)299@10628L583:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= startRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1948538868, i4, -1, "com.moneyfarm.sections.stories.HintColumn (StoriesBottomSheetContent.kt:298)");
                }
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -161154682, "C305@10819L30,306@10909L6,304@10790L195,312@11119L10,313@11169L6,309@10994L211:StoriesBottomSheetContent.kt#xgrwfc");
                ImageKt.Image(PainterResources_androidKt.painterResource(i, startRestartGroup, i4 & 14), (String) null, (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6145tintxETnrds$default(ColorFilter.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12667getReversed0d7_KjU(), 0, 2, null), startRestartGroup, 48, 60);
                composer2 = startRestartGroup;
                Modifier modifier5 = modifier4;
                TextKt.m2626Text4IGK_g(str2, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12667getReversed0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH3(), composer2, (i4 >> 3) & 14, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HintColumn$lambda$27;
                        HintColumn$lambda$27 = StoriesBottomSheetContentKt.HintColumn$lambda$27(i, str, modifier3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return HintColumn$lambda$27;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x006b  */
    /* renamed from: Hint-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m20888Hintww6aTOc(final String str, final String str2, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        Modifier modifier2;
        long j2;
        final Modifier modifier3;
        final long j3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-664670403);
        ComposerKt.sourceInformation(startRestartGroup, "C(Hint)N(prevLabel,nextLabel,modifier,dividerColor:c#ui.graphics.Color)327@11572L6,324@11475L1076:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str3 = str2;
            i3 |= startRestartGroup.changed(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) != 0) {
                j2 = j;
                i3 |= ((i2 & 8) == 0 && startRestartGroup.changed(j2)) ? 2048 : 1024;
            } else {
                j2 = j;
            }
            if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "323@11441L6");
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    companion = modifier2;
                } else {
                    companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 8) != 0) {
                        j2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12667getReversed0d7_KjU();
                        i3 &= -7169;
                    }
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-664670403, i3, -1, "com.moneyfarm.sections.stories.Hint (StoriesBottomSheetContent.kt:323)");
                }
                float f = 16;
                Modifier m645backgroundbw27NRU = BackgroundKt.m645backgroundbw27NRU(companion, Color.m6103copywmQWz5c$default(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), 0.0f, 0.0f, 12, null));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m645backgroundbw27NRU);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -903650090, "C331@11733L198,343@12053L283,339@11941L395,352@12346L199:StoriesBottomSheetContent.kt#xgrwfc");
                final long j4 = j2;
                HintColumn(R.drawable.ic_touch_left_hand, str, RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), startRestartGroup, (i3 << 3) & b.p, 0);
                Modifier m1278width3ABfNKs = SizeKt.m1278width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(1));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -29140292, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
                boolean z = (((i3 & 7168) ^ 3072) > 2048 && startRestartGroup.changed(j4)) || (i3 & 3072) == 2048;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Hint_ww6aTOc$lambda$30$lambda$29$lambda$28;
                            Hint_ww6aTOc$lambda$30$lambda$29$lambda$28 = StoriesBottomSheetContentKt.Hint_ww6aTOc$lambda$30$lambda$29$lambda$28(j4, (DrawScope) obj);
                            return Hint_ww6aTOc$lambda$30$lambda$29$lambda$28;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                CanvasKt.Canvas(m1278width3ABfNKs, (Function1) rememberedValue, startRestartGroup, 6);
                HintColumn(R.drawable.ic_touch_right_hand, str3, RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), startRestartGroup, i3 & b.p, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                j3 = j4;
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = j2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Hint_ww6aTOc$lambda$31;
                        Hint_ww6aTOc$lambda$31 = StoriesBottomSheetContentKt.Hint_ww6aTOc$lambda$31(str, str2, modifier3, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Hint_ww6aTOc$lambda$31;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) != 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final void IndicatorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1107999965);
        ComposerKt.sourceInformation(startRestartGroup, "C(IndicatorPreview)365@12613L408:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1107999965, i, -1, "com.moneyfarm.sections.stories.IndicatorPreview (StoriesBottomSheetContent.kt:364)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$StoriesBottomSheetContentKt.INSTANCE.getLambda$998625249$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IndicatorPreview$lambda$32;
                    IndicatorPreview$lambda$32 = StoriesBottomSheetContentKt.IndicatorPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return IndicatorPreview$lambda$32;
                }
            });
        }
    }

    private static final void Preview(final StoriesContentUIModel storiesContentUIModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-194097827);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(model)384@13108L219,384@13093L234:StoriesBottomSheetContent.kt#xgrwfc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(storiesContentUIModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-194097827, i2, -1, "com.moneyfarm.sections.stories.Preview (StoriesBottomSheetContent.kt:383)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(15792737, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$41;
                    Preview$lambda$41 = StoriesBottomSheetContentKt.Preview$lambda$41(StoriesContentUIModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$41;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$42;
                    Preview$lambda$42 = StoriesBottomSheetContentKt.Preview$lambda$42(StoriesContentUIModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$42;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$41(StoriesContentUIModel storiesContentUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C388@13219L2,389@13249L2,390@13279L2,391@13309L2,385@13118L203:StoriesBottomSheetContent.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(15792737, i, -1, "com.moneyfarm.sections.stories.Preview.<anonymous> (StoriesBottomSheetContent.kt:385)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -2003045373, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2003044413, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$41$lambda$36$lambda$35;
                        Preview$lambda$41$lambda$36$lambda$35 = StoriesBottomSheetContentKt.Preview$lambda$41$lambda$36$lambda$35(((Integer) obj).intValue());
                        return Preview$lambda$41$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2003043453, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2003042493, "CC(remember):StoriesBottomSheetContent.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            StoriesBottomSheetContent(storiesContentUIModel, null, function0, function1, function02, (Function0) rememberedValue4, null, 0, composer, 224688, 192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$41$lambda$36$lambda$35(int i) {
        return Unit.INSTANCE;
    }

    private static final void StoriesBottomSheetContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(281783334);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoriesBottomSheetContentPreview)399@13405L53:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(281783334, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContentPreview (StoriesBottomSheetContent.kt:398)");
            }
            Preview(StoriesContentUIModelDummyKt.dummyStories$default(StoriesContentUIModel.INSTANCE, false, false, 3, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoriesBottomSheetContentPreview$lambda$43;
                    StoriesBottomSheetContentPreview$lambda$43 = StoriesBottomSheetContentKt.StoriesBottomSheetContentPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoriesBottomSheetContentPreview$lambda$43;
                }
            });
        }
    }

    private static final void StoriesBottomSheetContentWithFooterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1087083399);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoriesBottomSheetContentWithFooterPreview)405@13546L70:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087083399, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContentWithFooterPreview (StoriesBottomSheetContent.kt:404)");
            }
            Preview(StoriesContentUIModelDummyKt.dummyStories$default(StoriesContentUIModel.INSTANCE, true, false, 2, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoriesBottomSheetContentWithFooterPreview$lambda$44;
                    StoriesBottomSheetContentWithFooterPreview$lambda$44 = StoriesBottomSheetContentKt.StoriesBottomSheetContentWithFooterPreview$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoriesBottomSheetContentWithFooterPreview$lambda$44;
                }
            });
        }
    }

    private static final void StoriesBottomSheetContentWithScoreBoxPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1532750779);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoriesBottomSheetContentWithScoreBoxPreview)411@13706L72:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1532750779, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContentWithScoreBoxPreview (StoriesBottomSheetContent.kt:410)");
            }
            Preview(StoriesContentUIModelDummyKt.dummyStories$default(StoriesContentUIModel.INSTANCE, false, true, 1, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoriesBottomSheetContentWithScoreBoxPreview$lambda$45;
                    StoriesBottomSheetContentWithScoreBoxPreview$lambda$45 = StoriesBottomSheetContentKt.StoriesBottomSheetContentWithScoreBoxPreview$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoriesBottomSheetContentWithScoreBoxPreview$lambda$45;
                }
            });
        }
    }

    private static final void StoriesBottomSheetContentWithFooterAndScoreBoxPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1242992705);
        ComposerKt.sourceInformation(startRestartGroup, "C(StoriesBottomSheetContentWithFooterAndScoreBoxPreview)417@13877L91:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1242992705, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetContentWithFooterAndScoreBoxPreview (StoriesBottomSheetContent.kt:416)");
            }
            Preview(StoriesContentUIModelDummyKt.dummyStories(StoriesContentUIModel.INSTANCE, true, true), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StoriesBottomSheetContentWithFooterAndScoreBoxPreview$lambda$46;
                    StoriesBottomSheetContentWithFooterAndScoreBoxPreview$lambda$46 = StoriesBottomSheetContentKt.StoriesBottomSheetContentWithFooterAndScoreBoxPreview$lambda$46(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StoriesBottomSheetContentWithFooterAndScoreBoxPreview$lambda$46;
                }
            });
        }
    }

    private static final void HintPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-536689935);
        ComposerKt.sourceInformation(startRestartGroup, "C(HintPreview)423@14025L109:StoriesBottomSheetContent.kt#xgrwfc");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-536689935, i, -1, "com.moneyfarm.sections.stories.HintPreview (StoriesBottomSheetContent.kt:422)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$StoriesBottomSheetContentKt.INSTANCE.getLambda$853597549$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HintPreview$lambda$47;
                    HintPreview$lambda$47 = StoriesBottomSheetContentKt.HintPreview$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return HintPreview$lambda$47;
                }
            });
        }
    }

    private static final float getMaxBgImageSize() {
        return Dp.m8848constructorimpl(360);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hint_ww6aTOc$lambda$30$lambda$29$lambda$28(long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = 4;
        DrawScope.m6669drawLineNGM6Ib0$default(Canvas, j, Offset.m5826constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR & Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR))))), 0.0f, 0, PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{Canvas.mo808toPx0680j_4(Dp.m8848constructorimpl(f)), Canvas.mo808toPx0680j_4(Dp.m8848constructorimpl(f))}, 0.0f, 2, null), 0.0f, null, 0, 472, null);
        return Unit.INSTANCE;
    }
}
