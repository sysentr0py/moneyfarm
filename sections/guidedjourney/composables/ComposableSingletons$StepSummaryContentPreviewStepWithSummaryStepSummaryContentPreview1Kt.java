package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt {
    public static final ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt INSTANCE = new ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt();

    /* renamed from: lambda$-252826853, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f559lambda$252826853 = ComposableLambdaKt.composableLambdaInstance(-252826853, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__252826853$lambda$0;
            lambda__252826853$lambda$0 = ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt.lambda__252826853$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__252826853$lambda$0;
        }
    });

    /* renamed from: getLambda$-252826853$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18830getLambda$252826853$app_playStoreRelease() {
        return f559lambda$252826853;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__252826853$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L27:StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-252826853, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1Kt.lambda$-252826853.<anonymous> (StepSummaryContentPreviewStepWithSummaryStepSummaryContentPreview1.kt:14)");
            }
            StepWithSummaryKt.StepSummaryContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
