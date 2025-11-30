package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: P0PreviewRecommendationReviewP0Preview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt {
    public static final ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt INSTANCE = new ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$195748418 = ComposableLambdaKt.composableLambdaInstance(195748418, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_195748418$lambda$0;
            lambda_195748418$lambda$0 = ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt.lambda_195748418$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_195748418$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$195748418$app_playStoreRelease() {
        return lambda$195748418;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_195748418$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@679L11:P0PreviewRecommendationReviewP0Preview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(195748418, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$P0PreviewRecommendationReviewP0Preview1Kt.lambda$195748418.<anonymous> (P0PreviewRecommendationReviewP0Preview1.kt:14)");
            }
            RiskLevelKt.P0Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
