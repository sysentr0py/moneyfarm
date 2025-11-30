package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt {
    public static final ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt INSTANCE = new ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$866291419 = ComposableLambdaKt.composableLambdaInstance(866291419, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_866291419$lambda$0;
            lambda_866291419$lambda$0 = ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt.lambda_866291419$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_866291419$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$866291419$app_playStoreRelease() {
        return lambda$866291419;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_866291419$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@773L34:StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(866291419, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreviewKt.lambda$866291419.<anonymous> (StepFormWithAlertsContentPreviewStepWithOptionListStepFormWithAlertsContentPreview.kt:14)");
            }
            StepWithOptionListKt.StepFormWithAlertsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
