package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: OrderHistoryUIModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010D\u001a\u0004\u0018\u00010\u0015HÆ\u0003JÊ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u0002022\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020\bHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0014\u0010\n\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b,\u0010\u001eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b-\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b.\u0010\u001eR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u000202X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006L"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryUIModel;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$SearchItem;", "id", "", "instrumentId", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "iconRes", "", "iconUrl", "iconPlaceholderRes", "header", "text", "footer", "valueLabel", "footerLabel", "ctaLabel", "iconSize", "valueColor", "footerColor", "ctaStyle", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/ds/components/models/LinkStyle;)V", "getId", "()Ljava/lang/String;", "getInstrumentId", "getDate", "()Ljava/util/Date;", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconUrl", "getIconPlaceholderRes", "()I", "getHeader", "getText", "setText", "(Ljava/lang/String;)V", "getFooter", "setFooter", "getValueLabel", "getFooterLabel", "getCtaLabel", "getIconSize", "getValueColor", "getFooterColor", "getCtaStyle", "()Lcom/moneyfarm/ds/components/models/LinkStyle;", "promoTag", "", "getPromoTag", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/ds/components/models/LinkStyle;)Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryUIModel;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class OrderHistoryUIModel implements OrderHistoryAdapter.BaseSearch.SearchItem {
    public static final int $stable = 8;
    private final String ctaLabel;
    private final LinkStyle ctaStyle;
    private final Date date;
    private String footer;
    private final Integer footerColor;
    private final String footerLabel;
    private final String header;
    private final int iconPlaceholderRes;
    private final Integer iconRes;
    private final Integer iconSize;
    private final String iconUrl;
    private final String id;
    private final String instrumentId;
    private final boolean promoTag;
    private String text;
    private final Integer valueColor;
    private final String valueLabel;

    public static /* synthetic */ OrderHistoryUIModel copy$default(OrderHistoryUIModel orderHistoryUIModel, String str, String str2, Date date, Integer num, String str3, int i, String str4, String str5, String str6, String str7, String str8, String str9, Integer num2, Integer num3, Integer num4, LinkStyle linkStyle, int i2, Object obj) {
        String str10 = (i2 & 1) != 0 ? orderHistoryUIModel.id : str;
        return orderHistoryUIModel.copy(str10, (i2 & 2) != 0 ? orderHistoryUIModel.instrumentId : str2, (i2 & 4) != 0 ? orderHistoryUIModel.date : date, (i2 & 8) != 0 ? orderHistoryUIModel.iconRes : num, (i2 & 16) != 0 ? orderHistoryUIModel.iconUrl : str3, (i2 & 32) != 0 ? orderHistoryUIModel.iconPlaceholderRes : i, (i2 & 64) != 0 ? orderHistoryUIModel.header : str4, (i2 & 128) != 0 ? orderHistoryUIModel.text : str5, (i2 & 256) != 0 ? orderHistoryUIModel.footer : str6, (i2 & 512) != 0 ? orderHistoryUIModel.valueLabel : str7, (i2 & 1024) != 0 ? orderHistoryUIModel.footerLabel : str8, (i2 & 2048) != 0 ? orderHistoryUIModel.ctaLabel : str9, (i2 & 4096) != 0 ? orderHistoryUIModel.iconSize : num2, (i2 & 8192) != 0 ? orderHistoryUIModel.valueColor : num3, (i2 & 16384) != 0 ? orderHistoryUIModel.footerColor : num4, (i2 & 32768) != 0 ? orderHistoryUIModel.ctaStyle : linkStyle);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getValueLabel() {
        return this.valueLabel;
    }

    /* renamed from: component11, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    /* renamed from: component13, reason: from getter */
    public final Integer getIconSize() {
        return this.iconSize;
    }

    /* renamed from: component14, reason: from getter */
    public final Integer getValueColor() {
        return this.valueColor;
    }

    /* renamed from: component15, reason: from getter */
    public final Integer getFooterColor() {
        return this.footerColor;
    }

    /* renamed from: component16, reason: from getter */
    public final LinkStyle getCtaStyle() {
        return this.ctaStyle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component6, reason: from getter */
    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    /* renamed from: component7, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: component8, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component9, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    public final OrderHistoryUIModel copy(String id, String instrumentId, Date date, Integer iconRes, String iconUrl, int iconPlaceholderRes, String header, String text, String footer, String valueLabel, String footerLabel, String ctaLabel, Integer iconSize, Integer valueColor, Integer footerColor, LinkStyle ctaStyle) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new OrderHistoryUIModel(id, instrumentId, date, iconRes, iconUrl, iconPlaceholderRes, header, text, footer, valueLabel, footerLabel, ctaLabel, iconSize, valueColor, footerColor, ctaStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderHistoryUIModel)) {
            return false;
        }
        OrderHistoryUIModel orderHistoryUIModel = (OrderHistoryUIModel) other;
        return Intrinsics.areEqual(this.id, orderHistoryUIModel.id) && Intrinsics.areEqual(this.instrumentId, orderHistoryUIModel.instrumentId) && Intrinsics.areEqual(this.date, orderHistoryUIModel.date) && Intrinsics.areEqual(this.iconRes, orderHistoryUIModel.iconRes) && Intrinsics.areEqual(this.iconUrl, orderHistoryUIModel.iconUrl) && this.iconPlaceholderRes == orderHistoryUIModel.iconPlaceholderRes && Intrinsics.areEqual(this.header, orderHistoryUIModel.header) && Intrinsics.areEqual(this.text, orderHistoryUIModel.text) && Intrinsics.areEqual(this.footer, orderHistoryUIModel.footer) && Intrinsics.areEqual(this.valueLabel, orderHistoryUIModel.valueLabel) && Intrinsics.areEqual(this.footerLabel, orderHistoryUIModel.footerLabel) && Intrinsics.areEqual(this.ctaLabel, orderHistoryUIModel.ctaLabel) && Intrinsics.areEqual(this.iconSize, orderHistoryUIModel.iconSize) && Intrinsics.areEqual(this.valueColor, orderHistoryUIModel.valueColor) && Intrinsics.areEqual(this.footerColor, orderHistoryUIModel.footerColor) && this.ctaStyle == orderHistoryUIModel.ctaStyle;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.instrumentId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.date;
        int hashCode3 = (hashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Integer num = this.iconRes;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.iconUrl;
        int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.iconPlaceholderRes)) * 31;
        String str3 = this.header;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.footer;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.valueLabel;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.footerLabel;
        int hashCode10 = (hashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ctaLabel;
        int hashCode11 = (hashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.iconSize;
        int hashCode12 = (hashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.valueColor;
        int hashCode13 = (hashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.footerColor;
        int hashCode14 = (hashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        LinkStyle linkStyle = this.ctaStyle;
        return hashCode14 + (linkStyle != null ? linkStyle.hashCode() : 0);
    }

    public String toString() {
        return "OrderHistoryUIModel(id=" + this.id + ", instrumentId=" + this.instrumentId + ", date=" + this.date + ", iconRes=" + this.iconRes + ", iconUrl=" + this.iconUrl + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ", header=" + this.header + ", text=" + this.text + ", footer=" + this.footer + ", valueLabel=" + this.valueLabel + ", footerLabel=" + this.footerLabel + ", ctaLabel=" + this.ctaLabel + ", iconSize=" + this.iconSize + ", valueColor=" + this.valueColor + ", footerColor=" + this.footerColor + ", ctaStyle=" + this.ctaStyle + ")";
    }

    public OrderHistoryUIModel(String id, String str, Date date, Integer num, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, Integer num2, Integer num3, Integer num4, LinkStyle linkStyle) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.instrumentId = str;
        this.date = date;
        this.iconRes = num;
        this.iconUrl = str2;
        this.iconPlaceholderRes = i;
        this.header = str3;
        this.text = str4;
        this.footer = str5;
        this.valueLabel = str6;
        this.footerLabel = str7;
        this.ctaLabel = str8;
        this.iconSize = num2;
        this.valueColor = num3;
        this.footerColor = num4;
        this.ctaStyle = linkStyle;
    }

    public /* synthetic */ OrderHistoryUIModel(String str, String str2, Date date, Integer num, String str3, int i, String str4, String str5, String str6, String str7, String str8, String str9, Integer num2, Integer num3, Integer num4, LinkStyle linkStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, date, num, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : str4, str5, str6, str7, str8, str9, num2, num3, num4, linkStyle);
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final Date getDate() {
        return this.date;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public Integer getIconRes() {
        return this.iconRes;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getIconUrl() {
        return this.iconUrl;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getHeader() {
        return this.header;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getFooter() {
        return this.footer;
    }

    public void setFooter(String str) {
        this.footer = str;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getValueLabel() {
        return this.valueLabel;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getFooterLabel() {
        return this.footerLabel;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public String getCtaLabel() {
        return this.ctaLabel;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public Integer getIconSize() {
        return this.iconSize;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public Integer getValueColor() {
        return this.valueColor;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public Integer getFooterColor() {
        return this.footerColor;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public LinkStyle getCtaStyle() {
        return this.ctaStyle;
    }

    @Override // com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch.SearchItem
    public boolean getPromoTag() {
        return this.promoTag;
    }
}
