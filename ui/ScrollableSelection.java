package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScrollableSelection.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0019R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/ScrollableSelection;", "Lcom/moneyfarm/ui/CellSelection;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/ScrollableSelectionView;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "setMarkdownContent", "text", "", "setScrollViewHeight", "height", "(Ljava/lang/Integer;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScrollableSelection extends CellSelection {
    public static final int $stable = 8;
    private ScrollableSelectionView mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelection(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableSelection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellSelection
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setContent(new ScrollableSelectionView(context));
    }

    @Override // com.moneyfarm.ui.CellSelection
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ScrollableSelectionView scrollableSelectionView = null;
        ScrollableSelectionView scrollableSelectionView2 = view instanceof ScrollableSelectionView ? (ScrollableSelectionView) view : null;
        if (scrollableSelectionView2 == null) {
            throw new IllegalArgumentException("Argument view: View must be a ScrollableSelectionView");
        }
        this.mContent = scrollableSelectionView2;
        if (scrollableSelectionView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionView2 = null;
        }
        scrollableSelectionView2.setId(R.id.scrollable_selection_view);
        ScrollableSelectionView scrollableSelectionView3 = this.mContent;
        if (scrollableSelectionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
        } else {
            scrollableSelectionView = scrollableSelectionView3;
        }
        super.setContent(scrollableSelectionView);
    }

    @Override // com.moneyfarm.ui.CellSelection
    public ScrollableSelectionView getContent() {
        ScrollableSelectionView scrollableSelectionView = this.mContent;
        if (scrollableSelectionView != null) {
            return scrollableSelectionView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setMarkdownContent(CharSequence text) {
        ScrollableSelectionView scrollableSelectionView = this.mContent;
        if (scrollableSelectionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionView = null;
        }
        scrollableSelectionView.setMarkdownContent(text);
    }

    public final void setScrollViewHeight(Integer height) {
        ScrollableSelectionView scrollableSelectionView = this.mContent;
        if (scrollableSelectionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            scrollableSelectionView = null;
        }
        scrollableSelectionView.setScrollViewHeight(height);
    }
}
