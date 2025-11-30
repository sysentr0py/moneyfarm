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

/* compiled from: TransferIsaConfirmation.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaConfirmationKt {
    public static final ComposableSingletons$TransferIsaConfirmationKt INSTANCE = new ComposableSingletons$TransferIsaConfirmationKt();

    /* renamed from: lambda$-941886857, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f825lambda$941886857 = ComposableLambdaKt.composableLambdaInstance(-941886857, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__941886857$lambda$2;
            lambda__941886857$lambda$2 = ComposableSingletons$TransferIsaConfirmationKt.lambda__941886857$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__941886857$lambda$2;
        }
    });

    /* renamed from: lambda$-854025925, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f824lambda$854025925 = ComposableLambdaKt.composableLambdaInstance(-854025925, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__854025925$lambda$3;
            lambda__854025925$lambda$3 = ComposableSingletons$TransferIsaConfirmationKt.lambda__854025925$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__854025925$lambda$3;
        }
    });

    /* renamed from: getLambda$-854025925$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20976getLambda$854025925$app_playStoreRelease() {
        return f824lambda$854025925;
    }

    /* renamed from: getLambda$-941886857$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20977getLambda$941886857$app_playStoreRelease() {
        return f825lambda$941886857;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__854025925$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3247L160:TransferIsaConfirmation.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-854025925, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationKt.lambda$-854025925.<anonymous> (TransferIsaConfirmation.kt:88)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f825lambda$941886857, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__941886857$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@3381L2,89@3269L128:TransferIsaConfirmation.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-941886857, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationKt.lambda$-941886857.<anonymous> (TransferIsaConfirmation.kt:89)");
            }
            TransferIsaConfirmationUiState transferIsaConfirmationContent = TransferIsaConfirmationKt.transferIsaConfirmationContent();
            ComposerKt.sourceInformationMarkerStart(composer, 1084833913, "CC(remember):TransferIsaConfirmation.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaConfirmationKt.TransferIsaConfirmation(transferIsaConfirmationContent, (Function0) rememberedValue, null, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
