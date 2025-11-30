package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt {
    public static final ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt INSTANCE = new ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt();

    /* renamed from: lambda$-605546430, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f783lambda$605546430 = ComposableLambdaKt.composableLambdaInstance(-605546430, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__605546430$lambda$0;
            lambda__605546430$lambda$0 = ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt.lambda__605546430$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__605546430$lambda$0;
        }
    });

    /* renamed from: getLambda$-605546430$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20692getLambda$605546430$app_playStoreRelease() {
        return f783lambda$605546430;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__605546430$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L22:ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1.kt#y0m8dg");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-605546430, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1Kt.lambda$-605546430.<anonymous> (ThemesDefaultPreviewRecommendationReviewThemesDefaultPreview1.kt:14)");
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
