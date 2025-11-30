package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisScreenErrorPreviewDefaultGroupErrorState.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt {
    public static final ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt INSTANCE = new ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt();

    /* renamed from: lambda$-1911302681, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f733lambda$1911302681 = ComposableLambdaKt.composableLambdaInstance(-1911302681, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1911302681$lambda$0;
            lambda__1911302681$lambda$0 = ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt.lambda__1911302681$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1911302681$lambda$0;
        }
    });

    /* renamed from: getLambda$-1911302681$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20261getLambda$1911302681$app_playStoreRelease() {
        return f733lambda$1911302681;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1911302681$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@674L31:AiAnalysisScreenErrorPreviewDefaultGroupErrorState.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1911302681, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenErrorPreviewDefaultGroupErrorStateKt.lambda$-1911302681.<anonymous> (AiAnalysisScreenErrorPreviewDefaultGroupErrorState.kt:14)");
            }
            AiAnalysisScreenKt.AiAnalysisScreen_ErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
