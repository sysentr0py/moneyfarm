package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EsgFooter.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$EsgFooterKt {
    public static final ComposableSingletons$EsgFooterKt INSTANCE = new ComposableSingletons$EsgFooterKt();

    /* renamed from: lambda$-103986968, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f867lambda$103986968 = ComposableLambdaKt.composableLambdaInstance(-103986968, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$EsgFooterKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__103986968$lambda$0;
            lambda__103986968$lambda$0 = ComposableSingletons$EsgFooterKt.lambda__103986968$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__103986968$lambda$0;
        }
    });

    /* renamed from: getLambda$-103986968$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21313getLambda$103986968$app_playStoreRelease() {
        return f867lambda$103986968;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__103986968$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@2196L18:EsgFooter.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-103986968, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$EsgFooterKt.lambda$-103986968.<anonymous> (EsgFooter.kt:73)");
            }
            EsgFooterKt.EsgFooterContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
