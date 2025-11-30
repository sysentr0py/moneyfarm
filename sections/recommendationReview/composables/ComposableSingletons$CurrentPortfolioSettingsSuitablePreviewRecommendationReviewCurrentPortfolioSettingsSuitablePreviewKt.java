package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt {
    public static final ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt INSTANCE = new ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt();

    /* renamed from: lambda$-242040456, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f767lambda$242040456 = ComposableLambdaKt.composableLambdaInstance(-242040456, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__242040456$lambda$0;
            lambda__242040456$lambda$0 = ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt.lambda__242040456$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__242040456$lambda$0;
        }
    });

    /* renamed from: getLambda$-242040456$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20666getLambda$242040456$app_playStoreRelease() {
        return f767lambda$242040456;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__242040456$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@832L41:CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242040456, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreviewKt.lambda$-242040456.<anonymous> (CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview.kt:15)");
            }
            CurrentPortfolioSettingsKt.CurrentPortfolioSettingsSuitablePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
