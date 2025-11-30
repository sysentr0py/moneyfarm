package com.moneyfarm.navigation.routing;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationFlow.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/navigation/routing/RouteByName;", "Lcom/moneyfarm/navigation/routing/Route;", "routeName", "", "<init>", "(Ljava/lang/String;)V", "getRouteName", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class RouteByName implements Route {
    public static final int $stable = 0;
    private final String routeName;

    public RouteByName(String routeName) {
        Intrinsics.checkNotNullParameter(routeName, "routeName");
        this.routeName = routeName;
    }

    public final String getRouteName() {
        return this.routeName;
    }
}
