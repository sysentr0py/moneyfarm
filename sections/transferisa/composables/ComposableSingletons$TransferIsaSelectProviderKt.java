package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSelectProvider.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectProviderKt {
    public static final ComposableSingletons$TransferIsaSelectProviderKt INSTANCE = new ComposableSingletons$TransferIsaSelectProviderKt();

    /* renamed from: lambda$-693449545, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f840lambda$693449545 = ComposableLambdaKt.composableLambdaInstance(-693449545, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__693449545$lambda$6;
            lambda__693449545$lambda$6 = ComposableSingletons$TransferIsaSelectProviderKt.lambda__693449545$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__693449545$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$200175995 = ComposableLambdaKt.composableLambdaInstance(200175995, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_200175995$lambda$7;
            lambda_200175995$lambda$7 = ComposableSingletons$TransferIsaSelectProviderKt.lambda_200175995$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda_200175995$lambda$7;
        }
    });

    /* renamed from: getLambda$-693449545$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21007getLambda$693449545$app_playStoreRelease() {
        return f840lambda$693449545;
    }

    public final Function2<Composer, Integer, Unit> getLambda$200175995$app_playStoreRelease() {
        return lambda$200175995;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_200175995$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3265L231:TransferIsaSelectProvider.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200175995, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt.lambda$200175995.<anonymous> (TransferIsaSelectProvider.kt:89)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f840lambda$693449545, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__693449545$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@3408L2,93@3437L2,94@3470L2,90@3287L199:TransferIsaSelectProvider.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-693449545, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt.lambda$-693449545.<anonymous> (TransferIsaSelectProvider.kt:90)");
            }
            TransferIsaSelectProviderUiState transferIsaSelectProviderContent = TransferIsaSelectProviderKt.transferIsaSelectProviderContent();
            ComposerKt.sourceInformationMarkerStart(composer, -685077543, "CC(remember):TransferIsaSelectProvider.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(composer, -685076615, "CC(remember):TransferIsaSelectProvider.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -685075559, "CC(remember):TransferIsaSelectProvider.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaSelectProviderKt.TransferIsaSelectProvider(transferIsaSelectProviderContent, function0, function02, (Function0) rememberedValue3, null, composer, 3504, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
