package com.moneyfarm.sections.instrument.order;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentOrderDetailFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentOrderDetailFragmentKt {
    public static final ComposableSingletons$InstrumentOrderDetailFragmentKt INSTANCE = new ComposableSingletons$InstrumentOrderDetailFragmentKt();

    /* renamed from: lambda$-408322633, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f644lambda$408322633 = ComposableLambdaKt.composableLambdaInstance(-408322633, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.ComposableSingletons$InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__408322633$lambda$0;
            lambda__408322633$lambda$0 = ComposableSingletons$InstrumentOrderDetailFragmentKt.lambda__408322633$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__408322633$lambda$0;
        }
    });

    /* renamed from: getLambda$-408322633$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19480getLambda$408322633$app_playStoreRelease() {
        return f644lambda$408322633;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__408322633$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C263@12614L15:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408322633, i, -1, "com.moneyfarm.sections.instrument.order.ComposableSingletons$InstrumentOrderDetailFragmentKt.lambda$-408322633.<anonymous> (InstrumentOrderDetailFragment.kt:263)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
