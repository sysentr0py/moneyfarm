package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.R;
import com.moneyfarm.ui.SelectionBaseView;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellFormItemSelectionDetailed.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0018J\u0010\u0010\u001c\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\nJ\u0010\u0010\u001e\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 J\u000e\u0010$\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020 J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020 J\u0010\u0010)\u001a\u00020\u000f2\b\b\u0001\u0010\u001d\u001a\u00020\nJ\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u000fJ\u000e\u0010-\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020 J\u0012\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/moneyfarm/ui/CellFormItemSelectionDetailed;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemSelectionDetailedView;", "onViewInflated", "", "getContent", "setHeader", "txt", "", "getHeader", "setText", "getText", "getTextView", "Landroid/widget/TextView;", "setFooter", "getFooter", "getFooterView", "setIcon", "resId", "showChevron", "down", "", "showCheckbox", "checked", "partial", "showRadioButton", "setOnCheckedChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/ui/SelectionBaseView$OnCheckedChangeListener;", "isChecked", "setStateIcon", "getStateView", "Landroid/widget/ImageView;", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemSelectionDetailed extends CellFormItem {
    public static final int $stable = 8;
    private FormItemSelectionDetailedView mContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailed(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailed(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionDetailed(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemSelectionDetailedView formItemSelectionDetailedView = new FormItemSelectionDetailedView(context, null, 0, 6, null);
        this.mContent = formItemSelectionDetailedView;
        formItemSelectionDetailedView.setId(R.id.form_item_selection_detailed_view);
        FormItemSelectionDetailedView formItemSelectionDetailedView2 = this.mContent;
        if (formItemSelectionDetailedView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView2 = null;
        }
        setContent(formItemSelectionDetailedView2);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemSelectionDetailedView getContent() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView != null) {
            return formItemSelectionDetailedView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setHeader(txt);
    }

    public final CharSequence getHeader() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getHeader();
    }

    public final void setText(CharSequence txt) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setText(txt);
    }

    public final CharSequence getText() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getText();
    }

    public final TextView getTextView() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getTextView();
    }

    public final void setFooter(CharSequence txt) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setFooter(txt);
    }

    public final CharSequence getFooter() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getFooter();
    }

    public final TextView getFooterView() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getFooterView();
    }

    public final void setIcon(int resId) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setIcon(resId);
    }

    public static /* synthetic */ void showChevron$default(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cellFormItemSelectionDetailed.showChevron(z);
    }

    public final void showChevron(boolean down) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.showChevron(down);
    }

    public static /* synthetic */ void showCheckbox$default(CellFormItemSelectionDetailed cellFormItemSelectionDetailed, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        cellFormItemSelectionDetailed.showCheckbox(z, z2);
    }

    public final void showCheckbox(boolean checked, boolean partial) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.showCheckbox(checked, partial);
    }

    public final void showRadioButton(boolean checked) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.showRadioButton(checked);
    }

    public final void setOnCheckedChangeListener(SelectionBaseView.OnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setOnCheckedChangeListener(listener);
    }

    public final boolean isChecked() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.isChecked();
    }

    public final void setStateIcon(int resId) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setStateIcon(resId);
    }

    public final ImageView getStateView() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        return formItemSelectionDetailedView.getStateView();
    }

    public final void hideState() {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.hideState();
    }

    public final void enabled(boolean enabled) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        FormItemSelectionDetailedView formItemSelectionDetailedView = this.mContent;
        if (formItemSelectionDetailedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionDetailedView = null;
        }
        formItemSelectionDetailedView.setOnClickListener(l);
    }
}
