package com.moneyfarm.domain.interactor.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CombinePaymentOrdersWithBankAccountsUseCase.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase$invoke$2", f = "CombinePaymentOrdersWithBankAccountsUseCase.kt", i = {0}, l = {22}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class CombinePaymentOrdersWithBankAccountsUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PaymentOrderWithBankAccountEntity>>>, Object> {
    final /* synthetic */ List<PaymentOrderEntity> $paymentOrders;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CombinePaymentOrdersWithBankAccountsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinePaymentOrdersWithBankAccountsUseCase$invoke$2(List<PaymentOrderEntity> list, CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase, Continuation<? super CombinePaymentOrdersWithBankAccountsUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$paymentOrders = list;
        this.this$0 = combinePaymentOrdersWithBankAccountsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CombinePaymentOrdersWithBankAccountsUseCase$invoke$2 combinePaymentOrdersWithBankAccountsUseCase$invoke$2 = new CombinePaymentOrdersWithBankAccountsUseCase$invoke$2(this.$paymentOrders, this.this$0, continuation);
        combinePaymentOrdersWithBankAccountsUseCase$invoke$2.L$0 = obj;
        return combinePaymentOrdersWithBankAccountsUseCase$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PaymentOrderWithBankAccountEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PaymentOrderWithBankAccountEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PaymentOrderWithBankAccountEntity>>> continuation) {
        return ((CombinePaymentOrdersWithBankAccountsUseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<PaymentOrderEntity> list = this.$paymentOrders;
            CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CombinePaymentOrdersWithBankAccountsUseCase$invoke$2$1$1(combinePaymentOrdersWithBankAccountsUseCase, (PaymentOrderEntity) it.next(), null), 3, null);
                arrayList.add(async$default);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) obj;
        DefaultRaise defaultRaise = new DefaultRaise(false);
        try {
            Collection bindAll = defaultRaise.bindAll(list2);
            defaultRaise.complete();
            return new Either.Right(bindAll);
        } catch (RaiseCancellationException e) {
            defaultRaise.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
        } catch (Throwable th) {
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
    }
}
