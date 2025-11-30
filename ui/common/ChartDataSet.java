package com.moneyfarm.ui.common;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.data.Entry;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsLinearChart.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/moneyfarm/ui/common/ChartDataSet;", "", "fullData", "", "Lcom/github/mikephil/charting/data/Entry;", "lineColorRes", "", "highlighted", "", "fillColorRes", "fillDrawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(Ljava/util/List;IZLjava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "getFullData", "()Ljava/util/List;", "getLineColorRes", "()I", "getHighlighted", "()Z", "getFillColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFillDrawable", "()Landroid/graphics/drawable/Drawable;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;IZLjava/lang/Integer;Landroid/graphics/drawable/Drawable;)Lcom/moneyfarm/ui/common/ChartDataSet;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class ChartDataSet {
    public static final int $stable = 8;
    private final Integer fillColorRes;
    private final Drawable fillDrawable;
    private final List<Entry> fullData;
    private final boolean highlighted;
    private final int lineColorRes;

    public static /* synthetic */ ChartDataSet copy$default(ChartDataSet chartDataSet, List list, int i, boolean z, Integer num, Drawable drawable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = chartDataSet.fullData;
        }
        if ((i2 & 2) != 0) {
            i = chartDataSet.lineColorRes;
        }
        if ((i2 & 4) != 0) {
            z = chartDataSet.highlighted;
        }
        if ((i2 & 8) != 0) {
            num = chartDataSet.fillColorRes;
        }
        if ((i2 & 16) != 0) {
            drawable = chartDataSet.fillDrawable;
        }
        Drawable drawable2 = drawable;
        boolean z2 = z;
        return chartDataSet.copy(list, i, z2, num, drawable2);
    }

    public final List<Entry> component1() {
        return this.fullData;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLineColorRes() {
        return this.lineColorRes;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHighlighted() {
        return this.highlighted;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getFillColorRes() {
        return this.fillColorRes;
    }

    /* renamed from: component5, reason: from getter */
    public final Drawable getFillDrawable() {
        return this.fillDrawable;
    }

    public final ChartDataSet copy(List<? extends Entry> fullData, int lineColorRes, boolean highlighted, Integer fillColorRes, Drawable fillDrawable) {
        Intrinsics.checkNotNullParameter(fullData, "fullData");
        return new ChartDataSet(fullData, lineColorRes, highlighted, fillColorRes, fillDrawable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartDataSet)) {
            return false;
        }
        ChartDataSet chartDataSet = (ChartDataSet) other;
        return Intrinsics.areEqual(this.fullData, chartDataSet.fullData) && this.lineColorRes == chartDataSet.lineColorRes && this.highlighted == chartDataSet.highlighted && Intrinsics.areEqual(this.fillColorRes, chartDataSet.fillColorRes) && Intrinsics.areEqual(this.fillDrawable, chartDataSet.fillDrawable);
    }

    public int hashCode() {
        int hashCode = ((((this.fullData.hashCode() * 31) + Integer.hashCode(this.lineColorRes)) * 31) + Boolean.hashCode(this.highlighted)) * 31;
        Integer num = this.fillColorRes;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Drawable drawable = this.fillDrawable;
        return hashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        return "ChartDataSet(fullData=" + this.fullData + ", lineColorRes=" + this.lineColorRes + ", highlighted=" + this.highlighted + ", fillColorRes=" + this.fillColorRes + ", fillDrawable=" + this.fillDrawable + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChartDataSet(List<? extends Entry> fullData, int i, boolean z, Integer num, Drawable drawable) {
        Intrinsics.checkNotNullParameter(fullData, "fullData");
        this.fullData = fullData;
        this.lineColorRes = i;
        this.highlighted = z;
        this.fillColorRes = num;
        this.fillDrawable = drawable;
    }

    public /* synthetic */ ChartDataSet(List list, int i, boolean z, Integer num, Drawable drawable, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, z, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : drawable);
    }

    public final Integer getFillColorRes() {
        return this.fillColorRes;
    }

    public final Drawable getFillDrawable() {
        return this.fillDrawable;
    }

    public final List<Entry> getFullData() {
        return this.fullData;
    }

    public final boolean getHighlighted() {
        return this.highlighted;
    }

    public final int getLineColorRes() {
        return this.lineColorRes;
    }
}
