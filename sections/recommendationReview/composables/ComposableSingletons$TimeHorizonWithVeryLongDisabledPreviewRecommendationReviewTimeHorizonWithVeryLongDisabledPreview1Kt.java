package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt {
    public static final ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt INSTANCE = new ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$135004418 = ComposableLambdaKt.composableLambdaInstance(135004418, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_135004418$lambda$0;
            lambda_135004418$lambda$0 = ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt.lambda_135004418$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_135004418$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$135004418$app_playStoreRelease() {
        return lambda$135004418;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_135004418$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@828L40:TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(135004418, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1Kt.lambda$135004418.<anonymous> (TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview1.kt:15)");
            }
            TimeHorizonKt.TimeHorizonWithVeryLongDisabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
