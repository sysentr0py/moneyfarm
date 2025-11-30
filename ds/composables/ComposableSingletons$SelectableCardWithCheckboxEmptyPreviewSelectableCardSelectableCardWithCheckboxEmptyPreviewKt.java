package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt {
    public static final ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt();

    /* renamed from: lambda$-1199019164, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f312lambda$1199019164 = ComposableLambdaKt.composableLambdaInstance(-1199019164, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1199019164$lambda$0;
            lambda__1199019164$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt.lambda__1199019164$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1199019164$lambda$0;
        }
    });

    /* renamed from: getLambda$-1199019164$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11797getLambda$1199019164$designSystem_playStoreRelease() {
        return f312lambda$1199019164;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1199019164$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@755L40:SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1199019164, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreviewKt.lambda$-1199019164.<anonymous> (SelectableCardWithCheckboxEmptyPreviewSelectableCardSelectableCardWithCheckboxEmptyPreview.kt:15)");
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
