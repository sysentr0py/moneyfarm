package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt {
    public static final ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt INSTANCE = new ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt();

    /* renamed from: lambda$-549506128, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f784lambda$549506128 = ComposableLambdaKt.composableLambdaInstance(-549506128, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__549506128$lambda$0;
            lambda__549506128$lambda$0 = ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt.lambda__549506128$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__549506128$lambda$0;
        }
    });

    /* renamed from: getLambda$-549506128$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20693getLambda$549506128$app_playStoreRelease() {
        return f784lambda$549506128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__549506128$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@733L22:ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-549506128, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreviewKt.lambda$-549506128.<anonymous> (ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview.kt:14)");
            }
            ThemesKt.ThemesDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
