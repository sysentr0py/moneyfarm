package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadio.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerRadioKt {
    public static final ComposableSingletons$TickerRadioKt INSTANCE = new ComposableSingletons$TickerRadioKt();

    /* renamed from: lambda$-611302601, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f376lambda$611302601 = ComposableLambdaKt.composableLambdaInstance(-611302601, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__611302601$lambda$0;
            lambda__611302601$lambda$0 = ComposableSingletons$TickerRadioKt.lambda__611302601$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__611302601$lambda$0;
        }
    });

    /* renamed from: lambda$-1589745251, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f375lambda$1589745251 = ComposableLambdaKt.composableLambdaInstance(-1589745251, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1589745251$lambda$1;
            lambda__1589745251$lambda$1 = ComposableSingletons$TickerRadioKt.lambda__1589745251$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1589745251$lambda$1;
        }
    });

    /* renamed from: getLambda$-1589745251$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11916getLambda$1589745251$designSystem_playStoreRelease() {
        return f375lambda$1589745251;
    }

    /* renamed from: getLambda$-611302601$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11917getLambda$611302601$designSystem_playStoreRelease() {
        return f376lambda$611302601;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__611302601$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1045L27:TickerRadio.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-611302601, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioKt.lambda$-611302601.<anonymous> (TickerRadio.kt:37)");
            }
            TickerRadioKt.TickerRadio(true, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1589745251$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1256L28:TickerRadio.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1589745251, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioKt.lambda$-1589745251.<anonymous> (TickerRadio.kt:46)");
            }
            TickerRadioKt.TickerRadio(false, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
