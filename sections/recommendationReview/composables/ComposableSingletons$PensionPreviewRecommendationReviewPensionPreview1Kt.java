package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionPreviewRecommendationReviewPensionPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt {
    public static final ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt INSTANCE = new ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt();

    /* renamed from: lambda$-169553918, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f780lambda$169553918 = ComposableLambdaKt.composableLambdaInstance(-169553918, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__169553918$lambda$0;
            lambda__169553918$lambda$0 = ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt.lambda__169553918$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__169553918$lambda$0;
        }
    });

    /* renamed from: getLambda$-169553918$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20684getLambda$169553918$app_playStoreRelease() {
        return f780lambda$169553918;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__169553918$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@704L16:PensionPreviewRecommendationReviewPensionPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-169553918, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$PensionPreviewRecommendationReviewPensionPreview1Kt.lambda$-169553918.<anonymous> (PensionPreviewRecommendationReviewPensionPreview1.kt:14)");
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
