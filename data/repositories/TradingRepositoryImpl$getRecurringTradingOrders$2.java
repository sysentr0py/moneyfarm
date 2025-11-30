package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.trading.RecurringOrderStatusMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.trading.RecurringOrderStatus;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getRecurringTradingOrders$2", f = "TradingRepositoryImpl.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getRecurringTradingOrders$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<TradingRecurringOrderEntity>>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ RecurringOrderStatusEntity $status;
    Object L$0;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$getRecurringTradingOrders$2(TradingRepositoryImpl tradingRepositoryImpl, String str, RecurringOrderStatusEntity recurringOrderStatusEntity, String str2, Integer num, Integer num2, Continuation<? super TradingRepositoryImpl$getRecurringTradingOrders$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$portfolioId = str;
        this.$status = recurringOrderStatusEntity;
        this.$instrumentId = str2;
        this.$page = num;
        this.$pageSize = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getRecurringTradingOrders$2(this.this$0, this.$portfolioId, this.$status, this.$instrumentId, this.$page, this.$pageSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<TradingRecurringOrderEntity>> continuation) {
        return ((TradingRepositoryImpl$getRecurringTradingOrders$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PaginateMapper paginateMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        String str;
        Object recurringTradingOrders;
        PaginateMapper paginateMapper2;
        RecurringOrderStatusMapper recurringOrderStatusMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            paginateMapper = this.this$0.paginateTradingRecurringOrderMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str2 = this.$portfolioId;
            RecurringOrderStatusEntity recurringOrderStatusEntity = this.$status;
            if (recurringOrderStatusEntity != null) {
                recurringOrderStatusMapper = this.this$0.recurringOrderStatusMapper;
                RecurringOrderStatus mapTo = recurringOrderStatusMapper.mapTo(recurringOrderStatusEntity);
                if (mapTo != null) {
                    str = mapTo.getValue();
                    this.L$0 = paginateMapper;
                    this.label = 1;
                    recurringTradingOrders = mfClientManagerDelegate.getRecurringTradingOrders(str2, str, this.$instrumentId, this.$page, this.$pageSize, this);
                    if (recurringTradingOrders != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    paginateMapper2 = paginateMapper;
                    obj = recurringTradingOrders;
                }
            }
            str = null;
            this.L$0 = paginateMapper;
            this.label = 1;
            recurringTradingOrders = mfClientManagerDelegate.getRecurringTradingOrders(str2, str, this.$instrumentId, this.$page, this.$pageSize, this);
            if (recurringTradingOrders != coroutine_suspended) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paginateMapper2 = (PaginateMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return paginateMapper2.mapFrom((PaginateResponse) obj);
    }
}
