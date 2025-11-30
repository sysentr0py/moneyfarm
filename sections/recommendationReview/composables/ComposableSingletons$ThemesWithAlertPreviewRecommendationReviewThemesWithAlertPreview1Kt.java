package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt {
    public static final ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt INSTANCE = new ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt();

    /* renamed from: lambda$-817907326, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f785lambda$817907326 = ComposableLambdaKt.composableLambdaInstance(-817907326, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__817907326$lambda$0;
            lambda__817907326$lambda$0 = ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt.lambda__817907326$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__817907326$lambda$0;
        }
    });

    /* renamed from: getLambda$-817907326$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20697getLambda$817907326$app_playStoreRelease() {
        return f785lambda$817907326;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__817907326$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@744L24:ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-817907326, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1Kt.lambda$-817907326.<anonymous> (ThemesWithAlertPreviewRecommendationReviewThemesWithAlertPreview1.kt:14)");
            }
            ThemesKt.ThemesWithAlertPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
