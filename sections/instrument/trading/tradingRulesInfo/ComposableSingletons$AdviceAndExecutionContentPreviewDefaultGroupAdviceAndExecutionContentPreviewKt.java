package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt {
    public static final ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt INSTANCE = new ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$695599987 = ComposableLambdaKt.composableLambdaInstance(695599987, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_695599987$lambda$0;
            lambda_695599987$lambda$0 = ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt.lambda_695599987$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_695599987$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$695599987$app_playStoreRelease() {
        return lambda$695599987;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_695599987$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@776L34:AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreview.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(695599987, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreviewKt.lambda$695599987.<anonymous> (AdviceAndExecutionContentPreviewDefaultGroupAdviceAndExecutionContentPreview.kt:14)");
            }
            TradingRulesInfoSheetContentKt.AdviceAndExecutionContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
