package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PotentialOfPacScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PotentialOfPacScreenKt {
    public static final ComposableSingletons$PotentialOfPacScreenKt INSTANCE = new ComposableSingletons$PotentialOfPacScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1199947554 = ComposableLambdaKt.composableLambdaInstance(1199947554, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.ComposableSingletons$PotentialOfPacScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1199947554$lambda$0;
            lambda_1199947554$lambda$0 = ComposableSingletons$PotentialOfPacScreenKt.lambda_1199947554$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1199947554$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$984634467 = ComposableLambdaKt.composableLambdaInstance(984634467, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.ComposableSingletons$PotentialOfPacScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_984634467$lambda$1;
            lambda_984634467$lambda$1 = ComposableSingletons$PotentialOfPacScreenKt.lambda_984634467$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_984634467$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1199947554$app_playStoreRelease() {
        return lambda$1199947554;
    }

    public final Function2<Composer, Integer, Unit> getLambda$984634467$app_playStoreRelease() {
        return lambda$984634467;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1199947554$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@4776L15:PotentialOfPacScreen.kt#wjgd4a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1199947554, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.ComposableSingletons$PotentialOfPacScreenKt.lambda$1199947554.<anonymous> (PotentialOfPacScreen.kt:111)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_984634467$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C359@17783L6,356@17673L145:PotentialOfPacScreen.kt#wjgd4a");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984634467, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.ComposableSingletons$PotentialOfPacScreenKt.lambda$984634467.<anonymous> (PotentialOfPacScreen.kt:356)");
            }
            PotentialOfPacScreenKt.m19751BulletRowItemww6aTOc(null, "Label 1", "value", MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getPrimary().m12438getMain0d7_KjU(), composer, 432, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
