package com.moneyfarm.ui.charts.performanceChart;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PerformanceChart.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/charts/performanceChart/TooltipLayoutInfo;", "", "rectLeft", "", "rectTop", "rectRight", "rectBottom", "titleY", "descY", "rectWidth", "rectHeight", "<init>", "(FFFFFFFF)V", "getRectLeft", "()F", "getRectTop", "getRectRight", "getRectBottom", "getTitleY", "getDescY", "getRectWidth", "getRectHeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TooltipLayoutInfo {
    private final float descY;
    private final float rectBottom;
    private final float rectHeight;
    private final float rectLeft;
    private final float rectRight;
    private final float rectTop;
    private final float rectWidth;
    private final float titleY;

    public static /* synthetic */ TooltipLayoutInfo copy$default(TooltipLayoutInfo tooltipLayoutInfo, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, Object obj) {
        if ((i & 1) != 0) {
            f = tooltipLayoutInfo.rectLeft;
        }
        if ((i & 2) != 0) {
            f2 = tooltipLayoutInfo.rectTop;
        }
        if ((i & 4) != 0) {
            f3 = tooltipLayoutInfo.rectRight;
        }
        if ((i & 8) != 0) {
            f4 = tooltipLayoutInfo.rectBottom;
        }
        if ((i & 16) != 0) {
            f5 = tooltipLayoutInfo.titleY;
        }
        if ((i & 32) != 0) {
            f6 = tooltipLayoutInfo.descY;
        }
        if ((i & 64) != 0) {
            f7 = tooltipLayoutInfo.rectWidth;
        }
        if ((i & 128) != 0) {
            f8 = tooltipLayoutInfo.rectHeight;
        }
        float f9 = f7;
        float f10 = f8;
        float f11 = f5;
        float f12 = f6;
        return tooltipLayoutInfo.copy(f, f2, f3, f4, f11, f12, f9, f10);
    }

    /* renamed from: component1, reason: from getter */
    public final float getRectLeft() {
        return this.rectLeft;
    }

    /* renamed from: component2, reason: from getter */
    public final float getRectTop() {
        return this.rectTop;
    }

    /* renamed from: component3, reason: from getter */
    public final float getRectRight() {
        return this.rectRight;
    }

    /* renamed from: component4, reason: from getter */
    public final float getRectBottom() {
        return this.rectBottom;
    }

    /* renamed from: component5, reason: from getter */
    public final float getTitleY() {
        return this.titleY;
    }

    /* renamed from: component6, reason: from getter */
    public final float getDescY() {
        return this.descY;
    }

    /* renamed from: component7, reason: from getter */
    public final float getRectWidth() {
        return this.rectWidth;
    }

    /* renamed from: component8, reason: from getter */
    public final float getRectHeight() {
        return this.rectHeight;
    }

    public final TooltipLayoutInfo copy(float rectLeft, float rectTop, float rectRight, float rectBottom, float titleY, float descY, float rectWidth, float rectHeight) {
        return new TooltipLayoutInfo(rectLeft, rectTop, rectRight, rectBottom, titleY, descY, rectWidth, rectHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipLayoutInfo)) {
            return false;
        }
        TooltipLayoutInfo tooltipLayoutInfo = (TooltipLayoutInfo) other;
        return Float.compare(this.rectLeft, tooltipLayoutInfo.rectLeft) == 0 && Float.compare(this.rectTop, tooltipLayoutInfo.rectTop) == 0 && Float.compare(this.rectRight, tooltipLayoutInfo.rectRight) == 0 && Float.compare(this.rectBottom, tooltipLayoutInfo.rectBottom) == 0 && Float.compare(this.titleY, tooltipLayoutInfo.titleY) == 0 && Float.compare(this.descY, tooltipLayoutInfo.descY) == 0 && Float.compare(this.rectWidth, tooltipLayoutInfo.rectWidth) == 0 && Float.compare(this.rectHeight, tooltipLayoutInfo.rectHeight) == 0;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.rectLeft) * 31) + Float.hashCode(this.rectTop)) * 31) + Float.hashCode(this.rectRight)) * 31) + Float.hashCode(this.rectBottom)) * 31) + Float.hashCode(this.titleY)) * 31) + Float.hashCode(this.descY)) * 31) + Float.hashCode(this.rectWidth)) * 31) + Float.hashCode(this.rectHeight);
    }

    public String toString() {
        return "TooltipLayoutInfo(rectLeft=" + this.rectLeft + ", rectTop=" + this.rectTop + ", rectRight=" + this.rectRight + ", rectBottom=" + this.rectBottom + ", titleY=" + this.titleY + ", descY=" + this.descY + ", rectWidth=" + this.rectWidth + ", rectHeight=" + this.rectHeight + ")";
    }

    public TooltipLayoutInfo(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.rectLeft = f;
        this.rectTop = f2;
        this.rectRight = f3;
        this.rectBottom = f4;
        this.titleY = f5;
        this.descY = f6;
        this.rectWidth = f7;
        this.rectHeight = f8;
    }

    public final float getRectLeft() {
        return this.rectLeft;
    }

    public final float getRectTop() {
        return this.rectTop;
    }

    public final float getRectRight() {
        return this.rectRight;
    }

    public final float getRectBottom() {
        return this.rectBottom;
    }

    public final float getTitleY() {
        return this.titleY;
    }

    public final float getDescY() {
        return this.descY;
    }

    public final float getRectWidth() {
        return this.rectWidth;
    }

    public final float getRectHeight() {
        return this.rectHeight;
    }
}
