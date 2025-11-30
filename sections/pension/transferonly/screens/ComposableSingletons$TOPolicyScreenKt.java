package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOPolicy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOPolicyScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOPolicyScreenKt {
    public static final ComposableSingletons$TOPolicyScreenKt INSTANCE = new ComposableSingletons$TOPolicyScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$605963343 = ComposableLambdaKt.composableLambdaInstance(605963343, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOPolicyScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_605963343$lambda$2;
            lambda_605963343$lambda$2 = ComposableSingletons$TOPolicyScreenKt.lambda_605963343$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_605963343$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$605963343$app_playStoreRelease() {
        return lambda$605963343;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_605963343$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@4868L2,112@4620L260:TOPolicyScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(605963343, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOPolicyScreenKt.lambda$605963343.<anonymous> (TOPolicyScreen.kt:112)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOPolicy.State("123456789", false));
            ComposerKt.sourceInformationMarkerStart(composer, -1784771375, "CC(remember):TOPolicyScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOPolicyScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_605963343$lambda$2$lambda$1$lambda$0;
                        lambda_605963343$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TOPolicyScreenKt.lambda_605963343$lambda$2$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda_605963343$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOPolicyScreenKt.TOPolicyScreen(mockMviViewModel, (Function1) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_605963343$lambda$2$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
