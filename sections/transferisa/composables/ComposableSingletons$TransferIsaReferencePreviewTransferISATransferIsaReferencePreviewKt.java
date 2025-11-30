package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaReferencePreviewTransferISATransferIsaReferencePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt {
    public static final ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt INSTANCE = new ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt();

    /* renamed from: lambda$-2128260815, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f839lambda$2128260815 = ComposableLambdaKt.composableLambdaInstance(-2128260815, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2128260815$lambda$0;
            lambda__2128260815$lambda$0 = ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt.lambda__2128260815$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2128260815$lambda$0;
        }
    });

    /* renamed from: getLambda$-2128260815$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21002getLambda$2128260815$app_playStoreRelease() {
        return f839lambda$2128260815;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2128260815$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L29:TransferIsaReferencePreviewTransferISATransferIsaReferencePreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2128260815, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferencePreviewTransferISATransferIsaReferencePreviewKt.lambda$-2128260815.<anonymous> (TransferIsaReferencePreviewTransferISATransferIsaReferencePreview.kt:14)");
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
