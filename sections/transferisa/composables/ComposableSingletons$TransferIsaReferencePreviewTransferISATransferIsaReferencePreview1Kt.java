package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt {
    public static final ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt INSTANCE = new ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1070456583 = ComposableLambdaKt.composableLambdaInstance(1070456583, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1070456583$lambda$0;
            lambda_1070456583$lambda$0 = ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt.lambda_1070456583$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1070456583$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1070456583$app_playStoreRelease() {
        return lambda$1070456583;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1070456583$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L29:TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1070456583, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1Kt.lambda$1070456583.<anonymous> (TransferIsaReferencePreviewTransferISATransferIsaReferencePreview1.kt:14)");
            }
            TransferIsaReferenceKt.TransferIsaReferencePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
