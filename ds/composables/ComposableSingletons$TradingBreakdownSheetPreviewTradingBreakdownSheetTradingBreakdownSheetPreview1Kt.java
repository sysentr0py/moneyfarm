package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt {
    public static final ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt INSTANCE = new ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$30463844 = ComposableLambdaKt.composableLambdaInstance(30463844, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_30463844$lambda$0;
            lambda_30463844$lambda$0 = ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt.lambda_30463844$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_30463844$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$30463844$designSystem_playStoreRelease() {
        return lambda$30463844;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_30463844$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L30:TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(30463844, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1Kt.lambda$30463844.<anonymous> (TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview1.kt:14)");
            }
            TradingBreakdownSheetKt.TradingBreakdownSheetPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
