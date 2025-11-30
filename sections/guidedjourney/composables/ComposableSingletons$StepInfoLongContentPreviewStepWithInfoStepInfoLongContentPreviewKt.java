package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt {
    public static final ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt INSTANCE = new ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt();

    /* renamed from: lambda$-862610949, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f558lambda$862610949 = ComposableLambdaKt.composableLambdaInstance(-862610949, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__862610949$lambda$0;
            lambda__862610949$lambda$0 = ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt.lambda__862610949$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__862610949$lambda$0;
        }
    });

    /* renamed from: getLambda$-862610949$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18829getLambda$862610949$app_playStoreRelease() {
        return f558lambda$862610949;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__862610949$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L28:StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-862610949, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreviewKt.lambda$-862610949.<anonymous> (StepInfoLongContentPreviewStepWithInfoStepInfoLongContentPreview.kt:14)");
            }
            StepWithInfoKt.StepInfoLongContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
