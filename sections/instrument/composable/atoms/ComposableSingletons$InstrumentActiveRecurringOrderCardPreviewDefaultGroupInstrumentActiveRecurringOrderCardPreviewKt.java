package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt {
    public static final ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt INSTANCE = new ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$366495203 = ComposableLambdaKt.composableLambdaInstance(366495203, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_366495203$lambda$0;
            lambda_366495203$lambda$0 = ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt.lambda_366495203$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_366495203$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$366495203$app_playStoreRelease() {
        return lambda$366495203;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_366495203$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@809L43:InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreview.kt#4ltmz1");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(366495203, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreviewKt.lambda$366495203.<anonymous> (InstrumentActiveRecurringOrderCardPreviewDefaultGroupInstrumentActiveRecurringOrderCardPreview.kt:15)");
            }
            InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCardPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
