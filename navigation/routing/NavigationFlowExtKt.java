package com.moneyfarm.navigation.routing;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.FragmentKt;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationFlowExt.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"registerFragment", "", "R", "Lcom/moneyfarm/navigation/routing/Route;", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NavigationFlowExtKt {
    public static final <R extends Route> void registerFragment(NavigationFlow<R> navigationFlow, Fragment fragment) {
        Intrinsics.checkNotNullParameter(navigationFlow, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        navigationFlow.registerNavController(FragmentKt.findNavController(fragment));
    }
}
