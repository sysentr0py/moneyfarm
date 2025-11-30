package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt {
    public static final ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt INSTANCE = new ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt();

    /* renamed from: lambda$-1322015752, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f761lambda$1322015752 = ComposableLambdaKt.composableLambdaInstance(-1322015752, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1322015752$lambda$0;
            lambda__1322015752$lambda$0 = ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt.lambda__1322015752$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1322015752$lambda$0;
        }
    });

    /* renamed from: getLambda$-1322015752$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20654getLambda$1322015752$app_playStoreRelease() {
        return f761lambda$1322015752;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1322015752$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@768L29:CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1322015752, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreviewKt.lambda$-1322015752.<anonymous> (CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview.kt:14)");
            }
            CallToActionKt.CallToActionDisabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
