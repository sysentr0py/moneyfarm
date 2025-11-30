package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControlSecondarySegmentedControlSegmentedControlSecondary.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt {
    public static final ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt INSTANCE = new ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt();
    private static Function2<Composer, Integer, Unit> lambda$250085124 = ComposableLambdaKt.composableLambdaInstance(250085124, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_250085124$lambda$0;
            lambda_250085124$lambda$0 = ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt.lambda_250085124$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_250085124$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$250085124$designSystem_playStoreRelease() {
        return lambda$250085124;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_250085124$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@692L27:SegmentedControlSecondarySegmentedControlSegmentedControlSecondary.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(250085124, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlSecondarySegmentedControlSegmentedControlSecondaryKt.lambda$250085124.<anonymous> (SegmentedControlSecondarySegmentedControlSegmentedControlSecondary.kt:14)");
            }
            SegmentedControlKt.SegmentedControlSecondary(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
