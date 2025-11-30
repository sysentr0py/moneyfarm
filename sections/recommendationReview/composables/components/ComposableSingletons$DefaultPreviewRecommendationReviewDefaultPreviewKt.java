package com.moneyfarm.sections.recommendationReview.composables.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DefaultPreviewRecommendationReviewDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt {
    public static final ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt INSTANCE = new ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1315727632 = ComposableLambdaKt.composableLambdaInstance(1315727632, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1315727632$lambda$0;
            lambda_1315727632$lambda$0 = ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt.lambda_1315727632$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1315727632$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1315727632$app_playStoreRelease() {
        return lambda$1315727632;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1315727632$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L16:DefaultPreviewRecommendationReviewDefaultPreview.kt#c2yee8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1315727632, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreviewKt.lambda$1315727632.<anonymous> (DefaultPreviewRecommendationReviewDefaultPreview.kt:14)");
            }
            RiskLevelSelectorKt.DefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
