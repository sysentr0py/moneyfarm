package com.moneyfarm.navigation.dsl;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.FragmentNavigatorDestinationBuilder;
import com.moneyfarm.navigation.routing.RouteByName;
import com.moneyfarm.navigation.views.AbsNavigationFlowBottomSheetFragment;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: NavigationGraphDslBuilder.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002\u001b\u001cB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000f\u001a\u00020\u0010\"\u0010\b\u0001\u0010\u0011\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u00020\u0010\"\u0010\b\u0001\u0010\u0011\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0013\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder;", "R", "Lcom/moneyfarm/navigation/routing/RouteByName;", "", "graphName", "", "startDestination", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/navigation/routing/RouteByName;)V", "Lcom/moneyfarm/navigation/routing/RouteByName;", "mRoutes", "", "Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder$NavigationGraphDestination;", "getMRoutes", "()Ljava/util/List;", "registerFragment", "", "F", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "route", "(Lcom/moneyfarm/navigation/routing/RouteByName;)Z", "registerBottomSheet", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowBottomSheetFragment;", "buildGraph", "Landroidx/navigation/NavGraph;", "navController", "Landroidx/navigation/NavController;", "Companion", "NavigationGraphDestination", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NavigationGraphDslBuilder<R extends RouteByName> {
    private final String graphName;
    private final List<NavigationGraphDestination<R>> mRoutes;
    private final R startDestination;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ NavigationGraphDslBuilder(String str, RouteByName routeByName, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, routeByName);
    }

    private NavigationGraphDslBuilder(String str, R r) {
        this.graphName = str;
        this.startDestination = r;
        this.mRoutes = new ArrayList();
    }

    public final List<NavigationGraphDestination<R>> getMRoutes() {
        return this.mRoutes;
    }

    /* compiled from: NavigationGraphDslBuilder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0001\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u0002H\u0006¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder$Companion;", "", "<init>", "()V", "of", "Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder;", "R", "Lcom/moneyfarm/navigation/routing/RouteByName;", "graphName", "", "startDestination", "(Ljava/lang/String;Lcom/moneyfarm/navigation/routing/RouteByName;)Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <R extends RouteByName> NavigationGraphDslBuilder<R> of(String graphName, R startDestination) {
            Intrinsics.checkNotNullParameter(graphName, "graphName");
            Intrinsics.checkNotNullParameter(startDestination, "startDestination");
            return new NavigationGraphDslBuilder<>(graphName, startDestination, null);
        }
    }

    public final /* synthetic */ <F extends AbsNavigationFlowFragment<R>> boolean registerFragment(R route) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.reifiedOperationMarker(4, "F");
        return getMRoutes().add(new NavigationGraphDestination<>(route, Reflection.getOrCreateKotlinClass(AbsNavigationFlowFragment.class)));
    }

    public final /* synthetic */ <F extends AbsNavigationFlowBottomSheetFragment<R>> boolean registerBottomSheet(R route) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.reifiedOperationMarker(4, "F");
        return getMRoutes().add(new NavigationGraphDestination<>(route, Reflection.getOrCreateKotlinClass(AbsNavigationFlowBottomSheetFragment.class)));
    }

    public final NavGraph buildGraph(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navController.getNavigatorProvider(), this.startDestination.getRouteName(), this.graphName);
        Iterator<T> it = this.mRoutes.iterator();
        while (it.hasNext()) {
            NavigationGraphDestination navigationGraphDestination = (NavigationGraphDestination) it.next();
            navGraphBuilder.destination(new FragmentNavigatorDestinationBuilder((FragmentNavigator) navGraphBuilder.getProvider().getNavigator(FragmentNavigator.class), navigationGraphDestination.getRoute().getRouteName(), navigationGraphDestination.getFragmentClass()));
        }
        return navGraphBuilder.build();
    }

    /* compiled from: NavigationGraphDslBuilder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/navigation/dsl/NavigationGraphDslBuilder$NavigationGraphDestination;", "R", "Lcom/moneyfarm/navigation/routing/RouteByName;", "", "route", "fragmentClass", "Lkotlin/reflect/KClass;", "Landroidx/fragment/app/Fragment;", "<init>", "(Lcom/moneyfarm/navigation/routing/RouteByName;Lkotlin/reflect/KClass;)V", "getRoute", "()Lcom/moneyfarm/navigation/routing/RouteByName;", "Lcom/moneyfarm/navigation/routing/RouteByName;", "getFragmentClass", "()Lkotlin/reflect/KClass;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class NavigationGraphDestination<R extends RouteByName> {
        public static final int $stable = 8;
        private final KClass<? extends Fragment> fragmentClass;
        private final R route;

        public NavigationGraphDestination(R route, KClass<? extends Fragment> fragmentClass) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
            this.route = route;
            this.fragmentClass = fragmentClass;
        }

        public final KClass<? extends Fragment> getFragmentClass() {
            return this.fragmentClass;
        }

        public final R getRoute() {
            return this.route;
        }
    }
}
