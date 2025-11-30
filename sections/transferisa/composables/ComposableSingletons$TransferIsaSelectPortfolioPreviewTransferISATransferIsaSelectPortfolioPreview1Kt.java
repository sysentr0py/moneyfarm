package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt {
    public static final ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$505787463 = ComposableLambdaKt.composableLambdaInstance(505787463, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_505787463$lambda$0;
            lambda_505787463$lambda$0 = ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt.lambda_505787463$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_505787463$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$505787463$app_playStoreRelease() {
        return lambda$505787463;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_505787463$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@755L35:TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505787463, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1Kt.lambda$505787463.<anonymous> (TransferIsaSelectPortfolioPreviewTransferISATransferIsaSelectPortfolioPreview1.kt:14)");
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
