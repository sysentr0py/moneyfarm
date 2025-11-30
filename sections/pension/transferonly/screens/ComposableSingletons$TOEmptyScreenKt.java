package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOEmptyScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOEmptyScreenKt {
    public static final ComposableSingletons$TOEmptyScreenKt INSTANCE = new ComposableSingletons$TOEmptyScreenKt();

    /* renamed from: lambda$-356839881, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f716lambda$356839881 = ComposableLambdaKt.composableLambdaInstance(-356839881, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__356839881$lambda$4;
            lambda__356839881$lambda$4 = ComposableSingletons$TOEmptyScreenKt.lambda__356839881$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__356839881$lambda$4;
        }
    });

    /* renamed from: getLambda$-356839881$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20149getLambda$356839881$app_playStoreRelease() {
        return f716lambda$356839881;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__356839881$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2288L2,59@2320L2,57@2244L88:TOEmptyScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-356839881, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenKt.lambda$-356839881.<anonymous> (TOEmptyScreen.kt:57)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 674259769, "CC(remember):TOEmptyScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(composer, 674260793, "CC(remember):TOEmptyScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenKt$$ExternalSyntheticLambda1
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
            TOEmptyScreenKt.TOEmptyScreen(function0, (Function0) rememberedValue2, composer, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
