package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt {
    public static final ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt INSTANCE = new ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt();

    /* renamed from: lambda$-750517950, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f774lambda$750517950 = ComposableLambdaKt.composableLambdaInstance(-750517950, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__750517950$lambda$0;
            lambda__750517950$lambda$0 = ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt.lambda__750517950$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__750517950$lambda$0;
        }
    });

    /* renamed from: getLambda$-750517950$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20676getLambda$750517950$app_playStoreRelease() {
        return f774lambda$750517950;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__750517950$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@818L38:InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-750517950, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1Kt.lambda$-750517950.<anonymous> (InvestmentAllocationUncheckedPreviewRecommendationReviewInvestmentAllocationUncheckedPreview1.kt:15)");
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
