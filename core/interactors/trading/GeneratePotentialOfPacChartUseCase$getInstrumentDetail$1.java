package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GeneratePotentialOfPacChartUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase", f = "GeneratePotentialOfPacChartUseCase.kt", i = {0, 0, 1, 1, 1}, l = {247, 248}, m = "getInstrumentDetail", n = {"portfolioId", "instrumentId", "portfolioId", "instrumentId", "portfolio"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GeneratePotentialOfPacChartUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1(GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase, Continuation<? super GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1> continuation) {
        super(continuation);
        this.this$0 = generatePotentialOfPacChartUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object instrumentDetail;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        instrumentDetail = this.this$0.getInstrumentDetail(null, null, this);
        return instrumentDetail;
    }
}
