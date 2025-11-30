package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel", f = "InvestmentsViewModel.kt", i = {0}, l = {TypedValues.CycleType.TYPE_WAVE_OFFSET}, m = "fetchInvestmentOrders", n = {"portfolioId"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchInvestmentOrders$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchInvestmentOrders$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchInvestmentOrders$1> continuation) {
        super(continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchInvestmentOrders;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchInvestmentOrders = this.this$0.fetchInvestmentOrders(null, this);
        return fetchInvestmentOrders;
    }
}
