package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt {
    public static final ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$446904356 = ComposableLambdaKt.composableLambdaInstance(446904356, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_446904356$lambda$0;
            lambda_446904356$lambda$0 = ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt.lambda_446904356$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_446904356$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$446904356$designSystem_playStoreRelease() {
        return lambda$446904356;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_446904356$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L37:StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(446904356, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1Kt.lambda$446904356.<anonymous> (StepChoiceFullWithRadioEmptyPreviewStepChoiceStepChoiceFullWithRadioEmptyPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceFullWithRadioEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
