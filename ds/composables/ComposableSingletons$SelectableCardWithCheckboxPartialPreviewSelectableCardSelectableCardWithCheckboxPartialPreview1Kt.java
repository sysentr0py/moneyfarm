package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt {
    public static final ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$933733794 = ComposableLambdaKt.composableLambdaInstance(933733794, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_933733794$lambda$0;
            lambda_933733794$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt.lambda_933733794$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_933733794$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$933733794$designSystem_playStoreRelease() {
        return lambda$933733794;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_933733794$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@766L42:SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(933733794, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1Kt.lambda$933733794.<anonymous> (SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview1.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
