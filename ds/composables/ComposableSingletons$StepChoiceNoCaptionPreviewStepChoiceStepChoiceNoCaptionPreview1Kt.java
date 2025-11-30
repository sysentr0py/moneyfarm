package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt {
    public static final ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$776294232 = ComposableLambdaKt.composableLambdaInstance(776294232, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_776294232$lambda$0;
            lambda_776294232$lambda$0 = ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt.lambda_776294232$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_776294232$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$776294232$designSystem_playStoreRelease() {
        return lambda$776294232;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_776294232$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@680L28:StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(776294232, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1Kt.lambda$776294232.<anonymous> (StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoCaptionPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
