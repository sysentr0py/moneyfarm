package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt {
    public static final ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt();

    /* renamed from: lambda$-532434243, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f820lambda$532434243 = ComposableLambdaKt.composableLambdaInstance(-532434243, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__532434243$lambda$0;
            lambda__532434243$lambda$0 = ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt.lambda__532434243$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__532434243$lambda$0;
        }
    });

    /* renamed from: getLambda$-532434243$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20969getLambda$532434243$app_playStoreRelease() {
        return f820lambda$532434243;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__532434243$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@848L53:TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-532434243, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreviewKt.lambda$-532434243.<anonymous> (TransferIsaAddSignatureWithSignatureTooSmallPreviewTransferISATransferIsaAddSignatureWithSignatureTooSmallPreview.kt:15)");
            }
            TransferIsaSignatureKt.TransferIsaAddSignatureWithSignatureTooSmallPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
