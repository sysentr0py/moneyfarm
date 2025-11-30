package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.FrameLayout;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* compiled from: RecurringPlanActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanActivity extends MfAbsPinActivity {
    public static final String ROUTE_KEY = "route";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: RecurringPlanActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanActivity$Companion;", "", "<init>", "()V", "ROUTE_KEY", "", "getROUTE_KEY$annotations", "launch", "", "context", "Landroid/content/Context;", "route", "Lcom/moneyfarm/router/AppRoute$RouteToRecurringPlan;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getROUTE_KEY$annotations() {
        }

        private Companion() {
        }

        public final void launch(Context context, AppRoute.RouteToRecurringPlan route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            Intent intent = new Intent(context, (Class<?>) RecurringPlanActivity.class);
            intent.putExtra("route", route);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        final AppRoute.RouteToRecurringPlan routeToRecurringPlan = extras != null ? (AppRoute.RouteToRecurringPlan) ((Parcelable) BundleCompat.getParcelable(extras, "route", AppRoute.RouteToRecurringPlan.class)) : null;
        if (routeToRecurringPlan == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1545582871, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$13$lambda$12;
                onCreate$lambda$13$lambda$12 = RecurringPlanActivity.onCreate$lambda$13$lambda$12(AppRoute.RouteToRecurringPlan.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$13$lambda$12;
            }
        }));
        frameLayout.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12(final AppRoute.RouteToRecurringPlan routeToRecurringPlan, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@1558L2237,38@1543L2252:RecurringPlanActivity.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1545582871, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity.onCreate.<anonymous>.<anonymous> (RecurringPlanActivity.kt:38)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1772244837, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$13$lambda$12$lambda$11;
                    onCreate$lambda$13$lambda$12$lambda$11 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11(AppRoute.RouteToRecurringPlan.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11(final AppRoute.RouteToRecurringPlan routeToRecurringPlan, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1600L2173,39@1584L2189:RecurringPlanActivity.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772244837, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (RecurringPlanActivity.kt:39)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-464124347, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10;
                    onCreate$lambda$13$lambda$12$lambda$11$lambda$10 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10(AppRoute.RouteToRecurringPlan.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$13$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10(final AppRoute.RouteToRecurringPlan routeToRecurringPlan, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1650L23,41@1749L1998,41@1702L2045:RecurringPlanActivity.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-464124347, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanActivity.kt:40)");
            }
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            RecurringRoutes.Root root = RecurringRoutes.Root.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 653108083, "CC(remember):RecurringPlanActivity.kt#9igjgp");
            boolean changed = composer.changed(routeToRecurringPlan) | composer.changedInstance(rememberNavController);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(AppRoute.RouteToRecurringPlan.this, rememberNavController, (NavGraphBuilder) obj);
                        return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(rememberNavController, root, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(final AppRoute.RouteToRecurringPlan routeToRecurringPlan, final NavHostController navHostController, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1218218669, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
                onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(AppRoute.RouteToRecurringPlan.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(RecurringRoutes.Root.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-1930101866, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(RecurringRoutes.UpdatePeriod.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> lambda$1661469173$app_playStoreRelease = ComposableSingletons$RecurringPlanActivityKt.INSTANCE.getLambda$1661469173$app_playStoreRelease();
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(RecurringRoutes.RecurringMoreDetails.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, lambda$1661469173$app_playStoreRelease);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(AppRoute.RouteToRecurringPlan routeToRecurringPlan, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)45@2023L467,53@2552L362,43@1854L1098:RecurringPlanActivity.kt#14zc68");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1218218669, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanActivity.kt:43)");
        }
        String productId = routeToRecurringPlan.getProductId();
        ComposerKt.sourceInformationMarkerStart(composer, -1817923808, "CC(remember):RecurringPlanActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$1$lambda$0;
                    onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$1$lambda$0 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$1$lambda$0(NavHostController.this, (String) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$1$lambda$0;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function2 function2 = (Function2) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1817906985, "CC(remember):RecurringPlanActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                    onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(NavHostController.this, (String) obj);
                    return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        RecurringPlanRootScreenKt.RecurringPlanRootScreen(productId, null, function2, (Function1) rememberedValue2, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$1$lambda$0(NavHostController navHostController, String portfolioId, int i) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        NavController.navigate$default(navHostController, new RecurringRoutes.UpdatePeriod(portfolioId, i), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(NavHostController navHostController, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavController.navigate$default(navHostController, new RecurringRoutes.RecurringMoreDetails(it), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)65@3249L116,63@3098L305:RecurringPlanActivity.kt#14zc68");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1930101866, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanActivity.kt:63)");
        }
        RecurringRoutes.UpdatePeriod updatePeriod = (RecurringRoutes.UpdatePeriod) NavBackStackEntryKt.toRoute(it, Reflection.getOrCreateKotlinClass(RecurringRoutes.UpdatePeriod.class));
        ComposerKt.sourceInformationMarkerStart(composer, 597984810, "CC(remember):RecurringPlanActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = RecurringPlanActivity.onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(NavHostController.this);
                    return onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodRoute(updatePeriod, null, (Function0) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
