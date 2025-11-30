package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: Themes.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ThemesKt {
    public static final ComposableSingletons$ThemesKt INSTANCE = new ComposableSingletons$ThemesKt();
    private static Function2<Composer, Integer, Unit> lambda$697047952 = ComposableLambdaKt.composableLambdaInstance(697047952, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_697047952$lambda$0;
            lambda_697047952$lambda$0 = ComposableSingletons$ThemesKt.lambda_697047952$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_697047952$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1396114757 = ComposableLambdaKt.composableLambdaInstance(1396114757, false, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1396114757$lambda$1;
            lambda_1396114757$lambda$1 = ComposableSingletons$ThemesKt.lambda_1396114757$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1396114757$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1396114757$app_playStoreRelease() {
        return lambda$1396114757;
    }

    public final Function2<Composer, Integer, Unit> getLambda$697047952$app_playStoreRelease() {
        return lambda$697047952;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_697047952$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@4772L22:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(697047952, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesKt.lambda$697047952.<anonymous> (Themes.kt:128)");
            }
            ThemesKt.ThemesDefaultContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1396114757$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@5425L24:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1396114757, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ComposableSingletons$ThemesKt.lambda$1396114757.<anonymous> (Themes.kt:149)");
            }
            ThemesKt.ThemesWithAlertContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
