package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt {
    public static final ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt();

    /* renamed from: lambda$-55168724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f359lambda$55168724 = ComposableLambdaKt.composableLambdaInstance(-55168724, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__55168724$lambda$0;
            lambda__55168724$lambda$0 = ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt.lambda__55168724$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__55168724$lambda$0;
        }
    });

    /* renamed from: getLambda$-55168724$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11882getLambda$55168724$designSystem_playStoreRelease() {
        return f359lambda$55168724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__55168724$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@720L36:StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-55168724, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1Kt.lambda$-55168724.<anonymous> (StepChoiceNoTitleNoSubtitlePreviewStepChoiceStepChoiceNoTitleNoSubtitlePreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoTitleNoSubtitlePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
