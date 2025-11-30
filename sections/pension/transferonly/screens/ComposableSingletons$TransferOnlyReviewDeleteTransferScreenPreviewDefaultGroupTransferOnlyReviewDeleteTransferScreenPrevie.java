package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt {
    public static final ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt INSTANCE = new ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt();

    /* renamed from: lambda$-1579941013, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f729lambda$1579941013 = ComposableLambdaKt.composableLambdaInstance(-1579941013, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1579941013$lambda$0;
            lambda__1579941013$lambda$0 = ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt.lambda__1579941013$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1579941013$lambda$0;
        }
    });

    /* renamed from: getLambda$-1579941013$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20172getLambda$1579941013$app_playStoreRelease() {
        return f729lambda$1579941013;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1579941013$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@834L48:TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1579941013, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreviewKt.lambda$-1579941013.<anonymous> (TransferOnlyReviewDeleteTransferScreenPreviewDefaultGroupTransferOnlyReviewDeleteTransferScreenPreview.kt:15)");
            }
            TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
