package com.moneyfarm.sections.instrument.trading.potentialOfPAC.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PotentialOfPACSection.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection;", "", "order", "", "<init>", "(I)V", "getOrder", "()I", "Header", "Chart", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Chart;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Header;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PotentialOfPACSection {
    public static final int $stable = 0;
    private final int order;

    public /* synthetic */ PotentialOfPACSection(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private PotentialOfPACSection(int i) {
        this.order = i;
    }

    public final int getOrder() {
        return this.order;
    }

    /* compiled from: PotentialOfPACSection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Header;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection;", "title", "", "sector", "isin", "logoUrl", "placeholderRes", "", "textToCopy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSector", "getIsin", "getLogoUrl", "getPlaceholderRes", "()I", "getTextToCopy", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header extends PotentialOfPACSection {
        public static final int $stable = 0;
        private final String isin;
        private final String logoUrl;
        private final int placeholderRes;
        private final String sector;
        private final String textToCopy;
        private final String title;

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = header.title;
            }
            if ((i2 & 2) != 0) {
                str2 = header.sector;
            }
            if ((i2 & 4) != 0) {
                str3 = header.isin;
            }
            if ((i2 & 8) != 0) {
                str4 = header.logoUrl;
            }
            if ((i2 & 16) != 0) {
                i = header.placeholderRes;
            }
            if ((i2 & 32) != 0) {
                str5 = header.textToCopy;
            }
            int i3 = i;
            String str6 = str5;
            return header.copy(str, str2, str3, str4, i3, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSector() {
            return this.sector;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        /* renamed from: component4, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        /* renamed from: component5, reason: from getter */
        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTextToCopy() {
            return this.textToCopy;
        }

        public final Header copy(String title, String sector, String isin, String logoUrl, int placeholderRes, String textToCopy) {
            return new Header(title, sector, isin, logoUrl, placeholderRes, textToCopy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.title, header.title) && Intrinsics.areEqual(this.sector, header.sector) && Intrinsics.areEqual(this.isin, header.isin) && Intrinsics.areEqual(this.logoUrl, header.logoUrl) && this.placeholderRes == header.placeholderRes && Intrinsics.areEqual(this.textToCopy, header.textToCopy);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sector;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.isin;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.logoUrl;
            int hashCode4 = (((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.placeholderRes)) * 31;
            String str5 = this.textToCopy;
            return hashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "Header(title=" + this.title + ", sector=" + this.sector + ", isin=" + this.isin + ", logoUrl=" + this.logoUrl + ", placeholderRes=" + this.placeholderRes + ", textToCopy=" + this.textToCopy + ")";
        }

        public Header(String str, String str2, String str3, String str4, int i, String str5) {
            super(0, null);
            this.title = str;
            this.sector = str2;
            this.isin = str3;
            this.logoUrl = str4;
            this.placeholderRes = i;
            this.textToCopy = str5;
        }

        public final String getIsin() {
            return this.isin;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        public final String getSector() {
            return this.sector;
        }

        public final String getTextToCopy() {
            return this.textToCopy;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: PotentialOfPACSection.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Chart;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection;", "data", "Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "lastYearSimulated", "", "<init>", "(Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;I)V", "getData", "()Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "getLastYearSimulated", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Chart extends PotentialOfPACSection {
        public static final int $stable = IbbotsonChartData.$stable;
        private final IbbotsonChartData data;
        private final int lastYearSimulated;

        public static /* synthetic */ Chart copy$default(Chart chart, IbbotsonChartData ibbotsonChartData, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ibbotsonChartData = chart.data;
            }
            if ((i2 & 2) != 0) {
                i = chart.lastYearSimulated;
            }
            return chart.copy(ibbotsonChartData, i);
        }

        /* renamed from: component1, reason: from getter */
        public final IbbotsonChartData getData() {
            return this.data;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLastYearSimulated() {
            return this.lastYearSimulated;
        }

        public final Chart copy(IbbotsonChartData data, int lastYearSimulated) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Chart(data, lastYearSimulated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chart)) {
                return false;
            }
            Chart chart = (Chart) other;
            return Intrinsics.areEqual(this.data, chart.data) && this.lastYearSimulated == chart.lastYearSimulated;
        }

        public int hashCode() {
            return (this.data.hashCode() * 31) + Integer.hashCode(this.lastYearSimulated);
        }

        public String toString() {
            return "Chart(data=" + this.data + ", lastYearSimulated=" + this.lastYearSimulated + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Chart(IbbotsonChartData data, int i) {
            super(1, null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.lastYearSimulated = i;
        }

        public final IbbotsonChartData getData() {
            return this.data;
        }

        public final int getLastYearSimulated() {
            return this.lastYearSimulated;
        }
    }
}
