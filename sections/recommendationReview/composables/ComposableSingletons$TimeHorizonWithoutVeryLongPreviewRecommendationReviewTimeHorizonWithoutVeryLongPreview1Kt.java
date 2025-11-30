package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt {
    public static final ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt INSTANCE = new ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt();

    /* renamed from: lambda$-1349827006, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f792lambda$1349827006 = ComposableLambdaKt.composableLambdaInstance(-1349827006, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1349827006$lambda$0;
            lambda__1349827006$lambda$0 = ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt.lambda__1349827006$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1349827006$lambda$0;
        }
    });

    /* renamed from: getLambda$-1349827006$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20707getLambda$1349827006$app_playStoreRelease() {
        return f792lambda$1349827006;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1349827006$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@799L35:TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1349827006, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1Kt.lambda$-1349827006.<anonymous> (TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview1.kt:14)");
            }
            TimeHorizonKt.TimeHorizonWithoutVeryLongPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
