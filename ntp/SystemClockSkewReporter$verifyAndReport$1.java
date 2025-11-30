package com.moneyfarm.ntp;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SystemClockSkewReporter.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ntp.SystemClockSkewReporter", f = "SystemClockSkewReporter.kt", i = {0}, l = {26}, m = "verifyAndReport", n = {"currentSystemTime"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class SystemClockSkewReporter$verifyAndReport$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SystemClockSkewReporter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemClockSkewReporter$verifyAndReport$1(SystemClockSkewReporter systemClockSkewReporter, Continuation<? super SystemClockSkewReporter$verifyAndReport$1> continuation) {
        super(continuation);
        this.this$0 = systemClockSkewReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.verifyAndReport(this);
    }
}
