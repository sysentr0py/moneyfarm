package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt {
    public static final ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt INSTANCE = new ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt();

    /* renamed from: lambda$-1755239875, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f553lambda$1755239875 = ComposableLambdaKt.composableLambdaInstance(-1755239875, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1755239875$lambda$0;
            lambda__1755239875$lambda$0 = ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt.lambda__1755239875$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1755239875$lambda$0;
        }
    });

    /* renamed from: getLambda$-1755239875$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18821getLambda$1755239875$app_playStoreRelease() {
        return f553lambda$1755239875;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1755239875$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@769L33:StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1755239875, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1Kt.lambda$-1755239875.<anonymous> (StepFormWithAlertContentPreviewStepWithOptionListStepFormWithAlertContentPreview1.kt:14)");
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
