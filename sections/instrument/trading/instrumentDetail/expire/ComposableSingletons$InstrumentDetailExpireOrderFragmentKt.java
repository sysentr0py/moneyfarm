package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentDetailExpireOrderFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailExpireOrderFragmentKt {
    public static final ComposableSingletons$InstrumentDetailExpireOrderFragmentKt INSTANCE = new ComposableSingletons$InstrumentDetailExpireOrderFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$856159346 = ComposableLambdaKt.composableLambdaInstance(856159346, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.ComposableSingletons$InstrumentDetailExpireOrderFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_856159346$lambda$0;
            lambda_856159346$lambda$0 = ComposableSingletons$InstrumentDetailExpireOrderFragmentKt.lambda_856159346$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_856159346$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$856159346$app_playStoreRelease() {
        return lambda$856159346;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_856159346$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@3721L15:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(856159346, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.ComposableSingletons$InstrumentDetailExpireOrderFragmentKt.lambda$856159346.<anonymous> (InstrumentDetailExpireOrderFragment.kt:86)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
