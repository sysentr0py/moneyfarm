package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt {
    public static final ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt INSTANCE = new ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt();

    /* renamed from: lambda$-1806630268, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f398lambda$1806630268 = ComposableLambdaKt.composableLambdaInstance(-1806630268, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1806630268$lambda$0;
            lambda__1806630268$lambda$0 = ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt.lambda__1806630268$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1806630268$lambda$0;
        }
    });

    /* renamed from: getLambda$-1806630268$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11950getLambda$1806630268$designSystem_playStoreRelease() {
        return f398lambda$1806630268;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1806630268$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@782L37:TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1806630268, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreviewKt.lambda$-1806630268.<anonymous> (TradingBreakdownSliceDividerPreviewTradingBreakdownSliceDividerTradingBreakdownSliceDividerPreview.kt:15)");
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
