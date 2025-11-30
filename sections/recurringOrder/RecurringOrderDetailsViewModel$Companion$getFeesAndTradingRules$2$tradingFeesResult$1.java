package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1", f = "RecurringOrderDetailsViewModel.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends TradingFeesEntity>>, Object> {
    final /* synthetic */ TradingRecurringOrderEntity $recurringOrder;
    final /* synthetic */ TradingRepository $this_getFeesAndTradingRules;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1(TradingRepository tradingRepository, TradingRecurringOrderEntity tradingRecurringOrderEntity, Continuation<? super RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1> continuation) {
        super(2, continuation);
        this.$this_getFeesAndTradingRules = tradingRepository;
        this.$recurringOrder = tradingRecurringOrderEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1(this.$this_getFeesAndTradingRules, this.$recurringOrder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends TradingFeesEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, TradingFeesEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, TradingFeesEntity>> continuation) {
        return ((RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingFeesResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$this_getFeesAndTradingRules.getEstimateFees(new EstimateFeesRequestEntity(this.$recurringOrder.getPortfolioId(), this.$recurringOrder.getInstrument().getId(), null, TradingSideEntity.Buy, TradingTypeEntity.Market, this.$recurringOrder.getAmount(), TradingOrderCadenceEntity.RECURRING), this);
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
            return new Either.Right(((EstimateFeesEntity) ((Either.Right) either).getValue()).getTradingFeeAmount());
        }
        if (either instanceof Either.Left) {
            return either;
        }
        throw new NoWhenBranchMatchedException();
    }
}
