package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt {
    public static final ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt INSTANCE = new ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt();

    /* renamed from: lambda$-989461317, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f730lambda$989461317 = ComposableLambdaKt.composableLambdaInstance(-989461317, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__989461317$lambda$0;
            lambda__989461317$lambda$0 = ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt.lambda__989461317$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__989461317$lambda$0;
        }
    });

    /* renamed from: getLambda$-989461317$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20174getLambda$989461317$app_playStoreRelease() {
        return f730lambda$989461317;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__989461317$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L27:TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-989461317, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreviewKt.lambda$-989461317.<anonymous> (TransferOnlyValuePreviewDefaultGroupTransferOnlyValuePreview.kt:14)");
            }
            TOValueScreenKt.TransferOnlyValue_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
