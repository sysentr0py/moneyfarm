package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1663364358 = ComposableLambdaKt.composableLambdaInstance(1663364358, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1663364358$lambda$0;
            lambda_1663364358$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt.lambda_1663364358$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1663364358$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1663364358$designSystem_playStoreRelease() {
        return lambda$1663364358;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1663364358$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@764L44:ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1663364358, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1Kt.lambda$1663364358.<anonymous> (ActionCardDuoToneLeftWithRadioEmptyPreviewActionCardActionCardDuoToneLeftWithRadioEmptyPreview1.kt:15)");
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
