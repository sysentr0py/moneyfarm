package com.moneyfarm.core.facilities.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: ITrackableScreenWithDescription.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/ITrackableScreenWithDescription;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "getTrackableScreenId", "", "getTrackableScreenDescription", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ITrackableScreenWithDescription extends ITrackableScreen {
    String getTrackableScreenDescription();

    String getTrackableScreenId();
}
