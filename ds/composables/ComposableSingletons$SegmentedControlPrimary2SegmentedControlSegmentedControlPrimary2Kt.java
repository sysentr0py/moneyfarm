package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt {
    public static final ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt INSTANCE = new ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt();
    private static Function2<Composer, Integer, Unit> lambda$680604612 = ComposableLambdaKt.composableLambdaInstance(680604612, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_680604612$lambda$0;
            lambda_680604612$lambda$0 = ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt.lambda_680604612$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_680604612$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$680604612$designSystem_playStoreRelease() {
        return lambda$680604612;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_680604612$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@687L26:SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(680604612, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2Kt.lambda$680604612.<anonymous> (SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary2.kt:14)");
            }
            SegmentedControlKt.SegmentedControlPrimary2(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
