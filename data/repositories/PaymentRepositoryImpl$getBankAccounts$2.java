package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getBankAccounts$2", f = "PaymentRepositoryImpl.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getBankAccounts$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<BankAccountEntity>>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepositoryImpl$getBankAccounts$2(PaymentRepositoryImpl paymentRepositoryImpl, Continuation<? super PaymentRepositoryImpl$getBankAccounts$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getBankAccounts$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<BankAccountEntity>> continuation) {
        return ((PaymentRepositoryImpl$getBankAccounts$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaginateMapper paginateMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        PaginateMapper paginateMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paginateMapper = this.this$0.paginateBankAccountMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = paginateMapper;
            this.label = 1;
            Object bankAccounts = mfClientManagerDelegate.getBankAccounts(this);
            if (bankAccounts == coroutine_suspended) {
                return coroutine_suspended;
            }
            paginateMapper2 = paginateMapper;
            obj = bankAccounts;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paginateMapper2 = (PaginateMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return paginateMapper2.mapFrom((PaginateResponse) obj);
    }
}
