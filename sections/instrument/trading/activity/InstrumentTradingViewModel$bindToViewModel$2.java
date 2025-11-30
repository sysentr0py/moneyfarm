package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.instrument.order.model.OrderMapperKt;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$bindToViewModel$2", f = "InstrumentTradingViewModel.kt", i = {}, l = {1457}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$bindToViewModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InstrumentTradingRulesRepository $this_bindToViewModel;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$bindToViewModel$2(InstrumentTradingViewModel instrumentTradingViewModel, InstrumentTradingRulesRepository instrumentTradingRulesRepository, Continuation<? super InstrumentTradingViewModel$bindToViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = instrumentTradingViewModel;
        this.$this_bindToViewModel = instrumentTradingRulesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentTradingViewModel$bindToViewModel$2(this.this$0, this.$this_bindToViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentTradingViewModel$bindToViewModel$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._orderTypeFlow;
            final InstrumentTradingRulesRepository instrumentTradingRulesRepository = this.$this_bindToViewModel;
            final InstrumentTradingViewModel instrumentTradingViewModel = this.this$0;
            this.label = 1;
            if (mutableStateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$bindToViewModel$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TradingOrderTypeConfigUIState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super Unit> continuation) {
                    TradingOrderCadenceEntity tradingOrderCadenceEntity;
                    InstrumentTradingRulesRepository instrumentTradingRulesRepository2 = InstrumentTradingRulesRepository.this;
                    String portfolioId = instrumentTradingViewModel.getPortfolioId();
                    String instrumentId = instrumentTradingViewModel.getInstrumentId();
                    TradingSideEntity tradingSide = OrderMapperKt.toTradingSide(instrumentTradingViewModel.getType());
                    if (tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                        tradingOrderCadenceEntity = TradingOrderCadenceEntity.RECURRING;
                    } else {
                        tradingOrderCadenceEntity = TradingOrderCadenceEntity.ONE_OFF;
                    }
                    instrumentTradingRulesRepository2.setBaseData(new InstrumentTradingRulesRepository.BaseTradingData(portfolioId, instrumentId, tradingSide, tradingOrderCadenceEntity));
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
