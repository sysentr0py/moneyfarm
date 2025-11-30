package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt {
    public static final ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt INSTANCE = new ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$593948540 = ComposableLambdaKt.composableLambdaInstance(593948540, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_593948540$lambda$0;
            lambda_593948540$lambda$0 = ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt.lambda_593948540$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_593948540$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$593948540$designSystem_playStoreRelease() {
        return lambda$593948540;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_593948540$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@756L36:TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(593948540, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreviewKt.lambda$593948540.<anonymous> (TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview.kt:15)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceCenterPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
