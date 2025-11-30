package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt {
    public static final ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt INSTANCE = new ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt();

    /* renamed from: lambda$-2102583545, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f826lambda$2102583545 = ComposableLambdaKt.composableLambdaInstance(-2102583545, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2102583545$lambda$0;
            lambda__2102583545$lambda$0 = ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt.lambda__2102583545$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2102583545$lambda$0;
        }
    });

    /* renamed from: getLambda$-2102583545$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20979getLambda$2102583545$app_playStoreRelease() {
        return f826lambda$2102583545;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2102583545$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@735L31:TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2102583545, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1Kt.lambda$-2102583545.<anonymous> (TransferIsaNoSignaturePreviewTransferISATransferIsaNoSignaturePreview1.kt:14)");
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
