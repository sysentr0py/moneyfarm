package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt {
    public static final ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt INSTANCE = new ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt();

    /* renamed from: lambda$-1958305984, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f309lambda$1958305984 = ComposableLambdaKt.composableLambdaInstance(-1958305984, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1958305984$lambda$0;
            lambda__1958305984$lambda$0 = ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt.lambda__1958305984$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1958305984$lambda$0;
        }
    });

    /* renamed from: getLambda$-1958305984$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11791getLambda$1958305984$designSystem_playStoreRelease() {
        return f309lambda$1958305984;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1958305984$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@688L26:SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958305984, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21Kt.lambda$-1958305984.<anonymous> (SegmentedControlPrimary2SegmentedControlSegmentedControlPrimary21.kt:14)");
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
