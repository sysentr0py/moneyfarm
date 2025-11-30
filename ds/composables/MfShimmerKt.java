package com.moneyfarm.ds.composables;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.accompanist.placeholder.PlaceholderHighlight;
import com.moneyfarm.ds.accompanist.placeholder.PlaceholderHighlightKt;
import com.moneyfarm.ds.accompanist.placeholder.PlaceholderKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfShimmer.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0093\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052*\b\u0002\u0010\t\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2*\b\u0002\u0010\u0010\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"mfShimmer", "Landroidx/compose/ui/Modifier;", "visible", "", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "shape", "Landroidx/compose/ui/graphics/Shape;", "highlightColor", "placeholderFadeTransitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "contentFadeTransitionSpec", "mfShimmer-FAJjwEA", "(Landroidx/compose/ui/Modifier;ZJLandroidx/compose/ui/graphics/Shape;JLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfShimmerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final SpringSpec mfShimmer_FAJjwEA$lambda$0(Transition.Segment segment, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        composer.startReplaceGroup(-1827596973);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1827596973, i, -1, "com.moneyfarm.ds.composables.mfShimmer.<anonymous> (MfShimmer.kt:24)");
        }
        SpringSpec spring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return spring$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpringSpec mfShimmer_FAJjwEA$lambda$1(Transition.Segment segment, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        composer.startReplaceGroup(-512522867);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-512522867, i, -1, "com.moneyfarm.ds.composables.mfShimmer.<anonymous> (MfShimmer.kt:25)");
        }
        SpringSpec spring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return spring$default;
    }

    /* renamed from: mfShimmer-FAJjwEA, reason: not valid java name */
    public static final Modifier m12098mfShimmerFAJjwEA(Modifier mfShimmer, boolean z, long j, Shape shape, long j2, Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> function3, Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> function32, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(mfShimmer, "$this$mfShimmer");
        ComposerKt.sourceInformationMarkerStart(composer, 1129220271, "C(mfShimmer)N(visible,color:c#ui.graphics.Color,shape,highlightColor:c#ui.graphics.Color,placeholderFadeTransitionSpec,contentFadeTransitionSpec)21@885L6,23@997L6:MfShimmer.kt#o4hur0");
        boolean z2 = (i2 & 1) != 0 ? true : z;
        long m12585getLight0d7_KjU = (i2 & 2) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12585getLight0d7_KjU() : j;
        Shape rectangleShape = (i2 & 4) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long m12634getRegular0d7_KjU = (i2 & 8) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU() : j2;
        Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> function33 = (i2 & 16) != 0 ? new Function3() { // from class: com.moneyfarm.ds.composables.MfShimmerKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                SpringSpec mfShimmer_FAJjwEA$lambda$0;
                mfShimmer_FAJjwEA$lambda$0 = MfShimmerKt.mfShimmer_FAJjwEA$lambda$0((Transition.Segment) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return mfShimmer_FAJjwEA$lambda$0;
            }
        } : function3;
        Function3<? super Transition.Segment<Boolean>, ? super Composer, ? super Integer, ? extends FiniteAnimationSpec<Float>> function34 = (i2 & 32) != 0 ? new Function3() { // from class: com.moneyfarm.ds.composables.MfShimmerKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                SpringSpec mfShimmer_FAJjwEA$lambda$1;
                mfShimmer_FAJjwEA$lambda$1 = MfShimmerKt.mfShimmer_FAJjwEA$lambda$1((Transition.Segment) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return mfShimmer_FAJjwEA$lambda$1;
            }
        } : function32;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1129220271, i, -1, "com.moneyfarm.ds.composables.mfShimmer (MfShimmer.kt:26)");
        }
        Modifier m11284placeholdercf5BqRc = PlaceholderKt.m11284placeholdercf5BqRc(mfShimmer, z2, m12585getLight0d7_KjU, rectangleShape, PlaceholderHighlightKt.m11281shimmerRPmYEkk$default(PlaceholderHighlight.INSTANCE, m12634getRegular0d7_KjU, null, 0.0f, 6, null), function33, function34);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m11284placeholdercf5BqRc;
    }
}
