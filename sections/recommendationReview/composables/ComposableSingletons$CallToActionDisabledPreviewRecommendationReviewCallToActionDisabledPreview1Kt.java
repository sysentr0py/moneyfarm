package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt {
    public static final ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt INSTANCE = new ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt();

    /* renamed from: lambda$-801006270, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f760lambda$801006270 = ComposableLambdaKt.composableLambdaInstance(-801006270, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__801006270$lambda$0;
            lambda__801006270$lambda$0 = ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt.lambda__801006270$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__801006270$lambda$0;
        }
    });

    /* renamed from: getLambda$-801006270$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20653getLambda$801006270$app_playStoreRelease() {
        return f760lambda$801006270;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__801006270$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@769L29:CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-801006270, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1Kt.lambda$-801006270.<anonymous> (CallToActionDisabledPreviewRecommendationReviewCallToActionDisabledPreview1.kt:14)");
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
