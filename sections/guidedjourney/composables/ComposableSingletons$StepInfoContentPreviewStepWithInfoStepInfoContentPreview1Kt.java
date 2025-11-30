package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepInfoContentPreviewStepWithInfoStepInfoContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt {
    public static final ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt INSTANCE = new ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt();

    /* renamed from: lambda$-120034453, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f555lambda$120034453 = ComposableLambdaKt.composableLambdaInstance(-120034453, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__120034453$lambda$0;
            lambda__120034453$lambda$0 = ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt.lambda__120034453$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__120034453$lambda$0;
        }
    });

    /* renamed from: getLambda$-120034453$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18826getLambda$120034453$app_playStoreRelease() {
        return f555lambda$120034453;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__120034453$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@706L24:StepInfoContentPreviewStepWithInfoStepInfoContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-120034453, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoContentPreviewStepWithInfoStepInfoContentPreview1Kt.lambda$-120034453.<anonymous> (StepInfoContentPreviewStepWithInfoStepInfoContentPreview1.kt:14)");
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
