package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel", f = "InstrumentTradingViewModel.kt", i = {0, 0}, l = {1213}, m = "verifyW8BenEligibility", n = {"instrumentId", "isFxInstrument"}, s = {"L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$verifyW8BenEligibility$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$verifyW8BenEligibility$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$verifyW8BenEligibility$1> continuation) {
        super(continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object verifyW8BenEligibility;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        verifyW8BenEligibility = this.this$0.verifyW8BenEligibility(null, false, this);
        return verifyW8BenEligibility;
    }
}
