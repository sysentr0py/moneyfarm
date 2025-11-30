package com.moneyfarm.sections.account.pension;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionInboxScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionInboxScreenKt {
    public static final ComposableSingletons$PensionInboxScreenKt INSTANCE = new ComposableSingletons$PensionInboxScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$2040358136 = ComposableLambdaKt.composableLambdaInstance(2040358136, false, new Function2() { // from class: com.moneyfarm.sections.account.pension.ComposableSingletons$PensionInboxScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2040358136$lambda$0;
            lambda_2040358136$lambda$0 = ComposableSingletons$PensionInboxScreenKt.lambda_2040358136$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2040358136$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2040358136$app_playStoreRelease() {
        return lambda$2040358136;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2040358136$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2335L15:PensionInboxScreen.kt#8reoby");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2040358136, i, -1, "com.moneyfarm.sections.account.pension.ComposableSingletons$PensionInboxScreenKt.lambda$2040358136.<anonymous> (PensionInboxScreen.kt:58)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
