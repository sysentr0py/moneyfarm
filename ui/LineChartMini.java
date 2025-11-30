package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: LineChartMini.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ui/LineChartMini;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "PerformanceHistory", "Lcom/moneyfarm/ui/ExpectedPerformanceChart;", "Lcom/moneyfarm/ui/PastPerformanceChart;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class LineChartMini extends FrameLayout {
    public static final int $stable = 8;

    private LineChartMini(Context context) {
        this(context, null, 0, 6, null);
    }

    private LineChartMini(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ LineChartMini(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i);
    }

    public /* synthetic */ LineChartMini(Context context, AttributeSet attributeSet, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet);
    }

    public /* synthetic */ LineChartMini(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private LineChartMini(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public /* synthetic */ LineChartMini(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, null);
    }

    /* compiled from: LineChartMini.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/LineChartMini$PerformanceHistory;", "", StringLookupFactory.KEY_DATE, "Ljava/util/Date;", "value", "", "<init>", "(Ljava/util/Date;Ljava/lang/Number;)V", "getDate", "()Ljava/util/Date;", "getValue", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PerformanceHistory {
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
}
