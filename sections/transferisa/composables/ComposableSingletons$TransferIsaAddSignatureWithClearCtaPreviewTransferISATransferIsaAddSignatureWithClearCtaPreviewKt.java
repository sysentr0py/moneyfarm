package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt {
    public static final ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2101969253 = ComposableLambdaKt.composableLambdaInstance(2101969253, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2101969253$lambda$0;
            lambda_2101969253$lambda$0 = ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt.lambda_2101969253$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2101969253$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2101969253$app_playStoreRelease() {
        return lambda$2101969253;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2101969253$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@803L44:TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2101969253, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreviewKt.lambda$2101969253.<anonymous> (TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview.kt:15)");
            }
            TransferIsaSignatureKt.TransferIsaAddSignatureWithClearCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
