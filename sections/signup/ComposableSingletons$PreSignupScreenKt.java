package com.moneyfarm.sections.signup;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreSignupScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$PreSignupScreenKt {
    public static final ComposableSingletons$PreSignupScreenKt INSTANCE = new ComposableSingletons$PreSignupScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$255092524 = ComposableLambdaKt.composableLambdaInstance(255092524, false, new Function2() { // from class: com.moneyfarm.sections.signup.ComposableSingletons$PreSignupScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_255092524$lambda$0;
            lambda_255092524$lambda$0 = ComposableSingletons$PreSignupScreenKt.lambda_255092524$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_255092524$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$255092524$app_playStoreRelease() {
        return lambda$255092524;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_255092524$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@5937L24:PreSignupScreen.kt#5memyb");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(255092524, i, -1, "com.moneyfarm.sections.signup.ComposableSingletons$PreSignupScreenKt.lambda$255092524.<anonymous> (PreSignupScreen.kt:155)");
            }
            PreSignupScreenKt.PreSignupScreenContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
