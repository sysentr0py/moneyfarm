package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveError.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt {
    public static final ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt INSTANCE = new ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt();

    /* renamed from: lambda$-1203725136, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f337lambda$1203725136 = ComposableLambdaKt.composableLambdaInstance(-1203725136, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1203725136$lambda$0;
            lambda__1203725136$lambda$0 = ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt.lambda__1203725136$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1203725136$lambda$0;
        }
    });

    /* renamed from: getLambda$-1203725136$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11844getLambda$1203725136$designSystem_playStoreRelease() {
        return f337lambda$1203725136;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1203725136$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@686L30:SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveError.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1203725136, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveErrorKt.lambda$-1203725136.<anonymous> (SignaturePadPreviewSaveErrorSignatureSignaturePadPreviewSaveError.kt:14)");
            }
            SignaturePadKt.SignaturePadPreviewSaveError(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
