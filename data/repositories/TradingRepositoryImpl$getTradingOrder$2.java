package com.moneyfarm.data.repositories;

import androidx.compose.material.TextFieldImplKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.trading.TradingSideMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.trading.TradingSide;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$getTradingOrder$2", f = "TradingRepositoryImpl.kt", i = {}, l = {TextFieldImplKt.AnimationDuration}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$getTradingOrder$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<TradingOrderEntity>>, Object> {
    final /* synthetic */ List<String> $instrumentId;
    final /* synthetic */ Integer $page;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ List<String> $portfolioId;
    final /* synthetic */ TradingSideEntity $side;
    final /* synthetic */ List<String> $status;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$getTradingOrder$2(TradingRepositoryImpl tradingRepositoryImpl, List<String> list, List<String> list2, List<String> list3, TradingSideEntity tradingSideEntity, Integer num, Integer num2, Continuation<? super TradingRepositoryImpl$getTradingOrder$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$portfolioId = list;
        this.$status = list2;
        this.$instrumentId = list3;
        this.$side = tradingSideEntity;
        this.$page = num;
        this.$pageSize = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$getTradingOrder$2(this.this$0, this.$portfolioId, this.$status, this.$instrumentId, this.$side, this.$page, this.$pageSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<TradingOrderEntity>> continuation) {
        return ((TradingRepositoryImpl$getTradingOrder$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TradingSide tradingSide;
        TradingSideMapper tradingSideMapper;
        PaginateMapper paginateMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<String> list = this.$portfolioId;
            List<String> list2 = this.$status;
            List<String> list3 = this.$instrumentId;
            TradingSideEntity tradingSideEntity = this.$side;
            if (tradingSideEntity != null) {
                tradingSideMapper = this.this$0.tradingSideMapper;
                tradingSide = tradingSideMapper.mapTo(tradingSideEntity);
            } else {
                tradingSide = null;
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getTradingOrder(list, list2, list3, tradingSide, this.$page, this.$pageSize, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        paginateMapper = this.this$0.paginateTradingOrderMapper;
        return paginateMapper.mapFrom((PaginateResponse) obj);
    }
}
