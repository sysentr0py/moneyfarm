package com.moneyfarm.ds.composables;

import androidx.compose.material.SnackbarHostKt;
import androidx.compose.material.SnackbarHostState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfScaffold.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfScaffoldKt {
    public static final ComposableSingletons$MfScaffoldKt INSTANCE = new ComposableSingletons$MfScaffoldKt();

    /* renamed from: lambda$-1204421105, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f251lambda$1204421105 = ComposableLambdaKt.composableLambdaInstance(-1204421105, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1204421105$lambda$0;
            lambda__1204421105$lambda$0 = ComposableSingletons$MfScaffoldKt.lambda__1204421105$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1204421105$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$523516671 = ComposableLambdaKt.composableLambdaInstance(523516671, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_523516671$lambda$1;
            lambda_523516671$lambda$1 = ComposableSingletons$MfScaffoldKt.lambda_523516671$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_523516671$lambda$1;
        }
    });

    /* renamed from: lambda$-1341532910, reason: not valid java name */
    private static Function3<SnackbarHostState, Composer, Integer, Unit> f252lambda$1341532910 = ComposableLambdaKt.composableLambdaInstance(-1341532910, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1341532910$lambda$2;
            lambda__1341532910$lambda$2 = ComposableSingletons$MfScaffoldKt.lambda__1341532910$lambda$2((SnackbarHostState) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1341532910$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1435867423 = ComposableLambdaKt.composableLambdaInstance(1435867423, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1435867423$lambda$3;
            lambda_1435867423$lambda$3 = ComposableSingletons$MfScaffoldKt.lambda_1435867423$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1435867423$lambda$3;
        }
    });

    /* renamed from: getLambda$-1204421105$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11693getLambda$1204421105$designSystem_playStoreRelease() {
        return f251lambda$1204421105;
    }

    /* renamed from: getLambda$-1341532910$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<SnackbarHostState, Composer, Integer, Unit> m11694getLambda$1341532910$designSystem_playStoreRelease() {
        return f252lambda$1341532910;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1435867423$designSystem_playStoreRelease() {
        return lambda$1435867423;
    }

    public final Function2<Composer, Integer, Unit> getLambda$523516671$designSystem_playStoreRelease() {
        return lambda$523516671;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1204421105$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MfScaffold.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1204421105, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt.lambda$-1204421105.<anonymous> (MfScaffold.kt:103)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_523516671$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MfScaffold.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(523516671, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt.lambda$523516671.<anonymous> (MfScaffold.kt:104)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1341532910$lambda$2(SnackbarHostState it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)105@5959L16:MfScaffold.kt#o4hur0");
        if ((i & 6) == 0) {
            i |= composer.changed(it) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1341532910, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt.lambda$-1341532910.<anonymous> (MfScaffold.kt:105)");
            }
            SnackbarHostKt.SnackbarHost(it, null, null, composer, i & 14, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1435867423$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:MfScaffold.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1435867423, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfScaffoldKt.lambda$1435867423.<anonymous> (MfScaffold.kt:106)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
