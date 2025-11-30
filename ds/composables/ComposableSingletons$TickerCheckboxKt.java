package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.CheckboxState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerCheckbox.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerCheckboxKt {
    public static final ComposableSingletons$TickerCheckboxKt INSTANCE = new ComposableSingletons$TickerCheckboxKt();

    /* renamed from: lambda$-884374688, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f371lambda$884374688 = ComposableLambdaKt.composableLambdaInstance(-884374688, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__884374688$lambda$0;
            lambda__884374688$lambda$0 = ComposableSingletons$TickerCheckboxKt.lambda__884374688$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__884374688$lambda$0;
        }
    });

    /* renamed from: lambda$-1537053713, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f369lambda$1537053713 = ComposableLambdaKt.composableLambdaInstance(-1537053713, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1537053713$lambda$1;
            lambda__1537053713$lambda$1 = ComposableSingletons$TickerCheckboxKt.lambda__1537053713$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1537053713$lambda$1;
        }
    });

    /* renamed from: lambda$-156962461, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f370lambda$156962461 = ComposableLambdaKt.composableLambdaInstance(-156962461, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__156962461$lambda$2;
            lambda__156962461$lambda$2 = ComposableSingletons$TickerCheckboxKt.lambda__156962461$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__156962461$lambda$2;
        }
    });

    /* renamed from: getLambda$-1537053713$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11907getLambda$1537053713$designSystem_playStoreRelease() {
        return f369lambda$1537053713;
    }

    /* renamed from: getLambda$-156962461$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11908getLambda$156962461$designSystem_playStoreRelease() {
        return f370lambda$156962461;
    }

    /* renamed from: getLambda$-884374688$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11909getLambda$884374688$designSystem_playStoreRelease() {
        return f371lambda$884374688;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__884374688$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1218L44:TickerCheckbox.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-884374688, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt.lambda$-884374688.<anonymous> (TickerCheckbox.kt:39)");
            }
            TickerCheckboxKt.TickerCheckbox(CheckboxState.Filled, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1537053713$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1457L45:TickerCheckbox.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1537053713, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt.lambda$-1537053713.<anonymous> (TickerCheckbox.kt:48)");
            }
            TickerCheckboxKt.TickerCheckbox(CheckboxState.Partial, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__156962461$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@1695L43:TickerCheckbox.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-156962461, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxKt.lambda$-156962461.<anonymous> (TickerCheckbox.kt:57)");
            }
            TickerCheckboxKt.TickerCheckbox(CheckboxState.Empty, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
