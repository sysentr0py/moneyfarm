package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.service.MfApiPublic;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientApiPublic.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientApiPublic$getPaymentOrders$2", f = "MfClientApiPublic.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClientApiPublic$getPaymentOrders$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PaymentOrder>>, Object> {
    final /* synthetic */ String[] $status;
    int label;
    final /* synthetic */ MfClientApiPublic this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClientApiPublic$getPaymentOrders$2(MfClientApiPublic mfClientApiPublic, String[] strArr, Continuation<? super MfClientApiPublic$getPaymentOrders$2> continuation) {
        super(1, continuation);
        this.this$0 = mfClientApiPublic;
        this.$status = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfClientApiPublic$getPaymentOrders$2(this.this$0, this.$status, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PaymentOrder>> continuation) {
        return invoke2((Continuation<? super List<PaymentOrder>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PaymentOrder>> continuation) {
        return ((MfClientApiPublic$getPaymentOrders$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfApiPublic mfApiPublic;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfApiPublic = this.this$0.api;
            String[] strArr = this.$status;
            String joinToString$default = strArr != null ? ArraysKt.joinToString$default(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
            this.label = 1;
            obj = mfApiPublic.getPaymentOrders(joinToString$default, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((PaginateResponse) obj).getItems();
    }
}
