package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {1037, 1041}, m = "sendRecurringOrderRequest", n = {"tradingAmount", "raise$iv$iv$iv", "$this$sendRecurringOrderRequest_u24lambda_u2453", "recurringOrderId", "recurringOrderDayOfMonth", "update", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentTradingViewModel$sendRecurringOrderRequest$2", "tradingAmount", "recurringOrderDayOfMonth", "update"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1", "I$2", "I$3", "I$4", "L$0", "I$0", "Z$0"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$sendRecurringOrderRequest$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$sendRecurringOrderRequest$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$sendRecurringOrderRequest$1> continuation) {
        super(continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object sendRecurringOrderRequest;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendRecurringOrderRequest = this.this$0.sendRecurringOrderRequest(null, 0, false, this);
        return sendRecurringOrderRequest;
    }
}
