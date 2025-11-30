package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt {
    public static final ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt INSTANCE = new ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt();

    /* renamed from: lambda$-1667811166, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f396lambda$1667811166 = ComposableLambdaKt.composableLambdaInstance(-1667811166, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1667811166$lambda$0;
            lambda__1667811166$lambda$0 = ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt.lambda__1667811166$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1667811166$lambda$0;
        }
    });

    /* renamed from: getLambda$-1667811166$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11946getLambda$1667811166$designSystem_playStoreRelease() {
        return f396lambda$1667811166;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1667811166$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L30:TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1667811166, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreviewKt.lambda$-1667811166.<anonymous> (TradingBreakdownSheetPreviewTradingBreakdownSheetTradingBreakdownSheetPreview.kt:14)");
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
