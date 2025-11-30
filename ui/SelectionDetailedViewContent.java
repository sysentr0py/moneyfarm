package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentSelectionViewContentBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.PrivateTextView;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionDetailedViewContent.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020 J\u0006\u0010\"\u001a\u00020\u000fJ\u0010\u0010#\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020 J\u0006\u0010&\u001a\u00020\u000fJ\u001a\u0010'\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020 J\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/SelectionDetailedViewContent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mForceTextDividerHidden", "", "binding", "Lcom/moneyfarm/databinding/UiComponentSelectionViewContentBinding;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "text", "getText", "footer", "getFooter", "dividerHeaderText", "Landroid/view/View;", "getDividerHeaderText", "()Landroid/view/View;", "dividerTextFooter", "getDividerTextFooter", "checkDividersVisibility", "", "setHeader", "txt", "", "sensitive", "getHeaderView", "setText", "setTextIsSelectable", "selectable", "getTextView", "setFooter", "getFooterView", "setForceTextDividerHidden", "hidden", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SelectionDetailedViewContent extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentSelectionViewContentBinding binding;
    private boolean mForceTextDividerHidden;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionDetailedViewContent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentSelectionViewContentBinding inflate = UiComponentSelectionViewContentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.header.setPrivateModeOverride(false);
    }

    public /* synthetic */ SelectionDetailedViewContent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getHeader() {
        PrivateTextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        return header;
    }

    public final TextView getText() {
        TextView text = this.binding.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        return text;
    }

    public final TextView getFooter() {
        PrivateTextView footer = this.binding.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        return footer;
    }

    public final View getDividerHeaderText() {
        View dividerHeaderText = this.binding.dividerHeaderText;
        Intrinsics.checkNotNullExpressionValue(dividerHeaderText, "dividerHeaderText");
        return dividerHeaderText;
    }

    public final View getDividerTextFooter() {
        View dividerTextFooter = this.binding.dividerTextFooter;
        Intrinsics.checkNotNullExpressionValue(dividerTextFooter, "dividerTextFooter");
        return dividerTextFooter;
    }

    private final void checkDividersVisibility() {
        this.binding.dividerHeaderText.setVisibility((!this.mForceTextDividerHidden && this.binding.header.getVisibility() == 0 && (this.binding.text.getVisibility() == 0 || this.binding.footer.getVisibility() == 0)) ? 0 : 8);
        this.binding.dividerTextFooter.setVisibility((this.binding.text.getVisibility() == 0 && this.binding.footer.getVisibility() == 0) ? 0 : 8);
    }

    public static /* synthetic */ void setHeader$default(SelectionDetailedViewContent selectionDetailedViewContent, CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        selectionDetailedViewContent.setHeader(charSequence, z);
    }

    public final void setHeader(CharSequence txt, boolean sensitive) {
        PrivateTextView privateTextView = this.binding.header;
        Intrinsics.checkNotNull(privateTextView);
        ViewExtensionsKt.setIsSensitive(privateTextView, sensitive);
        DSExtensionsKt.setTextAndHideIfEmpty(privateTextView, txt);
        checkDividersVisibility();
    }

    /* renamed from: getHeader, reason: collision with other method in class */
    public final CharSequence m21246getHeader() {
        CharSequence text = this.binding.header.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final TextView getHeaderView() {
        PrivateTextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        return header;
    }

    public final void setText(CharSequence txt) {
        TextView text = this.binding.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        DSExtensionsKt.setTextAndHideIfEmpty(text, txt);
        checkDividersVisibility();
    }

    public final void setTextIsSelectable(boolean selectable) {
        this.binding.text.setTextIsSelectable(selectable);
    }

    /* renamed from: getText, reason: collision with other method in class */
    public final CharSequence m21247getText() {
        CharSequence text = this.binding.text.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final TextView getTextView() {
        TextView text = this.binding.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        return text;
    }

    public static /* synthetic */ void setFooter$default(SelectionDetailedViewContent selectionDetailedViewContent, CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        selectionDetailedViewContent.setFooter(charSequence, z);
    }

    public final void setFooter(CharSequence txt, boolean sensitive) {
        PrivateTextView privateTextView = this.binding.footer;
        Intrinsics.checkNotNull(privateTextView);
        ViewExtensionsKt.setIsSensitive(privateTextView, sensitive);
        DSExtensionsKt.setTextAndHideIfEmpty(privateTextView, txt);
        checkDividersVisibility();
    }

    /* renamed from: getFooter, reason: collision with other method in class */
    public final CharSequence m21245getFooter() {
        CharSequence text = this.binding.footer.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final TextView getFooterView() {
        PrivateTextView footer = this.binding.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        return footer;
    }

    public final void setForceTextDividerHidden(boolean hidden) {
        this.mForceTextDividerHidden = hidden;
    }
}
