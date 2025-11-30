package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt {
    public static final ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt INSTANCE = new ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt();

    /* renamed from: lambda$-491611804, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f374lambda$491611804 = ComposableLambdaKt.composableLambdaInstance(-491611804, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__491611804$lambda$0;
            lambda__491611804$lambda$0 = ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt.lambda__491611804$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__491611804$lambda$0;
        }
    });

    /* renamed from: getLambda$-491611804$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11913getLambda$491611804$designSystem_playStoreRelease() {
        return f374lambda$491611804;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__491611804$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@668L25:TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491611804, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1Kt.lambda$-491611804.<anonymous> (TickerRadioEmptyPreviewTickerRadioTickerRadioEmptyPreview1.kt:14)");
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
