package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt {
    public static final ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1424965447 = ComposableLambdaKt.composableLambdaInstance(1424965447, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1424965447$lambda$0;
            lambda_1424965447$lambda$0 = ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt.lambda_1424965447$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1424965447$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1424965447$app_playStoreRelease() {
        return lambda$1424965447;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1424965447$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@804L44:TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1424965447, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1Kt.lambda$1424965447.<anonymous> (TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview1.kt:15)");
            }
            TransferIsaYtdContributionKt.TransferIsaYtdContributionWithErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
