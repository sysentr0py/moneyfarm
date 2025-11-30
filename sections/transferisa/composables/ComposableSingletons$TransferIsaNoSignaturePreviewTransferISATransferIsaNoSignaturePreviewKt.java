package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt {
    public static final ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt INSTANCE = new ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$186469089 = ComposableLambdaKt.composableLambdaInstance(186469089, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_186469089$lambda$0;
            lambda_186469089$lambda$0 = ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt.lambda_186469089$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_186469089$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$186469089$app_playStoreRelease() {
        return lambda$186469089;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_186469089$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L31:TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(186469089, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreviewKt.lambda$186469089.<anonymous> (TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview.kt:14)");
            }
            TransferIsaSignatureKt.TransferIsaNoSignaturePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
