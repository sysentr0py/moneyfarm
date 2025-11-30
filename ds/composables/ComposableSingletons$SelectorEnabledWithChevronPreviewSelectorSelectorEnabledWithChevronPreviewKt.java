package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt {
    public static final ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt INSTANCE = new ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1105840260 = ComposableLambdaKt.composableLambdaInstance(1105840260, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1105840260$lambda$0;
            lambda_1105840260$lambda$0 = ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt.lambda_1105840260$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1105840260$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1105840260$designSystem_playStoreRelease() {
        return lambda$1105840260;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1105840260$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@708L35:SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1105840260, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreviewKt.lambda$1105840260.<anonymous> (SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview.kt:14)");
            }
            SelectorKt.SelectorEnabledWithChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
