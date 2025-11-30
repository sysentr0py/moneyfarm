package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt {
    public static final ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt INSTANCE = new ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt();

    /* renamed from: lambda$-1081100860, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f357lambda$1081100860 = ComposableLambdaKt.composableLambdaInstance(-1081100860, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1081100860$lambda$0;
            lambda__1081100860$lambda$0 = ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt.lambda__1081100860$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1081100860$lambda$0;
        }
    });

    /* renamed from: getLambda$-1081100860$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11878getLambda$1081100860$designSystem_playStoreRelease() {
        return f357lambda$1081100860;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1081100860$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L38:StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1081100860, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreviewKt.lambda$-1081100860.<anonymous> (StepChoiceNoSubtitleNoCaptionPreviewStepChoiceStepChoiceNoSubtitleNoCaptionPreview.kt:14)");
            }
            StepChoiceKt.StepChoiceNoSubtitleNoCaptionPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
