package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt {
    public static final ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt INSTANCE = new ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$538960228 = ComposableLambdaKt.composableLambdaInstance(538960228, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_538960228$lambda$0;
            lambda_538960228$lambda$0 = ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt.lambda_538960228$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_538960228$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$538960228$app_playStoreRelease() {
        return lambda$538960228;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_538960228$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@783L39:FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538960228, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreviewKt.lambda$538960228.<anonymous> (FindCheckAndTransferwithSippPreviewDefaultGroupFindCheckAndTransferwithSippPreview.kt:15)");
            }
            FindCheckAndTransferKt.FindCheckAndTransfer_withSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
