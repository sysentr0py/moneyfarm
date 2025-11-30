package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: RecurringPlanActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringPlanActivityKt {
    public static final ComposableSingletons$RecurringPlanActivityKt INSTANCE = new ComposableSingletons$RecurringPlanActivityKt();
    private static Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> lambda$1661469173 = ComposableLambdaKt.composableLambdaInstance(1661469173, false, new Function4() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda_1661469173$lambda$0;
            lambda_1661469173$lambda$0 = ComposableSingletons$RecurringPlanActivityKt.lambda_1661469173$lambda$0((AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            return lambda_1661469173$lambda$0;
        }
    });

    public final Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> getLambda$1661469173$app_playStoreRelease() {
        return lambda$1661469173;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1661469173$lambda$0(AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)72@3558L125:RecurringPlanActivity.kt#14zc68");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1661469173, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanActivityKt.lambda$1661469173.<anonymous> (RecurringPlanActivity.kt:72)");
        }
        RecurringMoreDetailScreenKt.RecurringMoreDetailScreen((RecurringRoutes.RecurringMoreDetails) NavBackStackEntryKt.toRoute(it, Reflection.getOrCreateKotlinClass(RecurringRoutes.RecurringMoreDetails.class)), null, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
