package com.moneyfarm.performance;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PerformanceTraceKey.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/performance/PerformanceTraceKey;", "", "traceId", "", "<init>", "(Ljava/lang/String;)V", "getTraceId", "()Ljava/lang/String;", "UiDashboardLoading", "DataDashboardLoading", "Lcom/moneyfarm/performance/PerformanceTraceKey$DataDashboardLoading;", "Lcom/moneyfarm/performance/PerformanceTraceKey$UiDashboardLoading;", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class PerformanceTraceKey {
    private final String traceId;

    public /* synthetic */ PerformanceTraceKey(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* compiled from: PerformanceTraceKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/performance/PerformanceTraceKey$UiDashboardLoading;", "Lcom/moneyfarm/performance/PerformanceTraceKey;", "<init>", "()V", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class UiDashboardLoading extends PerformanceTraceKey {
        public static final UiDashboardLoading INSTANCE = new UiDashboardLoading();

        private UiDashboardLoading() {
            super("timing_ui_dashboard_loading", null);
        }
    }

    private PerformanceTraceKey(String str) {
        this.traceId = str;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    /* compiled from: PerformanceTraceKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/performance/PerformanceTraceKey$DataDashboardLoading;", "Lcom/moneyfarm/performance/PerformanceTraceKey;", "<init>", "()V", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DataDashboardLoading extends PerformanceTraceKey {
        public static final DataDashboardLoading INSTANCE = new DataDashboardLoading();

        private DataDashboardLoading() {
            super("timing_data_user_loading", null);
        }
    }
}
