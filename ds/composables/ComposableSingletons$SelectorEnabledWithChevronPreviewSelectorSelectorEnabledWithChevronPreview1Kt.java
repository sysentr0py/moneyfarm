package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt {
    public static final ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt INSTANCE = new ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1247100608 = ComposableLambdaKt.composableLambdaInstance(1247100608, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1247100608$lambda$0;
            lambda_1247100608$lambda$0 = ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt.lambda_1247100608$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1247100608$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1247100608$designSystem_playStoreRelease() {
        return lambda$1247100608;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1247100608$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@709L35:SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1247100608, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1Kt.lambda$1247100608.<anonymous> (SelectorEnabledWithChevronPreviewSelectorSelectorEnabledWithChevronPreview1.kt:14)");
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
