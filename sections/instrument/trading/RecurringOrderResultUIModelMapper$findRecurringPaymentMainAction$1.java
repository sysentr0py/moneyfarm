package com.moneyfarm.sections.instrument.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderResultUIModelMapper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.RecurringOrderResultUIModelMapper", f = "RecurringOrderResultUIModelMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {79, 86}, m = "findRecurringPaymentMainAction", n = {"portfolioId", "recurringOrdersSummary", "raise$iv$iv$iv", "$this$findRecurringPaymentMainAction_u24lambda_u245", "recurringPlanDay", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$2", "portfolioId", "recurringOrdersSummary", "raise$iv$iv$iv", "$this$findRecurringPaymentMainAction_u24lambda_u245", "investmentOrders", "paymentOrders", "recurringPaymentsTotalAmount", "recurringPlanDay", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$2", "hasRecurringTopUps"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
/* loaded from: classes10.dex */
public final class RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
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
    final /* synthetic */ RecurringOrderResultUIModelMapper this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1(RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper, Continuation<? super RecurringOrderResultUIModelMapper$findRecurringPaymentMainAction$1> continuation) {
        super(continuation);
        this.this$0 = recurringOrderResultUIModelMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object findRecurringPaymentMainAction;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        findRecurringPaymentMainAction = this.this$0.findRecurringPaymentMainAction(null, 0, null, this);
        return findRecurringPaymentMainAction;
    }
}
