package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$259473586 = ComposableLambdaKt.composableLambdaInstance(259473586, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_259473586$lambda$0;
            lambda_259473586$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt.lambda_259473586$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_259473586$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$259473586$designSystem_playStoreRelease() {
        return lambda$259473586;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_259473586$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@769L45:ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(259473586, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1Kt.lambda$259473586.<anonymous> (ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview1.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithRadioFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
