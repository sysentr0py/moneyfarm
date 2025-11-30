package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOValue;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOValueScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOValueScreenKt {
    public static final ComposableSingletons$TOValueScreenKt INSTANCE = new ComposableSingletons$TOValueScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1648155855 = ComposableLambdaKt.composableLambdaInstance(1648155855, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValueScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1648155855$lambda$2;
            lambda_1648155855$lambda$2 = ComposableSingletons$TOValueScreenKt.lambda_1648155855$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1648155855$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1648155855$app_playStoreRelease() {
        return lambda$1648155855;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1648155855$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C346@16057L2,334@15583L486:TOValueScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1648155855, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValueScreenKt.lambda$1648155855.<anonymous> (TOValueScreen.kt:334)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOValue.State(BigDecimal.valueOf(12345.67d), null, "", false, null, null, false, false, 128, null));
            ComposerKt.sourceInformationMarkerStart(composer, -965140079, "CC(remember):TOValueScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValueScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1648155855$lambda$2$lambda$1$lambda$0;
                        lambda_1648155855$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TOValueScreenKt.lambda_1648155855$lambda$2$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda_1648155855$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOValueScreenKt.TOValueScreen(mockMviViewModel, (Function1) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1648155855$lambda$2$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
