package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HoldingsForInstrumentUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.HoldingsForInstrumentUseCase", f = "HoldingsForInstrumentUseCase.kt", i = {0, 0, 0}, l = {11}, m = "invoke", n = {"instrumentId", "portfolioId", "strategy"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class HoldingsForInstrumentUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HoldingsForInstrumentUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoldingsForInstrumentUseCase$invoke$1(HoldingsForInstrumentUseCase holdingsForInstrumentUseCase, Continuation<? super HoldingsForInstrumentUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = holdingsForInstrumentUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, null, null, this);
    }
}
