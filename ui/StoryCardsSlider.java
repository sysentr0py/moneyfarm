package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentStorySliderBinding;
import com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet;
import com.moneyfarm.ui.MiniCard;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.carousel.AbsStoryCarouselView;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoryCardsSlider.kt */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b*\u0001\u001a\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002&'B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJH\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\bH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b¨\u0006("}, d2 = {"Lcom/moneyfarm/ui/StoryCardsSlider;", "Landroid/widget/FrameLayout;", "Lcom/moneyfarm/ui/StoryCardsSliderDelegate;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBinding", "Lcom/moneyfarm/databinding/UiComponentStorySliderBinding;", "mStoryId", "", "mStoryCardItems", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "mFinalStoryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "mGetFragmentActivity", "Lkotlin/Function0;", "Landroidx/fragment/app/FragmentActivity;", "mGetCustomTracker", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "mStoryCardAdapter", "com/moneyfarm/ui/StoryCardsSlider$mStoryCardAdapter$1", "Lcom/moneyfarm/ui/StoryCardsSlider$mStoryCardAdapter$1;", "setup", "", "storyId", "storyCardItems", "", "getCustomTracker", "finalStoryCta", "getFragmentActivity", "slideToPosition", "position", "StoryCardItem", "StoryCardViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoryCardsSlider extends FrameLayout implements StoryCardsSliderDelegate {
    public static final int $stable = 8;
    private final UiComponentStorySliderBinding mBinding;
    private StickyCTAs.StickyCtaModel mFinalStoryCta;
    private Function0<? extends IStoryCarouselTracking> mGetCustomTracker;
    private Function0<? extends FragmentActivity> mGetFragmentActivity;
    private final StoryCardsSlider$mStoryCardAdapter$1 mStoryCardAdapter;
    private List<StoryCardItem> mStoryCardItems;
    private String mStoryId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryCardsSlider(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryCardsSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StoryCardsSlider(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.moneyfarm.ui.StoryCardsSlider$mStoryCardAdapter$1] */
    public StoryCardsSlider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentStorySliderBinding inflate = UiComponentStorySliderBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mBinding = inflate;
        this.mStoryCardItems = new ArrayList();
        ?? r6 = new RecyclerView.Adapter<StoryCardViewHolder>() { // from class: com.moneyfarm.ui.StoryCardsSlider$mStoryCardAdapter$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public StoryCardsSlider.StoryCardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                StoryCardsSlider storyCardsSlider = StoryCardsSlider.this;
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new StoryCardsSlider.StoryCardViewHolder(storyCardsSlider, storyCardsSlider, new MiniCard.MiniCardInfo(context2, null, 0, 6, null));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(StoryCardsSlider.StoryCardViewHolder holder, int position) {
                StickyCTAs.StickyCtaModel stickyCtaModel;
                Intrinsics.checkNotNullParameter(holder, "holder");
                StoryCardsSlider.StoryCardItem storyCardItem = (StoryCardsSlider.StoryCardItem) StoryCardsSlider.this.mStoryCardItems.get(position);
                stickyCtaModel = StoryCardsSlider.this.mFinalStoryCta;
                holder.bindData(storyCardItem, stickyCtaModel, position);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return StoryCardsSlider.this.mStoryCardItems.size();
            }
        };
        this.mStoryCardAdapter = r6;
        inflate.storySliderRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        inflate.storySliderRecyclerView.setAdapter((RecyclerView.Adapter) r6);
    }

    @Override // com.moneyfarm.ui.StoryCardsSliderDelegate
    public void setup(String storyId, List<StoryCardItem> storyCardItems, Function0<? extends IStoryCarouselTracking> getCustomTracker, StickyCTAs.StickyCtaModel finalStoryCta, Function0<? extends FragmentActivity> getFragmentActivity) {
        Intrinsics.checkNotNullParameter(storyCardItems, "storyCardItems");
        Intrinsics.checkNotNullParameter(getCustomTracker, "getCustomTracker");
        Intrinsics.checkNotNullParameter(getFragmentActivity, "getFragmentActivity");
        this.mStoryId = storyId;
        List<StoryCardItem> list = this.mStoryCardItems;
        list.clear();
        list.addAll(storyCardItems);
        this.mFinalStoryCta = finalStoryCta;
        notifyDataSetChanged();
        this.mGetCustomTracker = getCustomTracker;
        this.mGetFragmentActivity = getFragmentActivity;
    }

    @Override // com.moneyfarm.ui.StoryCardsSliderDelegate
    public void slideToPosition(int position) {
        if (position < 0 || position >= this.mStoryCardItems.size()) {
            throw new IllegalArgumentException(("The " + position + " is invalid, last index " + CollectionsKt.getLastIndex(this.mStoryCardItems)).toString());
        }
        this.mBinding.storySliderRecyclerView.smoothScrollToPosition(position);
    }

    /* compiled from: StoryCardsSlider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "", "miniCardIllustration", "", "miniCardTitle", "", "storyIllustration", "storyMarkdown", "customView", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView;)V", "getMiniCardIllustration", "()I", "getMiniCardTitle", "()Ljava/lang/String;", "getStoryIllustration", "getStoryMarkdown", "getCustomView", "()Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class StoryCardItem {
        public static final int $stable = 0;
        private final AbsStoryCarouselView.CustomView customView;
        private final int miniCardIllustration;
        private final String miniCardTitle;
        private final int storyIllustration;
        private final String storyMarkdown;

        public StoryCardItem(int i, String miniCardTitle, int i2, String str, AbsStoryCarouselView.CustomView customView) {
            Intrinsics.checkNotNullParameter(miniCardTitle, "miniCardTitle");
            this.miniCardIllustration = i;
            this.miniCardTitle = miniCardTitle;
            this.storyIllustration = i2;
            this.storyMarkdown = str;
            this.customView = customView;
        }

        public /* synthetic */ StoryCardItem(int i, String str, int i2, String str2, AbsStoryCarouselView.CustomView customView, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, i2, str2, (i3 & 16) != 0 ? null : customView);
        }

        public final int getMiniCardIllustration() {
            return this.miniCardIllustration;
        }

        public final String getMiniCardTitle() {
            return this.miniCardTitle;
        }

        public final int getStoryIllustration() {
            return this.storyIllustration;
        }

        public final String getStoryMarkdown() {
            return this.storyMarkdown;
        }

        public final AbsStoryCarouselView.CustomView getCustomView() {
            return this.customView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StoryCardsSlider.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "storyCardsSliderDelegate", "Lcom/moneyfarm/ui/StoryCardsSliderDelegate;", "view", "Lcom/moneyfarm/ui/MiniCard;", "<init>", "(Lcom/moneyfarm/ui/StoryCardsSlider;Lcom/moneyfarm/ui/StoryCardsSliderDelegate;Lcom/moneyfarm/ui/MiniCard;)V", "bindData", "", "storyCardItem", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "finalStoryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "position", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public final class StoryCardViewHolder extends RecyclerView.ViewHolder {
        private final StoryCardsSliderDelegate storyCardsSliderDelegate;
        final /* synthetic */ StoryCardsSlider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoryCardViewHolder(StoryCardsSlider storyCardsSlider, StoryCardsSliderDelegate storyCardsSliderDelegate, MiniCard view) {
            super(view);
            Intrinsics.checkNotNullParameter(storyCardsSliderDelegate, "storyCardsSliderDelegate");
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = storyCardsSlider;
            this.storyCardsSliderDelegate = storyCardsSliderDelegate;
        }

        public final void bindData(StoryCardItem storyCardItem, final StickyCTAs.StickyCtaModel finalStoryCta, final int position) {
            Intrinsics.checkNotNullParameter(storyCardItem, "storyCardItem");
            if (this.itemView instanceof MiniCard.MiniCardInfo) {
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.MiniCard.MiniCardInfo");
                String miniCardTitle = storyCardItem.getMiniCardTitle();
                int miniCardIllustration = storyCardItem.getMiniCardIllustration();
                final StoryCardsSlider storyCardsSlider = this.this$0;
                ((MiniCard.MiniCardInfo) view).setCard(miniCardTitle, miniCardIllustration, new View.OnClickListener() { // from class: com.moneyfarm.ui.StoryCardsSlider$StoryCardViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StoryCardsSlider.StoryCardViewHolder.bindData$lambda$1(StoryCardsSlider.this, finalStoryCta, position, this, view2);
                    }
                });
                return;
            }
            throw new IllegalArgumentException("MiniCard type not supported yet for " + this.itemView.getClass().getSimpleName() + ". Check your code!");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindData$lambda$1(StoryCardsSlider storyCardsSlider, StickyCTAs.StickyCtaModel stickyCtaModel, int i, final StoryCardViewHolder storyCardViewHolder, View view) {
            Function0 function0 = storyCardsSlider.mGetFragmentActivity;
            Function0 function02 = null;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGetFragmentActivity");
                function0 = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) function0.invoke();
            Function0 function03 = storyCardsSlider.mGetCustomTracker;
            if (function03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGetCustomTracker");
            } else {
                function02 = function03;
            }
            new StoryCarouselBottomSheet(fragmentActivity, (IStoryCarouselTracking) function02.invoke(), storyCardsSlider.mStoryId, storyCardsSlider.mStoryCardItems, stickyCtaModel, i, new Function1() { // from class: com.moneyfarm.ui.StoryCardsSlider$StoryCardViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bindData$lambda$1$lambda$0;
                    bindData$lambda$1$lambda$0 = StoryCardsSlider.StoryCardViewHolder.bindData$lambda$1$lambda$0(StoryCardsSlider.StoryCardViewHolder.this, ((Integer) obj).intValue());
                    return bindData$lambda$1$lambda$0;
                }
            }).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bindData$lambda$1$lambda$0(StoryCardViewHolder storyCardViewHolder, int i) {
            storyCardViewHolder.storyCardsSliderDelegate.slideToPosition(i);
            return Unit.INSTANCE;
        }
    }
}
