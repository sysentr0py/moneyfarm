package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt {
    public static final ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt INSTANCE = new ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1306835832 = ComposableLambdaKt.composableLambdaInstance(1306835832, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1306835832$lambda$0;
            lambda_1306835832$lambda$0 = ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt.lambda_1306835832$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1306835832$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1306835832$app_playStoreRelease() {
        return lambda$1306835832;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1306835832$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@862L47:CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1306835832, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreviewKt.lambda$1306835832.<anonymous> (CurrentPortfolioSettingsThemesUnlockedPreviewRecommendationReviewCurrentPortfolioSettingsThemesUnlockedPreview.kt:15)");
            }
            CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesUnlockedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
