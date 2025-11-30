package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisScreenSlowPreviewDefaultGroupSlowState.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt {
    public static final ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt INSTANCE = new ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt();
    private static Function2<Composer, Integer, Unit> lambda$1309088415 = ComposableLambdaKt.composableLambdaInstance(1309088415, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1309088415$lambda$0;
            lambda_1309088415$lambda$0 = ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt.lambda_1309088415$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1309088415$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1309088415$app_playStoreRelease() {
        return lambda$1309088415;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1309088415$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@669L30:AiAnalysisScreenSlowPreviewDefaultGroupSlowState.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1309088415, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenSlowPreviewDefaultGroupSlowStateKt.lambda$1309088415.<anonymous> (AiAnalysisScreenSlowPreviewDefaultGroupSlowState.kt:14)");
            }
            AiAnalysisScreenKt.AiAnalysisScreen_SlowPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
