package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt {
    public static final ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt INSTANCE = new ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1372709924 = ComposableLambdaKt.composableLambdaInstance(1372709924, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1372709924$lambda$0;
            lambda_1372709924$lambda$0 = ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt.lambda_1372709924$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1372709924$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1372709924$app_playStoreRelease() {
        return lambda$1372709924;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1372709924$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@758L34:TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1372709924, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreviewKt.lambda$1372709924.<anonymous> (TransferOnlyWithoutSippPreviewDefaultGroupTransferOnlyWithoutSippPreview.kt:15)");
            }
            TransferOnlyKt.TransferOnly_WithoutSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
