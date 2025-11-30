package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt {
    public static final ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt INSTANCE = new ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt();

    /* renamed from: lambda$-1787350373, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f561lambda$1787350373 = ComposableLambdaKt.composableLambdaInstance(-1787350373, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1787350373$lambda$0;
            lambda__1787350373$lambda$0 = ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt.lambda__1787350373$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1787350373$lambda$0;
        }
    });

    /* renamed from: getLambda$-1787350373$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18833getLambda$1787350373$app_playStoreRelease() {
        return f561lambda$1787350373;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1787350373$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@794L39:StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1787350373, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1Kt.lambda$-1787350373.<anonymous> (StepSummaryWithSubtitleContentPreviewStepWithSummaryStepSummaryWithSubtitleContentPreview1.kt:15)");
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
