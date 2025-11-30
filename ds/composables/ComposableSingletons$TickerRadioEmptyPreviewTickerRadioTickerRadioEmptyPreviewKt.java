package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt {
    public static final ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt INSTANCE = new ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$807345042 = ComposableLambdaKt.composableLambdaInstance(807345042, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_807345042$lambda$0;
            lambda_807345042$lambda$0 = ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt.lambda_807345042$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_807345042$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$807345042$designSystem_playStoreRelease() {
        return lambda$807345042;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_807345042$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@667L25:TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(807345042, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreviewKt.lambda$807345042.<anonymous> (TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview.kt:14)");
            }
            TickerRadioKt.TickerRadioEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
