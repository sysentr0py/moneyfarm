package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrderMapper;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrderRequestMapper;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrder;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderRequestEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$createRecurringTradingOrder$2", f = "TradingRepositoryImpl.kt", i = {}, l = {326}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$createRecurringTradingOrder$2 extends SuspendLambda implements Function1<Continuation<? super TradingRecurringOrderEntity>, Object> {
    final /* synthetic */ TradingRecurringOrderRequestEntity $request;
    Object L$0;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$createRecurringTradingOrder$2(TradingRepositoryImpl tradingRepositoryImpl, TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity, Continuation<? super TradingRepositoryImpl$createRecurringTradingOrder$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$request = tradingRecurringOrderRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$createRecurringTradingOrder$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TradingRecurringOrderEntity> continuation) {
        return ((TradingRepositoryImpl$createRecurringTradingOrder$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingRecurringOrderMapper tradingRecurringOrderMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingRecurringOrderRequestMapper tradingRecurringOrderRequestMapper;
        TradingRecurringOrderMapper tradingRecurringOrderMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tradingRecurringOrderMapper = this.this$0.tradingRecurringOrderMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            tradingRecurringOrderRequestMapper = this.this$0.tradingRecurringOrderRequestMapper;
            this.L$0 = tradingRecurringOrderMapper;
            this.label = 1;
            Object postRecurringTradingOrders = mfClientManagerDelegate.postRecurringTradingOrders(tradingRecurringOrderRequestMapper.mapTo(this.$request), this);
            if (postRecurringTradingOrders == coroutine_suspended) {
                return coroutine_suspended;
            }
            tradingRecurringOrderMapper2 = tradingRecurringOrderMapper;
            obj = postRecurringTradingOrders;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tradingRecurringOrderMapper2 = (TradingRecurringOrderMapper) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return tradingRecurringOrderMapper2.mapFrom((TradingRecurringOrder) obj);
    }
}
