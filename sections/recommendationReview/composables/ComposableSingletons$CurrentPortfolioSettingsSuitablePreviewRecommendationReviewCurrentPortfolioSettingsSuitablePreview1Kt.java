package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt {
    public static final ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt INSTANCE = new ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt();

    /* renamed from: lambda$-885076158, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f766lambda$885076158 = ComposableLambdaKt.composableLambdaInstance(-885076158, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__885076158$lambda$0;
            lambda__885076158$lambda$0 = ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt.lambda__885076158$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__885076158$lambda$0;
        }
    });

    /* renamed from: getLambda$-885076158$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20664getLambda$885076158$app_playStoreRelease() {
        return f766lambda$885076158;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__885076158$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@833L41:CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-885076158, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1Kt.lambda$-885076158.<anonymous> (CurrentPortfolioSettingsSuitablePreviewRecommendationReviewCurrentPortfolioSettingsSuitablePreview1.kt:15)");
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
