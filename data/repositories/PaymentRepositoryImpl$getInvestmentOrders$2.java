package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.payment.InvestmentOrdersMapper;
import com.moneyfarm.data.publicApi.payment.InvestmentOrders;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getInvestmentOrders$2", f = "PaymentRepositoryImpl.kt", i = {}, l = {b.m}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getInvestmentOrders$2 extends SuspendLambda implements Function1<Continuation<? super InvestmentOrdersEntity>, Object> {
    final /* synthetic */ boolean $active;
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepositoryImpl$getInvestmentOrders$2(PaymentRepositoryImpl paymentRepositoryImpl, boolean z, String str, Continuation<? super PaymentRepositoryImpl$getInvestmentOrders$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
        this.$active = z;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getInvestmentOrders$2(this.this$0, this.$active, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InvestmentOrdersEntity> continuation) {
        return ((PaymentRepositoryImpl$getInvestmentOrders$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        InvestmentOrdersMapper investmentOrdersMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getInvestmentOrders(this.$active, this.$portfolioId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        investmentOrdersMapper = this.this$0.investmentOrdersMapper;
        return investmentOrdersMapper.mapFrom((InvestmentOrders) obj);
    }
}
