package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt {
    public static final ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1375342087 = ComposableLambdaKt.composableLambdaInstance(1375342087, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1375342087$lambda$0;
            lambda_1375342087$lambda$0 = ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt.lambda_1375342087$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1375342087$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1375342087$app_playStoreRelease() {
        return lambda$1375342087;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1375342087$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@705L25:TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1375342087, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1Kt.lambda$1375342087.<anonymous> (TransferIsaRecapPreviewTransferISATransferIsaRecapPreview1.kt:14)");
            }
            TransferIsaRecapKt.TransferIsaRecapPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
