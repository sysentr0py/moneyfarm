package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.MarketFeeTypeMapper;
import com.moneyfarm.data.mappers.trading.TradingOrderRequestMapper;
import com.moneyfarm.data.publicApi.MarketFee;
import com.moneyfarm.data.publicApi.MarketFees;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$calculateMarketFees$2", f = "TradingRepositoryImpl.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$calculateMarketFees$2 extends SuspendLambda implements Function1<Continuation<? super MarketFeesEntity>, Object> {
    final /* synthetic */ TradingOrderRequestEntity $order;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$calculateMarketFees$2(TradingRepositoryImpl tradingRepositoryImpl, TradingOrderRequestEntity tradingOrderRequestEntity, Continuation<? super TradingRepositoryImpl$calculateMarketFees$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$order = tradingOrderRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$calculateMarketFees$2(this.this$0, this.$order, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super MarketFeesEntity> continuation) {
        return ((TradingRepositoryImpl$calculateMarketFees$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingOrderRequestMapper tradingOrderRequestMapper;
        MarketFeeTypeMapper marketFeeTypeMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            tradingOrderRequestMapper = this.this$0.tradingOrderRequestMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.calculateMarketFees(tradingOrderRequestMapper.mapTo(this.$order), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TradingRepositoryImpl tradingRepositoryImpl = this.this$0;
        List<MarketFee> fees = ((MarketFees) obj).getFees();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fees, 10));
        for (MarketFee marketFee : fees) {
            marketFeeTypeMapper = tradingRepositoryImpl.marketFeeTypeMapper;
            arrayList.add(new MarketFeeEntity(marketFeeTypeMapper.mapFrom(marketFee.getType()), marketFee.getAmount()));
        }
        return new MarketFeesEntity(arrayList);
    }
}
