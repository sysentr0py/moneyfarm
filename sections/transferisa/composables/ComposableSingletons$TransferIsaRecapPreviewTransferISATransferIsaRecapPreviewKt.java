package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaRecapPreviewTransferISATransferIsaRecapPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt {
    public static final ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt INSTANCE = new ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt();

    /* renamed from: lambda$-202005247, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f836lambda$202005247 = ComposableLambdaKt.composableLambdaInstance(-202005247, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__202005247$lambda$0;
            lambda__202005247$lambda$0 = ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt.lambda__202005247$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__202005247$lambda$0;
        }
    });

    /* renamed from: getLambda$-202005247$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20997getLambda$202005247$app_playStoreRelease() {
        return f836lambda$202005247;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__202005247$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@704L25:TransferIsaRecapPreviewTransferISATransferIsaRecapPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-202005247, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaRecapPreviewTransferISATransferIsaRecapPreviewKt.lambda$-202005247.<anonymous> (TransferIsaRecapPreviewTransferISATransferIsaRecapPreview.kt:14)");
            }
            TransferIsaRecapKt.TransferIsaRecapPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
