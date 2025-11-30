package com.moneyfarm.navigation.routing;

import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.AnimBuilder;
import androidx.navigation.NavAction;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavDestination;
import androidx.navigation.NavDirections;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavOptionsBuilderKt;
import androidx.navigation.PopUpToBuilder;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationFlowImpl.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ0\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u00002\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\b\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016J/\u0010\u0017\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00182\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\b\u0014H\u0002J/\u0010\u0019\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u001a2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\b\u0014H\u0002J1\u0010\u001b\u001a\u00020\u001c*\u00020\u00072\b\b\u0001\u0010\u001d\u001a\u00020\u001e2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\b\u0014H\u0002J\u0016\u0010\u001f\u001a\u00020\f*\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/moneyfarm/navigation/routing/NavigationFlowImpl;", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "()V", "mNavController", "Landroidx/navigation/NavController;", "navController", "getNavController", "()Landroidx/navigation/NavController;", "goBack", "", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "registerNavController", "safeNavigateById", "Lcom/moneyfarm/navigation/routing/RouteById;", "safeNavigateByName", "Lcom/moneyfarm/navigation/routing/RouteByName;", "buildNavOptions", "Landroidx/navigation/NavOptions;", "id", "", "setupCommonNavOptions", "actionNavOptions", "currentRouteId", "getCurrentRouteId", "()Ljava/lang/Integer;", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NavigationFlowImpl<R extends Route> implements NavigationFlow<R> {
    public static final int $stable = 8;
    private NavController mNavController;

    private final NavController getNavController() {
        NavController navController = this.mNavController;
        if (navController == null) {
            throw new IllegalStateException("The NavController is not initialized yet".toString());
        }
        if (navController != null) {
            return navController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mNavController");
        return null;
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBack() {
        getNavController().navigateUp();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBackToRoute(R route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route instanceof RouteById) {
            getNavController().popBackStack(((RouteById) route).getId(), false);
        } else {
            if (!(route instanceof RouteByName)) {
                throw new NoWhenBranchMatchedException();
            }
            NavController.popBackStack$default(getNavController(), ((RouteByName) route).getRouteName(), false, false, 4, (Object) null);
        }
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goToRoute(R route, Function1<? super NavOptionsBuilder, Unit> navOptionsExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route instanceof RouteById) {
            safeNavigateById(getNavController(), (RouteById) route, navOptionsExtras);
        } else {
            if (!(route instanceof RouteByName)) {
                throw new NoWhenBranchMatchedException();
            }
            safeNavigateByName(getNavController(), (RouteByName) route, navOptionsExtras);
        }
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void registerNavController(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.mNavController = navController;
    }

    private final void safeNavigateById(NavController navController, final RouteById routeById, Function1<? super NavOptionsBuilder, Unit> function1) {
        try {
            final int id = routeById.getId();
            navController.navigate(new NavDirections(id, routeById) { // from class: com.moneyfarm.navigation.routing.NavigationFlowImpl$safeNavigateById$1
                private final int actionId;
                private final Bundle arguments;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.actionId = id;
                    this.arguments = routeById.getBundle();
                }

                @Override // androidx.navigation.NavDirections
                public int getActionId() {
                    return this.actionId;
                }

                @Override // androidx.navigation.NavDirections
                public Bundle getArguments() {
                    return this.arguments;
                }
            }, buildNavOptions(navController, id, function1));
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    private final void safeNavigateByName(NavController navController, RouteByName routeByName, final Function1<? super NavOptionsBuilder, Unit> function1) {
        try {
            String routeName = routeByName.getRouteName();
            navController.navigate(NavDeepLinkRequest.Builder.INSTANCE.fromUri(Uri.parse(NavDestination.INSTANCE.createRoute(routeName))).build(), NavOptionsBuilderKt.navOptions(new Function1() { // from class: com.moneyfarm.navigation.routing.NavigationFlowImpl$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit safeNavigateByName$lambda$1;
                    safeNavigateByName$lambda$1 = NavigationFlowImpl.safeNavigateByName$lambda$1(NavigationFlowImpl.this, function1, (NavOptionsBuilder) obj);
                    return safeNavigateByName$lambda$1;
                }
            }));
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigateByName$lambda$1(NavigationFlowImpl navigationFlowImpl, Function1 function1, NavOptionsBuilder navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navigationFlowImpl.setupCommonNavOptions(navOptions, null);
        if (function1 != null) {
            function1.invoke(navOptions);
        }
        return Unit.INSTANCE;
    }

    private final NavOptions buildNavOptions(final NavController navController, final int i, final Function1<? super NavOptionsBuilder, Unit> function1) {
        return NavOptionsBuilderKt.navOptions(new Function1() { // from class: com.moneyfarm.navigation.routing.NavigationFlowImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit buildNavOptions$lambda$3;
                buildNavOptions$lambda$3 = NavigationFlowImpl.buildNavOptions$lambda$3(NavigationFlowImpl.this, function1, navController, i, (NavOptionsBuilder) obj);
                return buildNavOptions$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildNavOptions$lambda$3(NavigationFlowImpl navigationFlowImpl, Function1 function1, NavController navController, int i, NavOptionsBuilder navOptions) {
        NavAction action;
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        Integer currentRouteId = navigationFlowImpl.getCurrentRouteId();
        NavOptions navOptions2 = null;
        if (currentRouteId != null) {
            NavDestination findNode = navController.getGraph().findNode(currentRouteId.intValue());
            if (findNode != null && (action = findNode.getAction(i)) != null) {
                navOptions2 = action.getNavOptions();
            }
        }
        navigationFlowImpl.setupCommonNavOptions(navOptions, navOptions2);
        if (function1 != null) {
            function1.invoke(navOptions);
        }
        return Unit.INSTANCE;
    }

    private final void setupCommonNavOptions(NavOptionsBuilder navOptionsBuilder, final NavOptions navOptions) {
        navOptionsBuilder.anim(new Function1() { // from class: com.moneyfarm.navigation.routing.NavigationFlowImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = NavigationFlowImpl.setupCommonNavOptions$lambda$4((AnimBuilder) obj);
                return unit;
            }
        });
        if (navOptions != null) {
            navOptionsBuilder.popUpTo(navOptions.getPopUpToId(), new Function1() { // from class: com.moneyfarm.navigation.routing.NavigationFlowImpl$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = NavigationFlowImpl.setupCommonNavOptions$lambda$6$lambda$5(NavOptions.this, (PopUpToBuilder) obj);
                    return unit;
                }
            });
            navOptionsBuilder.setLaunchSingleTop(navOptions.getSingleTop());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCommonNavOptions$lambda$4(AnimBuilder anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.setEnter(R.anim.enter_right);
        anim.setExit(R.anim.exit_left);
        anim.setPopEnter(R.anim.enter_left);
        anim.setPopExit(R.anim.exit_right);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCommonNavOptions$lambda$6$lambda$5(NavOptions navOptions, PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(navOptions.getPopUpToInclusive());
        popUpTo.setSaveState(navOptions.getPopUpToSaveState());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public Integer getCurrentRouteId() {
        NavDestination currentDestination = getNavController().getCurrentDestination();
        if (currentDestination != null) {
            return Integer.valueOf(currentDestination.getId());
        }
        return null;
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public String getCurrentRoute() {
        NavDestination currentDestination = getNavController().getCurrentDestination();
        if (currentDestination != null) {
            return currentDestination.getRoute();
        }
        return null;
    }
}
