package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.recurringOrder.RecurringOrderCancelSideEffect;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderCancelViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderCancelViewModel$cancelOrder$1", f = "RecurringOrderCancelViewModel.kt", i = {1, 1, 1, 1, 1}, l = {37, 44}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-RecurringOrderCancelViewModel$cancelOrder$1$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class RecurringOrderCancelViewModel$cancelOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RecurringOrderCancelViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderCancelViewModel$cancelOrder$1(RecurringOrderCancelViewModel recurringOrderCancelViewModel, Continuation<? super RecurringOrderCancelViewModel$cancelOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringOrderCancelViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringOrderCancelViewModel$cancelOrder$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringOrderCancelViewModel$cancelOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:
    
        if (r1.send(r5, r7) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r8 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        TradingRepository tradingRepository;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            if (mutableStateFlow.getValue() instanceof LiveDataResult.Loading) {
                return Unit.INSTANCE;
            }
            mutableStateFlow2 = this.this$0._uiStateFlow;
            mutableStateFlow2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            tradingRepository = this.this$0.tradingRepository;
            this.label = 1;
            obj = tradingRepository.cancelRecurringTradingOrder(this.this$0.getRoute().getOrderId(), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        RecurringOrderCancelViewModel recurringOrderCancelViewModel = this.this$0;
        if (either instanceof Either.Right) {
            Unit unit = (Unit) ((Either.Right) either).getValue();
            Channel<RecurringOrderCancelSideEffect> sideEffectChannel = recurringOrderCancelViewModel.getSideEffectChannel();
            RecurringOrderCancelSideEffect.OrderCancelled orderCancelled = RecurringOrderCancelSideEffect.OrderCancelled.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
            this.L$2 = SpillingKt.nullOutSpilledVariable(unit);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 2;
        } else if (either instanceof Either.Left) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            mutableStateFlow3 = recurringOrderCancelViewModel._uiStateFlow;
            mutableStateFlow3.setValue(new LiveDataResult.Failure(mfErrorEntity));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
