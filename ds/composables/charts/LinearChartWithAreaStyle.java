package com.moneyfarm.ds.composables.charts;

import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: IbbotsonChart.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u000bJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000bJB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006%"}, d2 = {"Lcom/moneyfarm/ds/composables/charts/LinearChartWithAreaStyle;", "", "firstLineColor", "Landroidx/compose/ui/graphics/Color;", "secondLineColor", "areaHighColor", "areaLowColor", "axisColor", "<init>", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFirstLineColor-0d7_KjU", "()J", "J", "getSecondLineColor-0d7_KjU", "getAreaHighColor-0d7_KjU", "getAreaLowColor-0d7_KjU", "getAxisColor-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "copy", "copy-t635Npw", "(JJJJJ)Lcom/moneyfarm/ds/composables/charts/LinearChartWithAreaStyle;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class LinearChartWithAreaStyle {
    public static final int $stable = 0;
    private final long areaHighColor;
    private final long areaLowColor;
    private final long axisColor;
    private final long firstLineColor;
    private final long secondLineColor;

    public /* synthetic */ LinearChartWithAreaStyle(long j, long j2, long j3, long j4, long j5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5);
    }

    /* renamed from: copy-t635Npw$default, reason: not valid java name */
    public static /* synthetic */ LinearChartWithAreaStyle m12279copyt635Npw$default(LinearChartWithAreaStyle linearChartWithAreaStyle, long j, long j2, long j3, long j4, long j5, int i, Object obj) {
        if ((i & 1) != 0) {
            j = linearChartWithAreaStyle.firstLineColor;
        }
        long j6 = j;
        if ((i & 2) != 0) {
            j2 = linearChartWithAreaStyle.secondLineColor;
        }
        return linearChartWithAreaStyle.m12285copyt635Npw(j6, j2, (i & 4) != 0 ? linearChartWithAreaStyle.areaHighColor : j3, (i & 8) != 0 ? linearChartWithAreaStyle.areaLowColor : j4, (i & 16) != 0 ? linearChartWithAreaStyle.axisColor : j5);
    }

    /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getFirstLineColor() {
        return this.firstLineColor;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondLineColor() {
        return this.secondLineColor;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getAreaHighColor() {
        return this.areaHighColor;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getAreaLowColor() {
        return this.areaLowColor;
    }

    /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getAxisColor() {
        return this.axisColor;
    }

    /* renamed from: copy-t635Npw, reason: not valid java name */
    public final LinearChartWithAreaStyle m12285copyt635Npw(long firstLineColor, long secondLineColor, long areaHighColor, long areaLowColor, long axisColor) {
        return new LinearChartWithAreaStyle(firstLineColor, secondLineColor, areaHighColor, areaLowColor, axisColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinearChartWithAreaStyle)) {
            return false;
        }
        LinearChartWithAreaStyle linearChartWithAreaStyle = (LinearChartWithAreaStyle) other;
        return Color.m6105equalsimpl0(this.firstLineColor, linearChartWithAreaStyle.firstLineColor) && Color.m6105equalsimpl0(this.secondLineColor, linearChartWithAreaStyle.secondLineColor) && Color.m6105equalsimpl0(this.areaHighColor, linearChartWithAreaStyle.areaHighColor) && Color.m6105equalsimpl0(this.areaLowColor, linearChartWithAreaStyle.areaLowColor) && Color.m6105equalsimpl0(this.axisColor, linearChartWithAreaStyle.axisColor);
    }

    public int hashCode() {
        return (((((((Color.m6111hashCodeimpl(this.firstLineColor) * 31) + Color.m6111hashCodeimpl(this.secondLineColor)) * 31) + Color.m6111hashCodeimpl(this.areaHighColor)) * 31) + Color.m6111hashCodeimpl(this.areaLowColor)) * 31) + Color.m6111hashCodeimpl(this.axisColor);
    }

    public String toString() {
        return "LinearChartWithAreaStyle(firstLineColor=" + Color.m6112toStringimpl(this.firstLineColor) + ", secondLineColor=" + Color.m6112toStringimpl(this.secondLineColor) + ", areaHighColor=" + Color.m6112toStringimpl(this.areaHighColor) + ", areaLowColor=" + Color.m6112toStringimpl(this.areaLowColor) + ", axisColor=" + Color.m6112toStringimpl(this.axisColor) + ")";
    }

    private LinearChartWithAreaStyle(long j, long j2, long j3, long j4, long j5) {
        this.firstLineColor = j;
        this.secondLineColor = j2;
        this.areaHighColor = j3;
        this.areaLowColor = j4;
        this.axisColor = j5;
    }

    /* renamed from: getAreaHighColor-0d7_KjU, reason: not valid java name */
    public final long m12286getAreaHighColor0d7_KjU() {
        return this.areaHighColor;
    }

    /* renamed from: getAreaLowColor-0d7_KjU, reason: not valid java name */
    public final long m12287getAreaLowColor0d7_KjU() {
        return this.areaLowColor;
    }

    /* renamed from: getAxisColor-0d7_KjU, reason: not valid java name */
    public final long m12288getAxisColor0d7_KjU() {
        return this.axisColor;
    }

    /* renamed from: getFirstLineColor-0d7_KjU, reason: not valid java name */
    public final long m12289getFirstLineColor0d7_KjU() {
        return this.firstLineColor;
    }

    /* renamed from: getSecondLineColor-0d7_KjU, reason: not valid java name */
    public final long m12290getSecondLineColor0d7_KjU() {
        return this.secondLineColor;
    }
}
