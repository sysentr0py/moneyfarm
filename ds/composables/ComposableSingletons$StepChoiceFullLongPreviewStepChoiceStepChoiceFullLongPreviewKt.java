package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt {
    public static final ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt INSTANCE = new ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$862068100 = ComposableLambdaKt.composableLambdaInstance(862068100, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_862068100$lambda$0;
            lambda_862068100$lambda$0 = ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt.lambda_862068100$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_862068100$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$862068100$designSystem_playStoreRelease() {
        return lambda$862068100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_862068100$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@674L27:StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(862068100, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreviewKt.lambda$862068100.<anonymous> (StepChoiceFullLongPreviewStepChoiceStepChoiceFullLongPreview.kt:14)");
            }
            StepChoiceKt.StepChoiceFullLongPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
