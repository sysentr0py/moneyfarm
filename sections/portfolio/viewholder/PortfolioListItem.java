package com.moneyfarm.sections.portfolio.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioHoldingsViewHolder.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u007f\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fHÆ\u0001J\u0013\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\bHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 ¨\u00063"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;", "", "title", "", "subtitle", "value", "valueFooter", "valueFooterColor", "", "iconUrl", "onClick", "Lkotlin/Function0;", "", "iconPlaceholderRes", "sensitiveValue", "", "sensitiveFooter", "showChevron", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;IZZZ)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getValue", "getValueFooter", "getValueFooterColor", "()I", "getIconUrl", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getIconPlaceholderRes", "getSensitiveValue", "()Z", "getSensitiveFooter", "getShowChevron", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioListItem {
    public static final int $stable = 0;
    private final int iconPlaceholderRes;
    private final String iconUrl;
    private final Function0<Unit> onClick;
    private final boolean sensitiveFooter;
    private final boolean sensitiveValue;
    private final boolean showChevron;
    private final String subtitle;
    private final String title;
    private final String value;
    private final String valueFooter;
    private final int valueFooterColor;

    public static /* synthetic */ PortfolioListItem copy$default(PortfolioListItem portfolioListItem, String str, String str2, String str3, String str4, int i, String str5, Function0 function0, int i2, boolean z, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = portfolioListItem.title;
        }
        if ((i3 & 2) != 0) {
            str2 = portfolioListItem.subtitle;
        }
        if ((i3 & 4) != 0) {
            str3 = portfolioListItem.value;
        }
        if ((i3 & 8) != 0) {
            str4 = portfolioListItem.valueFooter;
        }
        if ((i3 & 16) != 0) {
            i = portfolioListItem.valueFooterColor;
        }
        if ((i3 & 32) != 0) {
            str5 = portfolioListItem.iconUrl;
        }
        if ((i3 & 64) != 0) {
            function0 = portfolioListItem.onClick;
        }
        if ((i3 & 128) != 0) {
            i2 = portfolioListItem.iconPlaceholderRes;
        }
        if ((i3 & 256) != 0) {
            z = portfolioListItem.sensitiveValue;
        }
        if ((i3 & 512) != 0) {
            z2 = portfolioListItem.sensitiveFooter;
        }
        if ((i3 & 1024) != 0) {
            z3 = portfolioListItem.showChevron;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        int i4 = i2;
        boolean z6 = z;
        String str6 = str5;
        Function0 function02 = function0;
        int i5 = i;
        String str7 = str3;
        return portfolioListItem.copy(str, str2, str7, str4, i5, str6, function02, i4, z6, z4, z5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getSensitiveFooter() {
        return this.sensitiveFooter;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getShowChevron() {
        return this.showChevron;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component4, reason: from getter */
    public final String getValueFooter() {
        return this.valueFooter;
    }

    /* renamed from: component5, reason: from getter */
    public final int getValueFooterColor() {
        return this.valueFooterColor;
    }

    /* renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Function0<Unit> component7() {
        return this.onClick;
    }

    /* renamed from: component8, reason: from getter */
    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getSensitiveValue() {
        return this.sensitiveValue;
    }

    public final PortfolioListItem copy(String title, String subtitle, String value, String valueFooter, int valueFooterColor, String iconUrl, Function0<Unit> onClick, int iconPlaceholderRes, boolean sensitiveValue, boolean sensitiveFooter, boolean showChevron) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueFooter, "valueFooter");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new PortfolioListItem(title, subtitle, value, valueFooter, valueFooterColor, iconUrl, onClick, iconPlaceholderRes, sensitiveValue, sensitiveFooter, showChevron);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioListItem)) {
            return false;
        }
        PortfolioListItem portfolioListItem = (PortfolioListItem) other;
        return Intrinsics.areEqual(this.title, portfolioListItem.title) && Intrinsics.areEqual(this.subtitle, portfolioListItem.subtitle) && Intrinsics.areEqual(this.value, portfolioListItem.value) && Intrinsics.areEqual(this.valueFooter, portfolioListItem.valueFooter) && this.valueFooterColor == portfolioListItem.valueFooterColor && Intrinsics.areEqual(this.iconUrl, portfolioListItem.iconUrl) && Intrinsics.areEqual(this.onClick, portfolioListItem.onClick) && this.iconPlaceholderRes == portfolioListItem.iconPlaceholderRes && this.sensitiveValue == portfolioListItem.sensitiveValue && this.sensitiveFooter == portfolioListItem.sensitiveFooter && this.showChevron == portfolioListItem.showChevron;
    }

    public int hashCode() {
        int hashCode = ((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.value.hashCode()) * 31) + this.valueFooter.hashCode()) * 31) + Integer.hashCode(this.valueFooterColor)) * 31;
        String str = this.iconUrl;
        return ((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onClick.hashCode()) * 31) + Integer.hashCode(this.iconPlaceholderRes)) * 31) + Boolean.hashCode(this.sensitiveValue)) * 31) + Boolean.hashCode(this.sensitiveFooter)) * 31) + Boolean.hashCode(this.showChevron);
    }

    public String toString() {
        return "PortfolioListItem(title=" + this.title + ", subtitle=" + this.subtitle + ", value=" + this.value + ", valueFooter=" + this.valueFooter + ", valueFooterColor=" + this.valueFooterColor + ", iconUrl=" + this.iconUrl + ", onClick=" + this.onClick + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ", sensitiveValue=" + this.sensitiveValue + ", sensitiveFooter=" + this.sensitiveFooter + ", showChevron=" + this.showChevron + ")";
    }

    public PortfolioListItem(String title, String subtitle, String value, String valueFooter, int i, String str, Function0<Unit> onClick, int i2, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueFooter, "valueFooter");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.title = title;
        this.subtitle = subtitle;
        this.value = value;
        this.valueFooter = valueFooter;
        this.valueFooterColor = i;
        this.iconUrl = str;
        this.onClick = onClick;
        this.iconPlaceholderRes = i2;
        this.sensitiveValue = z;
        this.sensitiveFooter = z2;
        this.showChevron = z3;
    }

    public /* synthetic */ PortfolioListItem(String str, String str2, String str3, String str4, int i, String str5, Function0 function0, int i2, boolean z, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, str5, function0, i2, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? false : z2, (i3 & 1024) != 0 ? false : z3);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getValueFooter() {
        return this.valueFooter;
    }

    public final int getValueFooterColor() {
        return this.valueFooterColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    public final boolean getSensitiveValue() {
        return this.sensitiveValue;
    }

    public final boolean getSensitiveFooter() {
        return this.sensitiveFooter;
    }

    public final boolean getShowChevron() {
        return this.showChevron;
    }
}
