package com.moneyfarm.sections.instrument.composable;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.sections.instrument.model.OrderItemStyle;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderItemUIModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "", "TicketInfo", "ItemInfo", "InfoContent", "Divider", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$Divider;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$ItemInfo;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$TicketInfo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface OrderItemUIModel {

    /* compiled from: OrderItemUIModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$TicketInfo;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "titleHeader", "", "subTitleHeader", "iconUrl", "iconPlaceholderRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getTitleHeader", "()Ljava/lang/String;", "getSubTitleHeader", "getIconUrl", "getIconPlaceholderRes", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TicketInfo implements OrderItemUIModel {
        public static final int $stable = 0;
        private final int iconPlaceholderRes;
        private final String iconUrl;
        private final String subTitleHeader;
        private final String titleHeader;

        public static /* synthetic */ TicketInfo copy$default(TicketInfo ticketInfo, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = ticketInfo.titleHeader;
            }
            if ((i2 & 2) != 0) {
                str2 = ticketInfo.subTitleHeader;
            }
            if ((i2 & 4) != 0) {
                str3 = ticketInfo.iconUrl;
            }
            if ((i2 & 8) != 0) {
                i = ticketInfo.iconPlaceholderRes;
            }
            return ticketInfo.copy(str, str2, str3, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitleHeader() {
            return this.titleHeader;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubTitleHeader() {
            return this.subTitleHeader;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final int getIconPlaceholderRes() {
            return this.iconPlaceholderRes;
        }

        public final TicketInfo copy(String titleHeader, String subTitleHeader, String iconUrl, int iconPlaceholderRes) {
            Intrinsics.checkNotNullParameter(titleHeader, "titleHeader");
            return new TicketInfo(titleHeader, subTitleHeader, iconUrl, iconPlaceholderRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketInfo)) {
                return false;
            }
            TicketInfo ticketInfo = (TicketInfo) other;
            return Intrinsics.areEqual(this.titleHeader, ticketInfo.titleHeader) && Intrinsics.areEqual(this.subTitleHeader, ticketInfo.subTitleHeader) && Intrinsics.areEqual(this.iconUrl, ticketInfo.iconUrl) && this.iconPlaceholderRes == ticketInfo.iconPlaceholderRes;
        }

        public int hashCode() {
            int hashCode = this.titleHeader.hashCode() * 31;
            String str = this.subTitleHeader;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.iconUrl;
            return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.iconPlaceholderRes);
        }

        public String toString() {
            return "TicketInfo(titleHeader=" + this.titleHeader + ", subTitleHeader=" + this.subTitleHeader + ", iconUrl=" + this.iconUrl + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ")";
        }

        public TicketInfo(String titleHeader, String str, String str2, int i) {
            Intrinsics.checkNotNullParameter(titleHeader, "titleHeader");
            this.titleHeader = titleHeader;
            this.subTitleHeader = str;
            this.iconUrl = str2;
            this.iconPlaceholderRes = i;
        }

        public /* synthetic */ TicketInfo(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, i);
        }

        public final int getIconPlaceholderRes() {
            return this.iconPlaceholderRes;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final String getSubTitleHeader() {
            return this.subTitleHeader;
        }

        public final String getTitleHeader() {
            return this.titleHeader;
        }
    }

    /* compiled from: OrderItemUIModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JP\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$ItemInfo;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "description", "", "info", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", "value", "valuePortfolioBased", "valueColor", "", "style", "Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;)V", "getDescription", "()Ljava/lang/String;", "getInfo", "()Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", "getValue", "getValuePortfolioBased", "getValueColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStyle", "()Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/moneyfarm/sections/instrument/model/OrderItemStyle;)Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$ItemInfo;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ItemInfo implements OrderItemUIModel {
        public static final int $stable = 8;
        private final String description;
        private final InfoContent info;
        private final OrderItemStyle style;
        private final String value;
        private final Integer valueColor;
        private final String valuePortfolioBased;

        public static /* synthetic */ ItemInfo copy$default(ItemInfo itemInfo, String str, InfoContent infoContent, String str2, String str3, Integer num, OrderItemStyle orderItemStyle, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itemInfo.description;
            }
            if ((i & 2) != 0) {
                infoContent = itemInfo.info;
            }
            if ((i & 4) != 0) {
                str2 = itemInfo.value;
            }
            if ((i & 8) != 0) {
                str3 = itemInfo.valuePortfolioBased;
            }
            if ((i & 16) != 0) {
                num = itemInfo.valueColor;
            }
            if ((i & 32) != 0) {
                orderItemStyle = itemInfo.style;
            }
            Integer num2 = num;
            OrderItemStyle orderItemStyle2 = orderItemStyle;
            return itemInfo.copy(str, infoContent, str2, str3, num2, orderItemStyle2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component2, reason: from getter */
        public final InfoContent getInfo() {
            return this.info;
        }

        /* renamed from: component3, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component4, reason: from getter */
        public final String getValuePortfolioBased() {
            return this.valuePortfolioBased;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getValueColor() {
            return this.valueColor;
        }

        /* renamed from: component6, reason: from getter */
        public final OrderItemStyle getStyle() {
            return this.style;
        }

        public final ItemInfo copy(String description, InfoContent info, String value, String valuePortfolioBased, Integer valueColor, OrderItemStyle style) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(style, "style");
            return new ItemInfo(description, info, value, valuePortfolioBased, valueColor, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemInfo)) {
                return false;
            }
            ItemInfo itemInfo = (ItemInfo) other;
            return Intrinsics.areEqual(this.description, itemInfo.description) && Intrinsics.areEqual(this.info, itemInfo.info) && Intrinsics.areEqual(this.value, itemInfo.value) && Intrinsics.areEqual(this.valuePortfolioBased, itemInfo.valuePortfolioBased) && Intrinsics.areEqual(this.valueColor, itemInfo.valueColor) && Intrinsics.areEqual(this.style, itemInfo.style);
        }

        public int hashCode() {
            int hashCode = this.description.hashCode() * 31;
            InfoContent infoContent = this.info;
            int hashCode2 = (((hashCode + (infoContent == null ? 0 : infoContent.hashCode())) * 31) + this.value.hashCode()) * 31;
            String str = this.valuePortfolioBased;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.valueColor;
            return ((hashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.style.hashCode();
        }

        public String toString() {
            return "ItemInfo(description=" + this.description + ", info=" + this.info + ", value=" + this.value + ", valuePortfolioBased=" + this.valuePortfolioBased + ", valueColor=" + this.valueColor + ", style=" + this.style + ")";
        }

        public ItemInfo(String description, InfoContent infoContent, String value, String str, Integer num, OrderItemStyle style) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(style, "style");
            this.description = description;
            this.info = infoContent;
            this.value = value;
            this.valuePortfolioBased = str;
            this.valueColor = num;
            this.style = style;
        }

        public final String getDescription() {
            return this.description;
        }

        public final InfoContent getInfo() {
            return this.info;
        }

        public final String getValue() {
            return this.value;
        }

        public final String getValuePortfolioBased() {
            return this.valuePortfolioBased;
        }

        public final Integer getValueColor() {
            return this.valueColor;
        }

        public /* synthetic */ ItemInfo(String str, InfoContent infoContent, String str2, String str3, Integer num, OrderItemStyle.Normal normal, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : infoContent, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? new OrderItemStyle.Normal(false, 1, null) : normal);
        }

        public final OrderItemStyle getStyle() {
            return this.style;
        }
    }

    /* compiled from: OrderItemUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", "", "Action", TypedValues.Custom.NAME, "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent$Action;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent$Custom;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InfoContent {

        /* compiled from: OrderItemUIModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent$Action;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", "title", "", "markdown", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getButtonTitle", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Action implements InfoContent {
            public static final int $stable = 0;
            private final String buttonTitle;
            private final String markdown;
            private final String title;

            public static /* synthetic */ Action copy$default(Action action, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = action.title;
                }
                if ((i & 2) != 0) {
                    str2 = action.markdown;
                }
                if ((i & 4) != 0) {
                    str3 = action.buttonTitle;
                }
                return action.copy(str, str2, str3);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMarkdown() {
                return this.markdown;
            }

            /* renamed from: component3, reason: from getter */
            public final String getButtonTitle() {
                return this.buttonTitle;
            }

            public final Action copy(String title, String markdown, String buttonTitle) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                return new Action(title, markdown, buttonTitle);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Action)) {
                    return false;
                }
                Action action = (Action) other;
                return Intrinsics.areEqual(this.title, action.title) && Intrinsics.areEqual(this.markdown, action.markdown) && Intrinsics.areEqual(this.buttonTitle, action.buttonTitle);
            }

            public int hashCode() {
                int hashCode = ((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31;
                String str = this.buttonTitle;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Action(title=" + this.title + ", markdown=" + this.markdown + ", buttonTitle=" + this.buttonTitle + ")";
            }

            public Action(String title, String markdown, String str) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                this.title = title;
                this.markdown = markdown;
                this.buttonTitle = str;
            }

            public /* synthetic */ Action(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : str3);
            }

            public final String getButtonTitle() {
                return this.buttonTitle;
            }

            public final String getMarkdown() {
                return this.markdown;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: OrderItemUIModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent$Custom;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent;", UrlHandler.ACTION, "<init>", "(Ljava/lang/Object;)V", "getAction", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$InfoContent$Custom;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Custom<T> implements InfoContent {
            public static final int $stable = 0;
            private final T action;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Custom copy$default(Custom custom, Object obj, int i, Object obj2) {
                if ((i & 1) != 0) {
                    obj = custom.action;
                }
                return custom.copy(obj);
            }

            public final T component1() {
                return this.action;
            }

            public final Custom<T> copy(T action) {
                return new Custom<>(action);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Custom) && Intrinsics.areEqual(this.action, ((Custom) other).action);
            }

            public int hashCode() {
                T t = this.action;
                if (t == null) {
                    return 0;
                }
                return t.hashCode();
            }

            public String toString() {
                return "Custom(action=" + this.action + ")";
            }

            public Custom(T t) {
                this.action = t;
            }

            public final T getAction() {
                return this.action;
            }
        }
    }

    /* compiled from: OrderItemUIModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$Divider;", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Divider implements OrderItemUIModel {
        public static final int $stable = 0;
        public static final Divider INSTANCE = new Divider();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Divider)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 170559060;
        }

        public String toString() {
            return "Divider";
        }

        private Divider() {
        }
    }
}
