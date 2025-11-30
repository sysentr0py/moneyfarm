package com.moneyfarm.sections.instrument.order;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderStatusCancelEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.order.model.OrderMapperKt;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OrderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.OrderViewModel$cancelOrder$1", f = "OrderViewModel.kt", i = {}, l = {536}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class OrderViewModel$cancelOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $orderId;
    int label;
    final /* synthetic */ OrderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderViewModel$cancelOrder$1(OrderViewModel orderViewModel, String str, Continuation<? super OrderViewModel$cancelOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = orderViewModel;
        this.$orderId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderViewModel$cancelOrder$1(this.this$0, this.$orderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderViewModel$cancelOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingRepository tradingRepository;
        MutableStateFlow mutableStateFlow;
        String label;
        InstrumentTradingFlowTypeUI side;
        MutableStateFlow mutableStateFlow2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tradingRepository = this.this$0.tradingRepository;
            this.label = 1;
            obj = tradingRepository.cancelTradingOrder(this.$orderId, this);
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
        OrderViewModel orderViewModel = this.this$0;
        if (either.isLeft()) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            mutableStateFlow2 = orderViewModel.mOrderResultState;
            Result.Companion companion = Result.INSTANCE;
            mutableStateFlow2.tryEmit(Result.m22923boximpl(Result.m22924constructorimpl(ResultKt.createFailure(mfErrorEntity.getThrowable()))));
        }
        OrderViewModel orderViewModel2 = this.this$0;
        if (either.isRight()) {
            TradingOrderStatusCancelEntity tradingOrderStatusCancelEntity = (TradingOrderStatusCancelEntity) ((Either.Right) either).getValue();
            mutableStateFlow = orderViewModel2.mOrderResultState;
            Result.Companion companion2 = Result.INSTANCE;
            OrderUIModel order = orderViewModel2.getOrder();
            if (order == null || (side = order.getSide()) == null || (label = side.getLabel()) == null) {
                label = InstrumentTradingFlowTypeUI.Buy.getLabel();
            }
            mutableStateFlow.tryEmit(Result.m22923boximpl(Result.m22924constructorimpl(OrderMapperKt.toOrderResultUIModel(tradingOrderStatusCancelEntity, label))));
        }
        return Unit.INSTANCE;
    }
}
