package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt {
    public static final ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt INSTANCE = new ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1828279280 = ComposableLambdaKt.composableLambdaInstance(1828279280, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1828279280$lambda$0;
            lambda_1828279280$lambda$0 = ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt.lambda_1828279280$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1828279280$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1828279280$designSystem_playStoreRelease() {
        return lambda$1828279280;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1828279280$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@783L37:TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1828279280, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1Kt.lambda$1828279280.<anonymous> (TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview1.kt:15)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDividerPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
