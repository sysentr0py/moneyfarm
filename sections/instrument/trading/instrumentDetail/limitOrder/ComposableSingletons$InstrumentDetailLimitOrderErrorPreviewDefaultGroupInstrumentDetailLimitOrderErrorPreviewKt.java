package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt {
    public static final ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt INSTANCE = new ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt();

    /* renamed from: lambda$-1457533534, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f673lambda$1457533534 = ComposableLambdaKt.composableLambdaInstance(-1457533534, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1457533534$lambda$0;
            lambda__1457533534$lambda$0 = ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt.lambda__1457533534$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1457533534$lambda$0;
        }
    });

    /* renamed from: getLambda$-1457533534$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19670getLambda$1457533534$app_playStoreRelease() {
        return f673lambda$1457533534;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1457533534$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@828L40:InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreview.kt#5y7qo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1457533534, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.ComposableSingletons$InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreviewKt.lambda$-1457533534.<anonymous> (InstrumentDetailLimitOrderErrorPreviewDefaultGroupInstrumentDetailLimitOrderErrorPreview.kt:14)");
            }
            InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrderErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
