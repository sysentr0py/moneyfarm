package com.moneyfarm.performance.impl;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.performance.wrapper.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirebaseTraceImpl.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/performance/impl/FirebaseTraceImpl;", "Lcom/moneyfarm/performance/wrapper/Trace;", "trace", "Lcom/google/firebase/perf/metrics/Trace;", "<init>", "(Lcom/google/firebase/perf/metrics/Trace;)V", "start", "", "stop", "putAttribute", "key", "", "value", "performance_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FirebaseTraceImpl implements Trace {
    private final com.google.firebase.perf.metrics.Trace trace;

    public FirebaseTraceImpl(com.google.firebase.perf.metrics.Trace trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.trace = trace;
    }

    @Override // com.moneyfarm.performance.wrapper.Trace
    public void start() {
        this.trace.start();
    }

    @Override // com.moneyfarm.performance.wrapper.Trace
    public void stop() {
        this.trace.stop();
    }

    @Override // com.moneyfarm.performance.wrapper.Trace
    public void putAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.trace.putAttribute(key, value);
    }
}
