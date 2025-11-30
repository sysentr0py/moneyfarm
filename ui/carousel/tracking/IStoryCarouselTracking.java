package com.moneyfarm.ui.carousel.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IStoryCarouselTracking.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "", "onStoryStepChange", "", "storyId", "", "previousStep", "", "currentStep", "onTrackingStoryForward", "onTrackingStoryBackward", "onTrackingStoryChange", AnalyticsPropertyKeys.STEP, "onTrackingCtaPress", "type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface IStoryCarouselTracking {
    void onTrackingCtaPress(String storyId, String type);

    void onTrackingStoryBackward(String storyId);

    void onTrackingStoryChange(String storyId, int step);

    void onTrackingStoryForward(String storyId);

    /* compiled from: IStoryCarouselTracking.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static void onStoryStepChange(IStoryCarouselTracking iStoryCarouselTracking, String storyId, int i, int i2) {
            Intrinsics.checkNotNullParameter(storyId, "storyId");
            IStoryCarouselTracking.super.onStoryStepChange(storyId, i, i2);
        }
    }

    default void onStoryStepChange(String storyId, int previousStep, int currentStep) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        if (previousStep >= 0) {
            if (currentStep > previousStep) {
                onTrackingStoryForward(storyId);
            } else {
                onTrackingStoryBackward(storyId);
            }
        }
        if (currentStep >= 0) {
            onTrackingStoryChange(storyId, currentStep + 1);
        }
    }
}
