package com.moneyfarm.ui.portfolio.uimodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PerformanceHistory.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "value", "", "<init>", "(Ljava/util/Date;Ljava/lang/Number;)V", "getDate", "()Ljava/util/Date;", "getValue", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PerformanceHistory {
    public static final int $stable = 8;
    private final Date date;
    private final Number value;

    public static /* synthetic */ PerformanceHistory copy$default(PerformanceHistory performanceHistory, Date date, Number number, int i, Object obj) {
        if ((i & 1) != 0) {
            date = performanceHistory.date;
        }
        if ((i & 2) != 0) {
            number = performanceHistory.value;
        }
        return performanceHistory.copy(date, number);
    }

    /* renamed from: component1, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getValue() {
        return this.value;
    }

    public final PerformanceHistory copy(Date date, Number value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new PerformanceHistory(date, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceHistory)) {
            return false;
        }
        PerformanceHistory performanceHistory = (PerformanceHistory) other;
        return Intrinsics.areEqual(this.date, performanceHistory.date) && Intrinsics.areEqual(this.value, performanceHistory.value);
    }

    public int hashCode() {
        Date date = this.date;
        return ((date == null ? 0 : date.hashCode()) * 31) + this.value.hashCode();
    }

    public String toString() {
        return "PerformanceHistory(date=" + this.date + ", value=" + this.value + ")";
    }

    public PerformanceHistory(Date date, Number value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.date = date;
        this.value = value;
    }

    public final Date getDate() {
        return this.date;
    }

    public final Number getValue() {
        return this.value;
    }
}
