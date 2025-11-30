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

/* compiled from: FormItemSelectionBaseView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0017J\u0012\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/FormItemSelectionBaseView;", "Lcom/moneyfarm/ui/FormItemView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionBaseView;", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "setIcon", "resId", "showChevron", "showCheckbox", "checked", "", "setStateIcon", "hideState", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FormItemSelectionBaseView extends FormItemView {
    public static final int $stable = 8;
    private SelectionBaseView mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionBaseView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionBaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormItemSelectionBaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FormItemSelectionBaseView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.moneyfarm.ui.FormItemView
    protected void onViewInflated() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionBaseView selectionBaseView = new SelectionBaseView(context, null, 0, 6, null);
        this.mContent = selectionBaseView;
        super.setContent(selectionBaseView);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        selectionBaseView.setContent(view);
    }

    @Override // com.moneyfarm.ui.FormItemView
    public SelectionBaseView getContent() {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView != null) {
            return selectionBaseView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setIcon(int resId) {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        SelectionBaseView.setIcon$default(selectionBaseView, resId, null, 2, null);
    }

    public final void showChevron() {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        SelectionBaseView.showChevron$default(selectionBaseView, false, 1, null);
    }

    public final void showCheckbox(boolean checked) {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        SelectionBaseView.showCheckbox$default(selectionBaseView, checked, false, 2, null);
    }

    public final void setStateIcon(int resId) {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        selectionBaseView.setStateIcon(resId);
    }

    public final void hideState() {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        selectionBaseView.hideState();
    }

    public final void enabled(boolean enabled) {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        selectionBaseView.enabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        SelectionBaseView selectionBaseView = this.mContent;
        if (selectionBaseView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionBaseView = null;
        }
        selectionBaseView.setOnClickListener(l);
    }
}
