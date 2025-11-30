package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.payment.BankAccountMapper;
import com.moneyfarm.data.mappers.payment.CreateInvestmentOrderRequestMapper;
import com.moneyfarm.data.mappers.payment.CreatePaymentOrderRequestMapper;
import com.moneyfarm.data.mappers.payment.InvestmentOrdersMapper;
import com.moneyfarm.data.mappers.payment.InvoicesMapper;
import com.moneyfarm.data.mappers.payment.PaymentMethodTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderFrequencyTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderStatusMapper;
import com.moneyfarm.data.mappers.payment.PaymentsMapper;
import com.moneyfarm.data.mappers.payment.RecurringContributionMapper;
import com.moneyfarm.data.mappers.payment.WithdrawalMapper;
import com.moneyfarm.data.mappers.product.ManagementFeesMapper;
import com.moneyfarm.data.publicApi.payment.BankAccount;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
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
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$¢\u0006\u0004\b%\u0010&J\"\u0010.\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104J(\u00105\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u001f0/2\u0006\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u00109J\"\u0010:\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010;\u001a\u000203H\u0096@¢\u0006\u0002\u00104J \u0010<\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001f0/H\u0096@¢\u0006\u0002\u0010>Jh\u0010?\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0@0/2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010D\u001a\u0004\u0018\u0001032\f\u0010E\u001a\b\u0012\u0004\u0012\u00020G0F2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0F2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020K0FH\u0096@¢\u0006\u0002\u0010LJ\"\u0010M\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020N0/2\u0006\u0010O\u001a\u00020PH\u0096@¢\u0006\u0002\u0010QJ,\u0010R\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020S0/2\u0006\u0010T\u001a\u00020U2\b\u0010D\u001a\u0004\u0018\u000103H\u0096@¢\u0006\u0002\u0010VJ\"\u0010W\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020N0/2\u0006\u0010O\u001a\u00020XH\u0096@¢\u0006\u0002\u0010YJ \u0010Z\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0@0/H\u0096@¢\u0006\u0002\u0010>J\"\u0010[\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020-0/2\u0006\u0010\\\u001a\u000203H\u0096@¢\u0006\u0002\u00104J0\u0010]\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0/2\u0006\u0010^\u001a\u00020_2\u0006\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u0010`J(\u0010a\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0\u001f0/2\u0006\u0010^\u001a\u00020_H\u0096@¢\u0006\u0002\u0010cJ \u0010d\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0\u001f0/H\u0096@¢\u0006\u0002\u0010>JJ\u0010f\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002Hg0/\"\b\b\u0000\u0010g*\u00020h2\u0006\u0010i\u001a\u00020j2\u001c\u0010k\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hg0m\u0012\u0006\u0012\u0004\u0018\u00010h0lH\u0096A¢\u0006\u0002\u0010nJh\u0010o\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002Hg0/\"\b\b\u0000\u0010g*\u00020h2\u0006\u0010^\u001a\u00020_2\u0006\u0010i\u001a\u00020j2\u0006\u0010p\u001a\u0002032\f\u0010q\u001a\b\u0012\u0004\u0012\u0002Hg0\u001e2\u001c\u0010k\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hg0m\u0012\u0006\u0012\u0004\u0018\u00010h0lH\u0096A¢\u0006\u0002\u0010rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006s"}, d2 = {"Lcom/moneyfarm/data/repositories/PaymentRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "recurringContributionMapper", "Lcom/moneyfarm/data/mappers/payment/RecurringContributionMapper;", "paymentOrderMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderMapper;", "paymentOrderFrequencyTypeMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyTypeMapper;", "paymentMethodTypeMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentMethodTypeMapper;", "paymentOrderStatusMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentOrderStatusMapper;", "createPaymentOrderRequestMapper", "Lcom/moneyfarm/data/mappers/payment/CreatePaymentOrderRequestMapper;", "investmentOrdersMapper", "Lcom/moneyfarm/data/mappers/payment/InvestmentOrdersMapper;", "createInvestmentOrderRequestMapper", "Lcom/moneyfarm/data/mappers/payment/CreateInvestmentOrderRequestMapper;", "bankAccountMapper", "Lcom/moneyfarm/data/mappers/payment/BankAccountMapper;", "paymentsMapper", "Lcom/moneyfarm/data/mappers/payment/PaymentsMapper;", "feesCacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "feesMapper", "Lcom/moneyfarm/data/mappers/product/ManagementFeesMapper;", "invoicesMapper", "Lcom/moneyfarm/data/mappers/payment/InvoicesMapper;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/data/mappers/payment/RecurringContributionMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderFrequencyTypeMapper;Lcom/moneyfarm/data/mappers/payment/PaymentMethodTypeMapper;Lcom/moneyfarm/data/mappers/payment/PaymentOrderStatusMapper;Lcom/moneyfarm/data/mappers/payment/CreatePaymentOrderRequestMapper;Lcom/moneyfarm/data/mappers/payment/InvestmentOrdersMapper;Lcom/moneyfarm/data/mappers/payment/CreateInvestmentOrderRequestMapper;Lcom/moneyfarm/data/mappers/payment/BankAccountMapper;Lcom/moneyfarm/data/mappers/payment/PaymentsMapper;Lcom/moneyfarm/domain/cache/CacheService;Lcom/moneyfarm/data/mappers/product/ManagementFeesMapper;Lcom/moneyfarm/data/mappers/payment/InvoicesMapper;)V", "paginatePaymentOrderMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "paginateBankAccountMapper", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "deleteRecurringPayment", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/Success;", "recurringPaymentId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWithdrawals", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "platformEntity", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWithdrawal", "withdrawalId", "getRecurringPayments", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentOrders", "Lcom/moneyfarm/domain/entities/PaginateEntity;", MessageType.PAGE, "", "pageSize", "portfolioId", "status", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderStatusEntity;", "frequencyType", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "paymentMethod", "Lcom/moneyfarm/domain/entities/payment/PaymentMethodTypeEntity;", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentOrder", "", "request", "Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/payment/CreatePaymentOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvestmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;", "(Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBankAccounts", "getBankAccount", "id", "getManagementFees", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoices", "Lcom/moneyfarm/domain/entities/payment/InvoiceEntity;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayments", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cacheKey", "cacheService", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentRepositoryImpl implements BaseRepository, PaymentRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final BankAccountMapper bankAccountMapper;
    private final CreateInvestmentOrderRequestMapper createInvestmentOrderRequestMapper;
    private final CreatePaymentOrderRequestMapper createPaymentOrderRequestMapper;
    private final CacheService<List<ManagementFeesEntity>> feesCacheService;
    private final ManagementFeesMapper feesMapper;
    private final InvestmentOrdersMapper investmentOrdersMapper;
    private final InvoicesMapper invoicesMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<BankAccount, BankAccountEntity> paginateBankAccountMapper;
    private final PaginateMapper<PaymentOrder, PaymentOrderEntity> paginatePaymentOrderMapper;
    private final PaymentMethodTypeMapper paymentMethodTypeMapper;
    private final PaymentOrderFrequencyTypeMapper paymentOrderFrequencyTypeMapper;
    private final PaymentOrderMapper paymentOrderMapper;
    private final PaymentOrderStatusMapper paymentOrderStatusMapper;
    private final PaymentsMapper paymentsMapper;
    private final RecurringContributionMapper recurringContributionMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PaymentRepositoryImpl(MfClientManagerDelegate mfClientManager, ErrorTracker errorTracker, ApiExceptionMapper apiExceptionMapper, RecurringContributionMapper recurringContributionMapper, PaymentOrderMapper paymentOrderMapper, PaymentOrderFrequencyTypeMapper paymentOrderFrequencyTypeMapper, PaymentMethodTypeMapper paymentMethodTypeMapper, PaymentOrderStatusMapper paymentOrderStatusMapper, CreatePaymentOrderRequestMapper createPaymentOrderRequestMapper, InvestmentOrdersMapper investmentOrdersMapper, CreateInvestmentOrderRequestMapper createInvestmentOrderRequestMapper, BankAccountMapper bankAccountMapper, PaymentsMapper paymentsMapper, CacheService<List<ManagementFeesEntity>> feesCacheService, ManagementFeesMapper feesMapper, InvoicesMapper invoicesMapper) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(recurringContributionMapper, "recurringContributionMapper");
        Intrinsics.checkNotNullParameter(paymentOrderMapper, "paymentOrderMapper");
        Intrinsics.checkNotNullParameter(paymentOrderFrequencyTypeMapper, "paymentOrderFrequencyTypeMapper");
        Intrinsics.checkNotNullParameter(paymentMethodTypeMapper, "paymentMethodTypeMapper");
        Intrinsics.checkNotNullParameter(paymentOrderStatusMapper, "paymentOrderStatusMapper");
        Intrinsics.checkNotNullParameter(createPaymentOrderRequestMapper, "createPaymentOrderRequestMapper");
        Intrinsics.checkNotNullParameter(investmentOrdersMapper, "investmentOrdersMapper");
        Intrinsics.checkNotNullParameter(createInvestmentOrderRequestMapper, "createInvestmentOrderRequestMapper");
        Intrinsics.checkNotNullParameter(bankAccountMapper, "bankAccountMapper");
        Intrinsics.checkNotNullParameter(paymentsMapper, "paymentsMapper");
        Intrinsics.checkNotNullParameter(feesCacheService, "feesCacheService");
        Intrinsics.checkNotNullParameter(feesMapper, "feesMapper");
        Intrinsics.checkNotNullParameter(invoicesMapper, "invoicesMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.recurringContributionMapper = recurringContributionMapper;
        this.paymentOrderMapper = paymentOrderMapper;
        this.paymentOrderFrequencyTypeMapper = paymentOrderFrequencyTypeMapper;
        this.paymentMethodTypeMapper = paymentMethodTypeMapper;
        this.paymentOrderStatusMapper = paymentOrderStatusMapper;
        this.createPaymentOrderRequestMapper = createPaymentOrderRequestMapper;
        this.investmentOrdersMapper = investmentOrdersMapper;
        this.createInvestmentOrderRequestMapper = createInvestmentOrderRequestMapper;
        this.bankAccountMapper = bankAccountMapper;
        this.paymentsMapper = paymentsMapper;
        this.feesCacheService = feesCacheService;
        this.feesMapper = feesMapper;
        this.invoicesMapper = invoicesMapper;
        this.paginatePaymentOrderMapper = new PaginateMapper<>(paymentOrderMapper);
        this.paginateBankAccountMapper = new PaginateMapper<>(bankAccountMapper);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object deleteRecurringPayment(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$deleteRecurringPayment$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getWithdrawals(PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<WithdrawalEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getWithdrawals$2(this, new WithdrawalMapper(platformEntity), null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object deleteWithdrawal(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$deleteWithdrawal$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getRecurringPayments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<RecurringPaymentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getRecurringPayments$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getPaymentOrders(Integer num, Integer num2, String str, Set<? extends PaymentOrderStatusEntity> set, Set<? extends PaymentOrderFrequencyTypeEntity> set2, Set<? extends PaymentMethodTypeEntity> set3, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PaymentOrderEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getPaymentOrders$2(this, num, num2, str, set, set2, set3, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object createPaymentOrder(CreatePaymentOrderRequestEntity createPaymentOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$createPaymentOrder$2(this, createPaymentOrderRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getInvestmentOrders(boolean z, String str, Continuation<? super Either<? extends MfErrorEntity, InvestmentOrdersEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getInvestmentOrders$2(this, z, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object createInvestmentOrder(CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$createInvestmentOrder$2(this, createInvestmentOrderRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getBankAccounts(Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<BankAccountEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getBankAccounts$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getBankAccount(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends BankAccountEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getBankAccount$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getManagementFees(CachePolicy cachePolicy, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<ManagementFeesEntity>>> continuation) {
        return BaseRepository.handleCachedApiCall$default(this, cachePolicy, null, "management-fees", this.feesCacheService, new PaymentRepositoryImpl$getManagementFees$2(this, platformEntity, null), continuation, 2, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getInvoices(CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InvoiceEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getInvoices$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PaymentRepository
    public Object getPayments(Continuation<? super Either<? extends MfErrorEntity, ? extends List<PaymentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PaymentRepositoryImpl$getPayments$2(this, null), continuation, 1, null);
    }
}
