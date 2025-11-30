package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOSafeguardScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOSafeguardScreenKt {
    public static final ComposableSingletons$TOSafeguardScreenKt INSTANCE = new ComposableSingletons$TOSafeguardScreenKt();

    /* renamed from: lambda$-1396665129, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f722lambda$1396665129 = ComposableLambdaKt.composableLambdaInstance(-1396665129, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1396665129$lambda$4;
            lambda__1396665129$lambda$4 = ComposableSingletons$TOSafeguardScreenKt.lambda__1396665129$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1396665129$lambda$4;
        }
    });

    /* renamed from: getLambda$-1396665129$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20159getLambda$1396665129$app_playStoreRelease() {
        return f722lambda$1396665129;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1396665129$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C193@8413L2,194@8439L2,185@8090L361:TOSafeguardScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1396665129, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardScreenKt.lambda$-1396665129.<anonymous> (TOSafeguardScreen.kt:185)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOSafeguard.State(null, null, true, false, new TransferOnlyRoute.TO2FCTransfer("", "", ""), 3, null));
            ComposerKt.sourceInformationMarkerStart(composer, 2129585337, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1396665129$lambda$4$lambda$1$lambda$0;
                        lambda__1396665129$lambda$4$lambda$1$lambda$0 = ComposableSingletons$TOSafeguardScreenKt.lambda__1396665129$lambda$4$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda__1396665129$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2129586169, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOSafeguardScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1396665129$lambda$4$lambda$3$lambda$2;
                        lambda__1396665129$lambda$4$lambda$3$lambda$2 = ComposableSingletons$TOSafeguardScreenKt.lambda__1396665129$lambda$4$lambda$3$lambda$2((TransferOnlyRoute.TO2FCTransfer) obj);
                        return lambda__1396665129$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOSafeguardScreenKt.TOSafeguardScreen(mockMviViewModel, function1, (Function1) rememberedValue2, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1396665129$lambda$4$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1396665129$lambda$4$lambda$3$lambda$2(TransferOnlyRoute.TO2FCTransfer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
