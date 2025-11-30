package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StepWithInfo.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StepWithInfoKt {
    public static final ComposableSingletons$StepWithInfoKt INSTANCE = new ComposableSingletons$StepWithInfoKt();

    /* renamed from: lambda$-1916254577, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f562lambda$1916254577 = ComposableLambdaKt.composableLambdaInstance(-1916254577, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithInfoKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1916254577$lambda$0;
            lambda__1916254577$lambda$0 = ComposableSingletons$StepWithInfoKt.lambda__1916254577$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1916254577$lambda$0;
        }
    });

    /* renamed from: lambda$-2131531093, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f563lambda$2131531093 = ComposableLambdaKt.composableLambdaInstance(-2131531093, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithInfoKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2131531093$lambda$1;
            lambda__2131531093$lambda$1 = ComposableSingletons$StepWithInfoKt.lambda__2131531093$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2131531093$lambda$1;
        }
    });

    /* renamed from: getLambda$-1916254577$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18835getLambda$1916254577$app_playStoreRelease() {
        return f562lambda$1916254577;
    }

    /* renamed from: getLambda$-2131531093$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18836getLambda$2131531093$app_playStoreRelease() {
        return f563lambda$2131531093;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1916254577$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@3137L17:StepWithInfo.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1916254577, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithInfoKt.lambda$-1916254577.<anonymous> (StepWithInfo.kt:98)");
            }
            StepWithInfoKt.StepInfoContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2131531093$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C124@3795L21:StepWithInfo.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2131531093, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$StepWithInfoKt.lambda$-2131531093.<anonymous> (StepWithInfo.kt:124)");
            }
            StepWithInfoKt.StepInfoLongContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
