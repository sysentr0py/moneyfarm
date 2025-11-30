package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt {
    public static final ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1387471909 = ComposableLambdaKt.composableLambdaInstance(1387471909, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1387471909$lambda$0;
            lambda_1387471909$lambda$0 = ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt.lambda_1387471909$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1387471909$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1387471909$app_playStoreRelease() {
        return lambda$1387471909;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1387471909$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@853L54:TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1387471909, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreviewKt.lambda$1387471909.<anonymous> (TransferIsaAlreadySignedWithPostTransferErrorPreviewTransferISATransferIsaAlreadySignedWithPostTransferErrorPreview.kt:15)");
            }
            TransferIsaSignatureKt.TransferIsaAlreadySignedWithPostTransferErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
