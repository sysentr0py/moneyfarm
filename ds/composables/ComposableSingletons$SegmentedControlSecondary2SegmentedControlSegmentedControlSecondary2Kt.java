package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt {
    public static final ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt INSTANCE = new ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt();
    private static Function2<Composer, Integer, Unit> lambda$80550084 = ComposableLambdaKt.composableLambdaInstance(80550084, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_80550084$lambda$0;
            lambda_80550084$lambda$0 = ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt.lambda_80550084$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_80550084$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$80550084$designSystem_playStoreRelease() {
        return lambda$80550084;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_80550084$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@697L28:SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(80550084, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2Kt.lambda$80550084.<anonymous> (SegmentedControlSecondary2SegmentedControlSegmentedControlSecondary2.kt:14)");
            }
            SegmentedControlKt.SegmentedControlSecondary2(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
