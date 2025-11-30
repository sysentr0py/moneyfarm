package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.TradingRecurringOrdersSummaryMapper;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrdersSummary;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getRecurringTradingOrdersSummary$2", f = "TradingRepositoryImpl.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getRecurringTradingOrdersSummary$2 extends SuspendLambda implements Function1<Continuation<? super TradingRecurringOrdersSummaryEntity>, Object> {
    final /* synthetic */ List<String> $portfolioIds;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$getRecurringTradingOrdersSummary$2(TradingRepositoryImpl tradingRepositoryImpl, List<String> list, Continuation<? super TradingRepositoryImpl$getRecurringTradingOrdersSummary$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$portfolioIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getRecurringTradingOrdersSummary$2(this.this$0, this.$portfolioIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TradingRecurringOrdersSummaryEntity> continuation) {
        return ((TradingRepositoryImpl$getRecurringTradingOrdersSummary$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingRecurringOrdersSummaryMapper tradingRecurringOrdersSummaryMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<String> list = this.$portfolioIds;
            if (list.isEmpty()) {
                list = null;
            }
            String joinToString$default = list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null;
            this.label = 1;
            obj = mfClientManagerDelegate.getRecurringTradingOrdersSummary(joinToString$default, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tradingRecurringOrdersSummaryMapper = this.this$0.tradingRecurringOrdersSummaryMapper;
        return tradingRecurringOrdersSummaryMapper.mapFrom((TradingRecurringOrdersSummary) obj);
    }
}
