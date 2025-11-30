package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt {
    public static final ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt INSTANCE = new ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt();

    /* renamed from: lambda$-1988251227, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f852lambda$1988251227 = ComposableLambdaKt.composableLambdaInstance(-1988251227, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1988251227$lambda$0;
            lambda__1988251227$lambda$0 = ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt.lambda__1988251227$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1988251227$lambda$0;
        }
    });

    /* renamed from: getLambda$-1988251227$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21035getLambda$1988251227$app_playStoreRelease() {
        return f852lambda$1988251227;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1988251227$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L30:TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1988251227, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreviewKt.lambda$-1988251227.<anonymous> (TransferIsaTotalValuePreviewTransferISATransferIsaTotalValuePreview.kt:14)");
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
