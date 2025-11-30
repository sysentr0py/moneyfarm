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

/* compiled from: TransferIsaRecap.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaRecapKt {
    public static final ComposableSingletons$TransferIsaRecapKt INSTANCE = new ComposableSingletons$TransferIsaRecapKt();

    /* renamed from: lambda$-1863322539, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f834lambda$1863322539 = ComposableLambdaKt.composableLambdaInstance(-1863322539, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1863322539$lambda$4;
            lambda__1863322539$lambda$4 = ComposableSingletons$TransferIsaRecapKt.lambda__1863322539$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1863322539$lambda$4;
        }
    });

    /* renamed from: lambda$-884342247, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f835lambda$884342247 = ComposableLambdaKt.composableLambdaInstance(-884342247, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__884342247$lambda$5;
            lambda__884342247$lambda$5 = ComposableSingletons$TransferIsaRecapKt.lambda__884342247$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__884342247$lambda$5;
        }
    });

    /* renamed from: getLambda$-1863322539$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20995getLambda$1863322539$app_playStoreRelease() {
        return f834lambda$1863322539;
    }

    /* renamed from: getLambda$-884342247$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20996getLambda$884342247$app_playStoreRelease() {
        return f835lambda$884342247;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__884342247$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@4808L175:TransferIsaRecap.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-884342247, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt.lambda$-884342247.<anonymous> (TransferIsaRecap.kt:126)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f834lambda$1863322539, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1863322539$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@4924L2,130@4957L2,127@4830L143:TransferIsaRecap.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1863322539, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt.lambda$-1863322539.<anonymous> (TransferIsaRecap.kt:127)");
            }
            TransferIsaRecapUiState transferIsaRecapContent = TransferIsaRecapKt.transferIsaRecapContent();
            ComposerKt.sourceInformationMarkerStart(composer, 348405911, "CC(remember):TransferIsaRecap.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(composer, 348406967, "CC(remember):TransferIsaRecap.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapKt$$ExternalSyntheticLambda1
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
            TransferIsaRecapKt.TransferIsaRecap(transferIsaRecapContent, function0, (Function0) rememberedValue2, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
