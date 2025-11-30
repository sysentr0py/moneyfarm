package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt {
    public static final ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt INSTANCE = new ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1512271003 = ComposableLambdaKt.composableLambdaInstance(1512271003, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1512271003$lambda$0;
            lambda_1512271003$lambda$0 = ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt.lambda_1512271003$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1512271003$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1512271003$app_playStoreRelease() {
        return lambda$1512271003;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1512271003$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@768L33:StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1512271003, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreviewKt.lambda$1512271003.<anonymous> (StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview.kt:14)");
            }
            StepWithOptionListKt.StepFormWithAlertContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
