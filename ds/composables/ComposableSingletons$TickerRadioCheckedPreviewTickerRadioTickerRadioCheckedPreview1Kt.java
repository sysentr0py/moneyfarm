package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt {
    public static final ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt INSTANCE = new ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt();

    /* renamed from: lambda$-647745564, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f372lambda$647745564 = ComposableLambdaKt.composableLambdaInstance(-647745564, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__647745564$lambda$0;
            lambda__647745564$lambda$0 = ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt.lambda__647745564$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__647745564$lambda$0;
        }
    });

    /* renamed from: getLambda$-647745564$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11910getLambda$647745564$designSystem_playStoreRelease() {
        return f372lambda$647745564;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__647745564$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@678L27:TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-647745564, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1Kt.lambda$-647745564.<anonymous> (TickerRadioCheckedPreviewTickerRadioTickerRadioCheckedPreview1.kt:14)");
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
