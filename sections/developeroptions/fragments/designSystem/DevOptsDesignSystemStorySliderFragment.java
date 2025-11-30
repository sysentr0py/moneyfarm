package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* compiled from: DevOptsDesignSystemStorySliderFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemStorySliderFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemStorySliderFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemStorySlider;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IStoryCarouselTracking setup$lambda$4$lambda$3$lambda$1() {
        return null;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Story slider");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StoryCardsSlider storyCardsSlider = new StoryCardsSlider(context, null, 0, 6, null);
        IntRange intRange = new IntRange(0, 8);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            arrayList.add(new StoryCardsSlider.StoryCardItem(R.drawable.ic_preview_advantages_mf_it_1, "[" + nextInt + "] Tax-free investing", R.drawable.ic_story_advantages_mf_it_1, StringsKt.trimIndent("\n                                    #### [" + nextInt + "] Advantages of opening an ISA\n                                    ## Tax-free investing\n                                    Invest up to £20,000 each year with a Moneyfarm Stocks and Shares ISA and pay no tax on any returns.\n                                "), null, 16, null));
        }
        storyCardsSlider.setup(null, arrayList, new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStorySliderFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IStoryCarouselTracking iStoryCarouselTracking;
                iStoryCarouselTracking = DevOptsDesignSystemStorySliderFragment.setup$lambda$4$lambda$3$lambda$1();
                return iStoryCarouselTracking;
            }
        }, null, new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStorySliderFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity fragmentActivity;
                fragmentActivity = DevOptsDesignSystemStorySliderFragment.setup$lambda$4$lambda$3$lambda$2(DevOptsDesignSystemStorySliderFragment.this);
                return fragmentActivity;
            }
        });
        Unit unit = Unit.INSTANCE;
        addContent(parent, storyCardsSlider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity setup$lambda$4$lambda$3$lambda$2(DevOptsDesignSystemStorySliderFragment devOptsDesignSystemStorySliderFragment) {
        FragmentActivity requireActivity = devOptsDesignSystemStorySliderFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        return requireActivity;
    }
}
