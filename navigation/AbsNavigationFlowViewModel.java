package com.moneyfarm.navigation;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsNavigationFlowViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0096\u0001J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\fJ1\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u0011H\u0096\u0001¢\u0006\u0002\u0010\u0012J\u0011\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096\u0001R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Landroidx/lifecycle/ViewModel;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "navigationFlow", "<init>", "(Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "goBack", "", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "registerNavController", "navController", "Landroidx/navigation/NavController;", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "currentRouteId", "", "getCurrentRouteId", "()Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsNavigationFlowViewModel<R extends Route> extends ViewModel implements NavigationFlow<R> {
    public static final int $stable = 8;
    private final NavigationFlow<R> navigationFlow;

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public String getCurrentRoute() {
        return this.navigationFlow.getCurrentRoute();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public Integer getCurrentRouteId() {
        return this.navigationFlow.getCurrentRouteId();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBack() {
        this.navigationFlow.goBack();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBackToRoute(R route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.navigationFlow.goBackToRoute(route);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goToRoute(R route, Function1<? super NavOptionsBuilder, Unit> navOptionsExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.navigationFlow.goToRoute(route, navOptionsExtras);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void registerNavController(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.navigationFlow.registerNavController(navController);
    }

    public AbsNavigationFlowViewModel(NavigationFlow<R> navigationFlow) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.navigationFlow = navigationFlow;
    }
}
