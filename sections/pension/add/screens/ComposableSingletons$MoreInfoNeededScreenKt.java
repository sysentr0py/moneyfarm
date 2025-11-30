package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MoreInfoNeededScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$MoreInfoNeededScreenKt {
    public static final ComposableSingletons$MoreInfoNeededScreenKt INSTANCE = new ComposableSingletons$MoreInfoNeededScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1455544999 = ComposableLambdaKt.composableLambdaInstance(1455544999, false, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.ComposableSingletons$MoreInfoNeededScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1455544999$lambda$0;
            lambda_1455544999$lambda$0 = ComposableSingletons$MoreInfoNeededScreenKt.lambda_1455544999$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1455544999$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1455544999$app_playStoreRelease() {
        return lambda$1455544999;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1455544999$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MoreInfoNeededScreen.kt#ig31en");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1455544999, i, -1, "com.moneyfarm.sections.pension.add.screens.ComposableSingletons$MoreInfoNeededScreenKt.lambda$1455544999.<anonymous> (MoreInfoNeededScreen.kt:21)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
