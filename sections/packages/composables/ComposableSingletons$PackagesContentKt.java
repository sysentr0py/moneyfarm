package com.moneyfarm.sections.packages.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.packages.models.PackagesContentUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackagesContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PackagesContentKt {
    public static final ComposableSingletons$PackagesContentKt INSTANCE = new ComposableSingletons$PackagesContentKt();
    private static Function2<Composer, Integer, Unit> lambda$677954889 = ComposableLambdaKt.composableLambdaInstance(677954889, false, new Function2() { // from class: com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_677954889$lambda$4;
            lambda_677954889$lambda$4 = ComposableSingletons$PackagesContentKt.lambda_677954889$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_677954889$lambda$4;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$677954889$app_playStoreRelease() {
        return lambda$677954889;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_677954889$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C423@17183L11,424@17221L2,420@17037L196:PackagesContent.kt#zajh0g");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(677954889, i, -1, "com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentKt.lambda$677954889.<anonymous> (PackagesContent.kt:420)");
            }
            PackagesContentUiState packagesContentUiState = PackagesContentKt.packagesContentUiState();
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1320375660, "CC(remember):PackagesContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_677954889$lambda$4$lambda$1$lambda$0;
                        lambda_677954889$lambda$4$lambda$1$lambda$0 = ComposableSingletons$PackagesContentKt.lambda_677954889$lambda$4$lambda$1$lambda$0((String) obj, (String) obj2);
                        return lambda_677954889$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1320374453, "CC(remember):PackagesContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.packages.composables.ComposableSingletons$PackagesContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_677954889$lambda$4$lambda$3$lambda$2;
                        lambda_677954889$lambda$4$lambda$3$lambda$2 = ComposableSingletons$PackagesContentKt.lambda_677954889$lambda$4$lambda$3$lambda$2((String) obj);
                        return lambda_677954889$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PackagesContentKt.PackagesContent(packagesContentUiState, fillMaxSize$default, function2, (Function1) rememberedValue2, composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_677954889$lambda$4$lambda$1$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_677954889$lambda$4$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
