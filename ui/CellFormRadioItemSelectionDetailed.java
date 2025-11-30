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

/* compiled from: CellFormRadioItemSelectionDetailed.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0012\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/CellFormRadioItemSelectionDetailed;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemRadioSelectionDetailedView;", "onViewInflated", "", "getContent", "setHeader", "txt", "", "getHeader", "setText", "getText", "getTextView", "Landroid/widget/TextView;", "setSubtitle", "getSubtitle", "getSubtitleView", "showRadioButton", "checked", "", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormRadioItemSelectionDetailed extends CellFormItem {
    public static final int $stable = 8;
    private FormItemRadioSelectionDetailedView mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormRadioItemSelectionDetailed(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormRadioItemSelectionDetailed(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormRadioItemSelectionDetailed(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CellFormRadioItemSelectionDetailed(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = new FormItemRadioSelectionDetailedView(context, null, 0, 6, null);
        this.mContent = formItemRadioSelectionDetailedView;
        formItemRadioSelectionDetailedView.setId(R.id.form_item_radio_selection_detailed_view);
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView2 = this.mContent;
        if (formItemRadioSelectionDetailedView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView2 = null;
        }
        setContent(formItemRadioSelectionDetailedView2);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemRadioSelectionDetailedView getContent() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView != null) {
            return formItemRadioSelectionDetailedView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        formItemRadioSelectionDetailedView.setHeader(txt);
    }

    public final CharSequence getHeader() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        return formItemRadioSelectionDetailedView.getHeader();
    }

    public final void setText(CharSequence txt) {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        formItemRadioSelectionDetailedView.setText(txt);
    }

    public final CharSequence getText() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        return formItemRadioSelectionDetailedView.getText();
    }

    public final TextView getTextView() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        return formItemRadioSelectionDetailedView.getTextView();
    }

    public final void setSubtitle(CharSequence txt) {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        formItemRadioSelectionDetailedView.setSubtitle(txt);
    }

    public final CharSequence getSubtitle() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        return formItemRadioSelectionDetailedView.getSubtitle();
    }

    public final TextView getSubtitleView() {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        return formItemRadioSelectionDetailedView.getSubtitleView();
    }

    public final void showRadioButton(boolean checked) {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        formItemRadioSelectionDetailedView.showRadioButton(checked);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        FormItemRadioSelectionDetailedView formItemRadioSelectionDetailedView = this.mContent;
        if (formItemRadioSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemRadioSelectionDetailedView = null;
        }
        formItemRadioSelectionDetailedView.setOnClickListener(l);
    }
}
