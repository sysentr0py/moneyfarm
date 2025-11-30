package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt {
    public static final ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt INSTANCE = new ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$662309285 = ComposableLambdaKt.composableLambdaInstance(662309285, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_662309285$lambda$0;
            lambda_662309285$lambda$0 = ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt.lambda_662309285$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_662309285$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$662309285$app_playStoreRelease() {
        return lambda$662309285;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_662309285$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@749L34:TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(662309285, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreviewKt.lambda$662309285.<anonymous> (TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview.kt:14)");
            }
            TransferIsaSelectProviderKt.TransferIsaSelectProviderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
