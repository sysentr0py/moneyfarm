package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt {
    public static final ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt INSTANCE = new ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt();

    /* renamed from: lambda$-1803343048, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f790lambda$1803343048 = ComposableLambdaKt.composableLambdaInstance(-1803343048, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1803343048$lambda$0;
            lambda__1803343048$lambda$0 = ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt.lambda__1803343048$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1803343048$lambda$0;
        }
    });

    /* renamed from: getLambda$-1803343048$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20705getLambda$1803343048$app_playStoreRelease() {
        return f790lambda$1803343048;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1803343048$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@788L33:TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1803343048, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreviewKt.lambda$-1803343048.<anonymous> (TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview.kt:14)");
            }
            TimeHorizonKt.TimeHorizonLiquidityPlusPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
