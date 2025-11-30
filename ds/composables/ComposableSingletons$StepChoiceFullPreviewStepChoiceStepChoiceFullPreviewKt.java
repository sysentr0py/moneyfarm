package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceFullPreviewStepChoiceStepChoiceFullPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt {
    public static final ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt INSTANCE = new ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt();

    /* renamed from: lambda$-617252732, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f342lambda$617252732 = ComposableLambdaKt.composableLambdaInstance(-617252732, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__617252732$lambda$0;
            lambda__617252732$lambda$0 = ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt.lambda__617252732$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__617252732$lambda$0;
        }
    });

    /* renamed from: getLambda$-617252732$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11851getLambda$617252732$designSystem_playStoreRelease() {
        return f342lambda$617252732;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__617252732$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@654L23:StepChoiceFullPreviewStepChoiceStepChoiceFullPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-617252732, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceFullPreviewStepChoiceStepChoiceFullPreviewKt.lambda$-617252732.<anonymous> (StepChoiceFullPreviewStepChoiceStepChoiceFullPreview.kt:14)");
            }
            StepChoiceKt.StepChoiceFullPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
