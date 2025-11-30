package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt {
    public static final ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt INSTANCE = new ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$284326761 = ComposableLambdaKt.composableLambdaInstance(284326761, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_284326761$lambda$0;
            lambda_284326761$lambda$0 = ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt.lambda_284326761$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_284326761$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$284326761$app_playStoreRelease() {
        return lambda$284326761;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_284326761$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@754L35:TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(284326761, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreviewKt.lambda$284326761.<anonymous> (TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview.kt:14)");
            }
            TransferIsaYtdContributionKt.TransferIsaYtdContributionPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
