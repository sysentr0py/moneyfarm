package com.moneyfarm.core.facilities.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;

/* compiled from: ViewTracking.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "", "registerTracker", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "trackableScreen", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ViewTracking {
    void registerTracker(LifecycleOwner lifecycleOwner, ITrackableScreen trackableScreen);
}
