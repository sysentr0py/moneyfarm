package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt {
    public static final ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt INSTANCE = new ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$286521253 = ComposableLambdaKt.composableLambdaInstance(286521253, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_286521253$lambda$0;
            lambda_286521253$lambda$0 = ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt.lambda_286521253$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_286521253$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$286521253$app_playStoreRelease() {
        return lambda$286521253;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_286521253$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@739L32:TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(286521253, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreviewKt.lambda$286521253.<anonymous> (TransferIsaConfirmationPreviewTransferISATransferIsaConfirmationPreview.kt:14)");
            }
            TransferIsaConfirmationKt.TransferIsaConfirmationPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
