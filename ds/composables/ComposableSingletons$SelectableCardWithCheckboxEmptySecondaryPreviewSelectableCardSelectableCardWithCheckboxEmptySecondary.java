package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt {
    public static final ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$269407972 = ComposableLambdaKt.composableLambdaInstance(269407972, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_269407972$lambda$0;
            lambda_269407972$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt.lambda_269407972$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_269407972$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$269407972$designSystem_playStoreRelease() {
        return lambda$269407972;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_269407972$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@800L49:SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(269407972, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreviewKt.lambda$269407972.<anonymous> (SelectableCardWithCheckboxEmptySecondaryPreviewSelectableCardSelectableCardWithCheckboxEmptySecondaryPreview.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxEmptySecondaryPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
