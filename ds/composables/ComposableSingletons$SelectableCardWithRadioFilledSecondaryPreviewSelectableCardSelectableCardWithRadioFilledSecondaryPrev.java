package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt {
    public static final ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt();

    /* renamed from: lambda$-293932060, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f321lambda$293932060 = ComposableLambdaKt.composableLambdaInstance(-293932060, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__293932060$lambda$0;
            lambda__293932060$lambda$0 = ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt.lambda__293932060$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__293932060$lambda$0;
        }
    });

    /* renamed from: getLambda$-293932060$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11815getLambda$293932060$designSystem_playStoreRelease() {
        return f321lambda$293932060;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__293932060$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@790L47:SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-293932060, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreviewKt.lambda$-293932060.<anonymous> (SelectableCardWithRadioFilledSecondaryPreviewSelectableCardSelectableCardWithRadioFilledSecondaryPreview.kt:15)");
            }
            SelectableCardKt.SelectableCardWithRadioFilledSecondaryPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
