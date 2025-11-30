package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormContentPreviewStepWithOptionListStepFormContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt {
    public static final ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt INSTANCE = new ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$132717083 = ComposableLambdaKt.composableLambdaInstance(132717083, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_132717083$lambda$0;
            lambda_132717083$lambda$0 = ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt.lambda_132717083$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_132717083$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$132717083$app_playStoreRelease() {
        return lambda$132717083;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_132717083$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L24:StepFormContentPreviewStepWithOptionListStepFormContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132717083, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormContentPreviewStepWithOptionListStepFormContentPreviewKt.lambda$132717083.<anonymous> (StepFormContentPreviewStepWithOptionListStepFormContentPreview.kt:14)");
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
