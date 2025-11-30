package com.moneyfarm.performance.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.Firebase;
import com.google.firebase.perf.PerformanceKt;
import com.moneyfarm.performance.PerformanceTraceKey;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import com.moneyfarm.performance.wrapper.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirebasePerformanceImpl.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/performance/impl/FirebasePerformanceImpl;", "Lcom/moneyfarm/performance/wrapper/PerformanceTracer;", "<init>", "()V", "newTrace", "Lcom/moneyfarm/performance/wrapper/Trace;", "trace", "Lcom/moneyfarm/performance/PerformanceTraceKey;", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FirebasePerformanceImpl implements PerformanceTracer {
    @Override // com.moneyfarm.performance.wrapper.PerformanceTracer
    public Trace newTrace(PerformanceTraceKey trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        com.google.firebase.perf.metrics.Trace newTrace = PerformanceKt.getPerformance(Firebase.INSTANCE).newTrace(trace.getTraceId());
        Intrinsics.checkNotNullExpressionValue(newTrace, "newTrace(...)");
        return new FirebaseTraceImpl(newTrace);
    }
}
