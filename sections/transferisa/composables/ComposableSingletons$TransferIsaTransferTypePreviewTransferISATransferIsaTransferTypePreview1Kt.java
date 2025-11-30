package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt {
    public static final ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt INSTANCE = new ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt();

    /* renamed from: lambda$-813506745, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f853lambda$813506745 = ComposableLambdaKt.composableLambdaInstance(-813506745, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__813506745$lambda$0;
            lambda__813506745$lambda$0 = ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt.lambda__813506745$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__813506745$lambda$0;
        }
    });

    /* renamed from: getLambda$-813506745$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21038getLambda$813506745$app_playStoreRelease() {
        return f853lambda$813506745;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__813506745$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@740L32:TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-813506745, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1Kt.lambda$-813506745.<anonymous> (TransferIsaTransferTypePreviewTransferISATransferIsaTransferTypePreview1.kt:14)");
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
