package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt {
    public static final ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt INSTANCE = new ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt();

    /* renamed from: lambda$-1122568712, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f778lambda$1122568712 = ComposableLambdaKt.composableLambdaInstance(-1122568712, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1122568712$lambda$0;
            lambda__1122568712$lambda$0 = ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt.lambda__1122568712$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1122568712$lambda$0;
        }
    });

    /* renamed from: getLambda$-1122568712$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20681getLambda$1122568712$app_playStoreRelease() {
        return f778lambda$1122568712;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1122568712$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@798L35:InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1122568712, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreviewKt.lambda$-1122568712.<anonymous> (InvestmentStyleWithoutCashPreviewRecommendationReviewInvestmentStyleWithoutCashPreview.kt:14)");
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
