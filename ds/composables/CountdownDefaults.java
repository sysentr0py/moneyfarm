package com.moneyfarm.ds.composables;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Countdown.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u00020\r¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u00020\u0012¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u00020\r¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b'\u0010\u001fR\u0011\u0010(\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b)\u0010\u001fR\u0011\u0010*\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b+\u0010%R(\u0010,\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.\u0012\u0004\u0012\u0002000-¢\u0006\u0002\b18G¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/moneyfarm/ds/composables/CountdownDefaults;", "", "<init>", "()V", "range", "Lkotlin/ranges/IntRange;", "getRange", "()Lkotlin/ranges/IntRange;", "shape", "Landroidx/compose/foundation/shape/CornerBasedShape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/shape/CornerBasedShape;", "elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", "F", RRWebVideoEvent.JsonKeys.SIZE, "Landroidx/compose/ui/unit/DpSize;", "getSize-MYxV2XQ", "()J", "J", "headerMinHeight", "getHeaderMinHeight-D9Ej5fM", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "getBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "headerColor", "Landroidx/compose/ui/graphics/Color;", "getHeaderColor", "(Landroidx/compose/runtime/Composer;I)J", "headerTextColor", "getHeaderTextColor", "headerTextStyle", "Landroidx/compose/ui/text/TextStyle;", "getHeaderTextStyle", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "backgroundColor", "getBackgroundColor", "contentTextColor", "getContentTextColor", "contentTextStyle", "getContentTextStyle", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "", "Landroidx/compose/animation/ContentTransform;", "Lkotlin/ExtensionFunctionType;", "getAnimationSpec", "(Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function1;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CountdownDefaults {
    private static final long size;
    public static final CountdownDefaults INSTANCE = new CountdownDefaults();
    private static final IntRange range = new IntRange(0, 60);
    private static final float elevation = Dp.m8848constructorimpl(4);
    private static final float headerMinHeight = Dp.m8848constructorimpl(24);

    private CountdownDefaults() {
    }

    static {
        float f = 70;
        size = DpKt.m8870DpSizeYgX7TsA(Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f));
    }

    public final IntRange getRange() {
        return range;
    }

    public final CornerBasedShape getShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1000679836, "C(<get-shape>)202@7505L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1000679836, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-shape> (Countdown.kt:202)");
        }
        CornerBasedShape large = MoneyfarmTheme.INSTANCE.getShapes(composer, 6).getLarge();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return large;
    }

    /* renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m12008getElevationD9Ej5fM() {
        return elevation;
    }

    /* renamed from: getSize-MYxV2XQ, reason: not valid java name */
    public final long m12010getSizeMYxV2XQ() {
        return size;
    }

    /* renamed from: getHeaderMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m12009getHeaderMinHeightD9Ej5fM() {
        return headerMinHeight;
    }

    public final BorderStroke getBorder(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1043453621, "C(<get-border>)209@7729L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1043453621, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-border> (Countdown.kt:207)");
        }
        BorderStroke m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(1), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12585getLight0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m676BorderStrokecXLIe8U;
    }

    public final long getHeaderColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -711400068, "C(<get-headerColor>)211@7827L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-711400068, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-headerColor> (Countdown.kt:211)");
        }
        long m12626getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getReversed().m12626getRegular0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12626getRegular0d7_KjU;
    }

    public final long getHeaderTextColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -2075257322, "C(<get-headerTextColor>)212@7916L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2075257322, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-headerTextColor> (Countdown.kt:212)");
        }
        long m12375getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12375getRegular0d7_KjU;
    }

    public final TextStyle getHeaderTextStyle(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 93737401, "C(<get-headerTextStyle>)213@8013L10:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(93737401, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-headerTextStyle> (Countdown.kt:213)");
        }
        TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getLabel3();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return label3;
    }

    public final long getBackgroundColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 358073790, "C(<get-backgroundColor>)214@8090L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(358073790, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-backgroundColor> (Countdown.kt:214)");
        }
        long m12634getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12634getRegular0d7_KjU;
    }

    public final long getContentTextColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1827945828, "C(<get-contentTextColor>)215@8181L6:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1827945828, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-contentTextColor> (Countdown.kt:215)");
        }
        long m12689getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12689getRegular0d7_KjU;
    }

    public final TextStyle getContentTextStyle(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -225579011, "C(<get-contentTextStyle>)216@8267L10:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-225579011, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-contentTextStyle> (Countdown.kt:216)");
        }
        TextStyle h3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getH3();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return h3;
    }

    public final Function1<AnimatedContentTransitionScope<Integer>, ContentTransform> getAnimationSpec(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1115129420, "C(<get-animationSpec>)218@8391L1249:Countdown.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1115129420, i, -1, "com.moneyfarm.ds.composables.CountdownDefaults.<get-animationSpec> (Countdown.kt:218)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 2102453269, "CC(remember):Countdown.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.CountdownDefaults$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ContentTransform _get_animationSpec_$lambda$5$lambda$4;
                    _get_animationSpec_$lambda$5$lambda$4 = CountdownDefaults._get_animationSpec_$lambda$5$lambda$4((AnimatedContentTransitionScope) obj);
                    return _get_animationSpec_$lambda$5$lambda$4;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1<AnimatedContentTransitionScope<Integer>, ContentTransform> function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ContentTransform _get_animationSpec_$lambda$5$lambda$4(AnimatedContentTransitionScope animatedContentTransitionScope) {
        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "<this>");
        if (((Number) animatedContentTransitionScope.getTargetState()).intValue() > ((Number) animatedContentTransitionScope.getInitialState()).intValue()) {
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(600, 0, null, 6, null), new Function1() { // from class: com.moneyfarm.ds.composables.CountdownDefaults$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int _get_animationSpec_$lambda$5$lambda$4$lambda$0;
                    _get_animationSpec_$lambda$5$lambda$4$lambda$0 = CountdownDefaults._get_animationSpec_$lambda$5$lambda$4$lambda$0(((Integer) obj).intValue());
                    return Integer.valueOf(_get_animationSpec_$lambda$5$lambda$4$lambda$0);
                }
            }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(600, 0, null, 6, null), 0.0f, 2, null)), EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(600, 0, null, 6, null), new Function1() { // from class: com.moneyfarm.ds.composables.CountdownDefaults$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int _get_animationSpec_$lambda$5$lambda$4$lambda$1;
                    _get_animationSpec_$lambda$5$lambda$4$lambda$1 = CountdownDefaults._get_animationSpec_$lambda$5$lambda$4$lambda$1(((Integer) obj).intValue());
                    return Integer.valueOf(_get_animationSpec_$lambda$5$lambda$4$lambda$1);
                }
            }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(600, 0, null, 6, null), 0.0f, 2, null)));
        }
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(600, 0, null, 6, null), new Function1() { // from class: com.moneyfarm.ds.composables.CountdownDefaults$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int _get_animationSpec_$lambda$5$lambda$4$lambda$2;
                _get_animationSpec_$lambda$5$lambda$4$lambda$2 = CountdownDefaults._get_animationSpec_$lambda$5$lambda$4$lambda$2(((Integer) obj).intValue());
                return Integer.valueOf(_get_animationSpec_$lambda$5$lambda$4$lambda$2);
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(600, 0, null, 6, null), 0.0f, 2, null)), EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(600, 0, null, 6, null), new Function1() { // from class: com.moneyfarm.ds.composables.CountdownDefaults$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int _get_animationSpec_$lambda$5$lambda$4$lambda$3;
                _get_animationSpec_$lambda$5$lambda$4$lambda$3 = CountdownDefaults._get_animationSpec_$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue());
                return Integer.valueOf(_get_animationSpec_$lambda$5$lambda$4$lambda$3);
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(600, 0, null, 6, null), 0.0f, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _get_animationSpec_$lambda$5$lambda$4$lambda$0(int i) {
        return i / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _get_animationSpec_$lambda$5$lambda$4$lambda$1(int i) {
        return (-i) / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _get_animationSpec_$lambda$5$lambda$4$lambda$2(int i) {
        return (-i) / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _get_animationSpec_$lambda$5$lambda$4$lambda$3(int i) {
        return i / 2;
    }
}
