package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt {
    public static final ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt INSTANCE = new ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2127000869 = ComposableLambdaKt.composableLambdaInstance(2127000869, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2127000869$lambda$0;
            lambda_2127000869$lambda$0 = ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt.lambda_2127000869$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2127000869$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2127000869$app_playStoreRelease() {
        return lambda$2127000869;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2127000869$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@749L34:TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2127000869, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreviewKt.lambda$2127000869.<anonymous> (TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview.kt:14)");
            }
            TransferIsaSignedDocumentKt.TransferIsaSignedDocumentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
