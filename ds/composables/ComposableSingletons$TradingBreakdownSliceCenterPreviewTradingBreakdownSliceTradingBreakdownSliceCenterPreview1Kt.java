package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt {
    public static final ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt INSTANCE = new ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt();

    /* renamed from: lambda$-485943612, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f397lambda$485943612 = ComposableLambdaKt.composableLambdaInstance(-485943612, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__485943612$lambda$0;
            lambda__485943612$lambda$0 = ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt.lambda__485943612$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__485943612$lambda$0;
        }
    });

    /* renamed from: getLambda$-485943612$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11948getLambda$485943612$designSystem_playStoreRelease() {
        return f397lambda$485943612;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__485943612$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@757L36:TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485943612, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1Kt.lambda$-485943612.<anonymous> (TradingBreakdownSliceCenterPreviewTradingBreakdownSliceTradingBreakdownSliceCenterPreview1.kt:15)");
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
