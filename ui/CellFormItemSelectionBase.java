package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellFormItemSelectionBase.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0014J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/CellFormItemSelectionBase;", "Lcom/moneyfarm/ui/CellFormItem;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/FormItemSelectionBaseView;", "onViewInflated", "", "getContent", "setIcon", "resId", "showChevron", "showCheckbox", "checked", "", "setStateIcon", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemSelectionBase extends CellFormItem {
    public static final int $stable = 8;
    private FormItemSelectionBaseView mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionBase(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellFormItemSelectionBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CellFormItemSelectionBase(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    protected void onViewInflated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FormItemSelectionBaseView formItemSelectionBaseView = new FormItemSelectionBaseView(context, null, 0, 6, null);
        this.mContent = formItemSelectionBaseView;
        setContent(formItemSelectionBaseView);
    }

    @Override // com.moneyfarm.ui.CellFormItem
    public FormItemSelectionBaseView getContent() {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView != null) {
            return formItemSelectionBaseView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setIcon(int resId) {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.setIcon(resId);
    }

    public final void showChevron() {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.showChevron();
    }

    public final void showCheckbox(boolean checked) {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.showCheckbox(checked);
    }

    public final void setStateIcon(int resId) {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.setStateIcon(resId);
    }

    public final void hideState() {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.hideState();
    }

    public final void enabled(boolean enabled) {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        FormItemSelectionBaseView formItemSelectionBaseView = this.mContent;
        if (formItemSelectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            formItemSelectionBaseView = null;
        }
        formItemSelectionBaseView.setOnClickListener(l);
    }
}
