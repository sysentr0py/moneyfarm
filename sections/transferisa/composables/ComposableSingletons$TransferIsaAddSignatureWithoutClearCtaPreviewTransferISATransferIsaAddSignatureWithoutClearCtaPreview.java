package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt {
    public static final ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt();

    /* renamed from: lambda$-1617942571, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f821lambda$1617942571 = ComposableLambdaKt.composableLambdaInstance(-1617942571, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1617942571$lambda$0;
            lambda__1617942571$lambda$0 = ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt.lambda__1617942571$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1617942571$lambda$0;
        }
    });

    /* renamed from: getLambda$-1617942571$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20970getLambda$1617942571$app_playStoreRelease() {
        return f821lambda$1617942571;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1617942571$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@818L47:TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1617942571, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreviewKt.lambda$-1617942571.<anonymous> (TransferIsaAddSignatureWithoutClearCtaPreviewTransferISATransferIsaAddSignatureWithoutClearCtaPreview.kt:15)");
            }
            TransferIsaSignatureKt.TransferIsaAddSignatureWithoutClearCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
