package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt {
    public static final ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt INSTANCE = new ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1354079748 = ComposableLambdaKt.composableLambdaInstance(1354079748, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1354079748$lambda$0;
            lambda_1354079748$lambda$0 = ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt.lambda_1354079748$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1354079748$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1354079748$app_playStoreRelease() {
        return lambda$1354079748;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1354079748$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@743L24:ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1354079748, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreviewKt.lambda$1354079748.<anonymous> (ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview.kt:14)");
            }
            ThemesKt.ThemesWithAlertPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
