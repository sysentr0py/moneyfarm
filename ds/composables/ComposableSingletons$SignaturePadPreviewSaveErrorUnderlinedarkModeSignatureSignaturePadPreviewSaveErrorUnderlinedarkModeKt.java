package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkMode.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt {
    public static final ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt INSTANCE = new ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt();
    private static Function2<Composer, Integer, Unit> lambda$1851116020 = ComposableLambdaKt.composableLambdaInstance(1851116020, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1851116020$lambda$0;
            lambda_1851116020$lambda$0 = ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt.lambda_1851116020$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1851116020$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1851116020$designSystem_playStoreRelease() {
        return lambda$1851116020;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1851116020$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@778L48:SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkMode.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1851116020, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkModeKt.lambda$1851116020.<anonymous> (SignaturePadPreviewSaveErrorUnderlinedarkModeSignatureSignaturePadPreviewSaveErrorUnderlinedarkMode.kt:15)");
            }
            SignaturePadKt.SignaturePadPreviewSaveErrorUnderline_darkMode(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
