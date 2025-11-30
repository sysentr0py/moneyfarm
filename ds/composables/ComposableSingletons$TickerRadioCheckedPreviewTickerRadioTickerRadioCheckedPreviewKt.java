package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt {
    public static final ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt INSTANCE = new ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt();

    /* renamed from: lambda$-694716678, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f373lambda$694716678 = ComposableLambdaKt.composableLambdaInstance(-694716678, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__694716678$lambda$0;
            lambda__694716678$lambda$0 = ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt.lambda__694716678$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__694716678$lambda$0;
        }
    });

    /* renamed from: getLambda$-694716678$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11911getLambda$694716678$designSystem_playStoreRelease() {
        return f373lambda$694716678;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__694716678$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@677L27:TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-694716678, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreviewKt.lambda$-694716678.<anonymous> (TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview.kt:14)");
            }
            TickerRadioKt.TickerRadioCheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
