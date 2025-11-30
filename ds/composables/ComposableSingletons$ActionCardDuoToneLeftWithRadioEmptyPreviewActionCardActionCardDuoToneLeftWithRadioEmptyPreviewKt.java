package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$327922724 = ComposableLambdaKt.composableLambdaInstance(327922724, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_327922724$lambda$0;
            lambda_327922724$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt.lambda_327922724$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_327922724$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$327922724$designSystem_playStoreRelease() {
        return lambda$327922724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_327922724$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@763L44:ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(327922724, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreviewKt.lambda$327922724.<anonymous> (ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithRadioEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
