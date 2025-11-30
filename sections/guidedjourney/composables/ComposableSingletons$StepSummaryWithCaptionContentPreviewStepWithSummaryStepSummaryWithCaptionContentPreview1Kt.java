package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt {
    public static final ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt INSTANCE = new ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt();

    /* renamed from: lambda$-1516335653, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f560lambda$1516335653 = ComposableLambdaKt.composableLambdaInstance(-1516335653, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1516335653$lambda$0;
            lambda__1516335653$lambda$0 = ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt.lambda__1516335653$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1516335653$lambda$0;
        }
    });

    /* renamed from: getLambda$-1516335653$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18832getLambda$1516335653$app_playStoreRelease() {
        return f560lambda$1516335653;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1516335653$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@785L38:StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1516335653, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1Kt.lambda$-1516335653.<anonymous> (StepSummaryWithCaptionContentPreviewStepWithSummaryStepSummaryWithCaptionContentPreview1.kt:14)");
            }
            StepWithSummaryKt.StepSummaryWithCaptionContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
