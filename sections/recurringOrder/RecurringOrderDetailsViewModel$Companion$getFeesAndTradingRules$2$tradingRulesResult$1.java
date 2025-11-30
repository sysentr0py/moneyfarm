package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.repository.TradingRepository;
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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1", f = "RecurringOrderDetailsViewModel.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends InstrumentTradingRulesEntity>>, Object> {
    final /* synthetic */ TradingRecurringOrderEntity $recurringOrder;
    final /* synthetic */ TradingRepository $this_getFeesAndTradingRules;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1(TradingRepository tradingRepository, TradingRecurringOrderEntity tradingRecurringOrderEntity, Continuation<? super RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1> continuation) {
        super(2, continuation);
        this.$this_getFeesAndTradingRules = tradingRepository;
        this.$recurringOrder = tradingRecurringOrderEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1(this.$this_getFeesAndTradingRules, this.$recurringOrder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends InstrumentTradingRulesEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, InstrumentTradingRulesEntity>> continuation) {
        return ((RecurringOrderDetailsViewModel$Companion$getFeesAndTradingRules$2$tradingRulesResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object calculateInstrumentTradingRules = this.$this_getFeesAndTradingRules.calculateInstrumentTradingRules(new InstrumentTradingRulesRequestEntity(this.$recurringOrder.getPortfolioId(), this.$recurringOrder.getInstrument().getId(), TradingTypeEntity.Market, this.$recurringOrder.getAmount().getType(), TradingSideEntity.Buy, null, TradingOrderCadenceEntity.RECURRING, 32, null), this);
        return calculateInstrumentTradingRules == coroutine_suspended ? coroutine_suspended : calculateInstrumentTradingRules;
    }
}
