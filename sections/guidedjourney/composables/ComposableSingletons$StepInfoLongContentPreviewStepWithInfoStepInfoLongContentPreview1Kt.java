package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt {
    public static final ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt INSTANCE = new ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt();

    /* renamed from: lambda$-138411813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f557lambda$138411813 = ComposableLambdaKt.composableLambdaInstance(-138411813, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__138411813$lambda$0;
            lambda__138411813$lambda$0 = ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt.lambda__138411813$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__138411813$lambda$0;
        }
    });

    /* renamed from: getLambda$-138411813$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18828getLambda$138411813$app_playStoreRelease() {
        return f557lambda$138411813;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__138411813$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@726L28:StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-138411813, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1Kt.lambda$-138411813.<anonymous> (StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview1.kt:14)");
            }
            StepWithInfoKt.StepInfoLongContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
