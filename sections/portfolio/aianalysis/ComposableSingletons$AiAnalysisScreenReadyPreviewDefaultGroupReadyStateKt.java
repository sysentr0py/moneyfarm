package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAnalysisScreenReadyPreviewDefaultGroupReadyState.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt {
    public static final ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt INSTANCE = new ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt();

    /* renamed from: lambda$-332240813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f741lambda$332240813 = ComposableLambdaKt.composableLambdaInstance(-332240813, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__332240813$lambda$0;
            lambda__332240813$lambda$0 = ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt.lambda__332240813$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__332240813$lambda$0;
        }
    });

    /* renamed from: getLambda$-332240813$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20276getLambda$332240813$app_playStoreRelease() {
        return f741lambda$332240813;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__332240813$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@674L31:AiAnalysisScreenReadyPreviewDefaultGroupReadyState.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332240813, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.ComposableSingletons$AiAnalysisScreenReadyPreviewDefaultGroupReadyStateKt.lambda$-332240813.<anonymous> (AiAnalysisScreenReadyPreviewDefaultGroupReadyState.kt:14)");
            }
            AiAnalysisScreenKt.AiAnalysisScreen_ReadyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
