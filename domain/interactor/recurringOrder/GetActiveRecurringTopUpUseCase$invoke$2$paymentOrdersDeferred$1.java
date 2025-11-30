package com.moneyfarm.domain.interactor.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActiveRecurringTopUpUseCase.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.recurringOrder.GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1", f = "GetActiveRecurringTopUpUseCase.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends PaginateEntity<PaymentOrderEntity>>>, Object> {
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ GetActiveRecurringTopUpUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1(GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase, String str, Continuation<? super GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = getActiveRecurringTopUpUseCase;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends PaginateEntity<PaymentOrderEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PaymentOrderEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PaymentOrderEntity>>> continuation) {
        return ((GetActiveRecurringTopUpUseCase$invoke$2$paymentOrdersDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentRepository paymentRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        paymentRepository = this.this$0.paymentRepository;
        Integer boxInt = Boxing.boxInt(0);
        Integer boxInt2 = Boxing.boxInt(10);
        String str = this.$portfolioId;
        PaymentOrderStatusEntity[] paymentOrderStatusEntityArr = {PaymentOrderStatusEntity.Accepted, PaymentOrderStatusEntity.Draft};
        this.label = 1;
        Object paymentOrders = paymentRepository.getPaymentOrders(boxInt, boxInt2, str, SetsKt.setOf((Object[]) paymentOrderStatusEntityArr), SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly), SetsKt.setOf(PaymentMethodTypeEntity.DirectDebit), this);
        return paymentOrders == coroutine_suspended ? coroutine_suspended : paymentOrders;
    }
}
