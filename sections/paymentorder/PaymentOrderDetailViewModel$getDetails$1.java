package com.moneyfarm.sections.paymentorder;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel", f = "PaymentOrderDetailViewModel.kt", i = {0}, l = {64}, m = "getDetails", n = {"entry"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel$getDetails$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentOrderDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOrderDetailViewModel$getDetails$1(PaymentOrderDetailViewModel paymentOrderDetailViewModel, Continuation<? super PaymentOrderDetailViewModel$getDetails$1> continuation) {
        super(continuation);
        this.this$0 = paymentOrderDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object details;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        details = this.this$0.getDetails(null, this);
        return details;
    }
}
