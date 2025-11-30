package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1423}, m = "getVolatilityReserved", n = {"tradingEstimateModel", "orderTypeConfig", g.h, "quantity", "$i$a$-let-InstrumentTradingViewModel$getVolatilityReserved$3"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$getVolatilityReserved$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$getVolatilityReserved$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$getVolatilityReserved$1> continuation) {
        super(continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object volatilityReserved;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        volatilityReserved = this.this$0.getVolatilityReserved(null, null, this);
        return volatilityReserved;
    }
}
