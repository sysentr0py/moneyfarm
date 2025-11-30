package com.moneyfarm.domain.interactor.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CombinePaymentOrdersWithBankAccountsUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1", f = "CombinePaymentOrdersWithBankAccountsUseCase.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends PaymentOrderWithBankAccountEntity>>, Object> {
    final /* synthetic */ PaymentOrderEntity $order;
    int label;
    final /* synthetic */ CombinePaymentOrdersWithBankAccountsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1(CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase, PaymentOrderEntity paymentOrderEntity, Continuation<? super CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = combinePaymentOrdersWithBankAccountsUseCase;
        this.$order = paymentOrderEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1(this.this$0, this.$order, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends PaymentOrderWithBankAccountEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, PaymentOrderWithBankAccountEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, PaymentOrderWithBankAccountEntity>> continuation) {
        return ((CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentRepository paymentRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paymentRepository = this.this$0.paymentRepository;
            this.label = 1;
            obj = paymentRepository.getBankAccount(this.$order.getPaymentMethod().getDetails().getBankAccountId(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        PaymentOrderEntity paymentOrderEntity = this.$order;
        if (either instanceof Either.Right) {
            return new Either.Right(new PaymentOrderWithBankAccountEntity(paymentOrderEntity, (BankAccountEntity) ((Either.Right) either).getValue()));
        }
        if (either instanceof Either.Left) {
            return either;
        }
        throw new NoWhenBranchMatchedException();
    }
}
