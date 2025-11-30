package com.moneyfarm.sections.recommendationReview.composables.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DefaultPreviewRecommendationReviewDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt {
    public static final ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt INSTANCE = new ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1380265520 = ComposableLambdaKt.composableLambdaInstance(1380265520, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1380265520$lambda$0;
            lambda_1380265520$lambda$0 = ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt.lambda_1380265520$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1380265520$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1380265520$app_playStoreRelease() {
        return lambda$1380265520;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1380265520$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@726L16:DefaultPreviewRecommendationReviewDefaultPreview1.kt#c2yee8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380265520, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.ComposableSingletons$DefaultPreviewRecommendationReviewDefaultPreview1Kt.lambda$1380265520.<anonymous> (DefaultPreviewRecommendationReviewDefaultPreview1.kt:14)");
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
