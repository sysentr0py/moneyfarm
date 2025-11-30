package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisScreenEmptyPreviewDefaultGroupEmptyState.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt {
    public static final ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt INSTANCE = new ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt();
    private static Function2<Composer, Integer, Unit> lambda$1871752955 = ComposableLambdaKt.composableLambdaInstance(1871752955, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1871752955$lambda$0;
            lambda_1871752955$lambda$0 = ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt.lambda_1871752955$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1871752955$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1871752955$app_playStoreRelease() {
        return lambda$1871752955;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1871752955$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@674L31:AiAnalysisScreenEmptyPreviewDefaultGroupEmptyState.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1871752955, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenEmptyPreviewDefaultGroupEmptyStateKt.lambda$1871752955.<anonymous> (AiAnalysisScreenEmptyPreviewDefaultGroupEmptyState.kt:14)");
            }
            AiAnalysisScreenKt.AiAnalysisScreen_EmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
