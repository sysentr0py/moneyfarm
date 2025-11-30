package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt {
    public static final ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt INSTANCE = new ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1272690052 = ComposableLambdaKt.composableLambdaInstance(1272690052, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1272690052$lambda$0;
            lambda_1272690052$lambda$0 = ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt.lambda_1272690052$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1272690052$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1272690052$designSystem_playStoreRelease() {
        return lambda$1272690052;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1272690052$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@669L26:StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1272690052, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreviewKt.lambda$1272690052.<anonymous> (StepChoiceNoTitlePreviewStepChoiceStepChoiceNoTitlePreview.kt:14)");
            }
            StepChoiceKt.StepChoiceNoTitlePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
