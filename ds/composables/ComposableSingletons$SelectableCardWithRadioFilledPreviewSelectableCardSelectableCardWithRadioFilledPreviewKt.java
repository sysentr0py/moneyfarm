package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt {
    public static final ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt();

    /* renamed from: lambda$-1530370524, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f320lambda$1530370524 = ComposableLambdaKt.composableLambdaInstance(-1530370524, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1530370524$lambda$0;
            lambda__1530370524$lambda$0 = ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt.lambda__1530370524$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1530370524$lambda$0;
        }
    });

    /* renamed from: getLambda$-1530370524$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11813getLambda$1530370524$designSystem_playStoreRelease() {
        return f320lambda$1530370524;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1530370524$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@741L38:SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1530370524, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreviewKt.lambda$-1530370524.<anonymous> (SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview.kt:14)");
            }
            SelectableCardKt.SelectableCardWithRadioFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
