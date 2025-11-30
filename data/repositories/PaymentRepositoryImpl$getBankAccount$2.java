package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.payment.BankAccountMapper;
import com.moneyfarm.data.publicApi.payment.BankAccount;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getBankAccount$2", f = "PaymentRepositoryImpl.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getBankAccount$2 extends SuspendLambda implements Function1<Continuation<? super BankAccountEntity>, Object> {
    final /* synthetic */ String $id;
    Object L$0;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepositoryImpl$getBankAccount$2(PaymentRepositoryImpl paymentRepositoryImpl, String str, Continuation<? super PaymentRepositoryImpl$getBankAccount$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getBankAccount$2(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BankAccountEntity> continuation) {
        return ((PaymentRepositoryImpl$getBankAccount$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BankAccountMapper bankAccountMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        BankAccountMapper bankAccountMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            bankAccountMapper = this.this$0.bankAccountMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = bankAccountMapper;
            this.label = 1;
            Object bankAccount = mfClientManagerDelegate.getBankAccount(this.$id, this);
            if (bankAccount == coroutine_suspended) {
                return coroutine_suspended;
            }
            bankAccountMapper2 = bankAccountMapper;
            obj = bankAccount;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bankAccountMapper2 = (BankAccountMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return bankAccountMapper2.mapFrom((BankAccount) obj);
    }
}
