package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepInfoContentPreviewStepWithInfoStepInfoContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt {
    public static final ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt INSTANCE = new ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt();

    /* renamed from: lambda$-1222453253, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f556lambda$1222453253 = ComposableLambdaKt.composableLambdaInstance(-1222453253, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1222453253$lambda$0;
            lambda__1222453253$lambda$0 = ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt.lambda__1222453253$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1222453253$lambda$0;
        }
    });

    /* renamed from: getLambda$-1222453253$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18827getLambda$1222453253$app_playStoreRelease() {
        return f556lambda$1222453253;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1222453253$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@705L24:StepInfoContentPreviewStepWithInfoStepInfoContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222453253, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreviewKt.lambda$-1222453253.<anonymous> (StepInfoContentPreviewStepWithInfoStepInfoContentPreview.kt:14)");
            }
            StepWithInfoKt.StepInfoContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
