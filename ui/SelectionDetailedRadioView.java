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

/* compiled from: SelectionDetailedRadioView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J!\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010%J\u0006\u0010\u000e\u001a\u00020#J\u0006\u0010&\u001a\u00020\rJ!\u0010'\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010%J\u0006\u0010\u0011\u001a\u00020#J\u0006\u0010(\u001a\u00020\rJ!\u0010)\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010%J\u0006\u0010\u0013\u001a\u00020#J\u0006\u0010*\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/SelectionDetailedRadioView;", "Lcom/moneyfarm/ui/SelectionBaseView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedRadioViewContent;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "text", "getText", "subtitle", "getSubtitle", "dividerHeaderText", "Landroid/view/View;", "getDividerHeaderText", "()Landroid/view/View;", "dividerTextSubtitle", "getDividerTextSubtitle", "elevate", "", "onViewInflated", "", "setContent", "view", "getContent", "setHeader", "txt", "", "textGravity", "(Ljava/lang/CharSequence;Ljava/lang/Integer;)V", "getHeaderView", "setText", "getTextView", "setSubtitle", "getSubtitleView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class SelectionDetailedRadioView extends SelectionBaseView {
    public static final int $stable = 8;
    private SelectionDetailedRadioViewContent mContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedRadioView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedRadioView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedRadioView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SelectionDetailedRadioView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getHeader() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getHeader();
    }

    public final TextView getText() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getText();
    }

    public final TextView getSubtitle() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getSubtitle();
    }

    public final View getDividerHeaderText() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getDividerHeaderText();
    }

    public final View getDividerTextSubtitle() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getDividerSubtitle();
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedRadioView elevate(boolean elevate) {
        SelectionBaseView elevate2 = super.elevate(elevate);
        Intrinsics.checkNotNull(elevate2, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionDetailedRadioView");
        return (SelectionDetailedRadioView) elevate2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.ui.SelectionBaseView
    public void onViewInflated() {
        super.onViewInflated();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = new SelectionDetailedRadioViewContent(context, null, 0, 6, null);
        this.mContent = selectionDetailedRadioViewContent;
        selectionDetailedRadioViewContent.setId(R.id.selection_detailed_radio_view_content);
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent2 = this.mContent;
        if (selectionDetailedRadioViewContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent2 = null;
        }
        super.setContent(selectionDetailedRadioViewContent2);
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedRadioViewContent getContent() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent != null) {
            return selectionDetailedRadioViewContent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public static /* synthetic */ void setHeader$default(SelectionDetailedRadioView selectionDetailedRadioView, CharSequence charSequence, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeader");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        selectionDetailedRadioView.setHeader(charSequence, num);
    }

    public final void setHeader(CharSequence txt, Integer textGravity) {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        selectionDetailedRadioViewContent.setHeader(txt);
        if (textGravity != null) {
            getHeaderView().setGravity(textGravity.intValue());
        }
    }

    /* renamed from: getHeader, reason: collision with other method in class */
    public final CharSequence m21235getHeader() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.m21238getHeader();
    }

    public final TextView getHeaderView() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getHeaderView();
    }

    public static /* synthetic */ void setText$default(SelectionDetailedRadioView selectionDetailedRadioView, CharSequence charSequence, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setText");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        selectionDetailedRadioView.setText(charSequence, num);
    }

    public final void setText(CharSequence txt, Integer textGravity) {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        selectionDetailedRadioViewContent.setText(txt);
        if (textGravity != null) {
            getTextView().setGravity(textGravity.intValue());
        }
    }

    /* renamed from: getText, reason: collision with other method in class */
    public final CharSequence m21237getText() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.m21240getText();
    }

    public final TextView getTextView() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getTextView();
    }

    public static /* synthetic */ void setSubtitle$default(SelectionDetailedRadioView selectionDetailedRadioView, CharSequence charSequence, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSubtitle");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        selectionDetailedRadioView.setSubtitle(charSequence, num);
    }

    public final void setSubtitle(CharSequence txt, Integer textGravity) {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        selectionDetailedRadioViewContent.setSubtitle(txt);
        if (textGravity != null) {
            getSubtitleView().setGravity(textGravity.intValue());
        }
    }

    /* renamed from: getSubtitle, reason: collision with other method in class */
    public final CharSequence m21236getSubtitle() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.m21239getSubtitle();
    }

    public final TextView getSubtitleView() {
        SelectionDetailedRadioViewContent selectionDetailedRadioViewContent = this.mContent;
        if (selectionDetailedRadioViewContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedRadioViewContent = null;
        }
        return selectionDetailedRadioViewContent.getSubtitleView();
    }
}
