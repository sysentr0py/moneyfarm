package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt {
    public static final ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt INSTANCE = new ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1767659335 = ComposableLambdaKt.composableLambdaInstance(1767659335, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1767659335$lambda$0;
            lambda_1767659335$lambda$0 = ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt.lambda_1767659335$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1767659335$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1767659335$app_playStoreRelease() {
        return lambda$1767659335;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1767659335$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L30:TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767659335, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1Kt.lambda$1767659335.<anonymous> (TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview1.kt:14)");
            }
            TransferIsaTotalValueKt.TransferIsaTotalValuePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
