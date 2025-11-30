package com.moneyfarm.sections.stories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.sections.stories.IStoriesContentTracking;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesContentTracking.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesContentTracking;", "Lcom/moneyfarm/sections/stories/IStoriesContentTracking;", "storyId", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "getStoryId", "()Ljava/lang/String;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "onNext", "", "onPrev", "onStep", AnalyticsPropertyKeys.STEP, "", "onCta", "cta", "Lcom/moneyfarm/sections/stories/IStoriesContentTracking$CTA;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesContentTracking implements IStoriesContentTracking {
    public static final int $stable = 0;
    private final String storyId;
    private final Trackers trackers;

    public StoriesContentTracking(String storyId, Trackers trackers) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.storyId = storyId;
        this.trackers = trackers;
    }

    @Override // com.moneyfarm.sections.stories.IStoriesContentTracking
    public String getStoryId() {
        return this.storyId;
    }

    public final Trackers getTrackers() {
        return this.trackers;
    }

    @Override // com.moneyfarm.sections.stories.IStoriesContentTracking
    public void onNext() {
        this.trackers.trackEvent(new TrackableEvent.StoryNextSelected(getStoryId()));
    }

    @Override // com.moneyfarm.sections.stories.IStoriesContentTracking
    public void onPrev() {
        this.trackers.trackEvent(new TrackableEvent.StoryPreviousSelected(getStoryId()));
    }

    @Override // com.moneyfarm.sections.stories.IStoriesContentTracking
    public void onStep(int step) {
        this.trackers.trackEvent(new TrackableEvent.StoryStep(getStoryId(), step));
    }

    @Override // com.moneyfarm.sections.stories.IStoriesContentTracking
    public void onCta(IStoriesContentTracking.CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.trackers.trackEvent(new TrackableEvent.StoryCtaSelected(getStoryId(), cta.getKey()));
    }
}
