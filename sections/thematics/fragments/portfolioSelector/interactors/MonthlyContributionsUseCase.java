package com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MonthlyContributionsUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/MonthlyContributionsUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PaymentRepository;)V", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MonthlyContributionsUseCase extends AbsUseCase<String, Either<? extends MfErrorEntity, ? extends Double>> {
    public static final int $stable = 8;
    private final PaymentRepository paymentRepository;

    public MonthlyContributionsUseCase(PaymentRepository paymentRepository) {
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        this.paymentRepository = paymentRepository;
    }

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public /* bridge */ /* synthetic */ Object execute(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends Double>> continuation) {
        return execute2(str, (Continuation<? super Either<? extends MfErrorEntity, Double>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011b A[Catch: all -> 0x0161, RaiseCancellationException -> 0x016a, LOOP:0: B:14:0x0115->B:16:0x011b, LOOP_END, TryCatch #5 {RaiseCancellationException -> 0x016a, all -> 0x0161, blocks: (B:12:0x004d, B:13:0x0100, B:14:0x0115, B:16:0x011b, B:18:0x012b, B:19:0x0135, B:21:0x013b, B:23:0x014b, B:53:0x0088), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013b A[Catch: all -> 0x0161, RaiseCancellationException -> 0x016a, LOOP:1: B:19:0x0135->B:21:0x013b, LOOP_END, TryCatch #5 {RaiseCancellationException -> 0x016a, all -> 0x0161, blocks: (B:12:0x004d, B:13:0x0100, B:14:0x0115, B:16:0x011b, B:18:0x012b, B:19:0x0135, B:21:0x013b, B:23:0x014b, B:53:0x0088), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v12, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(String str, Continuation<? super Either<? extends MfErrorEntity, Double>> continuation) {
        MonthlyContributionsUseCase$execute$1 monthlyContributionsUseCase$execute$1;
        Object coroutine_suspended;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        String str2;
        DefaultRaise defaultRaise3;
        int i;
        int i2;
        int i3;
        int i4;
        Raise raise;
        Object paymentOrders$default;
        InvestmentOrdersEntity investmentOrdersEntity;
        Raise raise2;
        Iterator it;
        Iterator<T> it2;
        try {
            try {
                if (continuation instanceof MonthlyContributionsUseCase$execute$1) {
                    monthlyContributionsUseCase$execute$1 = (MonthlyContributionsUseCase$execute$1) continuation;
                    if ((monthlyContributionsUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                        monthlyContributionsUseCase$execute$1.label -= Integer.MIN_VALUE;
                        MonthlyContributionsUseCase$execute$1 monthlyContributionsUseCase$execute$12 = monthlyContributionsUseCase$execute$1;
                        Object obj = monthlyContributionsUseCase$execute$12.result;
                        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        defaultRaise = monthlyContributionsUseCase$execute$12.label;
                        if (defaultRaise != 0) {
                            ResultKt.throwOnFailure(obj);
                            DefaultRaise defaultRaise4 = new DefaultRaise(false);
                            defaultRaise2 = defaultRaise4;
                            PaymentRepository paymentRepository = this.paymentRepository;
                            monthlyContributionsUseCase$execute$12.L$0 = str;
                            monthlyContributionsUseCase$execute$12.L$1 = defaultRaise4;
                            monthlyContributionsUseCase$execute$12.L$2 = defaultRaise2;
                            monthlyContributionsUseCase$execute$12.L$3 = defaultRaise2;
                            monthlyContributionsUseCase$execute$12.I$0 = 0;
                            monthlyContributionsUseCase$execute$12.I$1 = 0;
                            monthlyContributionsUseCase$execute$12.I$2 = 0;
                            monthlyContributionsUseCase$execute$12.I$3 = 0;
                            monthlyContributionsUseCase$execute$12.label = 1;
                            obj = paymentRepository.getInvestmentOrders(true, str, monthlyContributionsUseCase$execute$12);
                            if (obj != coroutine_suspended) {
                                str2 = str;
                                defaultRaise3 = defaultRaise4;
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                raise = defaultRaise2;
                            }
                            return coroutine_suspended;
                        }
                        if (defaultRaise != 1) {
                            if (defaultRaise != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i5 = monthlyContributionsUseCase$execute$12.I$3;
                            int i6 = monthlyContributionsUseCase$execute$12.I$2;
                            int i7 = monthlyContributionsUseCase$execute$12.I$1;
                            int i8 = monthlyContributionsUseCase$execute$12.I$0;
                            investmentOrdersEntity = (InvestmentOrdersEntity) monthlyContributionsUseCase$execute$12.L$4;
                            raise2 = (Raise) monthlyContributionsUseCase$execute$12.L$3;
                            DefaultRaise defaultRaise5 = (DefaultRaise) monthlyContributionsUseCase$execute$12.L$1;
                            ResultKt.throwOnFailure(obj);
                            defaultRaise = defaultRaise5;
                            it = ((PaginateEntity) raise2.bind((Either) obj)).getItems().iterator();
                            double d = 0.0d;
                            double d2 = 0.0d;
                            while (it.hasNext()) {
                                d2 += ((PaymentOrderEntity) it.next()).getAmount().doubleValue();
                            }
                            it2 = investmentOrdersEntity.getItems().iterator();
                            while (it2.hasNext()) {
                                d += ((InvestmentOrdersEntity.InvestmentOrder) it2.next()).getAmount().doubleValue();
                            }
                            Double boxDouble = Boxing.boxDouble(d2 + d);
                            defaultRaise.complete();
                            return new Either.Right(boxDouble);
                        }
                        i = monthlyContributionsUseCase$execute$12.I$3;
                        i2 = monthlyContributionsUseCase$execute$12.I$2;
                        i3 = monthlyContributionsUseCase$execute$12.I$1;
                        i4 = monthlyContributionsUseCase$execute$12.I$0;
                        defaultRaise2 = (Raise) monthlyContributionsUseCase$execute$12.L$3;
                        Raise raise3 = (Raise) monthlyContributionsUseCase$execute$12.L$2;
                        DefaultRaise defaultRaise6 = (DefaultRaise) monthlyContributionsUseCase$execute$12.L$1;
                        str2 = (String) monthlyContributionsUseCase$execute$12.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            raise = raise3;
                            defaultRaise3 = defaultRaise6;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        InvestmentOrdersEntity investmentOrdersEntity2 = (InvestmentOrdersEntity) defaultRaise2.bind((Either) obj);
                        PaymentRepository paymentRepository2 = this.paymentRepository;
                        Integer boxInt = Boxing.boxInt(0);
                        Set of = SetsKt.setOf(PaymentOrderStatusEntity.Accepted);
                        Set of2 = SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly);
                        Set of3 = SetsKt.setOf(PaymentMethodTypeEntity.DirectDebit);
                        monthlyContributionsUseCase$execute$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        monthlyContributionsUseCase$execute$12.L$1 = defaultRaise3;
                        monthlyContributionsUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                        monthlyContributionsUseCase$execute$12.L$3 = raise;
                        monthlyContributionsUseCase$execute$12.L$4 = investmentOrdersEntity2;
                        monthlyContributionsUseCase$execute$12.I$0 = i4;
                        monthlyContributionsUseCase$execute$12.I$1 = i3;
                        monthlyContributionsUseCase$execute$12.I$2 = i2;
                        monthlyContributionsUseCase$execute$12.I$3 = i;
                        monthlyContributionsUseCase$execute$12.label = 2;
                        paymentOrders$default = PaymentRepository.getPaymentOrders$default(paymentRepository2, boxInt, null, str2, of, of2, of3, monthlyContributionsUseCase$execute$12, 2, null);
                        if (paymentOrders$default != coroutine_suspended) {
                            obj = paymentOrders$default;
                            investmentOrdersEntity = investmentOrdersEntity2;
                            raise2 = raise;
                            defaultRaise = defaultRaise3;
                            it = ((PaginateEntity) raise2.bind((Either) obj)).getItems().iterator();
                            double d3 = 0.0d;
                            double d22 = 0.0d;
                            while (it.hasNext()) {
                            }
                            it2 = investmentOrdersEntity.getItems().iterator();
                            while (it2.hasNext()) {
                            }
                            Double boxDouble2 = Boxing.boxDouble(d22 + d3);
                            defaultRaise.complete();
                            return new Either.Right(boxDouble2);
                        }
                        return coroutine_suspended;
                    }
                }
                InvestmentOrdersEntity investmentOrdersEntity22 = (InvestmentOrdersEntity) defaultRaise2.bind((Either) obj);
                PaymentRepository paymentRepository22 = this.paymentRepository;
                Integer boxInt2 = Boxing.boxInt(0);
                Set of4 = SetsKt.setOf(PaymentOrderStatusEntity.Accepted);
                Set of22 = SetsKt.setOf(PaymentOrderFrequencyTypeEntity.Monthly);
                Set of32 = SetsKt.setOf(PaymentMethodTypeEntity.DirectDebit);
                monthlyContributionsUseCase$execute$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                monthlyContributionsUseCase$execute$12.L$1 = defaultRaise3;
                monthlyContributionsUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                monthlyContributionsUseCase$execute$12.L$3 = raise;
                monthlyContributionsUseCase$execute$12.L$4 = investmentOrdersEntity22;
                monthlyContributionsUseCase$execute$12.I$0 = i4;
                monthlyContributionsUseCase$execute$12.I$1 = i3;
                monthlyContributionsUseCase$execute$12.I$2 = i2;
                monthlyContributionsUseCase$execute$12.I$3 = i;
                monthlyContributionsUseCase$execute$12.label = 2;
                paymentOrders$default = PaymentRepository.getPaymentOrders$default(paymentRepository22, boxInt2, null, str2, of4, of22, of32, monthlyContributionsUseCase$execute$12, 2, null);
                if (paymentOrders$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e2) {
                e = e2;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
            } catch (Throwable th2) {
                th = th2;
                defaultRaise = defaultRaise3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (defaultRaise != 0) {
            }
        } catch (RaiseCancellationException e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
        }
        monthlyContributionsUseCase$execute$1 = new MonthlyContributionsUseCase$execute$1(this, continuation);
        MonthlyContributionsUseCase$execute$1 monthlyContributionsUseCase$execute$122 = monthlyContributionsUseCase$execute$1;
        Object obj2 = monthlyContributionsUseCase$execute$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        defaultRaise = monthlyContributionsUseCase$execute$122.label;
    }
}
