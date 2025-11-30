package com.moneyfarm.ui.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.databinding.UiComponentTabBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: TabView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010*\u001a\u00020\u001aH\u0002J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0007H\u0002J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R@\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u00020 2\u0006\u0010\f\u001a\u00020 @BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/moneyfarm/ui/tab/TabView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTabBinding;", "value", "", "Lcom/moneyfarm/ui/tab/TabItemUi;", "segmentItems", "getSegmentItems", "()Ljava/util/List;", "setSegmentItems", "(Ljava/util/List;)V", "selectedTabItem", "getSelectedTabItem", "()Lcom/moneyfarm/ui/tab/TabItemUi;", "setSelectedTabItem", "(Lcom/moneyfarm/ui/tab/TabItemUi;)V", "Lkotlin/Function1;", "", "actionOnClick", "getActionOnClick", "()Lkotlin/jvm/functions/Function1;", "setActionOnClick", "(Lkotlin/jvm/functions/Function1;)V", "", "animationDuration", "setAnimationDuration", "(J)V", "style", "Lcom/moneyfarm/ui/tab/TabViewStyle;", "getStyle", "()Lcom/moneyfarm/ui/tab/TabViewStyle;", "setStyle", "(Lcom/moneyfarm/ui/tab/TabViewStyle;)V", "updateUI", "manageSelector", "index", "clickAction", "position", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TabView extends FrameLayout {
    public static final int $stable = 8;
    private Function1<? super Integer, Unit> actionOnClick;
    private long animationDuration;
    private UiComponentTabBinding binding;
    private List<? extends TabItemUi> segmentItems;
    private TabItemUi selectedTabItem;
    private TabViewStyle style;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTabBinding inflate = UiComponentTabBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.segmentItems = CollectionsKt.emptyList();
        this.animationDuration = 300L;
        this.style = TabViewStyle.Chart;
        addView(this.binding.getRoot());
    }

    public /* synthetic */ TabView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<TabItemUi> getSegmentItems() {
        return this.segmentItems;
    }

    public final void setSegmentItems(List<? extends TabItemUi> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.segmentItems = value;
        updateUI();
    }

    public final TabItemUi getSelectedTabItem() {
        return this.selectedTabItem;
    }

    public final void setSelectedTabItem(TabItemUi tabItemUi) {
        this.selectedTabItem = tabItemUi;
        updateUI();
    }

    public final Function1<Integer, Unit> getActionOnClick() {
        return this.actionOnClick;
    }

    public final void setActionOnClick(Function1<? super Integer, Unit> function1) {
        this.actionOnClick = function1;
        updateUI();
    }

    private final void setAnimationDuration(long j) {
        this.animationDuration = j;
        updateUI();
    }

    public final TabViewStyle getStyle() {
        return this.style;
    }

    public final void setStyle(TabViewStyle tabViewStyle) {
        Intrinsics.checkNotNullParameter(tabViewStyle, "<set-?>");
        this.style = tabViewStyle;
    }

    private final void updateUI() {
        final UiComponentTabBinding uiComponentTabBinding = this.binding;
        uiComponentTabBinding.uiComponentSegmentContainer.setBackgroundResource(this.style.getSegmentBackgroundColorRes());
        MaterialCardView uiComponentButtonSegment = uiComponentTabBinding.uiComponentButtonSegment;
        Intrinsics.checkNotNullExpressionValue(uiComponentButtonSegment, "uiComponentButtonSegment");
        DSExtensionsKt.setCardBackgroundColorRes(uiComponentButtonSegment, this.style.getSegmentBackgroundColorRes());
        MaterialCardView materialCardView = uiComponentTabBinding.uiComponentButtonSegment;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        materialCardView.setStrokeColor(DSExtensionsKt.tokenToColor(context, this.style.getSegmentStrokeColorRes()));
        uiComponentTabBinding.uiComponentSegmentItemsContainer.removeAllViews();
        uiComponentTabBinding.uiComponentSegmentItemsContainer.setWeightSum(this.segmentItems.size());
        final int i = 0;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        MaterialCardView uiComponentSegmentSelector = uiComponentTabBinding.uiComponentSegmentSelector;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentSelector, "uiComponentSegmentSelector");
        DSExtensionsKt.setCardBackgroundColorRes(uiComponentSegmentSelector, this.style.getSelectedCardBackgroundColorRes());
        List<? extends TabItemUi> list = this.segmentItems;
        ArrayList<TabItemView> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabItemUi tabItemUi = (TabItemUi) obj;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final TabItemView tabItemView = new TabItemView(context2, null, 0, 6, null);
            tabItemView.setTitleText(tabItemUi.getLabel());
            tabItemView.setEnableButtonAnimation(true);
            tabItemView.setSelected(Intrinsics.areEqual(this.selectedTabItem, tabItemUi));
            tabItemView.getCardView().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.tab.TabView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabView.updateUI$lambda$10$lambda$8$lambda$7$lambda$6(TabView.this, i, uiComponentTabBinding, tabItemView, view);
                }
            });
            arrayList.add(tabItemView);
            i = i2;
        }
        for (TabItemView tabItemView2 : arrayList) {
            tabItemView2.setLayoutParams(layoutParams);
            uiComponentTabBinding.uiComponentSegmentItemsContainer.addView(tabItemView2);
        }
        uiComponentTabBinding.uiComponentSegmentItemsContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.moneyfarm.ui.tab.TabView$updateUI$1$4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LinearLayout uiComponentSegmentItemsContainer = UiComponentTabBinding.this.uiComponentSegmentItemsContainer;
                Intrinsics.checkNotNullExpressionValue(uiComponentSegmentItemsContainer, "uiComponentSegmentItemsContainer");
                View view = (View) SequencesKt.firstOrNull(ViewGroupKt.getChildren(uiComponentSegmentItemsContainer));
                if (view != null) {
                    int width = view.getWidth();
                    UiComponentTabBinding uiComponentTabBinding2 = UiComponentTabBinding.this;
                    TabView tabView = this;
                    if (width > 0) {
                        uiComponentTabBinding2.uiComponentSegmentItemsContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        uiComponentTabBinding2.uiComponentSegmentSelector.getLayoutParams().width = width;
                        tabView.manageSelector(CollectionsKt.indexOf((List<? extends TabItemUi>) tabView.getSegmentItems(), tabView.getSelectedTabItem()));
                    }
                }
            }
        });
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$10$lambda$8$lambda$7$lambda$6(final TabView tabView, final int i, UiComponentTabBinding uiComponentTabBinding, TabItemView tabItemView, View view) {
        KeyEvent.Callback callback;
        LinearLayout uiComponentSegmentItemsContainer = tabView.binding.uiComponentSegmentItemsContainer;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentItemsContainer, "uiComponentSegmentItemsContainer");
        ViewPropertyAnimator x = uiComponentTabBinding.uiComponentSegmentSelector.animate().x(((View) SequencesKt.toList(ViewGroupKt.getChildren(uiComponentSegmentItemsContainer)).get(i)).getX());
        Long valueOf = Long.valueOf(tabView.animationDuration);
        valueOf.longValue();
        MaterialCardView uiComponentSegmentSelector = uiComponentTabBinding.uiComponentSegmentSelector;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentSelector, "uiComponentSegmentSelector");
        if (uiComponentSegmentSelector.getVisibility() != 0) {
            valueOf = null;
        }
        x.setDuration(valueOf != null ? valueOf.longValue() : 0L).withEndAction(new Runnable() { // from class: com.moneyfarm.ui.tab.TabView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TabView.updateUI$lambda$10$lambda$8$lambda$7$lambda$6$lambda$2(TabView.this, i);
            }
        }).start();
        LinearLayout uiComponentSegmentItemsContainer2 = uiComponentTabBinding.uiComponentSegmentItemsContainer;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentItemsContainer2, "uiComponentSegmentItemsContainer");
        Iterator<View> it = ViewGroupKt.getChildren(uiComponentSegmentItemsContainer2).iterator();
        while (true) {
            if (!it.hasNext()) {
                callback = null;
                break;
            }
            callback = it.next();
            View view2 = (View) callback;
            if ((view2 instanceof TabItemView) && ((TabItemView) view2).isSelected()) {
                break;
            }
        }
        TabItemView tabItemView2 = callback instanceof TabItemView ? (TabItemView) callback : null;
        if (tabItemView2 != null) {
            tabItemView2.setSelected(false);
            tabItemView2.animateChangeColor(false, tabView.animationDuration);
        }
        tabItemView.setSelected(true);
        tabItemView.animateChangeColor(true, tabView.animationDuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateUI$lambda$10$lambda$8$lambda$7$lambda$6$lambda$2(TabView tabView, int i) {
        tabView.manageSelector(i);
        tabView.clickAction(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void manageSelector(int index) {
        MaterialCardView uiComponentSegmentSelector = this.binding.uiComponentSegmentSelector;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentSelector, "uiComponentSegmentSelector");
        uiComponentSegmentSelector.setVisibility(index >= 0 ? 0 : 8);
        if (index < 0) {
            return;
        }
        LinearLayout uiComponentSegmentItemsContainer = this.binding.uiComponentSegmentItemsContainer;
        Intrinsics.checkNotNullExpressionValue(uiComponentSegmentItemsContainer, "uiComponentSegmentItemsContainer");
        float x = ((View) SequencesKt.toList(ViewGroupKt.getChildren(uiComponentSegmentItemsContainer)).get(index)).getX();
        MaterialCardView materialCardView = this.binding.uiComponentSegmentSelector;
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        materialCardView.setX(x);
        materialCardView.setLayoutParams(layoutParams);
    }

    private final void clickAction(int position) {
        TabItemUi tabItemUi = (TabItemUi) CollectionsKt.getOrNull(this.segmentItems, position);
        if (tabItemUi == null) {
            return;
        }
        setSelectedTabItem(tabItemUi);
        Function1<? super Integer, Unit> function1 = this.actionOnClick;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(position));
        }
    }
}
