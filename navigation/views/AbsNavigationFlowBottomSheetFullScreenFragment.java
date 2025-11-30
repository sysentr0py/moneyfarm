package com.moneyfarm.navigation.views;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.routing.NavigationFlowExtKt;
import com.moneyfarm.navigation.routing.NavigationFlowImpl;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: AbsNavigationFlowBottomSheetFullScreenFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u000fH\u0096\u0001J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0015J1\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u00002\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018¢\u0006\u0002\b\u001aH\u0096\u0001¢\u0006\u0002\u0010\u001bJ\u0011\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096\u0001R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u001f\u001a\u0004\u0018\u00010 X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u0004\u0018\u00010$X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/moneyfarm/navigation/views/AbsNavigationFlowBottomSheetFullScreenFragment;", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/dialogs/BottomSheetFullscreenDialog;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "goBack", "goBackToRoute", "route", "(Lcom/moneyfarm/navigation/routing/Route;)V", "goToRoute", "navOptionsExtras", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/navigation/routing/Route;Lkotlin/jvm/functions/Function1;)V", "registerNavController", "navController", "Landroidx/navigation/NavController;", "currentRoute", "", "getCurrentRoute", "()Ljava/lang/String;", "currentRouteId", "", "getCurrentRouteId", "()Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class AbsNavigationFlowBottomSheetFullScreenFragment<R extends Route> extends BottomSheetFullscreenDialog implements ITrackableScreen, NavigationFlow<R> {
    public static final int $stable = 8;
    private final /* synthetic */ NavigationFlowImpl<R> $$delegate_0 = new NavigationFlowImpl<>();

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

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

    /* JADX WARN: Multi-variable type inference failed */
    public AbsNavigationFlowBottomSheetFullScreenFragment() {
        final AbsNavigationFlowBottomSheetFullScreenFragment<R> absNavigationFlowBottomSheetFullScreenFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.navigation.views.AbsNavigationFlowBottomSheetFullScreenFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = absNavigationFlowBottomSheetFullScreenFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NavigationFlowExtKt.registerFragment(this, this);
        getViewTracking().registerTracker(this, this);
    }
}
