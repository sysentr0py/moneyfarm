package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt {
    public static final ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$127242098 = ComposableLambdaKt.composableLambdaInstance(127242098, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_127242098$lambda$0;
            lambda_127242098$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt.lambda_127242098$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_127242098$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$127242098$designSystem_playStoreRelease() {
        return lambda$127242098;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_127242098$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@811L51:SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(127242098, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1Kt.lambda$127242098.<anonymous> (SelectableCardWithCheckboxPartialSecondaryPreviewSelectableCardSelectableCardWithCheckboxPartialSecondaryPreview1.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxPartialSecondaryPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
