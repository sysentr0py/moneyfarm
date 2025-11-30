package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatusData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB/\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData;", "", "items", "", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Item;", "reviewPortfolioLink", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Link;", "suitabilityAlert", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Alert;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/portfolio/common/StatusData$Link;Lcom/moneyfarm/sections/portfolio/common/StatusData$Alert;)V", "getItems", "()Ljava/util/List;", "getReviewPortfolioLink", "()Lcom/moneyfarm/sections/portfolio/common/StatusData$Link;", "getSuitabilityAlert", "()Lcom/moneyfarm/sections/portfolio/common/StatusData$Alert;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Item", HttpHeaders.LINK, "Alert", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class StatusData {
    public static final int $stable = 8;
    private final List<Item> items;
    private final Link reviewPortfolioLink;
    private final Alert suitabilityAlert;

    public StatusData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatusData copy$default(StatusData statusData, List list, Link link, Alert alert, int i, Object obj) {
        if ((i & 1) != 0) {
            list = statusData.items;
        }
        if ((i & 2) != 0) {
            link = statusData.reviewPortfolioLink;
        }
        if ((i & 4) != 0) {
            alert = statusData.suitabilityAlert;
        }
        return statusData.copy(list, link, alert);
    }

    public final List<Item> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final Link getReviewPortfolioLink() {
        return this.reviewPortfolioLink;
    }

    /* renamed from: component3, reason: from getter */
    public final Alert getSuitabilityAlert() {
        return this.suitabilityAlert;
    }

    public final StatusData copy(List<Item> items, Link reviewPortfolioLink, Alert suitabilityAlert) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new StatusData(items, reviewPortfolioLink, suitabilityAlert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusData)) {
            return false;
        }
        StatusData statusData = (StatusData) other;
        return Intrinsics.areEqual(this.items, statusData.items) && Intrinsics.areEqual(this.reviewPortfolioLink, statusData.reviewPortfolioLink) && Intrinsics.areEqual(this.suitabilityAlert, statusData.suitabilityAlert);
    }

    public int hashCode() {
        int hashCode = this.items.hashCode() * 31;
        Link link = this.reviewPortfolioLink;
        int hashCode2 = (hashCode + (link == null ? 0 : link.hashCode())) * 31;
        Alert alert = this.suitabilityAlert;
        return hashCode2 + (alert != null ? alert.hashCode() : 0);
    }

    public String toString() {
        return "StatusData(items=" + this.items + ", reviewPortfolioLink=" + this.reviewPortfolioLink + ", suitabilityAlert=" + this.suitabilityAlert + ")";
    }

    public StatusData(List<Item> items, Link link, Alert alert) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.reviewPortfolioLink = link;
        this.suitabilityAlert = alert;
    }

    public /* synthetic */ StatusData(List list, Link link, Alert alert, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : link, (i & 4) != 0 ? null : alert);
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final Link getReviewPortfolioLink() {
        return this.reviewPortfolioLink;
    }

    public final Alert getSuitabilityAlert() {
        return this.suitabilityAlert;
    }

    /* compiled from: StatusData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Item;", "", "title", "", "subtitle", "info", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getInfo", "()Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Info", "InfoClassic", "InfoCompose", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Item {
        public static final int $stable = 8;
        private final Info info;
        private final String subtitle;
        private final String title;

        /* compiled from: StatusData.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface Info {
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, Info info, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.title;
            }
            if ((i & 2) != 0) {
                str2 = item.subtitle;
            }
            if ((i & 4) != 0) {
                info = item.info;
            }
            return item.copy(str, str2, info);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component3, reason: from getter */
        public final Info getInfo() {
            return this.info;
        }

        public final Item copy(String title, String subtitle, Info info) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            return new Item(title, subtitle, info);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.subtitle, item.subtitle) && Intrinsics.areEqual(this.info, item.info);
        }

        public int hashCode() {
            int hashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
            Info info = this.info;
            return hashCode + (info == null ? 0 : info.hashCode());
        }

        public String toString() {
            return "Item(title=" + this.title + ", subtitle=" + this.subtitle + ", info=" + this.info + ")";
        }

        public Item(String title, String subtitle, Info info) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.title = title;
            this.subtitle = subtitle;
            this.info = info;
        }

        public /* synthetic */ Item(String str, String str2, Info info, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : info);
        }

        public final Info getInfo() {
            return this.info;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        /* compiled from: StatusData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$InfoClassic;", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;", "title", "", "markdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InfoClassic implements Info {
            public static final int $stable = 0;
            private final String markdown;
            private final String title;

            public static /* synthetic */ InfoClassic copy$default(InfoClassic infoClassic, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = infoClassic.title;
                }
                if ((i & 2) != 0) {
                    str2 = infoClassic.markdown;
                }
                return infoClassic.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* renamed from: component2, reason: from getter */
            public final String getMarkdown() {
                return this.markdown;
            }

            public final InfoClassic copy(String title, String markdown) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                return new InfoClassic(title, markdown);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InfoClassic)) {
                    return false;
                }
                InfoClassic infoClassic = (InfoClassic) other;
                return Intrinsics.areEqual(this.title, infoClassic.title) && Intrinsics.areEqual(this.markdown, infoClassic.markdown);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.markdown.hashCode();
            }

            public String toString() {
                return "InfoClassic(title=" + this.title + ", markdown=" + this.markdown + ")";
            }

            public InfoClassic(String title, String markdown) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(markdown, "markdown");
                this.title = title;
                this.markdown = markdown;
            }

            public final String getMarkdown() {
                return this.markdown;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* compiled from: StatusData.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$InfoCompose;", "Lcom/moneyfarm/sections/portfolio/common/StatusData$Item$Info;", "customClick", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getCustomClick", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InfoCompose implements Info {
            public static final int $stable = 0;
            private final Function0<Unit> customClick;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InfoCompose copy$default(InfoCompose infoCompose, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    function0 = infoCompose.customClick;
                }
                return infoCompose.copy(function0);
            }

            public final Function0<Unit> component1() {
                return this.customClick;
            }

            public final InfoCompose copy(Function0<Unit> customClick) {
                Intrinsics.checkNotNullParameter(customClick, "customClick");
                return new InfoCompose(customClick);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InfoCompose) && Intrinsics.areEqual(this.customClick, ((InfoCompose) other).customClick);
            }

            public int hashCode() {
                return this.customClick.hashCode();
            }

            public String toString() {
                return "InfoCompose(customClick=" + this.customClick + ")";
            }

            public InfoCompose(Function0<Unit> customClick) {
                Intrinsics.checkNotNullParameter(customClick, "customClick");
                this.customClick = customClick;
            }

            public final Function0<Unit> getCustomClick() {
                return this.customClick;
            }
        }
    }

    /* compiled from: StatusData.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Link;", "", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getAction", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Link {
        public static final int $stable = 8;
        private final PortfolioDetailViewModel.PortfolioDetailAction action;
        private final IconInterface icon;
        private final String label;

        public static /* synthetic */ Link copy$default(Link link, String str, IconInterface iconInterface, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = link.label;
            }
            if ((i & 2) != 0) {
                iconInterface = link.icon;
            }
            if ((i & 4) != 0) {
                portfolioDetailAction = link.action;
            }
            return link.copy(str, iconInterface, portfolioDetailAction);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component3, reason: from getter */
        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final Link copy(String label, IconInterface icon, PortfolioDetailViewModel.PortfolioDetailAction action) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Link(label, icon, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.areEqual(this.label, link.label) && Intrinsics.areEqual(this.icon, link.icon) && Intrinsics.areEqual(this.action, link.action);
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + this.action.hashCode();
        }

        public String toString() {
            return "Link(label=" + this.label + ", icon=" + this.icon + ", action=" + this.action + ")";
        }

        public Link(String label, IconInterface icon, PortfolioDetailViewModel.PortfolioDetailAction action) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(action, "action");
            this.label = label;
            this.icon = icon;
            this.action = action;
        }

        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: StatusData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/StatusData$Alert;", "", "title", "", "subtitle", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", UrlHandler.ACTION, "Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getStyle", "()Lcom/moneyfarm/ds/composables/AlertStyle;", "getAction", "()Lcom/moneyfarm/sections/portfolio/PortfolioDetailViewModel$PortfolioDetailAction;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Alert {
        public static final int $stable = 8;
        private final PortfolioDetailViewModel.PortfolioDetailAction action;
        private final AlertStyle style;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ Alert copy$default(Alert alert, String str, String str2, AlertStyle alertStyle, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction, int i, Object obj) {
            if ((i & 1) != 0) {
                str = alert.title;
            }
            if ((i & 2) != 0) {
                str2 = alert.subtitle;
            }
            if ((i & 4) != 0) {
                alertStyle = alert.style;
            }
            if ((i & 8) != 0) {
                portfolioDetailAction = alert.action;
            }
            return alert.copy(str, str2, alertStyle, portfolioDetailAction);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component3, reason: from getter */
        public final AlertStyle getStyle() {
            return this.style;
        }

        /* renamed from: component4, reason: from getter */
        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final Alert copy(String title, String subtitle, AlertStyle style, PortfolioDetailViewModel.PortfolioDetailAction action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(style, "style");
            return new Alert(title, subtitle, style, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Alert)) {
                return false;
            }
            Alert alert = (Alert) other;
            return Intrinsics.areEqual(this.title, alert.title) && Intrinsics.areEqual(this.subtitle, alert.subtitle) && Intrinsics.areEqual(this.style, alert.style) && Intrinsics.areEqual(this.action, alert.action);
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.style.hashCode()) * 31;
            PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction = this.action;
            return hashCode2 + (portfolioDetailAction != null ? portfolioDetailAction.hashCode() : 0);
        }

        public String toString() {
            return "Alert(title=" + this.title + ", subtitle=" + this.subtitle + ", style=" + this.style + ", action=" + this.action + ")";
        }

        public Alert(String title, String str, AlertStyle style, PortfolioDetailViewModel.PortfolioDetailAction portfolioDetailAction) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(style, "style");
            this.title = title;
            this.subtitle = str;
            this.style = style;
            this.action = portfolioDetailAction;
        }

        public final PortfolioDetailViewModel.PortfolioDetailAction getAction() {
            return this.action;
        }

        public final AlertStyle getStyle() {
            return this.style;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }
}
