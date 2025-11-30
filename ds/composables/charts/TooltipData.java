package com.moneyfarm.ds.composables.charts;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: IbbotsonChart.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/moneyfarm/ds/composables/charts/TooltipData;", "", "x", "", "projectionValue", "", "contributionValue", StringLookupFactory.KEY_DATE, "Ljava/time/LocalDate;", "<init>", "(FLjava/lang/Double;Ljava/lang/Double;Ljava/time/LocalDate;)V", "getX", "()F", "getProjectionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getContributionValue", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "copy", "(FLjava/lang/Double;Ljava/lang/Double;Ljava/time/LocalDate;)Lcom/moneyfarm/ds/composables/charts/TooltipData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TooltipData {
    public static final int $stable = 8;
    private final Double contributionValue;
    private final LocalDate date;
    private final Double projectionValue;
    private final float x;

    public static /* synthetic */ TooltipData copy$default(TooltipData tooltipData, float f, Double d, Double d2, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            f = tooltipData.x;
        }
        if ((i & 2) != 0) {
            d = tooltipData.projectionValue;
        }
        if ((i & 4) != 0) {
            d2 = tooltipData.contributionValue;
        }
        if ((i & 8) != 0) {
            localDate = tooltipData.date;
        }
        return tooltipData.copy(f, d, d2, localDate);
    }

    /* renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getProjectionValue() {
        return this.projectionValue;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getContributionValue() {
        return this.contributionValue;
    }

    /* renamed from: component4, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    public final TooltipData copy(float x, Double projectionValue, Double contributionValue, LocalDate date) {
        return new TooltipData(x, projectionValue, contributionValue, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipData)) {
            return false;
        }
        TooltipData tooltipData = (TooltipData) other;
        return Float.compare(this.x, tooltipData.x) == 0 && Intrinsics.areEqual((Object) this.projectionValue, (Object) tooltipData.projectionValue) && Intrinsics.areEqual((Object) this.contributionValue, (Object) tooltipData.contributionValue) && Intrinsics.areEqual(this.date, tooltipData.date);
    }

    public int hashCode() {
        int hashCode = Float.hashCode(this.x) * 31;
        Double d = this.projectionValue;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.contributionValue;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        LocalDate localDate = this.date;
        return hashCode3 + (localDate != null ? localDate.hashCode() : 0);
    }

    public String toString() {
        return "TooltipData(x=" + this.x + ", projectionValue=" + this.projectionValue + ", contributionValue=" + this.contributionValue + ", date=" + this.date + ")";
    }

    public TooltipData(float f, Double d, Double d2, LocalDate localDate) {
        this.x = f;
        this.projectionValue = d;
        this.contributionValue = d2;
        this.date = localDate;
    }

    public final Double getContributionValue() {
        return this.contributionValue;
    }

    public final LocalDate getDate() {
        return this.date;
    }

    public final Double getProjectionValue() {
        return this.projectionValue;
    }

    public final float getX() {
        return this.x;
    }
}
