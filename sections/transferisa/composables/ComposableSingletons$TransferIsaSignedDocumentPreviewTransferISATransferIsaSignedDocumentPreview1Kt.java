package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt {
    public static final ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt();

    /* renamed from: lambda$-1422864569, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f851lambda$1422864569 = ComposableLambdaKt.composableLambdaInstance(-1422864569, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1422864569$lambda$0;
            lambda__1422864569$lambda$0 = ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt.lambda__1422864569$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1422864569$lambda$0;
        }
    });

    /* renamed from: getLambda$-1422864569$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21032getLambda$1422864569$app_playStoreRelease() {
        return f851lambda$1422864569;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1422864569$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@750L34:TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1422864569, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1Kt.lambda$-1422864569.<anonymous> (TransferIsaSignedDocumentPreviewTransferISATransferIsaSignedDocumentPreview1.kt:14)");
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
