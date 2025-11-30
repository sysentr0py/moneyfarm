package com.moneyfarm.sections.instrument.trading.instrumentDetail.polling;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentDetailTradingPollingFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailTradingPollingFragmentKt {
    public static final ComposableSingletons$InstrumentDetailTradingPollingFragmentKt INSTANCE = new ComposableSingletons$InstrumentDetailTradingPollingFragmentKt();

    /* renamed from: lambda$-19864340, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f675lambda$19864340 = ComposableLambdaKt.composableLambdaInstance(-19864340, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.ComposableSingletons$InstrumentDetailTradingPollingFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__19864340$lambda$0;
            lambda__19864340$lambda$0 = ComposableSingletons$InstrumentDetailTradingPollingFragmentKt.lambda__19864340$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__19864340$lambda$0;
        }
    });

    /* renamed from: getLambda$-19864340$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19685getLambda$19864340$app_playStoreRelease() {
        return f675lambda$19864340;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__19864340$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@5537L264:InstrumentDetailTradingPollingFragment.kt#pvp9iy");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-19864340, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.ComposableSingletons$InstrumentDetailTradingPollingFragmentKt.lambda$-19864340.<anonymous> (InstrumentDetailTradingPollingFragment.kt:125)");
            }
            InstrumentDetailTradingPollingFragmentKt.m19690PollingScreenMeNliHE(MfSSmithersKey.INSTANCE.m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15392getPortfolioAssetsInstrumentTradingPollingTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m15391getPortfolioAssetsInstrumentTradingPollingSubtitleJxLJQgU(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
