package com.moneyfarm.dialogs.bottomsheets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.databinding.UiComponentStorySliderContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetFullscreenDialog;
import com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.carousel.AbsStoryCarouselView;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoryCarouselBottomSheet.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aBl\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\u0019\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/StoryCarouselBottomSheet;", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "tracker", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "storyId", "", "stories", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "finalStoryCta", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "initialPosition", "", "onDismiss", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "position", "", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;ILkotlin/jvm/functions/Function1;)V", "sheet", "Lcom/moneyfarm/dialogs/BottomSheetFullscreenDialog;", "show", "StoryCarouselView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StoryCarouselBottomSheet {
    public static final int $stable = 8;
    private final StickyCTAs.StickyCtaModel finalStoryCta;
    private final FragmentActivity fragmentActivity;
    private final int initialPosition;
    private final Function1<Integer, Unit> onDismiss;
    private final BottomSheetFullscreenDialog sheet;
    private final List<StoryCardsSlider.StoryCardItem> stories;
    private final String storyId;
    private final IStoryCarouselTracking tracker;

    /* JADX WARN: Multi-variable type inference failed */
    public StoryCarouselBottomSheet(FragmentActivity fragmentActivity, IStoryCarouselTracking iStoryCarouselTracking, String str, List<StoryCardsSlider.StoryCardItem> stories, StickyCTAs.StickyCtaModel stickyCtaModel, int i, Function1<? super Integer, Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(stories, "stories");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.fragmentActivity = fragmentActivity;
        this.tracker = iStoryCarouselTracking;
        this.storyId = str;
        this.stories = stories;
        this.finalStoryCta = stickyCtaModel;
        this.initialPosition = i;
        this.onDismiss = onDismiss;
        final BottomSheetFullscreenDialog bottomSheetFullscreenDialog = new BottomSheetFullscreenDialog();
        final StoryCarouselView storyCarouselView = new StoryCarouselView(this, fragmentActivity, null, 0, 6, null);
        if (iStoryCarouselTracking != null) {
            storyCarouselView.setStoryCarouselTracking(iStoryCarouselTracking);
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        storyCarouselView.setFragmentManager(supportFragmentManager);
        storyCarouselView.setCustomBGColor(Integer.valueOf(R.color.SpaceTertiaryRegular));
        storyCarouselView.setOnCloseListener(new Function1() { // from class: com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit sheet$lambda$4$lambda$2$lambda$1;
                sheet$lambda$4$lambda$2$lambda$1 = StoryCarouselBottomSheet.sheet$lambda$4$lambda$2$lambda$1(BottomSheetFullscreenDialog.this, (AbsStoryCarouselView) obj);
                return sheet$lambda$4$lambda$2$lambda$1;
            }
        });
        storyCarouselView.selectSlide(i);
        bottomSheetFullscreenDialog.setIndicatorVisible(false);
        bottomSheetFullscreenDialog.setOnDismissListener(new Function1() { // from class: com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit sheet$lambda$4$lambda$3;
                sheet$lambda$4$lambda$3 = StoryCarouselBottomSheet.sheet$lambda$4$lambda$3(StoryCarouselBottomSheet.this, storyCarouselView, (BottomSheetDialogFragment) obj);
                return sheet$lambda$4$lambda$3;
            }
        });
        BottomSheetFullscreenDialog.setCustomView$default(bottomSheetFullscreenDialog, storyCarouselView, false, 2, null);
        bottomSheetFullscreenDialog.setSkipCollapsed(true);
        this.sheet = bottomSheetFullscreenDialog;
    }

    public /* synthetic */ StoryCarouselBottomSheet(FragmentActivity fragmentActivity, IStoryCarouselTracking iStoryCarouselTracking, String str, List list, StickyCTAs.StickyCtaModel stickyCtaModel, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, iStoryCarouselTracking, (i2 & 4) != 0 ? null : str, list, (i2 & 16) != 0 ? null : stickyCtaModel, (i2 & 32) != 0 ? 0 : i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sheet$lambda$4$lambda$2$lambda$1(BottomSheetFullscreenDialog bottomSheetFullscreenDialog, AbsStoryCarouselView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bottomSheetFullscreenDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sheet$lambda$4$lambda$3(StoryCarouselBottomSheet storyCarouselBottomSheet, StoryCarouselView storyCarouselView, BottomSheetDialogFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        storyCarouselBottomSheet.onDismiss.invoke(Integer.valueOf(storyCarouselView.getMCurrentPositionItem()));
        return Unit.INSTANCE;
    }

    public final void show() {
        this.sheet.show(this.fragmentActivity.getSupportFragmentManager(), "story-cards-slider-carousel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StoryCarouselBottomSheet.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/dialogs/bottomsheets/StoryCarouselBottomSheet$StoryCarouselView;", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView;", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Lcom/moneyfarm/dialogs/bottomsheets/StoryCarouselBottomSheet;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBinding", "Lcom/moneyfarm/databinding/UiComponentStorySliderContentBinding;", "getStoryId", "", "getStoriesCount", "getStoryItem", "position", "onCreateStoryView", "Landroid/view/View;", "viewGroup", "Landroid/view/ViewGroup;", "onBindStoryView", "", "selectSlide", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public final class StoryCarouselView extends AbsStoryCarouselView<StoryCardsSlider.StoryCardItem> {
        private UiComponentStorySliderContentBinding mBinding;
        final /* synthetic */ StoryCarouselBottomSheet this$0;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public StoryCarouselView(StoryCarouselBottomSheet storyCarouselBottomSheet, Context context) {
            this(storyCarouselBottomSheet, context, null, 0, 6, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public StoryCarouselView(StoryCarouselBottomSheet storyCarouselBottomSheet, Context context, AttributeSet attributeSet) {
            this(storyCarouselBottomSheet, context, attributeSet, 0, 4, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoryCarouselView(StoryCarouselBottomSheet storyCarouselBottomSheet, Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = storyCarouselBottomSheet;
        }

        public /* synthetic */ StoryCarouselView(StoryCarouselBottomSheet storyCarouselBottomSheet, Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(storyCarouselBottomSheet, context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        }

        @Override // com.moneyfarm.ui.carousel.IStoryCarouselAdapter
        public String getStoryId() {
            String str = this.this$0.storyId;
            return str == null ? "story-cards-slider" : str;
        }

        @Override // com.moneyfarm.ui.carousel.IStoryCarouselAdapter
        public int getStoriesCount() {
            return this.this$0.stories.size();
        }

        @Override // com.moneyfarm.ui.carousel.IStoryCarouselAdapter
        public StoryCardsSlider.StoryCardItem getStoryItem(int position) {
            return (StoryCardsSlider.StoryCardItem) this.this$0.stories.get(position);
        }

        @Override // com.moneyfarm.ui.carousel.IStoryCarouselAdapter
        public View onCreateStoryView(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            setNestedScrollViewFillViewport(true);
            UiComponentStorySliderContentBinding inflate = UiComponentStorySliderContentBinding.inflate(LayoutInflater.from(getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.mBinding = inflate;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }

        @Override // com.moneyfarm.ui.carousel.IStoryCarouselAdapter
        public void onBindStoryView(int position) {
            StoryCardsSlider.StoryCardItem storyCardItem = (StoryCardsSlider.StoryCardItem) this.this$0.stories.get(position);
            UiComponentStorySliderContentBinding uiComponentStorySliderContentBinding = this.mBinding;
            Function1 function1 = null;
            if (uiComponentStorySliderContentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                uiComponentStorySliderContentBinding = null;
            }
            MarkdownView storySliderMarkdown = uiComponentStorySliderContentBinding.storySliderMarkdown;
            Intrinsics.checkNotNullExpressionValue(storySliderMarkdown, "storySliderMarkdown");
            DSExtensionsKt.setTextAndHideIfEmpty(storySliderMarkdown, storyCardItem.getStoryMarkdown());
            UiComponentStorySliderContentBinding uiComponentStorySliderContentBinding2 = this.mBinding;
            if (uiComponentStorySliderContentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                uiComponentStorySliderContentBinding2 = null;
            }
            FrameLayout storySliderCustomContent = uiComponentStorySliderContentBinding2.storySliderCustomContent;
            Intrinsics.checkNotNullExpressionValue(storySliderCustomContent, "storySliderCustomContent");
            inflateCustomView(storySliderCustomContent, storyCardItem.getCustomView());
            UiComponentStorySliderContentBinding uiComponentStorySliderContentBinding3 = this.mBinding;
            if (uiComponentStorySliderContentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBinding");
                uiComponentStorySliderContentBinding3 = null;
            }
            ImageView storySliderImage = uiComponentStorySliderContentBinding3.storySliderImage;
            Intrinsics.checkNotNullExpressionValue(storySliderImage, "storySliderImage");
            isNotAttached.setImageResourceAndHideIfEmpty(storySliderImage, storyCardItem.getStoryIllustration());
            final StickyCTAs.StickyCtaModel stickyCtaModel = position == this.this$0.stories.size() + (-1) ? this.this$0.finalStoryCta : null;
            StoryCarouselView storyCarouselView = this;
            String label = stickyCtaModel != null ? stickyCtaModel.getLabel() : null;
            if (stickyCtaModel != null) {
                final StoryCarouselBottomSheet storyCarouselBottomSheet = this.this$0;
                function1 = new Function1() { // from class: com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet$StoryCarouselView$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onBindStoryView$lambda$1$lambda$0;
                        onBindStoryView$lambda$1$lambda$0 = StoryCarouselBottomSheet.StoryCarouselView.onBindStoryView$lambda$1$lambda$0(StickyCTAs.StickyCtaModel.this, this, storyCarouselBottomSheet, (AbsStoryCarouselView) obj);
                        return onBindStoryView$lambda$1$lambda$0;
                    }
                };
            }
            AbsStoryCarouselView.setupCtas$default(storyCarouselView, label, function1, null, null, 0, 28, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onBindStoryView$lambda$1$lambda$0(StickyCTAs.StickyCtaModel stickyCtaModel, StoryCarouselView storyCarouselView, StoryCarouselBottomSheet storyCarouselBottomSheet, AbsStoryCarouselView it) {
            Intrinsics.checkNotNullParameter(it, "it");
            stickyCtaModel.getOnTap().onClick(storyCarouselView);
            storyCarouselBottomSheet.sheet.dismiss();
            return Unit.INSTANCE;
        }

        public final void selectSlide(int position) {
            notifyStorySetChanged(position);
        }
    }
}
