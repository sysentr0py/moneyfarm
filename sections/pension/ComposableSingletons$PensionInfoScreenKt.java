package com.moneyfarm.sections.pension;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionInfoScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionInfoScreenKt {
    public static final ComposableSingletons$PensionInfoScreenKt INSTANCE = new ComposableSingletons$PensionInfoScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$297488126 = ComposableLambdaKt.composableLambdaInstance(297488126, false, new Function2() { // from class: com.moneyfarm.sections.pension.ComposableSingletons$PensionInfoScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_297488126$lambda$0;
            lambda_297488126$lambda$0 = ComposableSingletons$PensionInfoScreenKt.lambda_297488126$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_297488126$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$297488126$app_playStoreRelease() {
        return lambda$297488126;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_297488126$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C102@4820L15:PensionInfoScreen.kt#dl26el");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(297488126, i, -1, "com.moneyfarm.sections.pension.ComposableSingletons$PensionInfoScreenKt.lambda$297488126.<anonymous> (PensionInfoScreen.kt:102)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
