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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSelectPortfolio.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectPortfolioKt {
    public static final ComposableSingletons$TransferIsaSelectPortfolioKt INSTANCE = new ComposableSingletons$TransferIsaSelectPortfolioKt();
    private static Function2<Composer, Integer, Unit> lambda$2107006587 = ComposableLambdaKt.composableLambdaInstance(2107006587, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2107006587$lambda$4;
            lambda_2107006587$lambda$4 = ComposableSingletons$TransferIsaSelectPortfolioKt.lambda_2107006587$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2107006587$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1887691327 = ComposableLambdaKt.composableLambdaInstance(1887691327, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1887691327$lambda$5;
            lambda_1887691327$lambda$5 = ComposableSingletons$TransferIsaSelectPortfolioKt.lambda_1887691327$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1887691327$lambda$5;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1887691327$app_playStoreRelease() {
        return lambda$1887691327;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2107006587$app_playStoreRelease() {
        return lambda$2107006587;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1887691327$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@4808L217:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1887691327, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt.lambda$1887691327.<anonymous> (TransferIsaSelectPortfolio.kt:111)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$2107006587, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2107006587$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C114@4957L11,115@4999L2,112@4830L185:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2107006587, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt.lambda$2107006587.<anonymous> (TransferIsaSelectPortfolio.kt:112)");
            }
            TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioContent = TransferIsaSelectPortfolioKt.transferIsaSelectPortfolioContent();
            ComposerKt.sourceInformationMarkerStart(composer, 1903738214, "CC(remember):TransferIsaSelectPortfolio.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit lambda_2107006587$lambda$4$lambda$1$lambda$0;
                        lambda_2107006587$lambda$4$lambda$1$lambda$0 = ComposableSingletons$TransferIsaSelectPortfolioKt.lambda_2107006587$lambda$4$lambda$1$lambda$0((String) obj, (String) obj2);
                        return lambda_2107006587$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1903739549, "CC(remember):TransferIsaSelectPortfolio.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda3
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
            TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio(transferIsaSelectPortfolioContent, function2, (Function0) rememberedValue2, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2107006587$lambda$4$lambda$1$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }
}
