package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt {
    public static final ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt();

    /* renamed from: lambda$-71878044, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f355lambda$71878044 = ComposableLambdaKt.composableLambdaInstance(-71878044, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__71878044$lambda$0;
            lambda__71878044$lambda$0 = ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt.lambda__71878044$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__71878044$lambda$0;
        }
    });

    /* renamed from: getLambda$-71878044$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11876getLambda$71878044$designSystem_playStoreRelease() {
        return f355lambda$71878044;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__71878044$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@665L25:StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71878044, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1Kt.lambda$-71878044.<anonymous> (StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
