package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt {
    public static final ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt INSTANCE = new ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt();

    /* renamed from: lambda$-243633308, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f315lambda$243633308 = ComposableLambdaKt.composableLambdaInstance(-243633308, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__243633308$lambda$0;
            lambda__243633308$lambda$0 = ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt.lambda__243633308$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__243633308$lambda$0;
        }
    });

    /* renamed from: getLambda$-243633308$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11803getLambda$243633308$designSystem_playStoreRelease() {
        return f315lambda$243633308;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__243633308$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@765L42:SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-243633308, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreviewKt.lambda$-243633308.<anonymous> (SelectableCardWithCheckboxPartialPreviewSelectableCardSelectableCardWithCheckboxPartialPreview.kt:15)");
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
