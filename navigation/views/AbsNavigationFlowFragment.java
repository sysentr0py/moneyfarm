package com.moneyfarm.navigation.views;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.routing.NavigationFlowExtKt;
import com.moneyfarm.navigation.routing.NavigationFlowImpl;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsNavigationFlowFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0004J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0004J\t\u0010\u0010\u001a\u00020\bH\u0096\u0001J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0013J1\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u00002\u0019\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016¢\u0006\u0002\b\u0018H\u0096\u0001¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096\u0001R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u0004\u0018\u00010\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/MfAbsFragment;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setToolbarTitle", "title", "", "getNavigationFlowToolbar", "Landroidx/appcompat/widget/Toolbar;", "goBack", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "registerNavController", "navController", "Landroidx/navigation/NavController;", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "currentRouteId", "", "getCurrentRouteId", "()Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsNavigationFlowFragment<R extends Route> extends MfAbsFragment implements NavigationFlow<R> {
    public static final int $stable = 8;
    private final /* synthetic */ NavigationFlowImpl<R> $$delegate_0 = new NavigationFlowImpl<>();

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
    public void goBackToRoute(R route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.$$delegate_0.goBackToRoute(route);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void goToRoute(R route, Function1<? super NavOptionsBuilder, Unit> navOptionsExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.$$delegate_0.goToRoute(route, navOptionsExtras);
    }

    @Override // com.moneyfarm.navigation.routing.NavigationFlow
    public void registerNavController(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.$$delegate_0.registerNavController(navController);
    }

    @Override // com.moneyfarm.MfAbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NavigationFlowExtKt.registerFragment(this, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setToolbarTitle(CharSequence title) {
        Toolbar navigationFlowToolbar = getNavigationFlowToolbar();
        if (navigationFlowToolbar != null) {
            navigationFlowToolbar.setTitle(title);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Toolbar getNavigationFlowToolbar() {
        FragmentActivity activity = getActivity();
        AbsNavigationFlowActivity absNavigationFlowActivity = activity instanceof AbsNavigationFlowActivity ? (AbsNavigationFlowActivity) activity : null;
        if (absNavigationFlowActivity != null) {
            return absNavigationFlowActivity.getToolbar();
        }
        return null;
    }
}
