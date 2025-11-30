package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, PointerIconCompat.TYPE_COPY}, m = "sendRecurringOrder", n = {"tradingAmount", "update", "recurringOrderDayOfMonth", "tradingAmount", "update", "recurringOrderDayOfMonth"}, s = {"L$0", "Z$0", "I$0", "L$0", "Z$0", "I$0"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$sendRecurringOrder$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$sendRecurringOrder$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$sendRecurringOrder$1> continuation) {
        super(continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object sendRecurringOrder;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendRecurringOrder = this.this$0.sendRecurringOrder(null, false, this);
        return sendRecurringOrder;
    }
}
