package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt {
    public static final ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt INSTANCE = new ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$153872448 = ComposableLambdaKt.composableLambdaInstance(153872448, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_153872448$lambda$0;
            lambda_153872448$lambda$0 = ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt.lambda_153872448$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_153872448$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$153872448$designSystem_playStoreRelease() {
        return lambda$153872448;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_153872448$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L39:SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153872448, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1Kt.lambda$153872448.<anonymous> (SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview1.kt:14)");
            }
            SelectorKt.SelectorEnabledWithChevronDownPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
