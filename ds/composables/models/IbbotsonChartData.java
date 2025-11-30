package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IbbotsonChartData.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010 J\t\u0010-\u001a\u00020\u0012HÆ\u0003J\u0088\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "", "projectionLine", "Lcom/moneyfarm/ds/composables/models/ProjectionLine;", "contributionLine", "Lcom/moneyfarm/ds/composables/models/ContributionLine;", "firstHistoricalPoint", "Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;", "Ljava/math/BigDecimal;", "latestHistoricalPoint", "xLabels", "", "Ljava/util/Date;", "yLabels", "", "latestProjectionValue", "latestContributionValue", "currencyCode", "", "<init>", "(Lcom/moneyfarm/ds/composables/models/ProjectionLine;Lcom/moneyfarm/ds/composables/models/ContributionLine;Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getProjectionLine", "()Lcom/moneyfarm/ds/composables/models/ProjectionLine;", "getContributionLine", "()Lcom/moneyfarm/ds/composables/models/ContributionLine;", "getFirstHistoricalPoint", "()Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;", "getLatestHistoricalPoint", "getXLabels", "()Ljava/util/List;", "getYLabels", "getLatestProjectionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatestContributionValue", "getCurrencyCode", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/moneyfarm/ds/composables/models/ProjectionLine;Lcom/moneyfarm/ds/composables/models/ContributionLine;Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class IbbotsonChartData {
    public static final int $stable = 8;
    private final ContributionLine contributionLine;
    private final String currencyCode;
    private final HistoricalChartPoint<BigDecimal> firstHistoricalPoint;
    private final Double latestContributionValue;
    private final HistoricalChartPoint<BigDecimal> latestHistoricalPoint;
    private final Double latestProjectionValue;
    private final ProjectionLine projectionLine;
    private final List<Date> xLabels;
    private final List<Double> yLabels;

    public static /* synthetic */ IbbotsonChartData copy$default(IbbotsonChartData ibbotsonChartData, ProjectionLine projectionLine, ContributionLine contributionLine, HistoricalChartPoint historicalChartPoint, HistoricalChartPoint historicalChartPoint2, List list, List list2, Double d, Double d2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            projectionLine = ibbotsonChartData.projectionLine;
        }
        if ((i & 2) != 0) {
            contributionLine = ibbotsonChartData.contributionLine;
        }
        if ((i & 4) != 0) {
            historicalChartPoint = ibbotsonChartData.firstHistoricalPoint;
        }
        if ((i & 8) != 0) {
            historicalChartPoint2 = ibbotsonChartData.latestHistoricalPoint;
        }
        if ((i & 16) != 0) {
            list = ibbotsonChartData.xLabels;
        }
        if ((i & 32) != 0) {
            list2 = ibbotsonChartData.yLabels;
        }
        if ((i & 64) != 0) {
            d = ibbotsonChartData.latestProjectionValue;
        }
        if ((i & 128) != 0) {
            d2 = ibbotsonChartData.latestContributionValue;
        }
        if ((i & 256) != 0) {
            str = ibbotsonChartData.currencyCode;
        }
        Double d3 = d2;
        String str2 = str;
        List list3 = list2;
        Double d4 = d;
        List list4 = list;
        HistoricalChartPoint historicalChartPoint3 = historicalChartPoint;
        return ibbotsonChartData.copy(projectionLine, contributionLine, historicalChartPoint3, historicalChartPoint2, list4, list3, d4, d3, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final ProjectionLine getProjectionLine() {
        return this.projectionLine;
    }

    /* renamed from: component2, reason: from getter */
    public final ContributionLine getContributionLine() {
        return this.contributionLine;
    }

    public final HistoricalChartPoint<BigDecimal> component3() {
        return this.firstHistoricalPoint;
    }

    public final HistoricalChartPoint<BigDecimal> component4() {
        return this.latestHistoricalPoint;
    }

    public final List<Date> component5() {
        return this.xLabels;
    }

    public final List<Double> component6() {
        return this.yLabels;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLatestProjectionValue() {
        return this.latestProjectionValue;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLatestContributionValue() {
        return this.latestContributionValue;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final IbbotsonChartData copy(ProjectionLine projectionLine, ContributionLine contributionLine, HistoricalChartPoint<BigDecimal> firstHistoricalPoint, HistoricalChartPoint<BigDecimal> latestHistoricalPoint, List<? extends Date> xLabels, List<Double> yLabels, Double latestProjectionValue, Double latestContributionValue, String currencyCode) {
        Intrinsics.checkNotNullParameter(projectionLine, "projectionLine");
        Intrinsics.checkNotNullParameter(contributionLine, "contributionLine");
        Intrinsics.checkNotNullParameter(xLabels, "xLabels");
        Intrinsics.checkNotNullParameter(yLabels, "yLabels");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        return new IbbotsonChartData(projectionLine, contributionLine, firstHistoricalPoint, latestHistoricalPoint, xLabels, yLabels, latestProjectionValue, latestContributionValue, currencyCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IbbotsonChartData)) {
            return false;
        }
        IbbotsonChartData ibbotsonChartData = (IbbotsonChartData) other;
        return Intrinsics.areEqual(this.projectionLine, ibbotsonChartData.projectionLine) && Intrinsics.areEqual(this.contributionLine, ibbotsonChartData.contributionLine) && Intrinsics.areEqual(this.firstHistoricalPoint, ibbotsonChartData.firstHistoricalPoint) && Intrinsics.areEqual(this.latestHistoricalPoint, ibbotsonChartData.latestHistoricalPoint) && Intrinsics.areEqual(this.xLabels, ibbotsonChartData.xLabels) && Intrinsics.areEqual(this.yLabels, ibbotsonChartData.yLabels) && Intrinsics.areEqual((Object) this.latestProjectionValue, (Object) ibbotsonChartData.latestProjectionValue) && Intrinsics.areEqual((Object) this.latestContributionValue, (Object) ibbotsonChartData.latestContributionValue) && Intrinsics.areEqual(this.currencyCode, ibbotsonChartData.currencyCode);
    }

    public int hashCode() {
        int hashCode = ((this.projectionLine.hashCode() * 31) + this.contributionLine.hashCode()) * 31;
        HistoricalChartPoint<BigDecimal> historicalChartPoint = this.firstHistoricalPoint;
        int hashCode2 = (hashCode + (historicalChartPoint == null ? 0 : historicalChartPoint.hashCode())) * 31;
        HistoricalChartPoint<BigDecimal> historicalChartPoint2 = this.latestHistoricalPoint;
        int hashCode3 = (((((hashCode2 + (historicalChartPoint2 == null ? 0 : historicalChartPoint2.hashCode())) * 31) + this.xLabels.hashCode()) * 31) + this.yLabels.hashCode()) * 31;
        Double d = this.latestProjectionValue;
        int hashCode4 = (hashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.latestContributionValue;
        return ((hashCode4 + (d2 != null ? d2.hashCode() : 0)) * 31) + this.currencyCode.hashCode();
    }

    public String toString() {
        return "IbbotsonChartData(projectionLine=" + this.projectionLine + ", contributionLine=" + this.contributionLine + ", firstHistoricalPoint=" + this.firstHistoricalPoint + ", latestHistoricalPoint=" + this.latestHistoricalPoint + ", xLabels=" + this.xLabels + ", yLabels=" + this.yLabels + ", latestProjectionValue=" + this.latestProjectionValue + ", latestContributionValue=" + this.latestContributionValue + ", currencyCode=" + this.currencyCode + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IbbotsonChartData(ProjectionLine projectionLine, ContributionLine contributionLine, HistoricalChartPoint<BigDecimal> historicalChartPoint, HistoricalChartPoint<BigDecimal> historicalChartPoint2, List<? extends Date> xLabels, List<Double> yLabels, Double d, Double d2, String currencyCode) {
        Intrinsics.checkNotNullParameter(projectionLine, "projectionLine");
        Intrinsics.checkNotNullParameter(contributionLine, "contributionLine");
        Intrinsics.checkNotNullParameter(xLabels, "xLabels");
        Intrinsics.checkNotNullParameter(yLabels, "yLabels");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        this.projectionLine = projectionLine;
        this.contributionLine = contributionLine;
        this.firstHistoricalPoint = historicalChartPoint;
        this.latestHistoricalPoint = historicalChartPoint2;
        this.xLabels = xLabels;
        this.yLabels = yLabels;
        this.latestProjectionValue = d;
        this.latestContributionValue = d2;
        this.currencyCode = currencyCode;
    }

    public final ProjectionLine getProjectionLine() {
        return this.projectionLine;
    }

    public final ContributionLine getContributionLine() {
        return this.contributionLine;
    }

    public final HistoricalChartPoint<BigDecimal> getFirstHistoricalPoint() {
        return this.firstHistoricalPoint;
    }

    public final HistoricalChartPoint<BigDecimal> getLatestHistoricalPoint() {
        return this.latestHistoricalPoint;
    }

    public final List<Date> getXLabels() {
        return this.xLabels;
    }

    public final List<Double> getYLabels() {
        return this.yLabels;
    }

    public final Double getLatestProjectionValue() {
        return this.latestProjectionValue;
    }

    public final Double getLatestContributionValue() {
        return this.latestContributionValue;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }
}
