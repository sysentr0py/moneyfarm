package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt {
    public static final ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt INSTANCE = new ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1501332836 = ComposableLambdaKt.composableLambdaInstance(1501332836, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1501332836$lambda$0;
            lambda_1501332836$lambda$0 = ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt.lambda_1501332836$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1501332836$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1501332836$app_playStoreRelease() {
        return lambda$1501332836;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1501332836$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@743L31:TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1501332836, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreviewKt.lambda$1501332836.<anonymous> (TransferOnlyWithSippPreviewDefaultGroupTransferOnlyWithSippPreview.kt:15)");
            }
            TransferOnlyKt.TransferOnly_WithSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
