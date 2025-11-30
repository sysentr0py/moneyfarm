package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt {
    public static final ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt INSTANCE = new ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt();

    /* renamed from: lambda$-1641074523, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f857lambda$1641074523 = ComposableLambdaKt.composableLambdaInstance(-1641074523, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1641074523$lambda$0;
            lambda__1641074523$lambda$0 = ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt.lambda__1641074523$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1641074523$lambda$0;
        }
    });

    /* renamed from: getLambda$-1641074523$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21045getLambda$1641074523$app_playStoreRelease() {
        return f857lambda$1641074523;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1641074523$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@803L44:TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1641074523, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreviewKt.lambda$-1641074523.<anonymous> (TransferIsaYtdContributionWithErrorPreviewTransferISATransferIsaYtdContributionWithErrorPreview.kt:15)");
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
