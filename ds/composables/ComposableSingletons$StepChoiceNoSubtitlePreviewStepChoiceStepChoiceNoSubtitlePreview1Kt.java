package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt {
    public static final ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1340386212 = ComposableLambdaKt.composableLambdaInstance(1340386212, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1340386212$lambda$0;
            lambda_1340386212$lambda$0 = ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt.lambda_1340386212$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1340386212$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1340386212$designSystem_playStoreRelease() {
        return lambda$1340386212;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1340386212$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@685L29:StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1340386212, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1Kt.lambda$1340386212.<anonymous> (StepChoiceNoSubtitlePreviewStepChoiceStepChoiceNoSubtitlePreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoSubtitlePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
