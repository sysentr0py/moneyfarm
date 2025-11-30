package com.moneyfarm.navigation;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.fragment.NavHostFragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.routing.NavigationFlowImpl;
import com.moneyfarm.navigation.routing.Route;
import com.moneyfarm.navigation.routing.RouteById;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsNavigationFlowActivity.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0017J\b\u0010\n\u001a\u00020\tH\u0017J\b\u0010\u000b\u001a\u00020\tH\u0017J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0004J\"\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\f\u0010\u001d\u001a\u00020\u001e*\u00020\u0017H\u0004J\u001a\u0010\u001f\u001a\u00020\u00172\b\b\u0001\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0004J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u001eJ\t\u0010%\u001a\u00020\u0013H\u0096\u0001J\u0016\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010(J1\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00028\u00002\u0019\u0010*\u001a\u0015\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0013\u0018\u00010+¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0002\u0010.J\u0011\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0017H\u0096\u0001R\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u00101\u001a\u0004\u0018\u000102X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u0004\u0018\u00010\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "<init>", "()V", "getLayoutId", "", "getNavHostFragmentId", "getToolbarId", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "toolbar$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getNavController", "Landroidx/navigation/NavController;", "onDestinationChanged", "controller", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "arguments", "hasPreviousDestination", "", "setGraphById", "graphId", "startDestination", "Lcom/moneyfarm/navigation/routing/RouteById;", "toolbarVisibility", "isVisible", "goBack", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "registerNavController", "navController", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "currentRouteId", "getCurrentRouteId", "()Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsNavigationFlowActivity<T extends Route> extends MfAbsPinActivity implements NavigationFlow<T>, NavController.OnDestinationChangedListener {
    public static final int $stable = 8;
    private final /* synthetic */ NavigationFlowImpl<T> $$delegate_0 = new NavigationFlowImpl<>();

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    private final Lazy toolbar = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.navigation.AbsNavigationFlowActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Toolbar toolbar;
            toolbar = AbsNavigationFlowActivity.toolbar_delegate$lambda$0(AbsNavigationFlowActivity.this);
            return toolbar;
        }
    });

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public String getCurrentRoute() {
        return this.$$delegate_0.getCurrentRoute();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public Integer getCurrentRouteId() {
        return this.$$delegate_0.getCurrentRouteId();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBack() {
        this.$$delegate_0.goBack();
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goBackToRoute(T route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.$$delegate_0.goBackToRoute(route);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goToRoute(T route, Function1<? super NavOptionsBuilder, Unit> navOptionsExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.$$delegate_0.goToRoute(route, navOptionsExtras);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void registerNavController(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.$$delegate_0.registerNavController(navController);
    }

    public int getLayoutId() {
        return R.layout.screen_navigation_flow;
    }

    public int getNavHostFragmentId() {
        return R.id.nav_host_fragment;
    }

    public int getToolbarId() {
        return R.id.toolbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Toolbar toolbar_delegate$lambda$0(AbsNavigationFlowActivity absNavigationFlowActivity) {
        return (Toolbar) absNavigationFlowActivity.findViewById(absNavigationFlowActivity.getToolbarId());
    }

    public final Toolbar getToolbar() {
        Object value = this.toolbar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Toolbar) value;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutId());
        NavController navController = getNavController();
        registerNavController(navController);
        navController.addOnDestinationChangedListener(this);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.navigation.AbsNavigationFlowActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsNavigationFlowActivity.onCreate$lambda$1(AbsNavigationFlowActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(AbsNavigationFlowActivity absNavigationFlowActivity, View view) {
        absNavigationFlowActivity.getOnBackPressedDispatcher().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final NavController getNavController() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(getNavHostFragmentId());
        Intrinsics.checkNotNull(findFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return ((NavHostFragment) findFragmentById).getNavController();
    }

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        getToolbar().setNavigationIcon(hasPreviousDestination(controller) ? R.drawable.ic_navigation_back : com.moneyfarm.designSystem.R.drawable.ic_navigation_close);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean hasPreviousDestination(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "<this>");
        NavBackStackEntry previousBackStackEntry = navController.getPreviousBackStackEntry();
        return (previousBackStackEntry != null ? previousBackStackEntry.getDestination() : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final NavController setGraphById(int graphId, RouteById startDestination) {
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        NavController navController = getNavController();
        NavGraph inflate = navController.getNavInflater().inflate(graphId);
        inflate.setStartDestination(startDestination.getId());
        navController.setGraph(inflate, startDestination.getBundle());
        return navController;
    }

    public final void toolbarVisibility(boolean isVisible) {
        getToolbar().setVisibility(isVisible ? 0 : 8);
    }
}
