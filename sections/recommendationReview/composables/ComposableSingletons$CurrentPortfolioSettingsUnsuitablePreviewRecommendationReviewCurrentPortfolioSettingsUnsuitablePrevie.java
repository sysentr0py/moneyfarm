package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt {
    public static final ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt INSTANCE = new ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$640324664 = ComposableLambdaKt.composableLambdaInstance(640324664, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_640324664$lambda$0;
            lambda_640324664$lambda$0 = ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt.lambda_640324664$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_640324664$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$640324664$app_playStoreRelease() {
        return lambda$640324664;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_640324664$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@842L43:CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(640324664, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreviewKt.lambda$640324664.<anonymous> (CurrentPortfolioSettingsUnsuitablePreviewRecommendationReviewCurrentPortfolioSettingsUnsuitablePreview.kt:15)");
            }
            CurrentPortfolioSettingsKt.CurrentPortfolioSettingsUnsuitablePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
