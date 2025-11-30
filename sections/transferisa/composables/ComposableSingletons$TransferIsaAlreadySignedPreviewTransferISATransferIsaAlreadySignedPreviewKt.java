package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt {
    public static final ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt INSTANCE = new ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt();

    /* renamed from: lambda$-1034091435, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f823lambda$1034091435 = ComposableLambdaKt.composableLambdaInstance(-1034091435, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1034091435$lambda$0;
            lambda__1034091435$lambda$0 = ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt.lambda__1034091435$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1034091435$lambda$0;
        }
    });

    /* renamed from: getLambda$-1034091435$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20972getLambda$1034091435$app_playStoreRelease() {
        return f823lambda$1034091435;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1034091435$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@744L33:TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1034091435, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreviewKt.lambda$-1034091435.<anonymous> (TransferIsaAlreadySignedPreviewTransferISATransferIsaAlreadySignedPreview.kt:14)");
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
