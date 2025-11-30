package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt {
    public static final ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt INSTANCE = new ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt();

    /* renamed from: lambda$-993463038, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f795lambda$993463038 = ComposableLambdaKt.composableLambdaInstance(-993463038, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__993463038$lambda$0;
            lambda__993463038$lambda$0 = ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt.lambda__993463038$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__993463038$lambda$0;
        }
    });

    /* renamed from: getLambda$-993463038$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20711getLambda$993463038$app_playStoreRelease() {
        return f795lambda$993463038;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__993463038$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@794L34:UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-993463038, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1Kt.lambda$-993463038.<anonymous> (UnsuitableRecommendationsPreviewRecommendationReviewUnsuitableRecommendationsPreview1.kt:14)");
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
