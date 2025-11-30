package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1965, 247}, m = "getInstrumentDetails", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "this_$iv", "portfolioSpecs", "instrumentDetails", "investmentStrategy", "$i$f$withLock", "$i$a$-withLock$default-InstrumentDetailsViewModel$getInstrumentDetails$2", "$i$f$fold", "$i$a$-fold-InstrumentDetailsViewModel$getInstrumentDetails$2$2"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$getInstrumentDetails$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$getInstrumentDetails$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$getInstrumentDetails$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object instrumentDetails;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        instrumentDetails = this.this$0.getInstrumentDetails(this);
        return instrumentDetails;
    }
}
