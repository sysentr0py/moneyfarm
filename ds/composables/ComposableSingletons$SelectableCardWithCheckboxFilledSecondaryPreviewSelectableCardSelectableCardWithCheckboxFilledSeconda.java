package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt {
    public static final ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt();

    /* renamed from: lambda$-1073502044, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f314lambda$1073502044 = ComposableLambdaKt.composableLambdaInstance(-1073502044, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1073502044$lambda$0;
            lambda__1073502044$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt.lambda__1073502044$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1073502044$lambda$0;
        }
    });

    /* renamed from: getLambda$-1073502044$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11800getLambda$1073502044$designSystem_playStoreRelease() {
        return f314lambda$1073502044;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1073502044$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@805L50:SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073502044, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreviewKt.lambda$-1073502044.<anonymous> (SelectableCardWithCheckboxFilledSecondaryPreviewSelectableCardSelectableCardWithCheckboxFilledSecondaryPreview.kt:15)");
            }
            SelectableCardKt.SelectableCardWithCheckboxFilledSecondaryPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
