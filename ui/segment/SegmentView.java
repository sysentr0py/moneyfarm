package com.moneyfarm.ui.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.databinding.UiComponentSegmentViewBinding;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: SegmentView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010-\u001a\u00020\u001cH\u0002J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\"H\u0016J\u0010\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u0007H\u0002J\u0018\u00102\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u000eH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00064"}, d2 = {"Lcom/moneyfarm/ui/segment/SegmentView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentSegmentViewBinding;", "value", "", "Lcom/moneyfarm/ui/segment/uimodels/UISegmentItem;", "segmentItems", "getSegmentItems", "()Ljava/util/List;", "setSegmentItems", "(Ljava/util/List;)V", "mSelectedIndexValue", "selectedIndexValue", "getSelectedIndexValue", "()I", "setSelectedIndexValue", "(I)V", "actionOnClick", "Lkotlin/Function2;", "", "getActionOnClick", "()Lkotlin/jvm/functions/Function2;", "setActionOnClick", "(Lkotlin/jvm/functions/Function2;)V", "enableAnimation", "", "getEnableAnimation", "()Z", "setEnableAnimation", "(Z)V", "animationDuration", "", "getAnimationDuration", "()J", "setAnimationDuration", "(J)V", "updateUI", "onVisibilityAggregated", "isVisible", "manageSelector", "index", "clickAction", "uiSegmentItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SegmentView extends FrameLayout {
    public static final int $stable = 8;
    private Function2<? super Integer, ? super UISegmentItem, Unit> actionOnClick;
    private long animationDuration;
    private UiComponentSegmentViewBinding binding;
    private boolean enableAnimation;
    private int mSelectedIndexValue;
    private List<UISegmentItem> segmentItems;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSegmentViewBinding inflate = UiComponentSegmentViewBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.enableAnimation = true;
        this.animationDuration = 300L;
        addView(inflate.getRoot());
    }

    public /* synthetic */ SegmentView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<UISegmentItem> getSegmentItems() {
        return this.segmentItems;
    }

    public final void setSegmentItems(List<UISegmentItem> list) {
        this.segmentItems = list;
        updateUI();
    }

    public final void setSelectedIndexValue(int i) {
        this.mSelectedIndexValue = i;
        updateUI();
    }

    /* renamed from: getSelectedIndexValue, reason: from getter */
    public final int getMSelectedIndexValue() {
        return this.mSelectedIndexValue;
    }

    public final Function2<Integer, UISegmentItem, Unit> getActionOnClick() {
        return this.actionOnClick;
    }

    public final void setActionOnClick(Function2<? super Integer, ? super UISegmentItem, Unit> function2) {
        this.actionOnClick = function2;
    }

    public final boolean getEnableAnimation() {
        return this.enableAnimation;
    }

    public final void setEnableAnimation(boolean z) {
        this.enableAnimation = z;
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final void setAnimationDuration(long j) {
        this.animationDuration = j;
    }

    private final void updateUI() {
        final UiComponentSegmentViewBinding uiComponentSegmentViewBinding = this.binding;
        uiComponentSegmentViewBinding.uiComponentSegmentItemsContainer.removeAllViews();
        uiComponentSegmentViewBinding.uiComponentSegmentDividersContainer.removeAllViews();
        boolean z = false;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        final long j = this.enableAnimation ? this.animationDuration : 0L;
        List<UISegmentItem> list = this.segmentItems;
        if (list != null) {
            List<UISegmentItem> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            final int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final UISegmentItem uISegmentItem = (UISegmentItem) obj;
                LinearLayout linearLayout = uiComponentSegmentViewBinding.uiComponentSegmentItemsContainer;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final SegmentViewItem segmentViewItem = new SegmentViewItem(context, null, 0, 6, null);
                segmentViewItem.setSelected(this.mSelectedIndexValue == i ? true : z);
                segmentViewItem.setTitleText(uISegmentItem.getTitle());
                segmentViewItem.setSubtitleText(uISegmentItem.getSubtitle());
                segmentViewItem.setTitleMaxLines(Integer.valueOf(uISegmentItem.getTitleMaxLines()));
                segmentViewItem.setSubtitleMaxLines(Integer.valueOf(uISegmentItem.getSubtitleMaxLines()));
                segmentViewItem.setEnableButtonAnimation(this.enableAnimation);
                segmentViewItem.animateChangeColor(segmentViewItem.isSelected(), 0L);
                segmentViewItem.getCardView().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.segment.SegmentView$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SegmentView.updateUI$lambda$10$lambda$8$lambda$6$lambda$5(SegmentView.this, i, uiComponentSegmentViewBinding, j, segmentViewItem, uISegmentItem, view);
                    }
                });
                LinearLayout.LayoutParams layoutParams2 = layoutParams;
                segmentViewItem.setLayoutParams(layoutParams2);
                linearLayout.addView(segmentViewItem);
                LinearLayout linearLayout2 = uiComponentSegmentViewBinding.uiComponentSegmentDividersContainer;
                View view = new View(getContext());
                view.setLayoutParams(layoutParams2);
                linearLayout2.addView(view);
                arrayList.add(Unit.INSTANCE);
                i = i2;
                z = false;
            }
        }
        final LinearLayout linearLayout3 = uiComponentSegmentViewBinding.uiComponentSegmentItemsContainer;
        linearLayout3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.moneyfarm.ui.segment.SegmentView$updateUI$1$2$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int i3;
                linearLayout3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinearLayout linearLayout4 = linearLayout3;
                Intrinsics.checkNotNull(linearLayout4);
                View view2 = (View) SequencesKt.firstOrNull(ViewGroupKt.getChildren(linearLayout4));
                if (view2 != null) {
                    int width = view2.getWidth();
                    UiComponentSegmentViewBinding uiComponentSegmentViewBinding2 = uiComponentSegmentViewBinding;
                    SegmentView segmentView = this;
                    uiComponentSegmentViewBinding2.uiComponentSegmentSelector.getLayoutParams().width = width;
                    i3 = segmentView.mSelectedIndexValue;
                    segmentView.manageSelector(i3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$10$lambda$8$lambda$6$lambda$5(final SegmentView segmentView, final int i, UiComponentSegmentViewBinding uiComponentSegmentViewBinding, long j, SegmentViewItem segmentViewItem, final UISegmentItem uISegmentItem, View view) {
        View view2;
        uiComponentSegmentViewBinding.uiComponentSegmentSelector.animate().x(segmentView.binding.uiComponentSegmentItemsContainer.getChildAt(i).getX()).setDuration(j).withEndAction(new Runnable() { // from class: com.moneyfarm.ui.segment.SegmentView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SegmentView.updateUI$lambda$10$lambda$8$lambda$6$lambda$5$lambda$1(SegmentView.this, i, uISegmentItem);
            }
        }).start();
        LinearLayout uiComponentSegmentItemsContainer = uiComponentSegmentViewBinding.uiComponentSegmentItemsContainer;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentItemsContainer, "uiComponentSegmentItemsContainer");
        Iterator<View> it = ViewGroupKt.getChildren(uiComponentSegmentItemsContainer).iterator();
        while (true) {
            if (!it.hasNext()) {
                view2 = null;
                break;
            }
            view2 = it.next();
            View view3 = view2;
            if ((view3 instanceof SegmentViewItem) && ((SegmentViewItem) view3).isSelected()) {
                break;
            }
        }
        SegmentViewItem segmentViewItem2 = view2 instanceof SegmentViewItem ? (SegmentViewItem) view2 : null;
        if (segmentViewItem2 != null) {
            segmentViewItem2.setSelected(false);
            segmentViewItem2.animateChangeColor(false, j);
        }
        segmentViewItem.setSelected(true);
        segmentViewItem.animateChangeColor(true, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$10$lambda$8$lambda$6$lambda$5$lambda$1(SegmentView segmentView, int i, UISegmentItem uISegmentItem) {
        segmentView.manageSelector(i);
        segmentView.clickAction(i, uISegmentItem);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean isVisible) {
        super.onVisibilityAggregated(isVisible);
        if (isVisible) {
            updateUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void manageSelector(int index) {
        UiComponentSegmentViewBinding uiComponentSegmentViewBinding = this.binding;
        MaterialCardView materialCardView = uiComponentSegmentViewBinding.uiComponentSegmentSelector;
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        materialCardView.setX(uiComponentSegmentViewBinding.uiComponentSegmentItemsContainer.getChildAt(index).getX());
        materialCardView.setLayoutParams(layoutParams);
    }

    private final void clickAction(int index, UISegmentItem uiSegmentItem) {
        this.mSelectedIndexValue = index;
        Function2<? super Integer, ? super UISegmentItem, Unit> function2 = this.actionOnClick;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(index), uiSegmentItem);
        }
    }
}
