package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt {
    public static final ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt INSTANCE = new ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$28940773 = ComposableLambdaKt.composableLambdaInstance(28940773, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_28940773$lambda$0;
            lambda_28940773$lambda$0 = ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt.lambda_28940773$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_28940773$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$28940773$app_playStoreRelease() {
        return lambda$28940773;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_28940773$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@863L56:TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(28940773, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreviewKt.lambda$28940773.<anonymous> (TransferIsaPreviousYearContributionFullTransferPreviewTransferISATransferIsaPreviousYearContributionFullTransferPreview.kt:15)");
            }
            TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContributionFullTransferPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
