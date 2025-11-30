package com.moneyfarm.performance.wrapper;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.performance.PerformanceTraceKey;
import kotlin.Metadata;

/* compiled from: PerformanceTracer.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/performance/wrapper/PerformanceTracer;", "", "newTrace", "Lcom/moneyfarm/performance/wrapper/Trace;", "trace", "Lcom/moneyfarm/performance/PerformanceTraceKey;", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PerformanceTracer {
    Trace newTrace(PerformanceTraceKey trace);
}
