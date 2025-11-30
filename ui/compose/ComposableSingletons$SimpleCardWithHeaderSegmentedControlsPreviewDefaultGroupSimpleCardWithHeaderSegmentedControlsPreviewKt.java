package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt {
    public static final ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt INSTANCE = new ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$520835635 = ComposableLambdaKt.composableLambdaInstance(520835635, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_520835635$lambda$0;
            lambda_520835635$lambda$0 = ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt.lambda_520835635$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_520835635$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$520835635$app_playStoreRelease() {
        return lambda$520835635;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_520835635$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@772L46:SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(520835635, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreviewKt.lambda$520835635.<anonymous> (SimpleCardWithHeaderSegmentedControlsPreviewDefaultGroupSimpleCardWithHeaderSegmentedControlsPreview.kt:15)");
            }
            SimpleCardWithHeaderKt.SimpleCardWithHeaderSegmentedControlsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
