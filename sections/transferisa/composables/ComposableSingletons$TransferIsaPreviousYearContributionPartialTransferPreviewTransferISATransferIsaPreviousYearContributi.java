package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt {
    public static final ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt INSTANCE = new ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt();

    /* renamed from: lambda$-331019995, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f831lambda$331019995 = ComposableLambdaKt.composableLambdaInstance(-331019995, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__331019995$lambda$0;
            lambda__331019995$lambda$0 = ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt.lambda__331019995$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__331019995$lambda$0;
        }
    });

    /* renamed from: getLambda$-331019995$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20988getLambda$331019995$app_playStoreRelease() {
        return f831lambda$331019995;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__331019995$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@878L59:TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331019995, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreviewKt.lambda$-331019995.<anonymous> (TransferIsaPreviousYearContributionPartialTransferPreviewTransferISATransferIsaPreviousYearContributionPartialTransferPreview.kt:15)");
            }
            TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContributionPartialTransferPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
