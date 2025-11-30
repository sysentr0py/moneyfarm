package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOLoading;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOLoadingScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOLoadingScreenKt {
    public static final ComposableSingletons$TOLoadingScreenKt INSTANCE = new ComposableSingletons$TOLoadingScreenKt();

    /* renamed from: lambda$-198482217, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f717lambda$198482217 = ComposableLambdaKt.composableLambdaInstance(-198482217, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOLoadingScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__198482217$lambda$2;
            lambda__198482217$lambda$2 = ComposableSingletons$TOLoadingScreenKt.lambda__198482217$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__198482217$lambda$2;
        }
    });

    /* renamed from: getLambda$-198482217$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20152getLambda$198482217$app_playStoreRelease() {
        return f717lambda$198482217;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__198482217$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1193L2,29@1047L158:TOLoadingScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-198482217, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOLoadingScreenKt.lambda$-198482217.<anonymous> (TOLoadingScreen.kt:29)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(TOLoading.State.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, -1762844519, "CC(remember):TOLoadingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOLoadingScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__198482217$lambda$2$lambda$1$lambda$0;
                        lambda__198482217$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TOLoadingScreenKt.lambda__198482217$lambda$2$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda__198482217$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOLoadingScreenKt.TOLoadingScreen(mockMviViewModel, (Function1) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__198482217$lambda$2$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
