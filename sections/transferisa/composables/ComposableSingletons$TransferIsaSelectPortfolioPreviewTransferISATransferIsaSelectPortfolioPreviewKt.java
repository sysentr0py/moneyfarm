package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt {
    public static final ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt INSTANCE = new ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1600030773 = ComposableLambdaKt.composableLambdaInstance(1600030773, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1600030773$lambda$0;
            lambda_1600030773$lambda$0 = ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt.lambda_1600030773$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1600030773$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1600030773$app_playStoreRelease() {
        return lambda$1600030773;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1600030773$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@754L35:TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1600030773, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreviewKt.lambda$1600030773.<anonymous> (TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview.kt:14)");
            }
            TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolioPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
