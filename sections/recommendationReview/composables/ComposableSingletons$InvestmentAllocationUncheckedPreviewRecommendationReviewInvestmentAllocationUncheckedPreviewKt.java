package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt {
    public static final ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt INSTANCE = new ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$178680256 = ComposableLambdaKt.composableLambdaInstance(178680256, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_178680256$lambda$0;
            lambda_178680256$lambda$0 = ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt.lambda_178680256$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_178680256$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$178680256$app_playStoreRelease() {
        return lambda$178680256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_178680256$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@817L38:InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(178680256, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreviewKt.lambda$178680256.<anonymous> (InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview.kt:15)");
            }
            InvestmentAllocationKt.InvestmentAllocationUncheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
