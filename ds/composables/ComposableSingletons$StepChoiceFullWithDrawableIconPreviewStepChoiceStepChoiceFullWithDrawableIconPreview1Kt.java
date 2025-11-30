package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt {
    public static final ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$793903844 = ComposableLambdaKt.composableLambdaInstance(793903844, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_793903844$lambda$0;
            lambda_793903844$lambda$0 = ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt.lambda_793903844$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_793903844$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$793903844$designSystem_playStoreRelease() {
        return lambda$793903844;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_793903844$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@735L39:StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(793903844, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1Kt.lambda$793903844.<anonymous> (StepChoiceFullWithDrawableIconPreviewStepChoiceStepChoiceFullWithDrawableIconPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceFullWithDrawableIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
