package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt {
    public static final ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt INSTANCE = new ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$727929732 = ComposableLambdaKt.composableLambdaInstance(727929732, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_727929732$lambda$0;
            lambda_727929732$lambda$0 = ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt.lambda_727929732$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_727929732$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$727929732$designSystem_playStoreRelease() {
        return lambda$727929732;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_727929732$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@739L40:StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(727929732, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreviewKt.lambda$727929732.<anonymous> (StepChoiceFullWithCheckboxEmptyPreviewStepChoiceStepChoiceFullWithCheckboxEmptyPreview.kt:14)");
            }
            StepChoiceKt.StepChoiceFullWithCheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
