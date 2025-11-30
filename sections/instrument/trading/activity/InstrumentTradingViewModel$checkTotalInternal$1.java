package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel", f = "InstrumentTradingViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {561, 567, 568, 572, 573}, m = "checkTotalInternal", n = {"estimateUIModel", "estimateUIModel", "this_$iv", "it$iv", "portfolioDetail", "tradingAmount", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-InstrumentTradingViewModel$checkTotalInternal$3", "estimateUIModel", "this_$iv", "it$iv", "portfolioDetail", "tradingAmount", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-InstrumentTradingViewModel$checkTotalInternal$3", "estimateUIModel", "this_$iv", "it$iv", "portfolioDetail", "tradingAmount", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-InstrumentTradingViewModel$checkTotalInternal$3", "estimateUIModel", "this_$iv", "it$iv", "portfolioDetail", "tradingAmount", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-InstrumentTradingViewModel$checkTotalInternal$3"}, s = {"L$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$checkTotalInternal$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$checkTotalInternal$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$checkTotalInternal$1> continuation) {
        super(continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object checkTotalInternal;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkTotalInternal = this.this$0.checkTotalInternal(this);
        return checkTotalInternal;
    }
}
