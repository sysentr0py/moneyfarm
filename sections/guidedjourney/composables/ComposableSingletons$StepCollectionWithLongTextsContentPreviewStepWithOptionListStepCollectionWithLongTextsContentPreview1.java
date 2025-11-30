package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt {
    public static final ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt INSTANCE = new ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt();

    /* renamed from: lambda$-1899747139, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f552lambda$1899747139 = ComposableLambdaKt.composableLambdaInstance(-1899747139, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1899747139$lambda$0;
            lambda__1899747139$lambda$0 = ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt.lambda__1899747139$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1899747139$lambda$0;
        }
    });

    /* renamed from: getLambda$-1899747139$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18820getLambda$1899747139$app_playStoreRelease() {
        return f552lambda$1899747139;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1899747139$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@823L43:StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1899747139, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1Kt.lambda$-1899747139.<anonymous> (StepCollectionWithLongTextsContentPreviewStepWithOptionListStepCollectionWithLongTextsContentPreview1.kt:15)");
            }
            StepWithOptionListKt.StepCollectionWithLongTextsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
