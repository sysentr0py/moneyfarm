package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.CreateInvestmentOrderRequestEntity;
import com.moneyfarm.domain.entities.payment.CreatePaymentOrderRequestEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.InvoiceEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;

/* compiled from: PaymentRepository.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0010\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ \u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u0003H¦@¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\u0003H¦@¢\u0006\u0002\u0010\u0013Jt\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH¦@¢\u0006\u0002\u0010$J\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010'\u001a\u00020(H¦@¢\u0006\u0002\u0010)J,\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+0\u00032\u0006\u0010,\u001a\u00020-2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010'\u001a\u000200H¦@¢\u0006\u0002\u00101J \u00102\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00170\u0003H¦@¢\u0006\u0002\u0010\u0013J\"\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002030\u00032\u0006\u00105\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ0\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\n0\u00032\u0006\u00108\u001a\u0002092\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010:J*\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\n0\u00032\b\b\u0002\u00108\u001a\u000209H¦@¢\u0006\u0002\u0010=¨\u0006>À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PaymentRepository;", "", "deleteRecurringPayment", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/Success;", "recurringPaymentId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWithdrawals", "", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "platformEntity", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWithdrawal", "withdrawalId", "getPayments", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringPayments", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "getPaymentOrders", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", MessageType.PAGE, "", "pageSize", "portfolioId", "status", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;", "frequencyType", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "paymentMethod", "Lcom/moneyfarm/domain/entities/payment/PaymentMethodTypeEntity;", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentOrder", "", "request", "Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvestmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBankAccounts", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "getBankAccount", "id", "getManagementFees", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoices", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PaymentRepository {
    Object createInvestmentOrder(CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    Object createPaymentOrder(CreatePaymentOrderRequestEntity createPaymentOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    Object deleteRecurringPayment(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object deleteWithdrawal(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object getBankAccount(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends BankAccountEntity>> continuation);

    Object getBankAccounts(Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<BankAccountEntity>>> continuation);

    Object getInvestmentOrders(boolean z, String str, Continuation<? super Either<? extends MfErrorEntity, InvestmentOrdersEntity>> continuation);

    Object getInvoices(CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InvoiceEntity>>> continuation);

    Object getManagementFees(CachePolicy cachePolicy, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<ManagementFeesEntity>>> continuation);

    Object getPaymentOrders(Integer num, Integer num2, String str, Set<? extends PaymentOrderStatusEntity> set, Set<? extends PaymentOrderFrequencyTypeEntity> set2, Set<? extends PaymentMethodTypeEntity> set3, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PaymentOrderEntity>>> continuation);

    Object getPayments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<PaymentEntity>>> continuation);

    Object getRecurringPayments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<RecurringPaymentEntity>>> continuation);

    Object getWithdrawals(PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<WithdrawalEntity>>> continuation);

    /* compiled from: PaymentRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getPaymentOrders$default(PaymentRepository paymentRepository, Integer num, Integer num2, String str, Set set, Set set2, Set set3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaymentOrders");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = 1000;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            set = SetsKt.emptySet();
        }
        if ((i & 16) != 0) {
            set2 = SetsKt.emptySet();
        }
        if ((i & 32) != 0) {
            set3 = SetsKt.emptySet();
        }
        return paymentRepository.getPaymentOrders(num, num2, str, set, set2, set3, continuation);
    }

    static /* synthetic */ Object getInvoices$default(PaymentRepository paymentRepository, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInvoices");
        }
        if ((i & 1) != 0) {
            cachePolicy = CachePolicy.Never.INSTANCE;
        }
        return paymentRepository.getInvoices(cachePolicy, continuation);
    }
}
