package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentCellSelectionBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellSelection.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\u0006\u0010\u0018\u001a\u00020\u0001R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/CellSelection;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentCellSelectionBinding;", "inflateView", "", "onViewInflated", "setContent", "view", "Landroid/view/View;", "elevate", "", "getContent", "removeOuterPadding", "getUiComponentCellSelection", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class CellSelection extends FrameLayout {
    public static final int $stable = 8;
    private UiComponentCellSelectionBinding binding;

    protected void onViewInflated() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelection(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellSelection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    private final void inflateView() {
        UiComponentCellSelectionBinding inflate = UiComponentCellSelectionBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        onViewInflated();
    }

    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding = this.binding;
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding2 = null;
        if (uiComponentCellSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellSelectionBinding = null;
        }
        uiComponentCellSelectionBinding.contentWrapper.removeAllViews();
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding3 = this.binding;
        if (uiComponentCellSelectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentCellSelectionBinding2 = uiComponentCellSelectionBinding3;
        }
        uiComponentCellSelectionBinding2.contentWrapper.addView(view);
    }

    public final void elevate(boolean elevate) {
        View content = getContent();
        if (content instanceof InputBaseField) {
            ((InputBaseField) content).elevate(elevate);
        } else if (!(content instanceof SelectionBaseView)) {
            return;
        } else {
            ((SelectionBaseView) content).elevate(elevate);
        }
        CardView cardView = (CardView) content;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = cardView.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = marginLayoutParams.topMargin;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = cardView.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = marginLayoutParams.leftMargin;
        }
        cardView.setLayoutParams(marginLayoutParams);
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setPadding(0, 0, 0, 0);
        }
    }

    public View getContent() {
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding = this.binding;
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding2 = null;
        if (uiComponentCellSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellSelectionBinding = null;
        }
        if (uiComponentCellSelectionBinding.contentWrapper.getChildCount() <= 0) {
            return null;
        }
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding3 = this.binding;
        if (uiComponentCellSelectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uiComponentCellSelectionBinding2 = uiComponentCellSelectionBinding3;
        }
        return uiComponentCellSelectionBinding2.contentWrapper.getChildAt(0);
    }

    public void removeOuterPadding() {
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding = this.binding;
        if (uiComponentCellSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellSelectionBinding = null;
        }
        uiComponentCellSelectionBinding.getRoot().setPadding(0, 0, 0, 0);
    }

    public final FrameLayout getUiComponentCellSelection() {
        UiComponentCellSelectionBinding uiComponentCellSelectionBinding = this.binding;
        if (uiComponentCellSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uiComponentCellSelectionBinding = null;
        }
        FrameLayout uiComponentCellSelection = uiComponentCellSelectionBinding.uiComponentCellSelection;
        Intrinsics.checkNotNullExpressionValue(uiComponentCellSelection, "uiComponentCellSelection");
        return uiComponentCellSelection;
    }
}
