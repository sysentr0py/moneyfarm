package com.moneyfarm.sections.paymentorder;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel", f = "PaymentOrderDetailViewModel.kt", i = {0, 0, 0}, l = {58}, m = "persistPayeeDetails", n = {"productId", "$this$persistPayeeDetails_u24lambda_u241", "$i$a$-run-PaymentOrderDetailViewModel$persistPayeeDetails$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel$persistPayeeDetails$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentOrderDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOrderDetailViewModel$persistPayeeDetails$1(PaymentOrderDetailViewModel paymentOrderDetailViewModel, Continuation<? super PaymentOrderDetailViewModel$persistPayeeDetails$1> continuation) {
        super(continuation);
        this.this$0 = paymentOrderDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.persistPayeeDetails(null, this);
    }
}
