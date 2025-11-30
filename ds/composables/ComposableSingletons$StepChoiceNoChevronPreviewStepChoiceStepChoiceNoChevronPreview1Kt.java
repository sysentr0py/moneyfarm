package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt {
    public static final ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt INSTANCE = new ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt();

    /* renamed from: lambda$-792412668, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f354lambda$792412668 = ComposableLambdaKt.composableLambdaInstance(-792412668, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__792412668$lambda$0;
            lambda__792412668$lambda$0 = ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt.lambda__792412668$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__792412668$lambda$0;
        }
    });

    /* renamed from: getLambda$-792412668$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11874getLambda$792412668$designSystem_playStoreRelease() {
        return f354lambda$792412668;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__792412668$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@680L28:StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-792412668, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1Kt.lambda$-792412668.<anonymous> (StepChoiceNoChevronPreviewStepChoiceStepChoiceNoChevronPreview1.kt:14)");
            }
            StepChoiceKt.StepChoiceNoChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
