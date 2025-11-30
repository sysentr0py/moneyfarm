package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormItemRadioSelectionDetailedView.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u001b\u001a\u00020\u0014J\u0006\u0010\u001c\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!J\u0012\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/FormItemRadioSelectionDetailedView;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedView;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "setHeader", "txt", "", "getHeader", "setText", "getText", "getTextView", "Landroid/widget/TextView;", "setSubtitle", "getSubtitle", "getSubtitleView", "setIcon", "resId", "showRadioButton", "checked", "", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FormItemRadioSelectionDetailedView extends FormItemView {
    public static final int $stable = 8;
    private SelectionDetailedView mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemRadioSelectionDetailedView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemRadioSelectionDetailedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemRadioSelectionDetailedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FormItemRadioSelectionDetailedView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
        this.mContent = selectionDetailedView;
        selectionDetailedView.setId(R.id.selection_detailed_view);
        SelectionDetailedView selectionDetailedView2 = this.mContent;
        if (selectionDetailedView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView2 = null;
        }
        super.setContent(selectionDetailedView2);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public SelectionDetailedView getContent() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView != null) {
            return selectionDetailedView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setHeader$default(selectionDetailedView, txt, null, false, 6, null);
    }

    public final CharSequence getHeader() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21243getHeader();
    }

    public final void setText(CharSequence txt) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setText$default(selectionDetailedView, txt, null, null, 6, null);
    }

    public final CharSequence getText() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21244getText();
    }

    public final TextView getTextView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getTextView();
    }

    public final void setSubtitle(CharSequence txt) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionDetailedView.setFooter$default(selectionDetailedView, txt, null, false, 6, null);
    }

    public final CharSequence getSubtitle() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.m21242getFooter();
    }

    public final TextView getSubtitleView() {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        return selectionDetailedView.getFooterView();
    }

    public final void setIcon(int resId) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionBaseView.setIcon$default(selectionDetailedView, resId, null, 2, null);
    }

    public final void showRadioButton(boolean checked) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        SelectionBaseView.showRadioButton$default(selectionDetailedView, checked, false, 2, null);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        SelectionDetailedView selectionDetailedView = this.mContent;
        if (selectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedView = null;
        }
        selectionDetailedView.setOnClickListener(l);
    }
}
