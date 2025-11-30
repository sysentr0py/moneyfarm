package com.moneyfarm.domain.interactor.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.ActiveRecurringPayment;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetRecurringPlanPaymentsUseCase.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t2\u0006\u0010\r\u001a\u00020\u000eH\u0086B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/domain/interactor/recurringOrder/GetRecurringPlanPaymentsUseCase;", "", "combinePaymentOrdersWithBankAccountsUseCase", "Lcom/moneyfarm/domain/interactor/payment/CombinePaymentOrdersWithBankAccountsUseCase;", "getActiveRecurringTopUpUseCase", "Lcom/moneyfarm/domain/interactor/recurringOrder/GetActiveRecurringTopUpUseCase;", "<init>", "(Lcom/moneyfarm/domain/interactor/payment/CombinePaymentOrdersWithBankAccountsUseCase;Lcom/moneyfarm/domain/interactor/recurringOrder/GetActiveRecurringTopUpUseCase;)V", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "portfolioId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetRecurringPlanPaymentsUseCase {
    private final CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase;
    private final GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase;

    public GetRecurringPlanPaymentsUseCase(CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase, GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase) {
        Intrinsics.checkNotNullParameter(combinePaymentOrdersWithBankAccountsUseCase, "combinePaymentOrdersWithBankAccountsUseCase");
        Intrinsics.checkNotNullParameter(getActiveRecurringTopUpUseCase, "getActiveRecurringTopUpUseCase");
        this.combinePaymentOrdersWithBankAccountsUseCase = combinePaymentOrdersWithBankAccountsUseCase;
        this.getActiveRecurringTopUpUseCase = getActiveRecurringTopUpUseCase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010a A[Catch: all -> 0x0168, RaiseCancellationException -> 0x0171, LOOP:0: B:14:0x0104->B:16:0x010a, LOOP_END, TryCatch #4 {RaiseCancellationException -> 0x0171, all -> 0x0168, blocks: (B:12:0x0045, B:13:0x00e9, B:14:0x0104, B:16:0x010a, B:18:0x0121, B:19:0x0140, B:21:0x0146, B:23:0x0155, B:33:0x00b0, B:47:0x008a), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0146 A[Catch: all -> 0x0168, RaiseCancellationException -> 0x0171, LOOP:1: B:19:0x0140->B:21:0x0146, LOOP_END, TryCatch #4 {RaiseCancellationException -> 0x0171, all -> 0x0168, blocks: (B:12:0x0045, B:13:0x00e9, B:14:0x0104, B:16:0x010a, B:18:0x0121, B:19:0x0140, B:21:0x0146, B:23:0x0155, B:33:0x00b0, B:47:0x008a), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v4, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v7, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v4, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r7v4, types: [arrow.core.raise.Raise] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends ActiveRecurringPayment>>> continuation) {
        GetRecurringPlanPaymentsUseCase$invoke$1 getRecurringPlanPaymentsUseCase$invoke$1;
        Object obj;
        Object coroutine_suspended;
        ?? r2;
        int i;
        DefaultRaise defaultRaise;
        Object invoke;
        int i2;
        int i3;
        int i4;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        Pair pair;
        Raise raise;
        Iterator it;
        try {
            if (continuation instanceof GetRecurringPlanPaymentsUseCase$invoke$1) {
                getRecurringPlanPaymentsUseCase$invoke$1 = (GetRecurringPlanPaymentsUseCase$invoke$1) continuation;
                if ((getRecurringPlanPaymentsUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                    getRecurringPlanPaymentsUseCase$invoke$1.label -= Integer.MIN_VALUE;
                    obj = getRecurringPlanPaymentsUseCase$invoke$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    r2 = getRecurringPlanPaymentsUseCase$invoke$1.label;
                    if (r2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        i = 0;
                        DefaultRaise defaultRaise4 = new DefaultRaise(false);
                        defaultRaise = defaultRaise4;
                        GetActiveRecurringTopUpUseCase getActiveRecurringTopUpUseCase = this.getActiveRecurringTopUpUseCase;
                        getRecurringPlanPaymentsUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        getRecurringPlanPaymentsUseCase$invoke$1.L$1 = defaultRaise4;
                        getRecurringPlanPaymentsUseCase$invoke$1.L$2 = defaultRaise;
                        getRecurringPlanPaymentsUseCase$invoke$1.L$3 = defaultRaise;
                        getRecurringPlanPaymentsUseCase$invoke$1.I$0 = 0;
                        getRecurringPlanPaymentsUseCase$invoke$1.I$1 = 0;
                        getRecurringPlanPaymentsUseCase$invoke$1.I$2 = 0;
                        getRecurringPlanPaymentsUseCase$invoke$1.I$3 = 0;
                        getRecurringPlanPaymentsUseCase$invoke$1.label = 1;
                        invoke = getActiveRecurringTopUpUseCase.invoke(str, getRecurringPlanPaymentsUseCase$invoke$1);
                        if (invoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        defaultRaise2 = defaultRaise;
                        defaultRaise3 = defaultRaise4;
                    } else {
                        if (r2 != 1) {
                            if (r2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i5 = getRecurringPlanPaymentsUseCase$invoke$1.I$3;
                            int i6 = getRecurringPlanPaymentsUseCase$invoke$1.I$2;
                            int i7 = getRecurringPlanPaymentsUseCase$invoke$1.I$1;
                            int i8 = getRecurringPlanPaymentsUseCase$invoke$1.I$0;
                            pair = (Pair) getRecurringPlanPaymentsUseCase$invoke$1.L$4;
                            raise = (Raise) getRecurringPlanPaymentsUseCase$invoke$1.L$3;
                            DefaultRaise defaultRaise5 = (DefaultRaise) getRecurringPlanPaymentsUseCase$invoke$1.L$1;
                            ResultKt.throwOnFailure(obj);
                            r2 = defaultRaise5;
                            List<PaymentOrderWithBankAccountEntity> list = (List) raise.bind((Either) obj);
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            for (PaymentOrderWithBankAccountEntity paymentOrderWithBankAccountEntity : list) {
                                arrayList.add(new ActiveRecurringPayment.Direct(paymentOrderWithBankAccountEntity.getOrder(), paymentOrderWithBankAccountEntity.getBankAccount()));
                            }
                            ArrayList arrayList2 = arrayList;
                            List<InvestmentOrdersEntity.InvestmentOrder> items = ((InvestmentOrdersEntity) pair.getFirst()).getItems();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                            it = items.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(new ActiveRecurringPayment.Investment((InvestmentOrdersEntity.InvestmentOrder) it.next()));
                            }
                            List plus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
                            r2.complete();
                            return new Either.Right(plus);
                        }
                        int i9 = getRecurringPlanPaymentsUseCase$invoke$1.I$3;
                        int i10 = getRecurringPlanPaymentsUseCase$invoke$1.I$2;
                        int i11 = getRecurringPlanPaymentsUseCase$invoke$1.I$1;
                        int i12 = getRecurringPlanPaymentsUseCase$invoke$1.I$0;
                        ?? r6 = (Raise) getRecurringPlanPaymentsUseCase$invoke$1.L$3;
                        ?? r7 = (Raise) getRecurringPlanPaymentsUseCase$invoke$1.L$2;
                        DefaultRaise defaultRaise6 = (DefaultRaise) getRecurringPlanPaymentsUseCase$invoke$1.L$1;
                        String str2 = (String) getRecurringPlanPaymentsUseCase$invoke$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i = i9;
                            str = str2;
                            defaultRaise2 = r6;
                            defaultRaise = r7;
                            i3 = i11;
                            invoke = obj;
                            i2 = i10;
                            defaultRaise3 = defaultRaise6;
                            i4 = i12;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            r2 = defaultRaise6;
                            r2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                        } catch (Throwable th) {
                            th = th;
                            r2 = defaultRaise6;
                            r2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    Pair pair2 = (Pair) defaultRaise2.bind((Either) invoke);
                    CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase = this.combinePaymentOrdersWithBankAccountsUseCase;
                    List<PaymentOrderEntity> items2 = ((PaginateEntity) pair2.getSecond()).getItems();
                    getRecurringPlanPaymentsUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    getRecurringPlanPaymentsUseCase$invoke$1.L$1 = defaultRaise3;
                    getRecurringPlanPaymentsUseCase$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                    getRecurringPlanPaymentsUseCase$invoke$1.L$3 = defaultRaise;
                    getRecurringPlanPaymentsUseCase$invoke$1.L$4 = pair2;
                    getRecurringPlanPaymentsUseCase$invoke$1.I$0 = i4;
                    getRecurringPlanPaymentsUseCase$invoke$1.I$1 = i3;
                    getRecurringPlanPaymentsUseCase$invoke$1.I$2 = i2;
                    getRecurringPlanPaymentsUseCase$invoke$1.I$3 = i;
                    getRecurringPlanPaymentsUseCase$invoke$1.label = 2;
                    obj = combinePaymentOrdersWithBankAccountsUseCase.invoke(items2, getRecurringPlanPaymentsUseCase$invoke$1);
                    if (obj != coroutine_suspended) {
                        pair = pair2;
                        raise = defaultRaise;
                        r2 = defaultRaise3;
                        List<PaymentOrderWithBankAccountEntity> list2 = (List) raise.bind((Either) obj);
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        while (r14.hasNext()) {
                        }
                        ArrayList arrayList22 = arrayList4;
                        List<InvestmentOrdersEntity.InvestmentOrder> items3 = ((InvestmentOrdersEntity) pair.getFirst()).getItems();
                        ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
                        it = items3.iterator();
                        while (it.hasNext()) {
                        }
                        List plus2 = CollectionsKt.plus((Collection) arrayList22, (Iterable) arrayList32);
                        r2.complete();
                        return new Either.Right(plus2);
                    }
                    return coroutine_suspended;
                }
            }
            if (r2 != 0) {
            }
            Pair pair22 = (Pair) defaultRaise2.bind((Either) invoke);
            CombinePaymentOrdersWithBankAccountsUseCase combinePaymentOrdersWithBankAccountsUseCase2 = this.combinePaymentOrdersWithBankAccountsUseCase;
            List<PaymentOrderEntity> items22 = ((PaginateEntity) pair22.getSecond()).getItems();
            getRecurringPlanPaymentsUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            getRecurringPlanPaymentsUseCase$invoke$1.L$1 = defaultRaise3;
            getRecurringPlanPaymentsUseCase$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
            getRecurringPlanPaymentsUseCase$invoke$1.L$3 = defaultRaise;
            getRecurringPlanPaymentsUseCase$invoke$1.L$4 = pair22;
            getRecurringPlanPaymentsUseCase$invoke$1.I$0 = i4;
            getRecurringPlanPaymentsUseCase$invoke$1.I$1 = i3;
            getRecurringPlanPaymentsUseCase$invoke$1.I$2 = i2;
            getRecurringPlanPaymentsUseCase$invoke$1.I$3 = i;
            getRecurringPlanPaymentsUseCase$invoke$1.label = 2;
            obj = combinePaymentOrdersWithBankAccountsUseCase2.invoke(items22, getRecurringPlanPaymentsUseCase$invoke$1);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        } catch (RaiseCancellationException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        getRecurringPlanPaymentsUseCase$invoke$1 = new GetRecurringPlanPaymentsUseCase$invoke$1(this, continuation);
        obj = getRecurringPlanPaymentsUseCase$invoke$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = getRecurringPlanPaymentsUseCase$invoke$1.label;
    }
}
