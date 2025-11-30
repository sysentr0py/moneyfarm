package com.moneyfarm.ui.charts.performanceChart;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChartEntry.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ui/charts/performanceChart/ChartEntry;", ExifInterface.GPS_DIRECTION_TRUE, "", "index", "", "y", "", "item", "<init>", "(IFLjava/lang/Object;)V", "getIndex", "()I", "getY", "()F", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(IFLjava/lang/Object;)Lcom/moneyfarm/ui/charts/performanceChart/ChartEntry;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class ChartEntry<T> {
    public static final int $stable = 0;
    private final int index;
    private final T item;
    private final float y;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartEntry copy$default(ChartEntry chartEntry, int i, float f, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = chartEntry.index;
        }
        if ((i2 & 2) != 0) {
            f = chartEntry.y;
        }
        if ((i2 & 4) != 0) {
            obj = chartEntry.item;
        }
        return chartEntry.copy(i, f, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final T component3() {
        return this.item;
    }

    public final ChartEntry<T> copy(int index, float y, T item) {
        return new ChartEntry<>(index, y, item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartEntry)) {
            return false;
        }
        ChartEntry chartEntry = (ChartEntry) other;
        return this.index == chartEntry.index && Float.compare(this.y, chartEntry.y) == 0 && Intrinsics.areEqual(this.item, chartEntry.item);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.index) * 31) + Float.hashCode(this.y)) * 31;
        T t = this.item;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "ChartEntry(index=" + this.index + ", y=" + this.y + ", item=" + this.item + ")";
    }

    public ChartEntry(int i, float f, T t) {
        this.index = i;
        this.y = f;
        this.item = t;
    }

    public final int getIndex() {
        return this.index;
    }

    public final T getItem() {
        return this.item;
    }

    public final float getY() {
        return this.y;
    }
}
