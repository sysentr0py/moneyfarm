package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt {
    public static final ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt INSTANCE = new ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt();

    /* renamed from: lambda$-1276711530, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f203lambda$1276711530 = ComposableLambdaKt.composableLambdaInstance(-1276711530, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1276711530$lambda$0;
            lambda__1276711530$lambda$0 = ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt.lambda__1276711530$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1276711530$lambda$0;
        }
    });

    /* renamed from: getLambda$-1276711530$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11603getLambda$1276711530$designSystem_playStoreRelease() {
        return f203lambda$1276711530;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1276711530$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@683L25:InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1276711530, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1Kt.lambda$-1276711530.<anonymous> (InstrumentHeaderPreviewInstrumentHeaderInstrumentHeaderPreview1.kt:14)");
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
