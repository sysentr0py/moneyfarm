package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt {
    public static final ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt();

    /* renamed from: lambda$-769668537, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f822lambda$769668537 = ComposableLambdaKt.composableLambdaInstance(-769668537, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__769668537$lambda$0;
            lambda__769668537$lambda$0 = ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt.lambda__769668537$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__769668537$lambda$0;
        }
    });

    /* renamed from: getLambda$-769668537$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20971getLambda$769668537$app_playStoreRelease() {
        return f822lambda$769668537;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__769668537$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@745L33:TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-769668537, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1Kt.lambda$-769668537.<anonymous> (TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview1.kt:14)");
            }
            TransferIsaSignatureKt.TransferIsaAlreadySignedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
