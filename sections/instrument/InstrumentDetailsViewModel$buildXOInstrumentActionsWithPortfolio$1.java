package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1522, 1528, 1532}, m = "buildXOInstrumentActionsWithPortfolio", n = {"instrumentDetails", "args", "portfolio", "portfolioCurrency", "instrumentCurrency", "blockTrading", "instrumentDetails", "args", "portfolio", "portfolioCurrency", "instrumentCurrency", "fxRate", "blockTrading", "instrumentDetails", "args", "portfolio", "portfolioCurrency", "instrumentCurrency", "fxRate", "blockTrading", "canTradeFxInstruments", "assetTypeRecurringPlanSupport", "recurringPlanAvailable"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "I$0"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$buildXOInstrumentActionsWithPortfolio$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object buildXOInstrumentActionsWithPortfolio;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        buildXOInstrumentActionsWithPortfolio = this.this$0.buildXOInstrumentActionsWithPortfolio(null, null, null, false, this);
        return buildXOInstrumentActionsWithPortfolio;
    }
}
