package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.databinding.UiComponentPageBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.dashboard.shared.viewholders.DashboardViewHolderExtensionsKt;
import defpackage.isNotAttached;
import io.sentry.Session;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PageView.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0017\u001a\u00020\r2\b\b\u0001\u0010\u0018\u001a\u00020\u0007J\u0018\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u0007J\u001f\u0010\u001f\u001a\u00020\r2\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!\"\u00020\"¢\u0006\u0002\u0010#J\u0014\u0010\u001f\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0$J\u0010\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010'J\u0012\u0010(\u001a\u00020\u00072\b\b\u0001\u0010)\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/PageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPageBinding;", "setStyle", "", "style", "Lcom/moneyfarm/ui/PageView$Style;", "setTitle", "title", "", "setMarkdown", "markdown", "setCaption", "text", "setCaptionSideImage", "resId", "setCta", "label", "onClick", "Landroid/view/View$OnClickListener;", "setIllustration", "illustrationRes", "setTags", "tags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "([Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;)V", "", "setOverlayView", "view", "Landroid/view/View;", "getColor", "colorRes", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PageView extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPageBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPageBinding inflate = UiComponentPageBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setStyle(Style.PRIMARY);
    }

    public /* synthetic */ PageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PageView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/ui/PageView$Style;", "", "textColor", "", "ctaTextColor", "backgroundColor", "<init>", "(Ljava/lang/String;IIII)V", "getTextColor", "()I", "getCtaTextColor", "getBackgroundColor", "PRIMARY", "SECONDARY", "TERTIARY", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style PRIMARY = new Style("PRIMARY", 0, R.color.TextLabelRegular, R.color.TextLabelRegular, android.R.color.transparent);
        public static final Style SECONDARY = new Style("SECONDARY", 1, R.color.TextLabelRegular, R.color.TextLabelRegular, R.color.SpaceSecondaryRegular);
        public static final Style TERTIARY = new Style("TERTIARY", 2, R.color.TextLabelRegular, R.color.TextLabelRegular, R.color.SpaceTertiaryRegular);
        private final int backgroundColor;
        private final int ctaTextColor;
        private final int textColor;

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{PRIMARY, SECONDARY, TERTIARY};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        private Style(String str, int i, int i2, int i3, int i4) {
            this.textColor = i2;
            this.ctaTextColor = i3;
            this.backgroundColor = i4;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getCtaTextColor() {
            return this.ctaTextColor;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.binding.pageContent.setBackgroundColor(getColor(style.getBackgroundColor()));
        this.binding.pageTitle.setTextColor(getColor(style.getTextColor()));
        MarkdownView.setTextColorRes$default(this.binding.pageMarkdown, Integer.valueOf(style.getTextColor()), null, 2, null);
        this.binding.pageLinkCta.setTextColor(getColor(style.getCtaTextColor()));
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.binding.pageTitle.setText(title);
    }

    public final void setMarkdown(CharSequence markdown) {
        MarkdownView pageMarkdown = this.binding.pageMarkdown;
        Intrinsics.checkNotNullExpressionValue(pageMarkdown, "pageMarkdown");
        DSExtensionsKt.setTextAndHideIfEmpty(pageMarkdown, markdown);
    }

    public final void setCaption(CharSequence text) {
        TextView pageCaption = this.binding.pageCaption;
        Intrinsics.checkNotNullExpressionValue(pageCaption, "pageCaption");
        DSExtensionsKt.setTextAndHideIfEmpty(pageCaption, text);
    }

    public final void setCaptionSideImage(int resId) {
        ImageView pageCaptionSideImage = this.binding.pageCaptionSideImage;
        Intrinsics.checkNotNullExpressionValue(pageCaptionSideImage, "pageCaptionSideImage");
        isNotAttached.setImageResourceAndHideIfEmpty(pageCaptionSideImage, resId);
    }

    public final void setCta(CharSequence label, View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.binding.pageLinkCta.setStyle(LinkStyle.Normal);
        this.binding.pageLinkCta.setOnClickListener(onClick);
        LinkSimple pageLinkCta = this.binding.pageLinkCta;
        Intrinsics.checkNotNullExpressionValue(pageLinkCta, "pageLinkCta");
        DSExtensionsKt.setTextAndHideIfEmpty(pageLinkCta, label);
    }

    public final void setIllustration(int illustrationRes) {
        ImageView pageIllustration = this.binding.pageIllustration;
        Intrinsics.checkNotNullExpressionValue(pageIllustration, "pageIllustration");
        isNotAttached.setImageResourceAndHideIfEmpty(pageIllustration, illustrationRes);
    }

    public final void setTags(UiModelTag... tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        ChipGroup chipGroup = this.binding.pageTags;
        chipGroup.removeAllViews();
        Intrinsics.checkNotNull(chipGroup);
        for (UiModelTag uiModelTag : tags) {
            DashboardViewHolderExtensionsKt.addTag(chipGroup, uiModelTag);
        }
    }

    public final void setTags(List<UiModelTag> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        ChipGroup chipGroup = this.binding.pageTags;
        chipGroup.removeAllViews();
        Intrinsics.checkNotNull(chipGroup);
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            DashboardViewHolderExtensionsKt.addTag(chipGroup, (UiModelTag) it.next());
        }
    }

    public final void setOverlayView(View view) {
        this.binding.pageOverlayContainer.removeAllViews();
        this.binding.pageOverlayContainer.addView(view);
        View pageGuideline = this.binding.pageGuideline;
        Intrinsics.checkNotNullExpressionValue(pageGuideline, "pageGuideline");
        pageGuideline.setVisibility(this.binding.pageOverlayContainer.getChildCount() > 0 ? 0 : 8);
    }

    private final int getColor(int colorRes) {
        return ContextCompat.getColor(getContext(), colorRes);
    }
}
