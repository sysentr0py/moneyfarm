package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt {
    public static final ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt INSTANCE = new ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt();

    /* renamed from: lambda$-1687262731, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f551lambda$1687262731 = ComposableLambdaKt.composableLambdaInstance(-1687262731, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1687262731$lambda$0;
            lambda__1687262731$lambda$0 = ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt.lambda__1687262731$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1687262731$lambda$0;
        }
    });

    /* renamed from: getLambda$-1687262731$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18819getLambda$1687262731$app_playStoreRelease() {
        return f551lambda$1687262731;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1687262731$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@754L30:StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1687262731, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1Kt.lambda$-1687262731.<anonymous> (StepCollectionContentPreviewStepWithOptionListStepCollectionContentPreview1.kt:14)");
            }
            StepWithOptionListKt.StepCollectionContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
