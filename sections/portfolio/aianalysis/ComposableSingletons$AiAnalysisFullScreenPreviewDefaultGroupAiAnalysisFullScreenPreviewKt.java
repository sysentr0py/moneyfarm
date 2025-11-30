package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt {
    public static final ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt INSTANCE = new ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$229821329 = ComposableLambdaKt.composableLambdaInstance(229821329, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_229821329$lambda$0;
            lambda_229821329$lambda$0 = ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt.lambda_229821329$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_229821329$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$229821329$app_playStoreRelease() {
        return lambda$229821329;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_229821329$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L30:AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreview.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(229821329, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreviewKt.lambda$229821329.<anonymous> (AiAnalysisFullScreenPreviewDefaultGroupAiAnalysisFullScreenPreview.kt:14)");
            }
            AiAnalysisFullActivityKt.AiAnalysisFullScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
