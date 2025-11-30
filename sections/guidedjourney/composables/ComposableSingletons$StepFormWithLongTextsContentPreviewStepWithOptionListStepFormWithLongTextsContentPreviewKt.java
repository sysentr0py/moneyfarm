package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt {
    public static final ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt INSTANCE = new ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1440627355 = ComposableLambdaKt.composableLambdaInstance(1440627355, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1440627355$lambda$0;
            lambda_1440627355$lambda$0 = ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt.lambda_1440627355$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1440627355$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1440627355$app_playStoreRelease() {
        return lambda$1440627355;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1440627355$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@788L37:StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1440627355, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreviewKt.lambda$1440627355.<anonymous> (StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview.kt:14)");
            }
            StepWithOptionListKt.StepFormWithLongTextsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
