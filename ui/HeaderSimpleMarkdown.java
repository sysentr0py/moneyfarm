package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentHeaderCommonTextMarkdownBinding;
import com.moneyfarm.databinding.UiComponentHeaderMarkdownBinding;
import com.moneyfarm.ds.components.MarkdownView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeaderSimpleMarkdown.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/HeaderSimpleMarkdown;", "Lcom/moneyfarm/ui/HeaderBaseMarkdown;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindingHeaderSimple", "Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextMarkdownBinding;", "getBindingHeaderSimple", "()Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextMarkdownBinding;", "setBindingHeaderSimple", "(Lcom/moneyfarm/databinding/UiComponentHeaderCommonTextMarkdownBinding;)V", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "subtitleView", "getSubtitleView", "markdownView", "Lcom/moneyfarm/ds/components/MarkdownView;", "getMarkdownView", "()Lcom/moneyfarm/ds/components/MarkdownView;", "inflateView", "", "checkDividersVisibility", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class HeaderSimpleMarkdown extends HeaderBaseMarkdown {
    public static final int $stable = 8;
    protected UiComponentHeaderCommonTextMarkdownBinding bindingHeaderSimple;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSimpleMarkdown(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSimpleMarkdown(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderSimpleMarkdown(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateView();
    }

    public /* synthetic */ HeaderSimpleMarkdown(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final UiComponentHeaderCommonTextMarkdownBinding getBindingHeaderSimple() {
        UiComponentHeaderCommonTextMarkdownBinding uiComponentHeaderCommonTextMarkdownBinding = this.bindingHeaderSimple;
        if (uiComponentHeaderCommonTextMarkdownBinding != null) {
            return uiComponentHeaderCommonTextMarkdownBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bindingHeaderSimple");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setBindingHeaderSimple(UiComponentHeaderCommonTextMarkdownBinding uiComponentHeaderCommonTextMarkdownBinding) {
        Intrinsics.checkNotNullParameter(uiComponentHeaderCommonTextMarkdownBinding, "<set-?>");
        this.bindingHeaderSimple = uiComponentHeaderCommonTextMarkdownBinding;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getTitleView() {
        TextView title = getBindingHeaderSimple().title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        return title;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public TextView getSubtitleView() {
        TextView subtitle = getBindingHeaderSimple().subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        return subtitle;
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public MarkdownView getMarkdownView() {
        MarkdownView markdown = getBindingHeaderSimple().markdown;
        Intrinsics.checkNotNullExpressionValue(markdown, "markdown");
        return markdown;
    }

    protected void inflateView() {
        UiComponentHeaderCommonTextMarkdownBinding bind = UiComponentHeaderCommonTextMarkdownBinding.bind(UiComponentHeaderMarkdownBinding.inflate(LayoutInflater.from(getContext()), this, true).getRoot());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        setBindingHeaderSimple(bind);
    }

    @Override // com.moneyfarm.ui.HeaderBaseMarkdown
    public void checkDividersVisibility() {
        getBindingHeaderSimple().titleDivider.setVisibility((getBindingHeaderSimple().title.getVisibility() == 0 && (getBindingHeaderSimple().subtitle.getVisibility() == 0 || getBindingHeaderSimple().markdown.getVisibility() == 0)) ? 0 : 8);
        getBindingHeaderSimple().captionDivider.setVisibility((getBindingHeaderSimple().subtitle.getVisibility() == 0 && getBindingHeaderSimple().markdown.getVisibility() == 0) ? 0 : 8);
    }
}
