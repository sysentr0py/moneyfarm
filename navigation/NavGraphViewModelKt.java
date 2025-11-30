package com.moneyfarm.navigation;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.navigation.routing.Route;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.parameter.ParametersHolder;

/* compiled from: NavGraphViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001aT\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004\"\u0010\b\u0001\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0005*\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0016\b\n\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0086\bø\u0001\u0000\u001aR\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004\"\u0010\b\u0001\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0005*\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0016\b\n\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"navGraphViewModel", "Lkotlin/Lazy;", "VM", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Landroidx/fragment/app/Fragment;", "navigationGraphId", "", "parameters", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "graphName", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NavGraphViewModelKt {
    public static /* synthetic */ Lazy navGraphViewModel$default(Fragment fragment, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (!(fragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(fragment, function0);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(fragment, i));
        NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$4(fragment, null, navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2, navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3, navGraphViewModelKt$navGraphViewModel$2));
    }

    public static final /* synthetic */ <R extends Route, VM extends AbsNavigationFlowViewModel<R>> Lazy<VM> navGraphViewModel(Fragment fragment, int i, Function0<? extends ParametersHolder> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (!(fragment instanceof NavigationFlow)) {
            throw new IllegalStateException("The Fragment must implement NavigationFlow<R>".toString());
        }
        NavGraphViewModelKt$navGraphViewModel$2 navGraphViewModelKt$navGraphViewModel$2 = new NavGraphViewModelKt$navGraphViewModel$2(fragment, function0);
        Lazy lazy = LazyKt.lazy(new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$1(fragment, i));
        NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2(lazy);
        NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3 = new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3(lazy);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new NavGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$4(fragment, null, navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$2, navGraphViewModelKt$navGraphViewModel$$inlined$koinNavGraphViewModel$default$3, navGraphViewModelKt$navGraphViewModel$2));
    }

    public static /* synthetic */ Lazy navGraphViewModel$default(Fragment fragment, String graphName, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(graphName, "graphName");
        NavGraphViewModelKt$navGraphViewModel$3 navGraphViewModelKt$navGraphViewModel$3 = new NavGraphViewModelKt$navGraphViewModel$3(fragment, graphName);
        NavGraphViewModelKt$navGraphViewModel$4 navGraphViewModelKt$navGraphViewModel$4 = new NavGraphViewModelKt$navGraphViewModel$4(fragment, function0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new NavGraphViewModelKt$navGraphViewModel$$inlined$viewModel$default$1(fragment, null, navGraphViewModelKt$navGraphViewModel$3, null, navGraphViewModelKt$navGraphViewModel$4));
    }

    public static final /* synthetic */ <R extends Route, VM extends AbsNavigationFlowViewModel<R>> Lazy<VM> navGraphViewModel(Fragment fragment, String graphName, Function0<? extends ParametersHolder> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(graphName, "graphName");
        NavGraphViewModelKt$navGraphViewModel$3 navGraphViewModelKt$navGraphViewModel$3 = new NavGraphViewModelKt$navGraphViewModel$3(fragment, graphName);
        NavGraphViewModelKt$navGraphViewModel$4 navGraphViewModelKt$navGraphViewModel$4 = new NavGraphViewModelKt$navGraphViewModel$4(fragment, function0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new NavGraphViewModelKt$navGraphViewModel$$inlined$viewModel$default$1(fragment, null, navGraphViewModelKt$navGraphViewModel$3, null, navGraphViewModelKt$navGraphViewModel$4));
    }
}
