package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.product.ManagementFeesMapper;
import com.moneyfarm.data.publicApi.ManagementFees;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PaymentRepositoryImpl$getManagementFees$2", f = "PaymentRepositoryImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PaymentRepositoryImpl$getManagementFees$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends ManagementFeesEntity>>, Object> {
    final /* synthetic */ PlatformEntity $platformEntity;
    int label;
    final /* synthetic */ PaymentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepositoryImpl$getManagementFees$2(PaymentRepositoryImpl paymentRepositoryImpl, PlatformEntity platformEntity, Continuation<? super PaymentRepositoryImpl$getManagementFees$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentRepositoryImpl;
        this.$platformEntity = platformEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentRepositoryImpl$getManagementFees$2(this.this$0, this.$platformEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends ManagementFeesEntity>> continuation) {
        return invoke2((Continuation<? super List<ManagementFeesEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<ManagementFeesEntity>> continuation) {
        return ((PaymentRepositoryImpl$getManagementFees$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        ManagementFeesMapper managementFeesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getManagementFees(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable<ManagementFees> iterable = (Iterable) obj;
        PaymentRepositoryImpl paymentRepositoryImpl = this.this$0;
        PlatformEntity platformEntity = this.$platformEntity;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (ManagementFees managementFees : iterable) {
            managementFeesMapper = paymentRepositoryImpl.feesMapper;
            arrayList.add(managementFeesMapper.mapFrom2(new Pair<>(managementFees, platformEntity)));
        }
        return arrayList;
    }
}
