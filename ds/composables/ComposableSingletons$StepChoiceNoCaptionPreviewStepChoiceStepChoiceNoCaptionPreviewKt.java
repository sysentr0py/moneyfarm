package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt {
    public static final ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt INSTANCE = new ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1173001860 = ComposableLambdaKt.composableLambdaInstance(1173001860, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1173001860$lambda$0;
            lambda_1173001860$lambda$0 = ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt.lambda_1173001860$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1173001860$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1173001860$designSystem_playStoreRelease() {
        return lambda$1173001860;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1173001860$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@679L28:StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1173001860, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreviewKt.lambda$1173001860.<anonymous> (StepChoiceNoCaptionPreviewStepChoiceStepChoiceNoCaptionPreview.kt:14)");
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
