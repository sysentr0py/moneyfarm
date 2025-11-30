package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AnimatedIllustrationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FormResultScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FormResultScreenKt {
    public static final ComposableSingletons$FormResultScreenKt INSTANCE = new ComposableSingletons$FormResultScreenKt();

    /* renamed from: lambda$-1003654722, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f657lambda$1003654722 = ComposableLambdaKt.composableLambdaInstance(-1003654722, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.ComposableSingletons$FormResultScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1003654722$lambda$0;
            lambda__1003654722$lambda$0 = ComposableSingletons$FormResultScreenKt.lambda__1003654722$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1003654722$lambda$0;
        }
    });

    /* renamed from: lambda$-925533633, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f658lambda$925533633 = ComposableLambdaKt.composableLambdaInstance(-925533633, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.ComposableSingletons$FormResultScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__925533633$lambda$1;
            lambda__925533633$lambda$1 = ComposableSingletons$FormResultScreenKt.lambda__925533633$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__925533633$lambda$1;
        }
    });

    /* renamed from: getLambda$-1003654722$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19564getLambda$1003654722$app_playStoreRelease() {
        return f657lambda$1003654722;
    }

    /* renamed from: getLambda$-925533633$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19565getLambda$925533633$app_playStoreRelease() {
        return f658lambda$925533633;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1003654722$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@2794L22:FormResultScreen.kt#80d4jp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1003654722, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.ComposableSingletons$FormResultScreenKt.lambda$-1003654722.<anonymous> (FormResultScreen.kt:70)");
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__925533633$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@4225L15:FormResultScreen.kt#80d4jp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925533633, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.ComposableSingletons$FormResultScreenKt.lambda$-925533633.<anonymous> (FormResultScreen.kt:93)");
            }
            AnimatedIllustrationsKt.AnimatedError(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
