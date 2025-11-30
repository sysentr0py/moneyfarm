package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.sections.dashboard.shared.models.AdvantagesStoryRow;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.TrustPilotView;
import com.moneyfarm.ui.carousel.AbsStoryCarouselView;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import defpackage.TYPE_HEADER;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderAdvantagesStory.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAdvantagesStory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "slider", "Lcom/moneyfarm/ui/StoryCardsSlider;", "<init>", "(Lcom/moneyfarm/ui/StoryCardsSlider;)V", "setup", "", "row", "Lcom/moneyfarm/sections/dashboard/shared/models/AdvantagesStoryRow;", "getFragmentActivity", "Lkotlin/Function0;", "Landroidx/fragment/app/FragmentActivity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderAdvantagesStory extends RecyclerView.ViewHolder {
    private final StoryCardsSlider slider;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderAdvantagesStory(StoryCardsSlider slider) {
        super(slider);
        Intrinsics.checkNotNullParameter(slider, "slider");
        this.slider = slider;
        TYPE_HEADER.setRecyclerViewLayoutParams(slider);
    }

    /* compiled from: ViewHolderAdvantagesStory.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAdvantagesStory$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderAdvantagesStory;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderAdvantagesStory get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolderAdvantagesStory(new StoryCardsSlider(context, null, 0, 6, null));
        }
    }

    public final void setup(final AdvantagesStoryRow row, final Function0<? extends FragmentActivity> getFragmentActivity) {
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(getFragmentActivity, "getFragmentActivity");
        StoryCardsSlider storyCardsSlider = this.slider;
        Integer trustPilotIndex = row.getTrustPilotIndex();
        List<StoryCardsSlider.StoryCardItem> list = null;
        if (trustPilotIndex != null) {
            int intValue = trustPilotIndex.intValue();
            List<StoryCardsSlider.StoryCardItem> mutableList = CollectionsKt.toMutableList((Collection) row.getEntries());
            StoryCardsSlider.StoryCardItem remove = mutableList.remove(intValue);
            mutableList.add(intValue, new StoryCardsSlider.StoryCardItem(remove.getMiniCardIllustration(), remove.getMiniCardTitle(), remove.getStoryIllustration(), remove.getStoryMarkdown(), new AbsStoryCarouselView.CustomView(new AbsStoryCarouselView.CustomView.C0331CustomView(new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAdvantagesStory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    View view;
                    view = ViewHolderAdvantagesStory.setup$lambda$10$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(AdvantagesStoryRow.this, (Context) obj);
                    return view;
                }
            }), null, 2, null)));
            list = mutableList;
        }
        if (list == null) {
            list = row.getEntries();
        }
        storyCardsSlider.setup(null, list, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAdvantagesStory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IStoryCarouselTracking customTracker;
                customTracker = AdvantagesStoryRow.this.getCustomTracker();
                return customTracker;
            }
        }, null, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderAdvantagesStory$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity fragmentActivity;
                fragmentActivity = ViewHolderAdvantagesStory.setup$lambda$10$lambda$9$lambda$8(Function0.this);
                return fragmentActivity;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setup$lambda$10$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(AdvantagesStoryRow advantagesStoryRow, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setGravity(1);
        LinearLayout linearLayout2 = linearLayout;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        linearLayout2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        TrustPilotView trustPilotView = new TrustPilotView(context, null, 0, 6, null);
        trustPilotView.setup(advantagesStoryRow.getPlatform());
        linearLayout.addView(trustPilotView);
        return linearLayout2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity setup$lambda$10$lambda$9$lambda$8(Function0 function0) {
        return (FragmentActivity) function0.invoke();
    }
}
