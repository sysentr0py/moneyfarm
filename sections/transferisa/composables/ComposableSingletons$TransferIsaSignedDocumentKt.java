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

/* compiled from: TransferIsaSignedDocument.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSignedDocumentKt {
    public static final ComposableSingletons$TransferIsaSignedDocumentKt INSTANCE = new ComposableSingletons$TransferIsaSignedDocumentKt();

    /* renamed from: lambda$-791073289, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f850lambda$791073289 = ComposableLambdaKt.composableLambdaInstance(-791073289, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__791073289$lambda$4;
            lambda__791073289$lambda$4 = ComposableSingletons$TransferIsaSignedDocumentKt.lambda__791073289$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__791073289$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$102552251 = ComposableLambdaKt.composableLambdaInstance(102552251, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_102552251$lambda$5;
            lambda_102552251$lambda$5 = ComposableSingletons$TransferIsaSignedDocumentKt.lambda_102552251$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_102552251$lambda$5;
        }
    });

    /* renamed from: getLambda$-791073289$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21031getLambda$791073289$app_playStoreRelease() {
        return f850lambda$791073289;
    }

    public final Function2<Composer, Integer, Unit> getLambda$102552251$app_playStoreRelease() {
        return lambda$102552251;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_102552251$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C145@5766L197:TransferIsaSignedDocument.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(102552251, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt.lambda$102552251.<anonymous> (TransferIsaSignedDocument.kt:145)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f850lambda$791073289, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__791073289$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C148@5904L2,149@5937L2,146@5788L165:TransferIsaSignedDocument.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-791073289, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt.lambda$-791073289.<anonymous> (TransferIsaSignedDocument.kt:146)");
            }
            TransferIsaSignedDocumentUiState transferIsaSignedDocumentContent = TransferIsaSignedDocumentKt.transferIsaSignedDocumentContent();
            ComposerKt.sourceInformationMarkerStart(composer, -12215175, "CC(remember):TransferIsaSignedDocument.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(composer, -12214119, "CC(remember):TransferIsaSignedDocument.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentKt$$ExternalSyntheticLambda1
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
            TransferIsaSignedDocumentKt.TransferIsaSignedDocument(transferIsaSignedDocumentContent, function0, (Function0) rememberedValue2, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
