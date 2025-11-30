package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UnsuitableRecommendations.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UnsuitableRecommendationsKt {
    public static final ComposableSingletons$UnsuitableRecommendationsKt INSTANCE = new ComposableSingletons$UnsuitableRecommendationsKt();

    /* renamed from: lambda$-1801667913, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f794lambda$1801667913 = ComposableLambdaKt.composableLambdaInstance(-1801667913, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1801667913$lambda$0;
            lambda__1801667913$lambda$0 = ComposableSingletons$UnsuitableRecommendationsKt.lambda__1801667913$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1801667913$lambda$0;
        }
    });

    /* renamed from: getLambda$-1801667913$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20710getLambda$1801667913$app_playStoreRelease() {
        return f794lambda$1801667913;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1801667913$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2000L34:UnsuitableRecommendations.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1801667913, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$UnsuitableRecommendationsKt.lambda$-1801667913.<anonymous> (UnsuitableRecommendations.kt:60)");
            }
            UnsuitableRecommendationsKt.UnsuitableRecommendationsContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
