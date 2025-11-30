package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt {
    public static final ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$905315719 = ComposableLambdaKt.composableLambdaInstance(905315719, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_905315719$lambda$0;
            lambda_905315719$lambda$0 = ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt.lambda_905315719$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_905315719$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$905315719$app_playStoreRelease() {
        return lambda$905315719;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_905315719$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@755L35:TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(905315719, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1Kt.lambda$905315719.<anonymous> (TransferIsaYtdContributionPreviewTransferISATransferIsaYtdContributionPreview1.kt:14)");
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
