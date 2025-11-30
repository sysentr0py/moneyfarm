package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt {
    public static final ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt INSTANCE = new ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt();

    /* renamed from: lambda$-2040764606, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f789lambda$2040764606 = ComposableLambdaKt.composableLambdaInstance(-2040764606, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2040764606$lambda$0;
            lambda__2040764606$lambda$0 = ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt.lambda__2040764606$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2040764606$lambda$0;
        }
    });

    /* renamed from: getLambda$-2040764606$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20704getLambda$2040764606$app_playStoreRelease() {
        return f789lambda$2040764606;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2040764606$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@789L33:TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040764606, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1Kt.lambda$-2040764606.<anonymous> (TimeHorizonLiquidityPlusPreviewRecommendationReviewTimeHorizonLiquidityPlusPreview1.kt:14)");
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
