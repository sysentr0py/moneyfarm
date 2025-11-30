package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt {
    public static final ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt();

    /* renamed from: lambda$-881814713, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f817lambda$881814713 = ComposableLambdaKt.composableLambdaInstance(-881814713, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__881814713$lambda$0;
            lambda__881814713$lambda$0 = ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt.lambda__881814713$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__881814713$lambda$0;
        }
    });

    /* renamed from: getLambda$-881814713$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20966getLambda$881814713$app_playStoreRelease() {
        return f817lambda$881814713;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__881814713$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@804L44:TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-881814713, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1Kt.lambda$-881814713.<anonymous> (TransferIsaAddSignatureWithClearCtaPreviewTransferISATransferIsaAddSignatureWithClearCtaPreview1.kt:15)");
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
