package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt {
    public static final ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt INSTANCE = new ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt();

    /* renamed from: lambda$-858866622, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f777lambda$858866622 = ComposableLambdaKt.composableLambdaInstance(-858866622, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__858866622$lambda$0;
            lambda__858866622$lambda$0 = ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt.lambda__858866622$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__858866622$lambda$0;
        }
    });

    /* renamed from: getLambda$-858866622$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20680getLambda$858866622$app_playStoreRelease() {
        return f777lambda$858866622;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__858866622$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@828L40:InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858866622, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1Kt.lambda$-858866622.<anonymous> (InvestmentStyleWithCashDisabledPreviewRecommendationReviewInvestmentStyleWithCashDisabledPreview1.kt:15)");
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
