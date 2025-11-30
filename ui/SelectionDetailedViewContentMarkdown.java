package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentSelectionViewContentMarkdownBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionDetailedViewContentMarkdown.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0017J\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\rR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/SelectionDetailedViewContentMarkdown;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mForceTextDividerHidden", "", "binding", "Lcom/moneyfarm/databinding/UiComponentSelectionViewContentMarkdownBinding;", "checkDividersVisibility", "", "setHeader", "txt", "", "getHeader", "getHeaderView", "Landroid/widget/TextView;", "setMarkdown", "getMarkdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "setFooter", "getFooter", "getFooterView", "setForceTextDividerHidden", "hidden", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SelectionDetailedViewContentMarkdown extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentSelectionViewContentMarkdownBinding binding;
    private boolean mForceTextDividerHidden;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContentMarkdown(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSelectionViewContentMarkdownBinding inflate = UiComponentSelectionViewContentMarkdownBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContentMarkdown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSelectionViewContentMarkdownBinding inflate = UiComponentSelectionViewContentMarkdownBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContentMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSelectionViewContentMarkdownBinding inflate = UiComponentSelectionViewContentMarkdownBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    private final void checkDividersVisibility() {
        this.binding.dividerHeaderText.setVisibility((!this.mForceTextDividerHidden && this.binding.header.getVisibility() == 0 && (this.binding.markdown.getVisibility() == 0 || this.binding.footer.getVisibility() == 0)) ? 0 : 8);
        this.binding.dividerTextFooter.setVisibility((this.binding.markdown.getVisibility() == 0 && this.binding.footer.getVisibility() == 0) ? 0 : 8);
    }

    public final void setHeader(CharSequence txt) {
        TextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        DSExtensionsKt.setTextAndHideIfEmpty(header, txt);
        checkDividersVisibility();
    }

    public final CharSequence getHeader() {
        CharSequence text = this.binding.header.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final TextView getHeaderView() {
        TextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        return header;
    }

    public final void setMarkdown(CharSequence txt) {
        MarkdownView markdown = this.binding.markdown;
        Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
        DSExtensionsKt.setTextAndHideIfEmpty(markdown, txt);
        checkDividersVisibility();
    }

    public final MarkdownView getMarkdownView() {
        MarkdownView markdown = this.binding.markdown;
        Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
        return markdown;
    }

    public final void setFooter(CharSequence txt) {
        TextView footer = this.binding.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        DSExtensionsKt.setTextAndHideIfEmpty(footer, txt);
        checkDividersVisibility();
    }

    public final CharSequence getFooter() {
        CharSequence text = this.binding.footer.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final TextView getFooterView() {
        TextView footer = this.binding.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        return footer;
    }

    public final void setForceTextDividerHidden(boolean hidden) {
        this.mForceTextDividerHidden = hidden;
    }
}
