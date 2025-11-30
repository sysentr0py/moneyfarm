package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt {
    public static final ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt INSTANCE = new ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1437042216 = ComposableLambdaKt.composableLambdaInstance(1437042216, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1437042216$lambda$0;
            lambda_1437042216$lambda$0 = ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt.lambda_1437042216$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1437042216$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1437042216$designSystem_playStoreRelease() {
        return lambda$1437042216;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1437042216$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@683L25:SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1437042216, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1Kt.lambda$1437042216.<anonymous> (SegmentedControlPrimarySegmentedControlSegmentedControlPrimary1.kt:14)");
            }
            SegmentedControlKt.SegmentedControlPrimary(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
