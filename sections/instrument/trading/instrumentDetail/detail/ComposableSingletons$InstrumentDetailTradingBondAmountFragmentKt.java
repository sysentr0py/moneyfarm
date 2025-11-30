package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingBondAmountFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt {
    public static final ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt INSTANCE = new ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt();

    /* renamed from: lambda$-1914211551, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f659lambda$1914211551 = ComposableLambdaKt.composableLambdaInstance(-1914211551, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1914211551$lambda$2;
            lambda__1914211551$lambda$2 = ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt.lambda__1914211551$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1914211551$lambda$2;
        }
    });

    /* renamed from: getLambda$-1914211551$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19591getLambda$1914211551$app_playStoreRelease() {
        return f659lambda$1914211551;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1914211551$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@4698L2,109@4367L333:InstrumentDetailTradingBondAmountFragment.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1914211551, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt.lambda$-1914211551.<anonymous> (InstrumentDetailTradingBondAmountFragment.kt:109)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(100L);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal ONE = BigDecimal.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
            BigDecimal valueOf2 = BigDecimal.valueOf(7.5d);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            TradingEstimateUIModel.Bond bond = new TradingEstimateUIModel.Bond(valueOf, ONE, BigDecimal.ZERO, valueOf2, "USD", null);
            ComposerKt.sourceInformationMarkerStart(composer, -1311287037, "CC(remember):InstrumentDetailTradingBondAmountFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingBondAmountFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingBondAmountFragmentKt.Content(bond, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
