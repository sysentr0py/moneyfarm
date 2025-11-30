package com.moneyfarm.navigation.routing;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import kotlin.Metadata;

/* compiled from: NavigationFlow.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/moneyfarm/navigation/routing/RouteById;", "Lcom/moneyfarm/navigation/routing/Route;", "id", "", "<init>", "(I)V", "getId", "()I", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class RouteById implements Route {
    public static final int $stable = 0;
    private final int id;

    public RouteById(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    public Bundle getBundle() {
        return BundleKt.bundleOf();
    }
}
