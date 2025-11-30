package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt {
    public static final ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt INSTANCE = new ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2010009529 = ComposableLambdaKt.composableLambdaInstance(2010009529, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2010009529$lambda$0;
            lambda_2010009529$lambda$0 = ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt.lambda_2010009529$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2010009529$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2010009529$app_playStoreRelease() {
        return lambda$2010009529;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2010009529$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@913L61:InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreview.kt#7nhowz");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2010009529, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreviewKt.lambda$2010009529.<anonymous> (InstrumentTradingOrderTypePickerSheetFragmentContentPreviewDefaultGroupInstrumentTradingOrderTypePickerSheetFragmentContentPreview.kt:15)");
            }
            InstrumentTradingOrderTypePickerSheetFragmentKt.InstrumentTradingOrderTypePickerSheetFragmentContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
