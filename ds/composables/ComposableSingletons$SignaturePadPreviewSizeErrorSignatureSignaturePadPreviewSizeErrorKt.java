package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeError.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt {
    public static final ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt INSTANCE = new ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt();

    /* renamed from: lambda$-9821776, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f339lambda$9821776 = ComposableLambdaKt.composableLambdaInstance(-9821776, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__9821776$lambda$0;
            lambda__9821776$lambda$0 = ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt.lambda__9821776$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__9821776$lambda$0;
        }
    });

    /* renamed from: getLambda$-9821776$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11846getLambda$9821776$designSystem_playStoreRelease() {
        return f339lambda$9821776;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__9821776$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@686L30:SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeError.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-9821776, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeErrorKt.lambda$-9821776.<anonymous> (SignaturePadPreviewSizeErrorSignatureSignaturePadPreviewSizeError.kt:14)");
            }
            SignaturePadKt.SignaturePadPreviewSizeError(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
