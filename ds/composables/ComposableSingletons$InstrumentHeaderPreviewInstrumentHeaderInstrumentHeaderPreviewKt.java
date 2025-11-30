package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt {
    public static final ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt INSTANCE = new ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$842831652 = ComposableLambdaKt.composableLambdaInstance(842831652, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_842831652$lambda$0;
            lambda_842831652$lambda$0 = ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt.lambda_842831652$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_842831652$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$842831652$designSystem_playStoreRelease() {
        return lambda$842831652;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_842831652$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@682L25:InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(842831652, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreviewKt.lambda$842831652.<anonymous> (InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview.kt:14)");
            }
            InstrumentHeaderKt.InstrumentHeaderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
