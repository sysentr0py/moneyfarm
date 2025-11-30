package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt {
    public static final ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2055967141 = ComposableLambdaKt.composableLambdaInstance(2055967141, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2055967141$lambda$0;
            lambda_2055967141$lambda$0 = ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt.lambda_2055967141$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2055967141$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2055967141$app_playStoreRelease() {
        return lambda$2055967141;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2055967141$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@853L54:TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2055967141, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreviewKt.lambda$2055967141.<anonymous> (TransferIsaAddSignatureWithPostSignatureErrorPreviewTransferISATransferIsaAddSignatureWithPostSignatureErrorPreview.kt:15)");
            }
            TransferIsaSignatureKt.TransferIsaAddSignatureWithPostSignatureErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
