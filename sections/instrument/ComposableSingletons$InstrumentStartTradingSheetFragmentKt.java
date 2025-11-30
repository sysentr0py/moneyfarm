package com.moneyfarm.sections.instrument;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentStartTradingSheetFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentStartTradingSheetFragmentKt {
    public static final ComposableSingletons$InstrumentStartTradingSheetFragmentKt INSTANCE = new ComposableSingletons$InstrumentStartTradingSheetFragmentKt();

    /* renamed from: lambda$-50538398, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f574lambda$50538398 = ComposableLambdaKt.composableLambdaInstance(-50538398, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__50538398$lambda$2;
            lambda__50538398$lambda$2 = ComposableSingletons$InstrumentStartTradingSheetFragmentKt.lambda__50538398$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__50538398$lambda$2;
        }
    });

    /* renamed from: getLambda$-50538398$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18897getLambda$50538398$app_playStoreRelease() {
        return f574lambda$50538398;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__50538398$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@6058L2,131@6040L21:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-50538398, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentStartTradingSheetFragmentKt.lambda$-50538398.<anonymous> (InstrumentStartTradingSheetFragment.kt:131)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1322759580, "CC(remember):InstrumentStartTradingSheetFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__50538398$lambda$2$lambda$1$lambda$0;
                        lambda__50538398$lambda$2$lambda$1$lambda$0 = ComposableSingletons$InstrumentStartTradingSheetFragmentKt.lambda__50538398$lambda$2$lambda$1$lambda$0((TradingOrderTypeConfigUIState.Type) obj);
                        return lambda__50538398$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentStartTradingSheetFragmentKt.Content((Function1) rememberedValue, null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__50538398$lambda$2$lambda$1$lambda$0(TradingOrderTypeConfigUIState.Type type) {
        return Unit.INSTANCE;
    }
}
