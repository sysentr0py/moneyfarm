package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt {
    public static final ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$952310258 = ComposableLambdaKt.composableLambdaInstance(952310258, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_952310258$lambda$0;
            lambda_952310258$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt.lambda_952310258$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_952310258$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$952310258$designSystem_playStoreRelease() {
        return lambda$952310258;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_952310258$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@756L40:SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952310258, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1Kt.lambda$952310258.<anonymous> (SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview1.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
