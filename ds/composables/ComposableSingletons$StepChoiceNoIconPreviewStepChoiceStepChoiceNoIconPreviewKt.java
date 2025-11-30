package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt {
    public static final ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt INSTANCE = new ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt();

    /* renamed from: lambda$-1089919228, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f356lambda$1089919228 = ComposableLambdaKt.composableLambdaInstance(-1089919228, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1089919228$lambda$0;
            lambda__1089919228$lambda$0 = ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt.lambda__1089919228$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1089919228$lambda$0;
        }
    });

    /* renamed from: getLambda$-1089919228$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11877getLambda$1089919228$designSystem_playStoreRelease() {
        return f356lambda$1089919228;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1089919228$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@664L25:StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1089919228, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreviewKt.lambda$-1089919228.<anonymous> (StepChoiceNoIconPreviewStepChoiceStepChoiceNoIconPreview.kt:14)");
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
