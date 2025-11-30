package com.moneyfarm.sections.addfunds;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UpdateRecurringPaymentOrderActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$UpdateRecurringPaymentOrderActivityKt {
    public static final ComposableSingletons$UpdateRecurringPaymentOrderActivityKt INSTANCE = new ComposableSingletons$UpdateRecurringPaymentOrderActivityKt();

    /* renamed from: lambda$-36956285, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f480lambda$36956285 = ComposableLambdaKt.composableLambdaInstance(-36956285, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentOrderActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__36956285$lambda$0;
            lambda__36956285$lambda$0 = ComposableSingletons$UpdateRecurringPaymentOrderActivityKt.lambda__36956285$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__36956285$lambda$0;
        }
    });

    /* renamed from: getLambda$-36956285$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18207getLambda$36956285$app_playStoreRelease() {
        return f480lambda$36956285;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__36956285$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3178L15:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-36956285, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$UpdateRecurringPaymentOrderActivityKt.lambda$-36956285.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:79)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
