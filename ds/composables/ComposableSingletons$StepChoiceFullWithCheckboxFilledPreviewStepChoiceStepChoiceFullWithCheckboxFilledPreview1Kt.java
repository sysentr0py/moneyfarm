package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt {
    public static final ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt();

    /* renamed from: lambda$-1425016220, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f343lambda$1425016220 = ComposableLambdaKt.composableLambdaInstance(-1425016220, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1425016220$lambda$0;
            lambda__1425016220$lambda$0 = ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt.lambda__1425016220$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1425016220$lambda$0;
        }
    });

    /* renamed from: getLambda$-1425016220$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11854getLambda$1425016220$designSystem_playStoreRelease() {
        return f343lambda$1425016220;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1425016220$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@749L41:StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1425016220, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1Kt.lambda$-1425016220.<anonymous> (StepChoiceFullWithCheckboxFilledPreviewStepChoiceStepChoiceFullWithCheckboxFilledPreview1.kt:15)");
            }
            StepChoiceKt.StepChoiceFullWithCheckboxFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
