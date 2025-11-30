package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AnimatedIllustrationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ForeignTaxFormUserScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ForeignTaxFormUserScreenKt {
    public static final ComposableSingletons$ForeignTaxFormUserScreenKt INSTANCE = new ComposableSingletons$ForeignTaxFormUserScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$631145353 = ComposableLambdaKt.composableLambdaInstance(631145353, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ComposableSingletons$ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_631145353$lambda$0;
            lambda_631145353$lambda$0 = ComposableSingletons$ForeignTaxFormUserScreenKt.lambda_631145353$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_631145353$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$631145353$app_playStoreRelease() {
        return lambda$631145353;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_631145353$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C160@7258L22:ForeignTaxFormUserScreen.kt#opefer");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(631145353, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ComposableSingletons$ForeignTaxFormUserScreenKt.lambda$631145353.<anonymous> (ForeignTaxFormUserScreen.kt:160)");
            }
            AnimatedIllustrationsKt.AnimatedConfirmation(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
