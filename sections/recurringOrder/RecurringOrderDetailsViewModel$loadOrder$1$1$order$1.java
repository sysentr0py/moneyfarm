package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.raise.Raise;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$loadOrder$1$1$order$1", f = "RecurringOrderDetailsViewModel.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringOrderDetailsViewModel$loadOrder$1$1$order$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TradingRecurringOrderEntity>, Object> {
    final /* synthetic */ Raise<MfErrorEntity> $this_either;
    Object L$0;
    int label;
    final /* synthetic */ RecurringOrderDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecurringOrderDetailsViewModel$loadOrder$1$1$order$1(Raise<? super MfErrorEntity> raise, RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, Continuation<? super RecurringOrderDetailsViewModel$loadOrder$1$1$order$1> continuation) {
        super(2, continuation);
        this.$this_either = raise;
        this.this$0 = recurringOrderDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringOrderDetailsViewModel$loadOrder$1$1$order$1(this.$this_either, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TradingRecurringOrderEntity> continuation) {
        return ((RecurringOrderDetailsViewModel$loadOrder$1$1$order$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingRepository tradingRepository;
        String str;
        String str2;
        Raise<MfErrorEntity> raise;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Raise<MfErrorEntity> raise2 = this.$this_either;
            RecurringOrderDetailsViewModel.Companion companion = RecurringOrderDetailsViewModel.INSTANCE;
            tradingRepository = this.this$0.tradingRepository;
            str = this.this$0.portfolioId;
            str2 = this.this$0.instrumentId;
            this.L$0 = raise2;
            this.label = 1;
            Object recurringTradingOrder = companion.getRecurringTradingOrder(tradingRepository, str, str2, this);
            if (recurringTradingOrder == coroutine_suspended) {
                return coroutine_suspended;
            }
            raise = raise2;
            obj = recurringTradingOrder;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            raise = (Raise) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return raise.bind((Either<? extends MfErrorEntity, ? extends A>) obj);
    }
}
