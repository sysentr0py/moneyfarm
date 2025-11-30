package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaTransferType.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTransferTypeKt {
    public static final ComposableSingletons$TransferIsaTransferTypeKt INSTANCE = new ComposableSingletons$TransferIsaTransferTypeKt();
    private static Function2<Composer, Integer, Unit> lambda$472582263 = ComposableLambdaKt.composableLambdaInstance(472582263, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_472582263$lambda$4;
            lambda_472582263$lambda$4 = ComposableSingletons$TransferIsaTransferTypeKt.lambda_472582263$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_472582263$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$560443195 = ComposableLambdaKt.composableLambdaInstance(560443195, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_560443195$lambda$5;
            lambda_560443195$lambda$5 = ComposableSingletons$TransferIsaTransferTypeKt.lambda_560443195$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_560443195$lambda$5;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$472582263$app_playStoreRelease() {
        return lambda$472582263;
    }

    public final Function2<Composer, Integer, Unit> getLambda$560443195$app_playStoreRelease() {
        return lambda$560443195;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_560443195$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@3438L197:TransferIsaTransferType.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(560443195, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt.lambda$560443195.<anonymous> (TransferIsaTransferType.kt:94)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$472582263, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_472582263$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@3576L2,98@3609L2,95@3460L165:TransferIsaTransferType.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(472582263, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt.lambda$472582263.<anonymous> (TransferIsaTransferType.kt:95)");
            }
            TransferIsaTransferTypeUiState transferIsaTransferTypeContent = TransferIsaTransferTypeKt.transferIsaTransferTypeContent();
            ComposerKt.sourceInformationMarkerStart(composer, -1114974471, "CC(remember):TransferIsaTransferType.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_472582263$lambda$4$lambda$1$lambda$0;
                        lambda_472582263$lambda$4$lambda$1$lambda$0 = ComposableSingletons$TransferIsaTransferTypeKt.lambda_472582263$lambda$4$lambda$1$lambda$0((TransferIsaSourceEntity.AccountDetails.Type) obj);
                        return lambda_472582263$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1114973415, "CC(remember):TransferIsaTransferType.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypeKt$$ExternalSyntheticLambda3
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
            TransferIsaTransferTypeKt.TransferIsaTransferType(transferIsaTransferTypeContent, function1, (Function0) rememberedValue2, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_472582263$lambda$4$lambda$1$lambda$0(TransferIsaSourceEntity.AccountDetails.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
