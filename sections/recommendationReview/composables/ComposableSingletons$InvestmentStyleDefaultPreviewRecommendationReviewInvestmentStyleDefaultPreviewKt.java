package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt {
    public static final ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt INSTANCE = new ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1662761080 = ComposableLambdaKt.composableLambdaInstance(1662761080, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1662761080$lambda$0;
            lambda_1662761080$lambda$0 = ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt.lambda_1662761080$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1662761080$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1662761080$app_playStoreRelease() {
        return lambda$1662761080;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1662761080$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@778L31:InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1662761080, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreviewKt.lambda$1662761080.<anonymous> (InvestmentStyleDefaultPreviewRecommendationReviewInvestmentStyleDefaultPreview.kt:14)");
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
