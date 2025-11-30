package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt {
    public static final ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt INSTANCE = new ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt();

    /* renamed from: lambda$-1386922307, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f554lambda$1386922307 = ComposableLambdaKt.composableLambdaInstance(-1386922307, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1386922307$lambda$0;
            lambda__1386922307$lambda$0 = ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt.lambda__1386922307$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1386922307$lambda$0;
        }
    });

    /* renamed from: getLambda$-1386922307$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18824getLambda$1386922307$app_playStoreRelease() {
        return f554lambda$1386922307;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1386922307$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@793L37:StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386922307, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1Kt.lambda$-1386922307.<anonymous> (StepFormWithLongTextsContentPreviewStepWithOptionListStepFormWithLongTextsContentPreview1.kt:15)");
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
