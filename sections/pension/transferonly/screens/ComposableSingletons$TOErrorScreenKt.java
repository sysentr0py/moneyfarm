package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOErrorScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOErrorScreenKt {
    public static final ComposableSingletons$TOErrorScreenKt INSTANCE = new ComposableSingletons$TOErrorScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$910813655 = ComposableLambdaKt.composableLambdaInstance(910813655, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOErrorScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_910813655$lambda$2;
            lambda_910813655$lambda$2 = ComposableSingletons$TOErrorScreenKt.lambda_910813655$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_910813655$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$910813655$app_playStoreRelease() {
        return lambda$910813655;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_910813655$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2431L3,58@2314L120:TOErrorScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(910813655, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOErrorScreenKt.lambda$910813655.<anonymous> (TOErrorScreen.kt:58)");
            }
            TransferOnlyStateHolder transferOnlyStateHolder = new TransferOnlyStateHolder();
            ComposerKt.sourceInformationMarkerStart(composer, -881401862, "CC(remember):TOErrorScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOErrorScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOErrorScreenKt.TOErrorScreen("", transferOnlyStateHolder, (Function0) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
