package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: P0PreviewRecommendationReviewP0Preview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt {
    public static final ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt INSTANCE = new ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt();

    /* renamed from: lambda$-430409288, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f779lambda$430409288 = ComposableLambdaKt.composableLambdaInstance(-430409288, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__430409288$lambda$0;
            lambda__430409288$lambda$0 = ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt.lambda__430409288$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__430409288$lambda$0;
        }
    });

    /* renamed from: getLambda$-430409288$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20682getLambda$430409288$app_playStoreRelease() {
        return f779lambda$430409288;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__430409288$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@678L11:P0PreviewRecommendationReviewP0Preview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-430409288, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$P0PreviewRecommendationReviewP0PreviewKt.lambda$-430409288.<anonymous> (P0PreviewRecommendationReviewP0Preview.kt:14)");
            }
            RiskLevelKt.P0Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
