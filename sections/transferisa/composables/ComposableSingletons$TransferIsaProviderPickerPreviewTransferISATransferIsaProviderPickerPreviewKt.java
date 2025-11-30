package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt {
    public static final ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt INSTANCE = new ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt();

    /* renamed from: lambda$-469554395, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f833lambda$469554395 = ComposableLambdaKt.composableLambdaInstance(-469554395, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__469554395$lambda$0;
            lambda__469554395$lambda$0 = ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt.lambda__469554395$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__469554395$lambda$0;
        }
    });

    /* renamed from: getLambda$-469554395$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20992getLambda$469554395$app_playStoreRelease() {
        return f833lambda$469554395;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__469554395$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@749L34:TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview.kt#m1fsll");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469554395, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreviewKt.lambda$-469554395.<anonymous> (TransferIsaProviderPickerPreviewTransferISATransferIsaProviderPickerPreview.kt:14)");
            }
            TransferIsaProviderPickerKt.TransferIsaProviderPickerPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
