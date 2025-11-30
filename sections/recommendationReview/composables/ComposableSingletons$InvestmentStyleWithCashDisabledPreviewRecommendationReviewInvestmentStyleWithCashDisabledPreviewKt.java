package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt {
    public static final ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt INSTANCE = new ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1224632736 = ComposableLambdaKt.composableLambdaInstance(1224632736, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1224632736$lambda$0;
            lambda_1224632736$lambda$0 = ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt.lambda_1224632736$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1224632736$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1224632736$app_playStoreRelease() {
        return lambda$1224632736;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1224632736$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@827L40:InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1224632736, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreviewKt.lambda$1224632736.<anonymous> (InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview.kt:15)");
            }
            InvestmentStyleKt.InvestmentStyleWithCashDisabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
