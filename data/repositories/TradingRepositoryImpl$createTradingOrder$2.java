package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.TradingOrderMapper;
import com.moneyfarm.data.mappers.trading.TradingOrderRequestMapper;
import com.moneyfarm.data.publicApi.trading.TradingOrder;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$createTradingOrder$2", f = "TradingRepositoryImpl.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$createTradingOrder$2 extends SuspendLambda implements Function1<Continuation<? super TradingOrderEntity>, Object> {
    final /* synthetic */ TradingOrderRequestEntity $order;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$createTradingOrder$2(TradingRepositoryImpl tradingRepositoryImpl, TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super TradingRepositoryImpl$createTradingOrder$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$order = tradingOrderRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$createTradingOrder$2(this.this$0, this.$order, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TradingOrderEntity> continuation) {
        return ((TradingRepositoryImpl$createTradingOrder$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingOrderRequestMapper tradingOrderRequestMapper;
        TradingOrderMapper tradingOrderMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            tradingOrderRequestMapper = this.this$0.tradingOrderRequestMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.createTradingOrder(tradingOrderRequestMapper.mapTo(this.$order), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tradingOrderMapper = this.this$0.tradingOrderMapper;
        return tradingOrderMapper.mapFrom((TradingOrder) obj);
    }
}
