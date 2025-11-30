package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TradingInstrumentHeader.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TradingInstrumentHeaderKt {
    public static final ComposableSingletons$TradingInstrumentHeaderKt INSTANCE = new ComposableSingletons$TradingInstrumentHeaderKt();
    private static Function2<Composer, Integer, Unit> lambda$1891600383 = ComposableLambdaKt.composableLambdaInstance(1891600383, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$TradingInstrumentHeaderKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1891600383$lambda$0;
            lambda_1891600383$lambda$0 = ComposableSingletons$TradingInstrumentHeaderKt.lambda_1891600383$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1891600383$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1891600383$app_playStoreRelease() {
        return lambda$1891600383;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1891600383$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C102@3622L257:TradingInstrumentHeader.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1891600383, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$TradingInstrumentHeaderKt.lambda$1891600383.<anonymous> (TradingInstrumentHeader.kt:102)");
            }
            TradingInstrumentHeaderKt.TradingInstrumentHeader("My stock", "Latest price $2.45", null, null, R.drawable.ic_placeholder_stock, "", null, null, null, composer, 200118, CaptureActivity.RESULT_EXIT_USER_FLOW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
