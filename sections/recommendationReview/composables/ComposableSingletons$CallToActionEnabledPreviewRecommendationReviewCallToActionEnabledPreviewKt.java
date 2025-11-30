package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt {
    public static final ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt INSTANCE = new ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt();

    /* renamed from: lambda$-1604457316, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f762lambda$1604457316 = ComposableLambdaKt.composableLambdaInstance(-1604457316, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1604457316$lambda$0;
            lambda__1604457316$lambda$0 = ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt.lambda__1604457316$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1604457316$lambda$0;
        }
    });

    /* renamed from: getLambda$-1604457316$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20657getLambda$1604457316$app_playStoreRelease() {
        return f762lambda$1604457316;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1604457316$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@763L28:CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1604457316, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreviewKt.lambda$-1604457316.<anonymous> (CallToActionEnabledPreviewRecommendationReviewCallToActionEnabledPreview.kt:14)");
            }
            CallToActionKt.CallToActionEnabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
