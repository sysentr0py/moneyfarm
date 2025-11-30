package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkMode.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt {
    public static final ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt INSTANCE = new ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt();

    /* renamed from: lambda$-796413968, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f336lambda$796413968 = ComposableLambdaKt.composableLambdaInstance(-796413968, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__796413968$lambda$0;
            lambda__796413968$lambda$0 = ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt.lambda__796413968$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__796413968$lambda$0;
        }
    });

    /* renamed from: getLambda$-796413968$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11843getLambda$796413968$designSystem_playStoreRelease() {
        return f336lambda$796413968;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__796413968$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@719L37:SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkMode.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-796413968, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkModeKt.lambda$-796413968.<anonymous> (SignaturePadPreviewNoErrordarkModeSignatureSignaturePadPreviewNoErrordarkMode.kt:14)");
            }
            SignaturePadKt.SignaturePadPreviewNoError_darkMode(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
