package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionPreviewRecommendationReviewPensionPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt {
    public static final ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt INSTANCE = new ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt();

    /* renamed from: lambda$-175504116, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f781lambda$175504116 = ComposableLambdaKt.composableLambdaInstance(-175504116, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__175504116$lambda$0;
            lambda__175504116$lambda$0 = ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt.lambda__175504116$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__175504116$lambda$0;
        }
    });

    /* renamed from: getLambda$-175504116$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20685getLambda$175504116$app_playStoreRelease() {
        return f781lambda$175504116;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__175504116$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@703L16:PensionPreviewRecommendationReviewPensionPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-175504116, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$PensionPreviewRecommendationReviewPensionPreviewKt.lambda$-175504116.<anonymous> (PensionPreviewRecommendationReviewPensionPreview.kt:14)");
            }
            RiskLevelKt.PensionPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
