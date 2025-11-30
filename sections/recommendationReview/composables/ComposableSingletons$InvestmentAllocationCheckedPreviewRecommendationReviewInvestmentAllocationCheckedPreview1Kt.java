package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt {
    public static final ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt INSTANCE = new ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt();

    /* renamed from: lambda$-26895486, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f772lambda$26895486 = ComposableLambdaKt.composableLambdaInstance(-26895486, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__26895486$lambda$0;
            lambda__26895486$lambda$0 = ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt.lambda__26895486$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__26895486$lambda$0;
        }
    });

    /* renamed from: getLambda$-26895486$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20672getLambda$26895486$app_playStoreRelease() {
        return f772lambda$26895486;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__26895486$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@808L36:InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-26895486, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1Kt.lambda$-26895486.<anonymous> (InvestmentAllocationCheckedPreviewRecommendationReviewInvestmentAllocationCheckedPreview1.kt:15)");
            }
            InvestmentAllocationKt.InvestmentAllocationCheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
