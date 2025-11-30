package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt {
    public static final ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt INSTANCE = new ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt();

    /* renamed from: lambda$-1700042937, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f841lambda$1700042937 = ComposableLambdaKt.composableLambdaInstance(-1700042937, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1700042937$lambda$0;
            lambda__1700042937$lambda$0 = ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt.lambda__1700042937$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1700042937$lambda$0;
        }
    });

    /* renamed from: getLambda$-1700042937$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21008getLambda$1700042937$app_playStoreRelease() {
        return f841lambda$1700042937;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1700042937$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@750L34:TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1700042937, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1Kt.lambda$-1700042937.<anonymous> (TransferIsaSelectProviderPreviewTransferISATransferIsaSelectProviderPreview1.kt:14)");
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
