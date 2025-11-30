package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt {
    public static final ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$12208946 = ComposableLambdaKt.composableLambdaInstance(12208946, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_12208946$lambda$0;
            lambda_12208946$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt.lambda_12208946$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_12208946$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$12208946$designSystem_playStoreRelease() {
        return lambda$12208946;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_12208946$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@761L41:SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(12208946, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1Kt.lambda$12208946.<anonymous> (SelectableCardWithCheckboxFilledPreviewSelectableCardSelectableCardWithCheckboxFilledPreview1.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
