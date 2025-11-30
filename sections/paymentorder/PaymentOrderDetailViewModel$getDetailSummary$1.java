package com.moneyfarm.sections.paymentorder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentOrderDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel", f = "PaymentOrderDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {154, 192}, m = "getDetailSummary", n = {"paymentOrder", "$this$getDetailSummary_u24lambda_u246", "$i$a$-apply-PaymentOrderDetailViewModel$getDetailSummary$2", "paymentOrder", "$this$getDetailSummary_u24lambda_u246", "payeeDetails", g.h, "$i$a$-apply-PaymentOrderDetailViewModel$getDetailSummary$2", "$i$a$-let-PaymentOrderDetailViewModel$getDetailSummary$2$1"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "L$4", "L$5", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class PaymentOrderDetailViewModel$getDetailSummary$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentOrderDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentOrderDetailViewModel$getDetailSummary$1(PaymentOrderDetailViewModel paymentOrderDetailViewModel, Continuation<? super PaymentOrderDetailViewModel$getDetailSummary$1> continuation) {
        super(continuation);
        this.this$0 = paymentOrderDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getDetailSummary(null, this);
    }
}
