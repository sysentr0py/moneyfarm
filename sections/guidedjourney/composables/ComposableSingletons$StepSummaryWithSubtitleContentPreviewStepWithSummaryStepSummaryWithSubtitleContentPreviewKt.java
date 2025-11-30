package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt {
    public static final ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt INSTANCE = new ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$244428533 = ComposableLambdaKt.composableLambdaInstance(244428533, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_244428533$lambda$0;
            lambda_244428533$lambda$0 = ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt.lambda_244428533$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_244428533$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$244428533$app_playStoreRelease() {
        return lambda$244428533;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_244428533$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@793L39:StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(244428533, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreviewKt.lambda$244428533.<anonymous> (StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview.kt:15)");
            }
            StepWithSummaryKt.StepSummaryWithSubtitleContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
