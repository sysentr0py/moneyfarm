package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt {
    public static final ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$551431952 = ComposableLambdaKt.composableLambdaInstance(551431952, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_551431952$lambda$0;
            lambda_551431952$lambda$0 = ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt.lambda_551431952$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_551431952$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$551431952$designSystem_playStoreRelease() {
        return lambda$551431952;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_551431952$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@670L26:StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(551431952, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1Kt.lambda$551431952.<anonymous> (StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoTitlePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
