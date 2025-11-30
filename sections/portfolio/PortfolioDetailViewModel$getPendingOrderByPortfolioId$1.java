package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.interactors.trading.OrderFilter;
import com.moneyfarm.core.interactors.trading.PageOrderList;
import com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$getPendingOrderByPortfolioId$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {1691}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$getPendingOrderByPortfolioId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$getPendingOrderByPortfolioId$1(PortfolioDetailViewModel portfolioDetailViewModel, String str, Continuation<? super PortfolioDetailViewModel$getPendingOrderByPortfolioId$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$getPendingOrderByPortfolioId$1(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$getPendingOrderByPortfolioId$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingOrdersListUseCase tradingOrdersListUseCase;
        LiveDataResult failure;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tradingOrdersListUseCase = this.this$0.getTradingPendingOrdersUseCase;
            this.label = 1;
            obj = tradingOrdersListUseCase.execute2(new OrderFilter(CollectionsKt.listOf(this.$portfolioId), CollectionsKt.listOf((Object[]) new String[]{TradingStatus.Pending.getKey(), TradingStatus.Accepted.getKey(), TradingStatus.PartiallyFilled.getKey()}), null, null, null, null, 60, null), (Continuation<? super Either<? extends MfErrorEntity, PageOrderList>>) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            failure = new LiveDataResult.Success(((PageOrderList) ((Either.Right) either).getValue()).getOrderList());
        } else if (either instanceof Either.Left) {
            failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableLiveData = this.this$0.mPendingOrderListLiveData;
        mutableLiveData.setValue(failure);
        return Unit.INSTANCE;
    }
}
