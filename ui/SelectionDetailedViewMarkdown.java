package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionDetailedViewMarkdown.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010 \u001a\u00020\u0018J\u0006\u0010!\u001a\u00020\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/ui/SelectionDetailedViewMarkdown;", "Lcom/moneyfarm/ui/SelectionBaseView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedViewContentMarkdown;", "elevate", "", "onViewInflated", "", "setContent", "view", "Landroid/view/View;", "getContent", "setHeader", "txt", "", "getHeader", "getHeaderView", "Landroid/widget/TextView;", "setMarkdown", "getMarkdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "setFooter", "getFooter", "getFooterView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class SelectionDetailedViewMarkdown extends SelectionBaseView {
    public static final int $stable = 8;
    private SelectionDetailedViewContentMarkdown mContent;

    @Override // com.moneyfarm.ui.SelectionBaseView
    public void setContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewMarkdown(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedViewMarkdown elevate(boolean elevate) {
        SelectionBaseView elevate2 = super.elevate(elevate);
        Intrinsics.checkNotNull(elevate2, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionDetailedViewMarkdown");
        return (SelectionDetailedViewMarkdown) elevate2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.ui.SelectionBaseView
    public void onViewInflated() {
        super.onViewInflated();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = new SelectionDetailedViewContentMarkdown(context);
        this.mContent = selectionDetailedViewContentMarkdown;
        selectionDetailedViewContentMarkdown.setId(R.id.selection_detailed_view_content);
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown2 = this.mContent;
        if (selectionDetailedViewContentMarkdown2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown2 = null;
        }
        super.setContent(selectionDetailedViewContentMarkdown2);
    }

    @Override // com.moneyfarm.ui.SelectionBaseView
    public SelectionDetailedViewContentMarkdown getContent() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown != null) {
            return selectionDetailedViewContentMarkdown;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContent");
        return null;
    }

    public final void setHeader(CharSequence txt) {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        selectionDetailedViewContentMarkdown.setHeader(txt);
    }

    public final CharSequence getHeader() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        return selectionDetailedViewContentMarkdown.getHeader();
    }

    public final TextView getHeaderView() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        return selectionDetailedViewContentMarkdown.getHeaderView();
    }

    public final void setMarkdown(CharSequence txt) {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        selectionDetailedViewContentMarkdown.setMarkdown(txt);
    }

    public final MarkdownView getMarkdownView() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        return selectionDetailedViewContentMarkdown.getMarkdownView();
    }

    public final void setFooter(CharSequence txt) {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        selectionDetailedViewContentMarkdown.setFooter(txt);
    }

    public final CharSequence getFooter() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        return selectionDetailedViewContentMarkdown.getFooter();
    }

    public final TextView getFooterView() {
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = this.mContent;
        if (selectionDetailedViewContentMarkdown == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContent");
            selectionDetailedViewContentMarkdown = null;
        }
        return selectionDetailedViewContentMarkdown.getFooterView();
    }
}
