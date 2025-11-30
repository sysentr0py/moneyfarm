package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt {
    public static final ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt INSTANCE = new ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt();

    /* renamed from: lambda$-1148824100, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f791lambda$1148824100 = ComposableLambdaKt.composableLambdaInstance(-1148824100, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1148824100$lambda$0;
            lambda__1148824100$lambda$0 = ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt.lambda__1148824100$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1148824100$lambda$0;
        }
    });

    /* renamed from: getLambda$-1148824100$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20706getLambda$1148824100$app_playStoreRelease() {
        return f791lambda$1148824100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1148824100$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@827L40:TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1148824100, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreviewKt.lambda$-1148824100.<anonymous> (TimeHorizonWithVeryLongDisabledPreviewRecommendationReviewTimeHorizonWithVeryLongDisabledPreview.kt:15)");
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
