package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.payment.PaymentMethodTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderFrequencyTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderStatusMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.payment.PaymentMethodTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderFrequencyTypeEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderStatusEntity;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getPaymentOrders$2", f = "PaymentRepositoryImpl.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getPaymentOrders$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<PaymentOrderEntity>>, Object> {
    final /* synthetic */ Set<PaymentOrderFrequencyTypeEntity> $frequencyType;
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ Set<PaymentMethodTypeEntity> $paymentMethod;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ Set<PaymentOrderStatusEntity> $status;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaymentRepositoryImpl$getPaymentOrders$2(PaymentRepositoryImpl paymentRepositoryImpl, Integer num, Integer num2, String str, Set<? extends PaymentOrderStatusEntity> set, Set<? extends PaymentOrderFrequencyTypeEntity> set2, Set<? extends PaymentMethodTypeEntity> set3, Continuation<? super PaymentRepositoryImpl$getPaymentOrders$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
        this.$page = num;
        this.$pageSize = num2;
        this.$portfolioId = str;
        this.$status = set;
        this.$frequencyType = set2;
        this.$paymentMethod = set3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getPaymentOrders$2(this.this$0, this.$page, this.$pageSize, this.$portfolioId, this.$status, this.$frequencyType, this.$paymentMethod, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<PaymentOrderEntity>> continuation) {
        return ((PaymentRepositoryImpl$getPaymentOrders$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PaymentMethodTypeMapper paymentMethodTypeMapper;
        PaymentOrderFrequencyTypeMapper paymentOrderFrequencyTypeMapper;
        PaymentOrderStatusMapper paymentOrderStatusMapper;
        PaginateMapper paginateMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            Integer num = this.$page;
            Integer num2 = this.$pageSize;
            String str = this.$portfolioId;
            Set<PaymentOrderStatusEntity> set = this.$status;
            PaymentRepositoryImpl paymentRepositoryImpl = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            for (PaymentOrderStatusEntity paymentOrderStatusEntity : set) {
                paymentOrderStatusMapper = paymentRepositoryImpl.paymentOrderStatusMapper;
                arrayList.add(paymentOrderStatusMapper.mapTo(paymentOrderStatusEntity).getKey());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            Set<PaymentOrderFrequencyTypeEntity> set2 = this.$frequencyType;
            PaymentRepositoryImpl paymentRepositoryImpl2 = this.this$0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            for (PaymentOrderFrequencyTypeEntity paymentOrderFrequencyTypeEntity : set2) {
                paymentOrderFrequencyTypeMapper = paymentRepositoryImpl2.paymentOrderFrequencyTypeMapper;
                arrayList2.add(paymentOrderFrequencyTypeMapper.mapTo(paymentOrderFrequencyTypeEntity).getKey());
            }
            String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
            Set<PaymentMethodTypeEntity> set3 = this.$paymentMethod;
            PaymentRepositoryImpl paymentRepositoryImpl3 = this.this$0;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
            for (PaymentMethodTypeEntity paymentMethodTypeEntity : set3) {
                paymentMethodTypeMapper = paymentRepositoryImpl3.paymentMethodTypeMapper;
                arrayList3.add(paymentMethodTypeMapper.mapTo(paymentMethodTypeEntity).getKey());
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getPaymentOrders(num, num2, str, strArr, strArr2, (String[]) arrayList3.toArray(new String[0]), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        paginateMapper = this.this$0.paginatePaymentOrderMapper;
        return paginateMapper.mapFrom((PaginateResponse) obj);
    }
}
