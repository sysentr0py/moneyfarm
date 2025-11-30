package com.moneyfarm.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StoryCardsSlider.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bb\u0018\u00002\u00020\u0001JJ\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/StoryCardsSliderDelegate;", "", "setup", "", "storyId", "", "storyCardItems", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "getCustomTracker", "Lkotlin/Function0;", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "finalStoryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "getFragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "slideToPosition", "position", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface StoryCardsSliderDelegate {
    void setup(String storyId, List<StoryCardsSlider.StoryCardItem> storyCardItems, Function0<? extends IStoryCarouselTracking> getCustomTracker, StickyCTAs.StickyCtaModel finalStoryCta, Function0<? extends FragmentActivity> getFragmentActivity);

    void slideToPosition(int position);

    /* compiled from: StoryCardsSlider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ void setup$default(StoryCardsSliderDelegate storyCardsSliderDelegate, String str, List list, Function0 function0, StickyCTAs.StickyCtaModel stickyCtaModel, Function0 function02, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setup");
        }
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        storyCardsSliderDelegate.setup(str, list, function0, stickyCtaModel, function02);
    }
}
