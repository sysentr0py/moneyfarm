package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkMode.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt {
    public static final ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt INSTANCE = new ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt();

    /* renamed from: lambda$-249143440, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f338lambda$249143440 = ComposableLambdaKt.composableLambdaInstance(-249143440, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__249143440$lambda$0;
            lambda__249143440$lambda$0 = ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt.lambda__249143440$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__249143440$lambda$0;
        }
    });

    /* renamed from: getLambda$-249143440$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11845getLambda$249143440$designSystem_playStoreRelease() {
        return f338lambda$249143440;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__249143440$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L39:SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkMode.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-249143440, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkModeKt.lambda$-249143440.<anonymous> (SignaturePadPreviewSaveErrordarkModeSignatureSignaturePadPreviewSaveErrordarkMode.kt:14)");
            }
            SignaturePadKt.SignaturePadPreviewSaveError_darkMode(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
