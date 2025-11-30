package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkMode.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt {
    public static final ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt INSTANCE = new ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt();

    /* renamed from: lambda$-526499356, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f340lambda$526499356 = ComposableLambdaKt.composableLambdaInstance(-526499356, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__526499356$lambda$0;
            lambda__526499356$lambda$0 = ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt.lambda__526499356$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__526499356$lambda$0;
        }
    });

    /* renamed from: getLambda$-526499356$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11847getLambda$526499356$designSystem_playStoreRelease() {
        return f340lambda$526499356;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__526499356$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@778L48:SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkMode.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-526499356, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkModeKt.lambda$-526499356.<anonymous> (SignaturePadPreviewSizeErrorUnderlinedarkModeSignatureSignaturePadPreviewSizeErrorUnderlinedarkMode.kt:15)");
            }
            SignaturePadKt.SignaturePadPreviewSizeErrorUnderline_darkMode(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
