package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt {
    public static final ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$741486152 = ComposableLambdaKt.composableLambdaInstance(741486152, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_741486152$lambda$0;
            lambda_741486152$lambda$0 = ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt.lambda_741486152$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_741486152$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$741486152$designSystem_playStoreRelease() {
        return lambda$741486152;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_741486152$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@754L42:StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(741486152, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1Kt.lambda$741486152.<anonymous> (StepChoiceFullWithCheckboxPartialPreviewStepChoiceStepChoiceFullWithCheckboxPartialPreview1.kt:15)");
            }
            StepChoiceKt.StepChoiceFullWithCheckboxPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
