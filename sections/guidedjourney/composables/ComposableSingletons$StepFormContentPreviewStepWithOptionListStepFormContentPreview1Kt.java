package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormContentPreviewStepWithOptionListStepFormContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt {
    public static final ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt INSTANCE = new ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$628758285 = ComposableLambdaKt.composableLambdaInstance(628758285, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_628758285$lambda$0;
            lambda_628758285$lambda$0 = ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt.lambda_628758285$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_628758285$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$628758285$app_playStoreRelease() {
        return lambda$628758285;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_628758285$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L24:StepFormContentPreviewStepWithOptionListStepFormContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(628758285, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreview1Kt.lambda$628758285.<anonymous> (StepFormContentPreviewStepWithOptionListStepFormContentPreview1.kt:14)");
            }
            StepWithOptionListKt.StepFormContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
