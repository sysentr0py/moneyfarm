package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt {
    public static final ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt();

    /* renamed from: lambda$-119470492, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f318lambda$119470492 = ComposableLambdaKt.composableLambdaInstance(-119470492, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__119470492$lambda$0;
            lambda__119470492$lambda$0 = ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt.lambda__119470492$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__119470492$lambda$0;
        }
    });

    /* renamed from: getLambda$-119470492$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11809getLambda$119470492$designSystem_playStoreRelease() {
        return f318lambda$119470492;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__119470492$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@785L46:SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-119470492, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreviewKt.lambda$-119470492.<anonymous> (SelectableCardWithRadioEmptySecondaryPreviewSelectableCardSelectableCardWithRadioEmptySecondaryPreview.kt:15)");
            }
            SelectableCardKt.SelectableCardWithRadioEmptySecondaryPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
