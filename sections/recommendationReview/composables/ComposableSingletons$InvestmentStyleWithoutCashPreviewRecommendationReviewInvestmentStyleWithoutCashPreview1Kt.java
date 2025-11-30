package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt {
    public static final ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt INSTANCE = new ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2109788738 = ComposableLambdaKt.composableLambdaInstance(2109788738, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2109788738$lambda$0;
            lambda_2109788738$lambda$0 = ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt.lambda_2109788738$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2109788738$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2109788738$app_playStoreRelease() {
        return lambda$2109788738;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2109788738$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@799L35:InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2109788738, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1Kt.lambda$2109788738.<anonymous> (InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview1.kt:14)");
            }
            InvestmentStyleKt.InvestmentStyleWithoutCashPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
