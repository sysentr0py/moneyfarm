package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOConfirmationScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOConfirmationScreenKt {
    public static final ComposableSingletons$TOConfirmationScreenKt INSTANCE = new ComposableSingletons$TOConfirmationScreenKt();

    /* renamed from: lambda$-1949592311, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f714lambda$1949592311 = ComposableLambdaKt.composableLambdaInstance(-1949592311, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1949592311$lambda$4;
            lambda__1949592311$lambda$4 = ComposableSingletons$TOConfirmationScreenKt.lambda__1949592311$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1949592311$lambda$4;
        }
    });

    /* renamed from: getLambda$-1949592311$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20145getLambda$1949592311$app_playStoreRelease() {
        return f714lambda$1949592311;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1949592311$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@3934L2,104@3966L2,101@3848L130:TOConfirmationScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949592311, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenKt.lambda$-1949592311.<anonymous> (TOConfirmationScreen.kt:101)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -952466741, "CC(remember):TOConfirmationScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -952465717, "CC(remember):TOConfirmationScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOConfirmationScreenKt.TOConfirmationScreen(4, function0, (Function0) rememberedValue2, composer, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
