package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt {
    public static final ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1987281828 = ComposableLambdaKt.composableLambdaInstance(1987281828, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1987281828$lambda$0;
            lambda_1987281828$lambda$0 = ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt.lambda_1987281828$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1987281828$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1987281828$designSystem_playStoreRelease() {
        return lambda$1987281828;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1987281828$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@655L23:StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1987281828, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1Kt.lambda$1987281828.<anonymous> (StepChoiceFullPreviewStepChoiceStepChoiceFullPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceFullPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
