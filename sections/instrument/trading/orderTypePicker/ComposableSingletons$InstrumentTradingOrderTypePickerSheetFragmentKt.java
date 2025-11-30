package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingOrderTypePickerSheetFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt {
    public static final ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt INSTANCE = new ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt();

    /* renamed from: lambda$-1180203184, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f676lambda$1180203184 = ComposableLambdaKt.composableLambdaInstance(-1180203184, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1180203184$lambda$4;
            lambda__1180203184$lambda$4 = ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.lambda__1180203184$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1180203184$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1352673840 = ComposableLambdaKt.composableLambdaInstance(1352673840, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1352673840$lambda$5;
            lambda_1352673840$lambda$5 = ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.lambda_1352673840$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1352673840$lambda$5;
        }
    });

    /* renamed from: getLambda$-1180203184$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19733getLambda$1180203184$app_playStoreRelease() {
        return f676lambda$1180203184;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1352673840$app_playStoreRelease() {
        return lambda$1352673840;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1352673840$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@7102L323:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1352673840, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.lambda$1352673840.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:167)");
            }
            SmithersContextKt.SmithersContext(null, f676lambda$1180203184, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1180203184$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C174@7391L2,175@7407L2,168@7128L291:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1180203184, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.lambda$-1180203184.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:168)");
            }
            InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState = new InstrumentTradingOrderTypePickerSheetState(InstrumentTradingFlowTypeUI.Buy, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE, TradingOrderTypeConfigUIState.Type.INSTANCE.getEntries());
            ComposerKt.sourceInformationMarkerStart(composer, -303884942, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1180203184$lambda$4$lambda$1$lambda$0;
                        lambda__1180203184$lambda$4$lambda$1$lambda$0 = ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.lambda__1180203184$lambda$4$lambda$1$lambda$0((TradingOrderTypeConfigUIState.Type) obj);
                        return lambda__1180203184$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -303884430, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentTradingOrderTypePickerSheetFragmentKt.Content(instrumentTradingOrderTypePickerSheetState, function1, (Function0) rememberedValue2, composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1180203184$lambda$4$lambda$1$lambda$0(TradingOrderTypeConfigUIState.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
