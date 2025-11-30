package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt {
    public static final ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt INSTANCE = new ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$496163906 = ComposableLambdaKt.composableLambdaInstance(496163906, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_496163906$lambda$0;
            lambda_496163906$lambda$0 = ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt.lambda_496163906$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_496163906$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$496163906$app_playStoreRelease() {
        return lambda$496163906;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_496163906$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@779L31:InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(496163906, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1Kt.lambda$496163906.<anonymous> (InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview1.kt:14)");
            }
            InvestmentStyleKt.InvestmentStyleDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
