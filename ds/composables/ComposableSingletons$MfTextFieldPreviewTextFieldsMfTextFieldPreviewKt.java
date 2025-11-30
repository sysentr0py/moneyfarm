package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfTextFieldPreviewTextFieldsMfTextFieldPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt {
    public static final ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt INSTANCE = new ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1517150692 = ComposableLambdaKt.composableLambdaInstance(1517150692, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1517150692$lambda$0;
            lambda_1517150692$lambda$0 = ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt.lambda_1517150692$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1517150692$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1517150692$designSystem_playStoreRelease() {
        return lambda$1517150692;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1517150692$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@639L20:MfTextFieldPreviewTextFieldsMfTextFieldPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1517150692, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreviewKt.lambda$1517150692.<anonymous> (MfTextFieldPreviewTextFieldsMfTextFieldPreview.kt:14)");
            }
            TextFieldKt.MfTextFieldPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
