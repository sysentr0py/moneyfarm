package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOProviderScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOProviderScreenKt {
    public static final ComposableSingletons$TOProviderScreenKt INSTANCE = new ComposableSingletons$TOProviderScreenKt();

    /* renamed from: lambda$-557606639, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f719lambda$557606639 = ComposableLambdaKt.composableLambdaInstance(-557606639, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOProviderScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__557606639$lambda$2;
            lambda__557606639$lambda$2 = ComposableSingletons$TOProviderScreenKt.lambda__557606639$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__557606639$lambda$2;
        }
    });

    /* renamed from: getLambda$-557606639$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20155getLambda$557606639$app_playStoreRelease() {
        return f719lambda$557606639;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__557606639$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@4416L2,96@4107L321:TOProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-557606639, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOProviderScreenKt.lambda$-557606639.<anonymous> (TOProviderScreen.kt:96)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOProvider.State("12324", "Provider", false));
            ComposerKt.sourceInformationMarkerStart(composer, 1010942131, "CC(remember):TOProviderScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOProviderScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__557606639$lambda$2$lambda$1$lambda$0;
                        lambda__557606639$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TOProviderScreenKt.lambda__557606639$lambda$2$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda__557606639$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOProviderScreenKt.TOProviderScreen(mockMviViewModel, (Function1) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__557606639$lambda$2$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
