package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt {
    public static final ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt INSTANCE = new ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt();

    /* renamed from: lambda$-1033213320, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f769lambda$1033213320 = ComposableLambdaKt.composableLambdaInstance(-1033213320, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1033213320$lambda$0;
            lambda__1033213320$lambda$0 = ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt.lambda__1033213320$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1033213320$lambda$0;
        }
    });

    /* renamed from: getLambda$-1033213320$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20668getLambda$1033213320$app_playStoreRelease() {
        return f769lambda$1033213320;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1033213320$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@862L47:CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1033213320, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreviewKt.lambda$-1033213320.<anonymous> (CurrentPortfolioSettingsThemesToUnlockPreviewRecommendationReviewCurrentPortfolioSettingsThemesToUnlockPreview.kt:15)");
            }
            CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesToUnlockPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
