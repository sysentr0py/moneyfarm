package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt {
    public static final ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt INSTANCE = new ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt();

    /* renamed from: lambda$-1688549724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f256lambda$1688549724 = ComposableLambdaKt.composableLambdaInstance(-1688549724, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1688549724$lambda$0;
            lambda__1688549724$lambda$0 = ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt.lambda__1688549724$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1688549724$lambda$0;
        }
    });

    /* renamed from: getLambda$-1688549724$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11701getLambda$1688549724$designSystem_playStoreRelease() {
        return f256lambda$1688549724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1688549724$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@659L24:MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688549724, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreviewKt.lambda$-1688549724.<anonymous> (MfTextFieldHintPreviewTextFieldsMfTextFieldHintPreview.kt:14)");
            }
            TextFieldKt.MfTextFieldHintPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
