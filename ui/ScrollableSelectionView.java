package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableSelectionView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0017\u0010\u0019\u001a\u00020\u000f2\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ui/ScrollableSelectionView;", "Lcom/moneyfarm/ui/SelectionBaseView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/ScrollableSelectionViewContent;", "onViewInflated", "", "elevate", "", "setContent", "view", "Landroid/view/View;", "getContent", "setMarkdownContent", "text", "", "setScrollViewHeight", "height", "(Ljava/lang/Integer;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScrollableSelectionView extends SelectionBaseView {
    public static final int $stable = 8;
    private ScrollableSelectionViewContent mContent;

    @Override // com.moneyfarm.ui.SelectionBaseView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelectionView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.ui.SelectionBaseView
    public void onViewInflated() {
        super.onViewInflated();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ScrollableSelectionViewContent scrollableSelectionViewContent = new ScrollableSelectionViewContent(context);
        this.mContent = scrollableSelectionViewContent;
        scrollableSelectionViewContent.setId(R.id.scrollable_selection_view);
        ScrollableSelectionViewContent scrollableSelectionViewContent2 = this.mContent;
        if (scrollableSelectionViewContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionViewContent2 = null;
        }
        super.setContent(scrollableSelectionViewContent2);
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public ScrollableSelectionView elevate(boolean elevate) {
        SelectionBaseView elevate2 = super.elevate(elevate);
        Intrinsics.checkNotNull(elevate2, "null cannot be cast to non-null type com.moneyfarm.ui.ScrollableSelectionView");
        return (ScrollableSelectionView) elevate2;
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public ScrollableSelectionViewContent getContent() {
        ScrollableSelectionViewContent scrollableSelectionViewContent = this.mContent;
        if (scrollableSelectionViewContent != null) {
            return scrollableSelectionViewContent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setMarkdownContent(CharSequence text) {
        ScrollableSelectionViewContent scrollableSelectionViewContent = this.mContent;
        if (scrollableSelectionViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionViewContent = null;
        }
        scrollableSelectionViewContent.setMarkdownContent(text);
    }

    public final void setScrollViewHeight(Integer height) {
        ScrollableSelectionViewContent scrollableSelectionViewContent = this.mContent;
        if (scrollableSelectionViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionViewContent = null;
        }
        scrollableSelectionViewContent.setScrollViewHeight(height);
    }
}
