package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt {
    public static final ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1232334663 = ComposableLambdaKt.composableLambdaInstance(1232334663, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1232334663$lambda$0;
            lambda_1232334663$lambda$0 = ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt.lambda_1232334663$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1232334663$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1232334663$app_playStoreRelease() {
        return lambda$1232334663;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1232334663$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@750L34:TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1232334663, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1Kt.lambda$1232334663.<anonymous> (TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview1.kt:14)");
            }
            TransferIsaProviderPickerKt.TransferIsaProviderPickerPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
