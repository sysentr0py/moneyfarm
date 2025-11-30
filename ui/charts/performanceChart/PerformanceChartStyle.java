package com.moneyfarm.ui.charts.performanceChart;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceChart.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u000fJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u000fJ\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u000fJ\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u000fJ\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u000fJ\t\u0010'\u001a\u00020\u000bHÆ\u0003J`\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00062"}, d2 = {"Lcom/moneyfarm/ui/charts/performanceChart/PerformanceChartStyle;", "", "axisLineColor", "Landroidx/compose/ui/graphics/Color;", "infoBarColor", "tooltipDotBorderColor", "tooltipBackgroundColor", "tooltipTextColor", "tooltipTitleColor", "tooltipDescriptionColor", "tooltipTextStyle", "Landroidx/compose/ui/text/TextStyle;", "<init>", "(JJJJJJJLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAxisLineColor-0d7_KjU", "()J", "J", "getInfoBarColor-0d7_KjU", "getTooltipDotBorderColor-0d7_KjU", "getTooltipBackgroundColor-0d7_KjU", "getTooltipTextColor-0d7_KjU", "getTooltipTitleColor-0d7_KjU", "getTooltipDescriptionColor-0d7_KjU", "getTooltipTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "copy", "copy-MZa7t-8", "(JJJJJJJLandroidx/compose/ui/text/TextStyle;)Lcom/moneyfarm/ui/charts/performanceChart/PerformanceChartStyle;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PerformanceChartStyle {
    public static final int $stable = 0;
    private final long axisLineColor;
    private final long infoBarColor;
    private final long tooltipBackgroundColor;
    private final long tooltipDescriptionColor;
    private final long tooltipDotBorderColor;
    private final long tooltipTextColor;
    private final TextStyle tooltipTextStyle;
    private final long tooltipTitleColor;

    public /* synthetic */ PerformanceChartStyle(long j, long j2, long j3, long j4, long j5, long j6, long j7, TextStyle textStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, textStyle);
    }

    /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getAxisLineColor() {
        return this.axisLineColor;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getInfoBarColor() {
        return this.infoBarColor;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getTooltipDotBorderColor() {
        return this.tooltipDotBorderColor;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getTooltipBackgroundColor() {
        return this.tooltipBackgroundColor;
    }

    /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getTooltipTextColor() {
        return this.tooltipTextColor;
    }

    /* renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getTooltipTitleColor() {
        return this.tooltipTitleColor;
    }

    /* renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getTooltipDescriptionColor() {
        return this.tooltipDescriptionColor;
    }

    /* renamed from: component8, reason: from getter */
    public final TextStyle getTooltipTextStyle() {
        return this.tooltipTextStyle;
    }

    /* renamed from: copy-MZa7t-8, reason: not valid java name */
    public final PerformanceChartStyle m21277copyMZa7t8(long axisLineColor, long infoBarColor, long tooltipDotBorderColor, long tooltipBackgroundColor, long tooltipTextColor, long tooltipTitleColor, long tooltipDescriptionColor, TextStyle tooltipTextStyle) {
        Intrinsics.checkNotNullParameter(tooltipTextStyle, "tooltipTextStyle");
        return new PerformanceChartStyle(axisLineColor, infoBarColor, tooltipDotBorderColor, tooltipBackgroundColor, tooltipTextColor, tooltipTitleColor, tooltipDescriptionColor, tooltipTextStyle, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceChartStyle)) {
            return false;
        }
        PerformanceChartStyle performanceChartStyle = (PerformanceChartStyle) other;
        return Color.m6105equalsimpl0(this.axisLineColor, performanceChartStyle.axisLineColor) && Color.m6105equalsimpl0(this.infoBarColor, performanceChartStyle.infoBarColor) && Color.m6105equalsimpl0(this.tooltipDotBorderColor, performanceChartStyle.tooltipDotBorderColor) && Color.m6105equalsimpl0(this.tooltipBackgroundColor, performanceChartStyle.tooltipBackgroundColor) && Color.m6105equalsimpl0(this.tooltipTextColor, performanceChartStyle.tooltipTextColor) && Color.m6105equalsimpl0(this.tooltipTitleColor, performanceChartStyle.tooltipTitleColor) && Color.m6105equalsimpl0(this.tooltipDescriptionColor, performanceChartStyle.tooltipDescriptionColor) && Intrinsics.areEqual(this.tooltipTextStyle, performanceChartStyle.tooltipTextStyle);
    }

    public int hashCode() {
        return (((((((((((((Color.m6111hashCodeimpl(this.axisLineColor) * 31) + Color.m6111hashCodeimpl(this.infoBarColor)) * 31) + Color.m6111hashCodeimpl(this.tooltipDotBorderColor)) * 31) + Color.m6111hashCodeimpl(this.tooltipBackgroundColor)) * 31) + Color.m6111hashCodeimpl(this.tooltipTextColor)) * 31) + Color.m6111hashCodeimpl(this.tooltipTitleColor)) * 31) + Color.m6111hashCodeimpl(this.tooltipDescriptionColor)) * 31) + this.tooltipTextStyle.hashCode();
    }

    public String toString() {
        return "PerformanceChartStyle(axisLineColor=" + Color.m6112toStringimpl(this.axisLineColor) + ", infoBarColor=" + Color.m6112toStringimpl(this.infoBarColor) + ", tooltipDotBorderColor=" + Color.m6112toStringimpl(this.tooltipDotBorderColor) + ", tooltipBackgroundColor=" + Color.m6112toStringimpl(this.tooltipBackgroundColor) + ", tooltipTextColor=" + Color.m6112toStringimpl(this.tooltipTextColor) + ", tooltipTitleColor=" + Color.m6112toStringimpl(this.tooltipTitleColor) + ", tooltipDescriptionColor=" + Color.m6112toStringimpl(this.tooltipDescriptionColor) + ", tooltipTextStyle=" + this.tooltipTextStyle + ")";
    }

    private PerformanceChartStyle(long j, long j2, long j3, long j4, long j5, long j6, long j7, TextStyle tooltipTextStyle) {
        Intrinsics.checkNotNullParameter(tooltipTextStyle, "tooltipTextStyle");
        this.axisLineColor = j;
        this.infoBarColor = j2;
        this.tooltipDotBorderColor = j3;
        this.tooltipBackgroundColor = j4;
        this.tooltipTextColor = j5;
        this.tooltipTitleColor = j6;
        this.tooltipDescriptionColor = j7;
        this.tooltipTextStyle = tooltipTextStyle;
    }

    /* renamed from: getAxisLineColor-0d7_KjU, reason: not valid java name */
    public final long m21278getAxisLineColor0d7_KjU() {
        return this.axisLineColor;
    }

    /* renamed from: getInfoBarColor-0d7_KjU, reason: not valid java name */
    public final long m21279getInfoBarColor0d7_KjU() {
        return this.infoBarColor;
    }

    /* renamed from: getTooltipDotBorderColor-0d7_KjU, reason: not valid java name */
    public final long m21282getTooltipDotBorderColor0d7_KjU() {
        return this.tooltipDotBorderColor;
    }

    /* renamed from: getTooltipBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m21280getTooltipBackgroundColor0d7_KjU() {
        return this.tooltipBackgroundColor;
    }

    /* renamed from: getTooltipTextColor-0d7_KjU, reason: not valid java name */
    public final long m21283getTooltipTextColor0d7_KjU() {
        return this.tooltipTextColor;
    }

    /* renamed from: getTooltipTitleColor-0d7_KjU, reason: not valid java name */
    public final long m21284getTooltipTitleColor0d7_KjU() {
        return this.tooltipTitleColor;
    }

    /* renamed from: getTooltipDescriptionColor-0d7_KjU, reason: not valid java name */
    public final long m21281getTooltipDescriptionColor0d7_KjU() {
        return this.tooltipDescriptionColor;
    }

    public final TextStyle getTooltipTextStyle() {
        return this.tooltipTextStyle;
    }
}
