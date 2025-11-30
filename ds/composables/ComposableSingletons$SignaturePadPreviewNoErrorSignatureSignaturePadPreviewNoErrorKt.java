package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoError.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt {
    public static final ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt INSTANCE = new ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt();
    private static Function2<Composer, Integer, Unit> lambda$753000624 = ComposableLambdaKt.composableLambdaInstance(753000624, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_753000624$lambda$0;
            lambda_753000624$lambda$0 = ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt.lambda_753000624$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_753000624$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$753000624$designSystem_playStoreRelease() {
        return lambda$753000624;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_753000624$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@676L28:SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoError.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(753000624, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoErrorKt.lambda$753000624.<anonymous> (SignaturePadPreviewNoErrorSignatureSignaturePadPreviewNoError.kt:14)");
            }
            SignaturePadKt.SignaturePadPreviewNoError(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
