package com.moneyfarm.ui.carousel.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoryCarouselTracking.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ui/carousel/tracking/StoryCarouselTracking;", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "onTrackingStoryForward", "", "storyId", "", "onTrackingStoryBackward", "onTrackingStoryChange", AnalyticsPropertyKeys.STEP, "", "onTrackingCtaPress", "type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class StoryCarouselTracking implements IStoryCarouselTracking {
    public static final int $stable = 0;
    private final Trackers trackers;

    public StoryCarouselTracking(Trackers trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
    }

    public final Trackers getTrackers() {
        return this.trackers;
    }

    @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
    public void onStoryStepChange(String str, int i, int i2) {
        super.onStoryStepChange(str, i, i2);
    }

    @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
    public void onTrackingStoryForward(String storyId) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        this.trackers.trackEvent(new TrackableEvent.StoryNextSelected(storyId));
    }

    @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
    public void onTrackingStoryBackward(String storyId) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        this.trackers.trackEvent(new TrackableEvent.StoryPreviousSelected(storyId));
    }

    @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
    public void onTrackingStoryChange(String storyId, int step) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        this.trackers.trackEvent(new TrackableEvent.StoryStep(storyId, step));
    }

    @Override // com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
    public void onTrackingCtaPress(String storyId, String type) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.trackers.trackEvent(new TrackableEvent.StoryCtaSelected(storyId, type));
    }
}
