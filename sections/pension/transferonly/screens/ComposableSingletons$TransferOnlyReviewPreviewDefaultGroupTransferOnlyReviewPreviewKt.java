package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt {
    public static final ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt INSTANCE = new ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1191549163 = ComposableLambdaKt.composableLambdaInstance(1191549163, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1191549163$lambda$0;
            lambda_1191549163$lambda$0 = ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt.lambda_1191549163$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1191549163$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1191549163$app_playStoreRelease() {
        return lambda$1191549163;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1191549163$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L28:TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1191549163, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreviewKt.lambda$1191549163.<anonymous> (TransferOnlyReviewPreviewDefaultGroupTransferOnlyReviewPreview.kt:14)");
            }
            TOReviewScreenKt.TransferOnlyReview_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
