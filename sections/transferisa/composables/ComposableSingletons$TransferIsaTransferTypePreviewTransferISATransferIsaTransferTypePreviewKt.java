package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt {
    public static final ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt INSTANCE = new ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$278199205 = ComposableLambdaKt.composableLambdaInstance(278199205, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_278199205$lambda$0;
            lambda_278199205$lambda$0 = ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt.lambda_278199205$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_278199205$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$278199205$app_playStoreRelease() {
        return lambda$278199205;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_278199205$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@739L32:TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(278199205, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreviewKt.lambda$278199205.<anonymous> (TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview.kt:14)");
            }
            TransferIsaTransferTypeKt.TransferIsaTransferTypePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
