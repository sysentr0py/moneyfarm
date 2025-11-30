package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformancePastAndFutureReturnsData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001&BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J[\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData;", "", "annualizedPastPerformanceLabel", "", "annualizedPastPerformanceEntries", "", "Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData$AnnualizedPastPerformanceData;", "quarterlyPerformanceLabel", "quarterlyPerformanceSeries", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "selectedTimeFrameDates", "positiveQuartersLabel", "negativeQuartersLabel", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnnualizedPastPerformanceLabel", "()Ljava/lang/String;", "getAnnualizedPastPerformanceEntries", "()Ljava/util/List;", "getQuarterlyPerformanceLabel", "getQuarterlyPerformanceSeries", "getSelectedTimeFrameDates", "getPositiveQuartersLabel", "getNegativeQuartersLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "AnnualizedPastPerformanceData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PerformancePastAndFutureReturnsData {
    public static final int $stable = 8;
    private final List<AnnualizedPastPerformanceData> annualizedPastPerformanceEntries;
    private final String annualizedPastPerformanceLabel;
    private final String negativeQuartersLabel;
    private final String positiveQuartersLabel;
    private final String quarterlyPerformanceLabel;
    private final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> quarterlyPerformanceSeries;
    private final String selectedTimeFrameDates;

    public PerformancePastAndFutureReturnsData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PerformancePastAndFutureReturnsData copy$default(PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData, String str, List list, String str2, List list2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = performancePastAndFutureReturnsData.annualizedPastPerformanceLabel;
        }
        if ((i & 2) != 0) {
            list = performancePastAndFutureReturnsData.annualizedPastPerformanceEntries;
        }
        if ((i & 4) != 0) {
            str2 = performancePastAndFutureReturnsData.quarterlyPerformanceLabel;
        }
        if ((i & 8) != 0) {
            list2 = performancePastAndFutureReturnsData.quarterlyPerformanceSeries;
        }
        if ((i & 16) != 0) {
            str3 = performancePastAndFutureReturnsData.selectedTimeFrameDates;
        }
        if ((i & 32) != 0) {
            str4 = performancePastAndFutureReturnsData.positiveQuartersLabel;
        }
        if ((i & 64) != 0) {
            str5 = performancePastAndFutureReturnsData.negativeQuartersLabel;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str2;
        return performancePastAndFutureReturnsData.copy(str, list, str9, list2, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAnnualizedPastPerformanceLabel() {
        return this.annualizedPastPerformanceLabel;
    }

    public final List<AnnualizedPastPerformanceData> component2() {
        return this.annualizedPastPerformanceEntries;
    }

    /* renamed from: component3, reason: from getter */
    public final String getQuarterlyPerformanceLabel() {
        return this.quarterlyPerformanceLabel;
    }

    public final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> component4() {
        return this.quarterlyPerformanceSeries;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPositiveQuartersLabel() {
        return this.positiveQuartersLabel;
    }

    /* renamed from: component7, reason: from getter */
    public final String getNegativeQuartersLabel() {
        return this.negativeQuartersLabel;
    }

    public final PerformancePastAndFutureReturnsData copy(String annualizedPastPerformanceLabel, List<AnnualizedPastPerformanceData> annualizedPastPerformanceEntries, String quarterlyPerformanceLabel, List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> quarterlyPerformanceSeries, String selectedTimeFrameDates, String positiveQuartersLabel, String negativeQuartersLabel) {
        Intrinsics.checkNotNullParameter(annualizedPastPerformanceLabel, "annualizedPastPerformanceLabel");
        Intrinsics.checkNotNullParameter(annualizedPastPerformanceEntries, "annualizedPastPerformanceEntries");
        Intrinsics.checkNotNullParameter(quarterlyPerformanceLabel, "quarterlyPerformanceLabel");
        Intrinsics.checkNotNullParameter(quarterlyPerformanceSeries, "quarterlyPerformanceSeries");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(positiveQuartersLabel, "positiveQuartersLabel");
        Intrinsics.checkNotNullParameter(negativeQuartersLabel, "negativeQuartersLabel");
        return new PerformancePastAndFutureReturnsData(annualizedPastPerformanceLabel, annualizedPastPerformanceEntries, quarterlyPerformanceLabel, quarterlyPerformanceSeries, selectedTimeFrameDates, positiveQuartersLabel, negativeQuartersLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformancePastAndFutureReturnsData)) {
            return false;
        }
        PerformancePastAndFutureReturnsData performancePastAndFutureReturnsData = (PerformancePastAndFutureReturnsData) other;
        return Intrinsics.areEqual(this.annualizedPastPerformanceLabel, performancePastAndFutureReturnsData.annualizedPastPerformanceLabel) && Intrinsics.areEqual(this.annualizedPastPerformanceEntries, performancePastAndFutureReturnsData.annualizedPastPerformanceEntries) && Intrinsics.areEqual(this.quarterlyPerformanceLabel, performancePastAndFutureReturnsData.quarterlyPerformanceLabel) && Intrinsics.areEqual(this.quarterlyPerformanceSeries, performancePastAndFutureReturnsData.quarterlyPerformanceSeries) && Intrinsics.areEqual(this.selectedTimeFrameDates, performancePastAndFutureReturnsData.selectedTimeFrameDates) && Intrinsics.areEqual(this.positiveQuartersLabel, performancePastAndFutureReturnsData.positiveQuartersLabel) && Intrinsics.areEqual(this.negativeQuartersLabel, performancePastAndFutureReturnsData.negativeQuartersLabel);
    }

    public int hashCode() {
        return (((((((((((this.annualizedPastPerformanceLabel.hashCode() * 31) + this.annualizedPastPerformanceEntries.hashCode()) * 31) + this.quarterlyPerformanceLabel.hashCode()) * 31) + this.quarterlyPerformanceSeries.hashCode()) * 31) + this.selectedTimeFrameDates.hashCode()) * 31) + this.positiveQuartersLabel.hashCode()) * 31) + this.negativeQuartersLabel.hashCode();
    }

    public String toString() {
        return "PerformancePastAndFutureReturnsData(annualizedPastPerformanceLabel=" + this.annualizedPastPerformanceLabel + ", annualizedPastPerformanceEntries=" + this.annualizedPastPerformanceEntries + ", quarterlyPerformanceLabel=" + this.quarterlyPerformanceLabel + ", quarterlyPerformanceSeries=" + this.quarterlyPerformanceSeries + ", selectedTimeFrameDates=" + this.selectedTimeFrameDates + ", positiveQuartersLabel=" + this.positiveQuartersLabel + ", negativeQuartersLabel=" + this.negativeQuartersLabel + ")";
    }

    public PerformancePastAndFutureReturnsData(String annualizedPastPerformanceLabel, List<AnnualizedPastPerformanceData> annualizedPastPerformanceEntries, String quarterlyPerformanceLabel, List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> quarterlyPerformanceSeries, String selectedTimeFrameDates, String positiveQuartersLabel, String negativeQuartersLabel) {
        Intrinsics.checkNotNullParameter(annualizedPastPerformanceLabel, "annualizedPastPerformanceLabel");
        Intrinsics.checkNotNullParameter(annualizedPastPerformanceEntries, "annualizedPastPerformanceEntries");
        Intrinsics.checkNotNullParameter(quarterlyPerformanceLabel, "quarterlyPerformanceLabel");
        Intrinsics.checkNotNullParameter(quarterlyPerformanceSeries, "quarterlyPerformanceSeries");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(positiveQuartersLabel, "positiveQuartersLabel");
        Intrinsics.checkNotNullParameter(negativeQuartersLabel, "negativeQuartersLabel");
        this.annualizedPastPerformanceLabel = annualizedPastPerformanceLabel;
        this.annualizedPastPerformanceEntries = annualizedPastPerformanceEntries;
        this.quarterlyPerformanceLabel = quarterlyPerformanceLabel;
        this.quarterlyPerformanceSeries = quarterlyPerformanceSeries;
        this.selectedTimeFrameDates = selectedTimeFrameDates;
        this.positiveQuartersLabel = positiveQuartersLabel;
        this.negativeQuartersLabel = negativeQuartersLabel;
    }

    public /* synthetic */ PerformancePastAndFutureReturnsData(String str, List list, String str2, List list2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5);
    }

    public final String getAnnualizedPastPerformanceLabel() {
        return this.annualizedPastPerformanceLabel;
    }

    public final List<AnnualizedPastPerformanceData> getAnnualizedPastPerformanceEntries() {
        return this.annualizedPastPerformanceEntries;
    }

    public final String getQuarterlyPerformanceLabel() {
        return this.quarterlyPerformanceLabel;
    }

    public final List<TimeFramedSeriesEntity.TimeFramedSeriesItemEntity> getQuarterlyPerformanceSeries() {
        return this.quarterlyPerformanceSeries;
    }

    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    public final String getPositiveQuartersLabel() {
        return this.positiveQuartersLabel;
    }

    public final String getNegativeQuartersLabel() {
        return this.negativeQuartersLabel;
    }

    /* compiled from: PerformancePastAndFutureReturnsData.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformancePastAndFutureReturnsData$AnnualizedPastPerformanceData;", "", "label", "", "value", "", "<init>", "(Ljava/lang/String;D)V", "getLabel", "()Ljava/lang/String;", "getValue", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AnnualizedPastPerformanceData {
        public static final int $stable = 0;
        private final String label;
        private final double value;

        public static /* synthetic */ AnnualizedPastPerformanceData copy$default(AnnualizedPastPerformanceData annualizedPastPerformanceData, String str, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = annualizedPastPerformanceData.label;
            }
            if ((i & 2) != 0) {
                d = annualizedPastPerformanceData.value;
            }
            return annualizedPastPerformanceData.copy(str, d);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        public final AnnualizedPastPerformanceData copy(String label, double value) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new AnnualizedPastPerformanceData(label, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnnualizedPastPerformanceData)) {
                return false;
            }
            AnnualizedPastPerformanceData annualizedPastPerformanceData = (AnnualizedPastPerformanceData) other;
            return Intrinsics.areEqual(this.label, annualizedPastPerformanceData.label) && Double.compare(this.value, annualizedPastPerformanceData.value) == 0;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + Double.hashCode(this.value);
        }

        public String toString() {
            return "AnnualizedPastPerformanceData(label=" + this.label + ", value=" + this.value + ")";
        }

        public AnnualizedPastPerformanceData(String label, double d) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.value = d;
        }

        public final String getLabel() {
            return this.label;
        }

        public final double getValue() {
            return this.value;
        }
    }
}
