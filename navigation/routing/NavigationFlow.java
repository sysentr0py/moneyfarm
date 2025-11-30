package com.moneyfarm.navigation.routing;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: NavigationFlow.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ2\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u00002\u001b\b\u0002\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\u0002\b\u0010H&¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/navigation/routing/NavigationFlow;", "R", "Lcom/moneyfarm/navigation/routing/Route;", "", "registerNavController", "", "navController", "Landroidx/navigation/NavController;", "goBack", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "currentRouteId", "", "getCurrentRouteId", "()Ljava/lang/Integer;", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface NavigationFlow<R extends Route> {
    String getCurrentRoute();

    Integer getCurrentRouteId();

    void goBack();

    void goBackToRoute(R route);

    void goToRoute(R route, Function1<? super NavOptionsBuilder, Unit> navOptionsExtras);

    void registerNavController(NavController navController);

    /* compiled from: NavigationFlow.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void goToRoute$default(NavigationFlow navigationFlow, Route route, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToRoute");
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        navigationFlow.goToRoute(route, function1);
    }
}
