package com.moneyfarm.sections.instrument.trading.instrumentDetail.review;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailReviewOrderViewModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderFragmentArgs;", "trackOrder", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailReviewOrderViewModel extends ViewModel {
    public static final int $stable = 8;
    private final InstrumentDetailReviewOrderFragmentArgs args;
    private final Trackers trackers;

    public InstrumentDetailReviewOrderViewModel(SavedStateHandle savedStateHandle, Trackers trackers) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
        InstrumentDetailReviewOrderFragmentArgs fromSavedStateHandle = InstrumentDetailReviewOrderFragmentArgs.fromSavedStateHandle(savedStateHandle);
        Intrinsics.checkNotNullExpressionValue(fromSavedStateHandle, "fromSavedStateHandle(...)");
        this.args = fromSavedStateHandle;
    }

    public final InstrumentDetailReviewOrderFragmentArgs getArgs() {
        return this.args;
    }

    public final void trackOrder() {
        if (this.args.getIsRecurring()) {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingReviewRecurringOrder());
        } else {
            this.trackers.trackEvent(new TrackableEvent.ShareInvestingReviewOrder());
        }
    }
}
