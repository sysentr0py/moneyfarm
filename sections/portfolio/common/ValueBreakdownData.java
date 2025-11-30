package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ValueBreakdownData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001%BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "", "ctaShowLabel", "", "title", "items", "", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "footer", "timeFramesData", "Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "loading", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;Z)V", "getCtaShowLabel", "()Ljava/lang/String;", "getTitle", "getItems", "()Ljava/util/List;", "getFooter", "getTimeFramesData", "()Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "getLoading", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ValueBreakdownData {
    public static final int $stable = 8;
    private final String ctaShowLabel;
    private final String footer;
    private final List<Item> items;
    private final boolean loading;
    private final TimeFramesData timeFramesData;
    private final String title;

    public static /* synthetic */ ValueBreakdownData copy$default(ValueBreakdownData valueBreakdownData, String str, String str2, List list, String str3, TimeFramesData timeFramesData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = valueBreakdownData.ctaShowLabel;
        }
        if ((i & 2) != 0) {
            str2 = valueBreakdownData.title;
        }
        if ((i & 4) != 0) {
            list = valueBreakdownData.items;
        }
        if ((i & 8) != 0) {
            str3 = valueBreakdownData.footer;
        }
        if ((i & 16) != 0) {
            timeFramesData = valueBreakdownData.timeFramesData;
        }
        if ((i & 32) != 0) {
            z = valueBreakdownData.loading;
        }
        TimeFramesData timeFramesData2 = timeFramesData;
        boolean z2 = z;
        return valueBreakdownData.copy(str, str2, list, str3, timeFramesData2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCtaShowLabel() {
        return this.ctaShowLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<Item> component3() {
        return this.items;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFooter() {
        return this.footer;
    }

    /* renamed from: component5, reason: from getter */
    public final TimeFramesData getTimeFramesData() {
        return this.timeFramesData;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    public final ValueBreakdownData copy(String ctaShowLabel, String title, List<? extends Item> items, String footer, TimeFramesData timeFramesData, boolean loading) {
        Intrinsics.checkNotNullParameter(ctaShowLabel, "ctaShowLabel");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ValueBreakdownData(ctaShowLabel, title, items, footer, timeFramesData, loading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValueBreakdownData)) {
            return false;
        }
        ValueBreakdownData valueBreakdownData = (ValueBreakdownData) other;
        return Intrinsics.areEqual(this.ctaShowLabel, valueBreakdownData.ctaShowLabel) && Intrinsics.areEqual(this.title, valueBreakdownData.title) && Intrinsics.areEqual(this.items, valueBreakdownData.items) && Intrinsics.areEqual(this.footer, valueBreakdownData.footer) && Intrinsics.areEqual(this.timeFramesData, valueBreakdownData.timeFramesData) && this.loading == valueBreakdownData.loading;
    }

    public int hashCode() {
        int hashCode = ((((this.ctaShowLabel.hashCode() * 31) + this.title.hashCode()) * 31) + this.items.hashCode()) * 31;
        String str = this.footer;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        TimeFramesData timeFramesData = this.timeFramesData;
        return ((hashCode2 + (timeFramesData != null ? timeFramesData.hashCode() : 0)) * 31) + Boolean.hashCode(this.loading);
    }

    public String toString() {
        return "ValueBreakdownData(ctaShowLabel=" + this.ctaShowLabel + ", title=" + this.title + ", items=" + this.items + ", footer=" + this.footer + ", timeFramesData=" + this.timeFramesData + ", loading=" + this.loading + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ValueBreakdownData(String ctaShowLabel, String title, List<? extends Item> items, String str, TimeFramesData timeFramesData, boolean z) {
        Intrinsics.checkNotNullParameter(ctaShowLabel, "ctaShowLabel");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        this.ctaShowLabel = ctaShowLabel;
        this.title = title;
        this.items = items;
        this.footer = str;
        this.timeFramesData = timeFramesData;
        this.loading = z;
    }

    public final String getCtaShowLabel() {
        return this.ctaShowLabel;
    }

    public final String getFooter() {
        return this.footer;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final TimeFramesData getTimeFramesData() {
        return this.timeFramesData;
    }

    public final String getTitle() {
        return this.title;
    }

    /* compiled from: ValueBreakdownData.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "", "Title", "Entry", HttpHeaders.LINK, "LinkWithCustomUi", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Entry;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Link;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Title;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Item {

        /* compiled from: ValueBreakdownData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Title;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "label", "", "value", "subtitle", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getSubtitle", "getInfo", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Title implements Item {
            public static final int $stable = 0;
            private final String info;
            private final String label;
            private final String subtitle;
            private final String value;

            public static /* synthetic */ Title copy$default(Title title, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = title.label;
                }
                if ((i & 2) != 0) {
                    str2 = title.value;
                }
                if ((i & 4) != 0) {
                    str3 = title.subtitle;
                }
                if ((i & 8) != 0) {
                    str4 = title.info;
                }
                return title.copy(str, str2, str3, str4);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            /* renamed from: component3, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* renamed from: component4, reason: from getter */
            public final String getInfo() {
                return this.info;
            }

            public final Title copy(String label, String value, String subtitle, String info) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                return new Title(label, value, subtitle, info);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Title)) {
                    return false;
                }
                Title title = (Title) other;
                return Intrinsics.areEqual(this.label, title.label) && Intrinsics.areEqual(this.value, title.value) && Intrinsics.areEqual(this.subtitle, title.subtitle) && Intrinsics.areEqual(this.info, title.info);
            }

            public int hashCode() {
                int hashCode = ((this.label.hashCode() * 31) + this.value.hashCode()) * 31;
                String str = this.subtitle;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.info;
                return hashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Title(label=" + this.label + ", value=" + this.value + ", subtitle=" + this.subtitle + ", info=" + this.info + ")";
            }

            public Title(String label, String value, String str, String str2) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                this.label = label;
                this.value = value;
                this.subtitle = str;
                this.info = str2;
            }

            public /* synthetic */ Title(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
            }

            public final String getInfo() {
                return this.info;
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* compiled from: ValueBreakdownData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Entry;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "label", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Entry implements Item {
            public static final int $stable = 0;
            private final String label;
            private final String value;

            public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = entry.label;
                }
                if ((i & 2) != 0) {
                    str2 = entry.value;
                }
                return entry.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final Entry copy(String label, String value) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                return new Entry(label, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Entry)) {
                    return false;
                }
                Entry entry = (Entry) other;
                return Intrinsics.areEqual(this.label, entry.label) && Intrinsics.areEqual(this.value, entry.value);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.value.hashCode();
            }

            public String toString() {
                return "Entry(label=" + this.label + ", value=" + this.value + ")";
            }

            public Entry(String label, String value) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                this.label = label;
                this.value = value;
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* compiled from: ValueBreakdownData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Link;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "label", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Link implements Item {
            public static final int $stable = 0;
            private final String label;
            private final String value;

            public static /* synthetic */ Link copy$default(Link link, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = link.label;
                }
                if ((i & 2) != 0) {
                    str2 = link.value;
                }
                return link.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final Link copy(String label, String value) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                return new Link(label, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Link)) {
                    return false;
                }
                Link link = (Link) other;
                return Intrinsics.areEqual(this.label, link.label) && Intrinsics.areEqual(this.value, link.value);
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.value.hashCode();
            }

            public String toString() {
                return "Link(label=" + this.label + ", value=" + this.value + ")";
            }

            public Link(String label, String value) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                this.label = label;
                this.value = value;
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getValue() {
                return this.value;
            }
        }

        /* compiled from: ValueBreakdownData.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item;", "label", "", "value", "", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue;", "icon", "Lcom/moneyfarm/ds/HugeIcons;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/ds/HugeIcons;)V", "getLabel", "()Ljava/lang/String;", "getValue", "()Ljava/util/List;", "getIcon", "()Lcom/moneyfarm/ds/HugeIcons;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "CustomValue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class LinkWithCustomUi implements Item {
            public static final int $stable = 8;
            private final HugeIcons icon;
            private final String label;
            private final List<CustomValue> value;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LinkWithCustomUi copy$default(LinkWithCustomUi linkWithCustomUi, String str, List list, HugeIcons hugeIcons, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = linkWithCustomUi.label;
                }
                if ((i & 2) != 0) {
                    list = linkWithCustomUi.value;
                }
                if ((i & 4) != 0) {
                    hugeIcons = linkWithCustomUi.icon;
                }
                return linkWithCustomUi.copy(str, list, hugeIcons);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final List<CustomValue> component2() {
                return this.value;
            }

            /* renamed from: component3, reason: from getter */
            public final HugeIcons getIcon() {
                return this.icon;
            }

            public final LinkWithCustomUi copy(String label, List<? extends CustomValue> value, HugeIcons icon) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new LinkWithCustomUi(label, value, icon);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinkWithCustomUi)) {
                    return false;
                }
                LinkWithCustomUi linkWithCustomUi = (LinkWithCustomUi) other;
                return Intrinsics.areEqual(this.label, linkWithCustomUi.label) && Intrinsics.areEqual(this.value, linkWithCustomUi.value) && Intrinsics.areEqual(this.icon, linkWithCustomUi.icon);
            }

            public int hashCode() {
                return (((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + this.icon.hashCode();
            }

            public String toString() {
                return "LinkWithCustomUi(label=" + this.label + ", value=" + this.value + ", icon=" + this.icon + ")";
            }

            /* compiled from: ValueBreakdownData.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue;", "", "Markdown", "InviteFriend", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue$InviteFriend;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue$Markdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public interface CustomValue {

                /* compiled from: ValueBreakdownData.kt */
                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue$Markdown;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* data */ class Markdown implements CustomValue {
                    public static final int $stable = 0;
                    private final String text;

                    public static /* synthetic */ Markdown copy$default(Markdown markdown, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = markdown.text;
                        }
                        return markdown.copy(str);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final String getText() {
                        return this.text;
                    }

                    public final Markdown copy(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        return new Markdown(text);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Markdown) && Intrinsics.areEqual(this.text, ((Markdown) other).text);
                    }

                    public int hashCode() {
                        return this.text.hashCode();
                    }

                    public String toString() {
                        return "Markdown(text=" + this.text + ")";
                    }

                    public Markdown(String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        this.text = text;
                    }

                    public final String getText() {
                        return this.text;
                    }
                }

                /* compiled from: ValueBreakdownData.kt */
                @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue$InviteFriend;", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue;", "title", "", SentryLogEvent.JsonKeys.BODY, "ctaLabel", "imageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "ctaClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getCtaLabel", "getImageKey-JxLJQgU", "Ljava/lang/String;", "getCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component4-JxLJQgU", "component5", "copy", "copy-e2DTxcs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue$InviteFriend;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* data */ class InviteFriend implements CustomValue {
                    public static final int $stable = 0;
                    private final String body;
                    private final Function0<Unit> ctaClick;
                    private final String ctaLabel;
                    private final String imageKey;
                    private final String title;

                    public /* synthetic */ InviteFriend(String str, String str2, String str3, String str4, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, str2, str3, str4, function0);
                    }

                    /* renamed from: copy-e2DTxcs$default, reason: not valid java name */
                    public static /* synthetic */ InviteFriend m20289copye2DTxcs$default(InviteFriend inviteFriend, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = inviteFriend.title;
                        }
                        if ((i & 2) != 0) {
                            str2 = inviteFriend.body;
                        }
                        if ((i & 4) != 0) {
                            str3 = inviteFriend.ctaLabel;
                        }
                        if ((i & 8) != 0) {
                            str4 = inviteFriend.imageKey;
                        }
                        if ((i & 16) != 0) {
                            function0 = inviteFriend.ctaClick;
                        }
                        Function0 function02 = function0;
                        String str5 = str3;
                        return inviteFriend.m20291copye2DTxcs(str, str2, str5, str4, function02);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final String getTitle() {
                        return this.title;
                    }

                    /* renamed from: component2, reason: from getter */
                    public final String getBody() {
                        return this.body;
                    }

                    /* renamed from: component3, reason: from getter */
                    public final String getCtaLabel() {
                        return this.ctaLabel;
                    }

                    /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
                    public final String getImageKey() {
                        return this.imageKey;
                    }

                    public final Function0<Unit> component5() {
                        return this.ctaClick;
                    }

                    /* renamed from: copy-e2DTxcs, reason: not valid java name */
                    public final InviteFriend m20291copye2DTxcs(String title, String body, String ctaLabel, String imageKey, Function0<Unit> ctaClick) {
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                        Intrinsics.checkNotNullParameter(imageKey, "imageKey");
                        Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
                        return new InviteFriend(title, body, ctaLabel, imageKey, ctaClick, null);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof InviteFriend)) {
                            return false;
                        }
                        InviteFriend inviteFriend = (InviteFriend) other;
                        return Intrinsics.areEqual(this.title, inviteFriend.title) && Intrinsics.areEqual(this.body, inviteFriend.body) && Intrinsics.areEqual(this.ctaLabel, inviteFriend.ctaLabel) && MfSSmithersKey.m12706equalsimpl0(this.imageKey, inviteFriend.imageKey) && Intrinsics.areEqual(this.ctaClick, inviteFriend.ctaClick);
                    }

                    public int hashCode() {
                        return (((((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + this.ctaLabel.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.imageKey)) * 31) + this.ctaClick.hashCode();
                    }

                    public String toString() {
                        return "InviteFriend(title=" + this.title + ", body=" + this.body + ", ctaLabel=" + this.ctaLabel + ", imageKey=" + MfSSmithersKey.m12708toStringimpl(this.imageKey) + ", ctaClick=" + this.ctaClick + ")";
                    }

                    private InviteFriend(String title, String body, String ctaLabel, String imageKey, Function0<Unit> ctaClick) {
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
                        Intrinsics.checkNotNullParameter(imageKey, "imageKey");
                        Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
                        this.title = title;
                        this.body = body;
                        this.ctaLabel = ctaLabel;
                        this.imageKey = imageKey;
                        this.ctaClick = ctaClick;
                    }

                    public final String getBody() {
                        return this.body;
                    }

                    public final Function0<Unit> getCtaClick() {
                        return this.ctaClick;
                    }

                    public final String getCtaLabel() {
                        return this.ctaLabel;
                    }

                    /* renamed from: getImageKey-JxLJQgU, reason: not valid java name */
                    public final String m20292getImageKeyJxLJQgU() {
                        return this.imageKey;
                    }

                    public final String getTitle() {
                        return this.title;
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public LinkWithCustomUi(String label, List<? extends CustomValue> value, HugeIcons icon) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.label = label;
                this.value = value;
                this.icon = icon;
            }

            public /* synthetic */ LinkWithCustomUi(String str, List list, HugeIcons hugeIcons, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, (i & 4) != 0 ? HugeIcons.INSTANCE.getIcon("book-open-01") : hugeIcons);
            }

            public final HugeIcons getIcon() {
                return this.icon;
            }

            public final String getLabel() {
                return this.label;
            }

            public final List<CustomValue> getValue() {
                return this.value;
            }
        }
    }
}
