package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt {
    public static final ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt INSTANCE = new ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt();

    /* renamed from: lambda$-949836616, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f793lambda$949836616 = ComposableLambdaKt.composableLambdaInstance(-949836616, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__949836616$lambda$0;
            lambda__949836616$lambda$0 = ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt.lambda__949836616$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__949836616$lambda$0;
        }
    });

    /* renamed from: getLambda$-949836616$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20709getLambda$949836616$app_playStoreRelease() {
        return f793lambda$949836616;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__949836616$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@798L35:TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-949836616, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreviewKt.lambda$-949836616.<anonymous> (TimeHorizonWithoutVeryLongPreviewRecommendationReviewTimeHorizonWithoutVeryLongPreview.kt:14)");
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
