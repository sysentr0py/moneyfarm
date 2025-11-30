package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.TradingAmountMapper;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrderMapper;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrder;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderUpdateRequest;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$updateRecurringTradingOrder$2", f = "TradingRepositoryImpl.kt", i = {}, l = {332}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$updateRecurringTradingOrder$2 extends SuspendLambda implements Function1<Continuation<? super TradingRecurringOrderEntity>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ TradingAmountEntity $tradingAmount;
    Object L$0;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$updateRecurringTradingOrder$2(TradingRepositoryImpl tradingRepositoryImpl, String str, TradingAmountEntity tradingAmountEntity, Continuation<? super TradingRepositoryImpl$updateRecurringTradingOrder$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$id = str;
        this.$tradingAmount = tradingAmountEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$updateRecurringTradingOrder$2(this.this$0, this.$id, this.$tradingAmount, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TradingRecurringOrderEntity> continuation) {
        return ((TradingRepositoryImpl$updateRecurringTradingOrder$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingRecurringOrderMapper tradingRecurringOrderMapper;
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingAmountMapper tradingAmountMapper;
        TradingRecurringOrderMapper tradingRecurringOrderMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tradingRecurringOrderMapper = this.this$0.tradingRecurringOrderMapper;
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$id;
            tradingAmountMapper = this.this$0.tradingAmountMapper;
            this.L$0 = tradingRecurringOrderMapper;
            this.label = 1;
            Object patchRecurringTradingOrders = mfClientManagerDelegate.patchRecurringTradingOrders(str, new TradingRecurringOrderUpdateRequest(tradingAmountMapper.mapTo(this.$tradingAmount)), this);
            if (patchRecurringTradingOrders == coroutine_suspended) {
                return coroutine_suspended;
            }
            tradingRecurringOrderMapper2 = tradingRecurringOrderMapper;
            obj = patchRecurringTradingOrders;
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
