package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt {
    public static final ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt INSTANCE = new ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt();

    /* renamed from: lambda$-1831695172, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f796lambda$1831695172 = ComposableLambdaKt.composableLambdaInstance(-1831695172, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1831695172$lambda$0;
            lambda__1831695172$lambda$0 = ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt.lambda__1831695172$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1831695172$lambda$0;
        }
    });

    /* renamed from: getLambda$-1831695172$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20713getLambda$1831695172$app_playStoreRelease() {
        return f796lambda$1831695172;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1831695172$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@793L34:UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1831695172, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreviewKt.lambda$-1831695172.<anonymous> (UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview.kt:14)");
            }
            UnsuitableRecommendationsKt.UnsuitableRecommendationsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
