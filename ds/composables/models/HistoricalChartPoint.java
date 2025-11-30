package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import io.sentry.protocol.Request;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: IbbotsonChartData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;", ExifInterface.GPS_DIRECTION_TRUE, "", StringLookupFactory.KEY_DATE, "Ljava/time/LocalDate;", "value", "<init>", "(Ljava/time/LocalDate;Ljava/lang/Object;)V", "getDate", "()Ljava/time/LocalDate;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/time/LocalDate;Ljava/lang/Object;)Lcom/moneyfarm/ds/composables/models/HistoricalChartPoint;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class HistoricalChartPoint<T> {
    public static final int $stable = 8;
    private final LocalDate date;
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HistoricalChartPoint copy$default(HistoricalChartPoint historicalChartPoint, LocalDate localDate, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            localDate = historicalChartPoint.date;
        }
        if ((i & 2) != 0) {
            obj = historicalChartPoint.value;
        }
        return historicalChartPoint.copy(localDate, obj);
    }

    /* renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    public final T component2() {
        return this.value;
    }

    public final HistoricalChartPoint<T> copy(LocalDate date, T value) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new HistoricalChartPoint<>(date, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoricalChartPoint)) {
            return false;
        }
        HistoricalChartPoint historicalChartPoint = (HistoricalChartPoint) other;
        return Intrinsics.areEqual(this.date, historicalChartPoint.date) && Intrinsics.areEqual(this.value, historicalChartPoint.value);
    }

    public int hashCode() {
        int hashCode = this.date.hashCode() * 31;
        T t = this.value;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "HistoricalChartPoint(date=" + this.date + ", value=" + this.value + ")";
    }

    public HistoricalChartPoint(LocalDate date, T t) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
        this.value = t;
    }

    public final LocalDate getDate() {
        return this.date;
    }

    public final T getValue() {
        return this.value;
    }
}
