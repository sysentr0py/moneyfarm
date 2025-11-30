package com.moneyfarm.sections.portfolio.common;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.PerformanceType;
import com.moneyfarm.data.publicApi.HistorySeries;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceOverviewData.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00019B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u0013\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0015HÆ\u0003J}\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u00104\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001b\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006:"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData;", "", "timeFramesData", "Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "series", "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "secondaryValue", "Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData$SecondaryValueData;", "performanceType", "Lcom/moneyfarm/data/enum/PerformanceType;", "performanceTypeCta", "Landroid/view/View$OnClickListener;", "showPerformance", "", "staticPerformanceLabelGetter", "Lkotlin/Function0;", "", "valueBreakdown", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "isaCashBreakdown", "Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "<init>", "(Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;Ljava/util/List;Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData$SecondaryValueData;Lcom/moneyfarm/data/enum/PerformanceType;Landroid/view/View$OnClickListener;ZLkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;)V", "getTimeFramesData", "()Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "getSeries", "()Ljava/util/List;", "getSecondaryValue", "()Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData$SecondaryValueData;", "getPerformanceType", "()Lcom/moneyfarm/data/enum/PerformanceType;", "getPerformanceTypeCta", "()Landroid/view/View$OnClickListener;", "getShowPerformance", "()Z", "getStaticPerformanceLabelGetter", "()Lkotlin/jvm/functions/Function0;", "getValueBreakdown", "()Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "getIsaCashBreakdown", "()Lcom/moneyfarm/sections/portfolio/common/IsaCashBreakdownData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "SecondaryValueData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PerformanceOverviewData {
    public static final int $stable = 8;
    private final IsaCashBreakdownData isaCashBreakdown;
    private final PerformanceType performanceType;
    private final View.OnClickListener performanceTypeCta;
    private final SecondaryValueData secondaryValue;
    private final List<HistorySeries> series;
    private final boolean showPerformance;
    private final Function0<String> staticPerformanceLabelGetter;
    private final TimeFramesData timeFramesData;
    private final ValueBreakdownData valueBreakdown;

    public PerformanceOverviewData() {
        this(null, null, null, null, null, false, null, null, null, 511, null);
    }

    public static /* synthetic */ PerformanceOverviewData copy$default(PerformanceOverviewData performanceOverviewData, TimeFramesData timeFramesData, List list, SecondaryValueData secondaryValueData, PerformanceType performanceType, View.OnClickListener onClickListener, boolean z, Function0 function0, ValueBreakdownData valueBreakdownData, IsaCashBreakdownData isaCashBreakdownData, int i, Object obj) {
        if ((i & 1) != 0) {
            timeFramesData = performanceOverviewData.timeFramesData;
        }
        if ((i & 2) != 0) {
            list = performanceOverviewData.series;
        }
        if ((i & 4) != 0) {
            secondaryValueData = performanceOverviewData.secondaryValue;
        }
        if ((i & 8) != 0) {
            performanceType = performanceOverviewData.performanceType;
        }
        if ((i & 16) != 0) {
            onClickListener = performanceOverviewData.performanceTypeCta;
        }
        if ((i & 32) != 0) {
            z = performanceOverviewData.showPerformance;
        }
        if ((i & 64) != 0) {
            function0 = performanceOverviewData.staticPerformanceLabelGetter;
        }
        if ((i & 128) != 0) {
            valueBreakdownData = performanceOverviewData.valueBreakdown;
        }
        if ((i & 256) != 0) {
            isaCashBreakdownData = performanceOverviewData.isaCashBreakdown;
        }
        ValueBreakdownData valueBreakdownData2 = valueBreakdownData;
        IsaCashBreakdownData isaCashBreakdownData2 = isaCashBreakdownData;
        boolean z2 = z;
        Function0 function02 = function0;
        View.OnClickListener onClickListener2 = onClickListener;
        SecondaryValueData secondaryValueData2 = secondaryValueData;
        return performanceOverviewData.copy(timeFramesData, list, secondaryValueData2, performanceType, onClickListener2, z2, function02, valueBreakdownData2, isaCashBreakdownData2);
    }

    /* renamed from: component1, reason: from getter */
    public final TimeFramesData getTimeFramesData() {
        return this.timeFramesData;
    }

    public final List<HistorySeries> component2() {
        return this.series;
    }

    /* renamed from: component3, reason: from getter */
    public final SecondaryValueData getSecondaryValue() {
        return this.secondaryValue;
    }

    /* renamed from: component4, reason: from getter */
    public final PerformanceType getPerformanceType() {
        return this.performanceType;
    }

    /* renamed from: component5, reason: from getter */
    public final View.OnClickListener getPerformanceTypeCta() {
        return this.performanceTypeCta;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShowPerformance() {
        return this.showPerformance;
    }

    public final Function0<String> component7() {
        return this.staticPerformanceLabelGetter;
    }

    /* renamed from: component8, reason: from getter */
    public final ValueBreakdownData getValueBreakdown() {
        return this.valueBreakdown;
    }

    /* renamed from: component9, reason: from getter */
    public final IsaCashBreakdownData getIsaCashBreakdown() {
        return this.isaCashBreakdown;
    }

    public final PerformanceOverviewData copy(TimeFramesData timeFramesData, List<HistorySeries> series, SecondaryValueData secondaryValue, PerformanceType performanceType, View.OnClickListener performanceTypeCta, boolean showPerformance, Function0<String> staticPerformanceLabelGetter, ValueBreakdownData valueBreakdown, IsaCashBreakdownData isaCashBreakdown) {
        Intrinsics.checkNotNullParameter(timeFramesData, "timeFramesData");
        Intrinsics.checkNotNullParameter(series, "series");
        return new PerformanceOverviewData(timeFramesData, series, secondaryValue, performanceType, performanceTypeCta, showPerformance, staticPerformanceLabelGetter, valueBreakdown, isaCashBreakdown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceOverviewData)) {
            return false;
        }
        PerformanceOverviewData performanceOverviewData = (PerformanceOverviewData) other;
        return Intrinsics.areEqual(this.timeFramesData, performanceOverviewData.timeFramesData) && Intrinsics.areEqual(this.series, performanceOverviewData.series) && Intrinsics.areEqual(this.secondaryValue, performanceOverviewData.secondaryValue) && this.performanceType == performanceOverviewData.performanceType && Intrinsics.areEqual(this.performanceTypeCta, performanceOverviewData.performanceTypeCta) && this.showPerformance == performanceOverviewData.showPerformance && Intrinsics.areEqual(this.staticPerformanceLabelGetter, performanceOverviewData.staticPerformanceLabelGetter) && Intrinsics.areEqual(this.valueBreakdown, performanceOverviewData.valueBreakdown) && Intrinsics.areEqual(this.isaCashBreakdown, performanceOverviewData.isaCashBreakdown);
    }

    public int hashCode() {
        int hashCode = ((this.timeFramesData.hashCode() * 31) + this.series.hashCode()) * 31;
        SecondaryValueData secondaryValueData = this.secondaryValue;
        int hashCode2 = (hashCode + (secondaryValueData == null ? 0 : secondaryValueData.hashCode())) * 31;
        PerformanceType performanceType = this.performanceType;
        int hashCode3 = (hashCode2 + (performanceType == null ? 0 : performanceType.hashCode())) * 31;
        View.OnClickListener onClickListener = this.performanceTypeCta;
        int hashCode4 = (((hashCode3 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31) + Boolean.hashCode(this.showPerformance)) * 31;
        Function0<String> function0 = this.staticPerformanceLabelGetter;
        int hashCode5 = (hashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31;
        ValueBreakdownData valueBreakdownData = this.valueBreakdown;
        int hashCode6 = (hashCode5 + (valueBreakdownData == null ? 0 : valueBreakdownData.hashCode())) * 31;
        IsaCashBreakdownData isaCashBreakdownData = this.isaCashBreakdown;
        return hashCode6 + (isaCashBreakdownData != null ? isaCashBreakdownData.hashCode() : 0);
    }

    public String toString() {
        return "PerformanceOverviewData(timeFramesData=" + this.timeFramesData + ", series=" + this.series + ", secondaryValue=" + this.secondaryValue + ", performanceType=" + this.performanceType + ", performanceTypeCta=" + this.performanceTypeCta + ", showPerformance=" + this.showPerformance + ", staticPerformanceLabelGetter=" + this.staticPerformanceLabelGetter + ", valueBreakdown=" + this.valueBreakdown + ", isaCashBreakdown=" + this.isaCashBreakdown + ")";
    }

    public PerformanceOverviewData(TimeFramesData timeFramesData, List<HistorySeries> series, SecondaryValueData secondaryValueData, PerformanceType performanceType, View.OnClickListener onClickListener, boolean z, Function0<String> function0, ValueBreakdownData valueBreakdownData, IsaCashBreakdownData isaCashBreakdownData) {
        Intrinsics.checkNotNullParameter(timeFramesData, "timeFramesData");
        Intrinsics.checkNotNullParameter(series, "series");
        this.timeFramesData = timeFramesData;
        this.series = series;
        this.secondaryValue = secondaryValueData;
        this.performanceType = performanceType;
        this.performanceTypeCta = onClickListener;
        this.showPerformance = z;
        this.staticPerformanceLabelGetter = function0;
        this.valueBreakdown = valueBreakdownData;
        this.isaCashBreakdown = isaCashBreakdownData;
    }

    public /* synthetic */ PerformanceOverviewData(TimeFramesData timeFramesData, List list, SecondaryValueData secondaryValueData, PerformanceType performanceType, View.OnClickListener onClickListener, boolean z, Function0 function0, ValueBreakdownData valueBreakdownData, IsaCashBreakdownData isaCashBreakdownData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TimeFramesData(null, null, null, 0L, 0L, null, 63, null) : timeFramesData, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : secondaryValueData, (i & 8) != 0 ? null : performanceType, (i & 16) != 0 ? null : onClickListener, (i & 32) != 0 ? true : z, (i & 64) != 0 ? null : function0, (i & 128) != 0 ? null : valueBreakdownData, (i & 256) != 0 ? null : isaCashBreakdownData);
    }

    public final TimeFramesData getTimeFramesData() {
        return this.timeFramesData;
    }

    public final List<HistorySeries> getSeries() {
        return this.series;
    }

    public final SecondaryValueData getSecondaryValue() {
        return this.secondaryValue;
    }

    public final PerformanceType getPerformanceType() {
        return this.performanceType;
    }

    public final View.OnClickListener getPerformanceTypeCta() {
        return this.performanceTypeCta;
    }

    public final boolean getShowPerformance() {
        return this.showPerformance;
    }

    public final Function0<String> getStaticPerformanceLabelGetter() {
        return this.staticPerformanceLabelGetter;
    }

    public final ValueBreakdownData getValueBreakdown() {
        return this.valueBreakdown;
    }

    public final IsaCashBreakdownData getIsaCashBreakdown() {
        return this.isaCashBreakdown;
    }

    /* compiled from: PerformanceOverviewData.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/PerformanceOverviewData$SecondaryValueData;", "", "label", "", "values", "", "", "infoTitle", "infoDescription", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValues", "()Ljava/util/List;", "getInfoTitle", "getInfoDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SecondaryValueData {
        public static final int $stable = 8;
        private final String infoDescription;
        private final String infoTitle;
        private final String label;
        private final List<Double> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SecondaryValueData copy$default(SecondaryValueData secondaryValueData, String str, List list, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = secondaryValueData.label;
            }
            if ((i & 2) != 0) {
                list = secondaryValueData.values;
            }
            if ((i & 4) != 0) {
                str2 = secondaryValueData.infoTitle;
            }
            if ((i & 8) != 0) {
                str3 = secondaryValueData.infoDescription;
            }
            return secondaryValueData.copy(str, list, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final List<Double> component2() {
            return this.values;
        }

        /* renamed from: component3, reason: from getter */
        public final String getInfoTitle() {
            return this.infoTitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInfoDescription() {
            return this.infoDescription;
        }

        public final SecondaryValueData copy(String label, List<Double> values, String infoTitle, String infoDescription) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(values, "values");
            return new SecondaryValueData(label, values, infoTitle, infoDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondaryValueData)) {
                return false;
            }
            SecondaryValueData secondaryValueData = (SecondaryValueData) other;
            return Intrinsics.areEqual(this.label, secondaryValueData.label) && Intrinsics.areEqual(this.values, secondaryValueData.values) && Intrinsics.areEqual(this.infoTitle, secondaryValueData.infoTitle) && Intrinsics.areEqual(this.infoDescription, secondaryValueData.infoDescription);
        }

        public int hashCode() {
            int hashCode = ((this.label.hashCode() * 31) + this.values.hashCode()) * 31;
            String str = this.infoTitle;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.infoDescription;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SecondaryValueData(label=" + this.label + ", values=" + this.values + ", infoTitle=" + this.infoTitle + ", infoDescription=" + this.infoDescription + ")";
        }

        public SecondaryValueData(String label, List<Double> values, String str, String str2) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(values, "values");
            this.label = label;
            this.values = values;
            this.infoTitle = str;
            this.infoDescription = str2;
        }

        public /* synthetic */ SecondaryValueData(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }

        public final String getInfoDescription() {
            return this.infoDescription;
        }

        public final String getInfoTitle() {
            return this.infoTitle;
        }

        public final String getLabel() {
            return this.label;
        }

        public final List<Double> getValues() {
            return this.values;
        }
    }
}
