package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.instrument.trading.TradingValidationErrorUseCase;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "details", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "tradingRules", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "valueOrder", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$validationErrorAlertFlow$1", f = "InstrumentTradingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$validationErrorAlertFlow$1 extends SuspendLambda implements Function5<TradingInstrumentBaseConfig, LiveDataResult<InstrumentTradingRulesRepository.Rules>, TradingEstimateUIModel, TradingOrderTypeConfigUIState, Continuation<? super InstrumentAlertErrorTypeUI>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$validationErrorAlertFlow$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$validationErrorAlertFlow$1> continuation) {
        super(5, continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(TradingInstrumentBaseConfig tradingInstrumentBaseConfig, LiveDataResult<InstrumentTradingRulesRepository.Rules> liveDataResult, TradingEstimateUIModel tradingEstimateUIModel, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super InstrumentAlertErrorTypeUI> continuation) {
        InstrumentTradingViewModel$validationErrorAlertFlow$1 instrumentTradingViewModel$validationErrorAlertFlow$1 = new InstrumentTradingViewModel$validationErrorAlertFlow$1(this.this$0, continuation);
        instrumentTradingViewModel$validationErrorAlertFlow$1.L$0 = tradingInstrumentBaseConfig;
        instrumentTradingViewModel$validationErrorAlertFlow$1.L$1 = liveDataResult;
        instrumentTradingViewModel$validationErrorAlertFlow$1.L$2 = tradingEstimateUIModel;
        instrumentTradingViewModel$validationErrorAlertFlow$1.L$3 = tradingOrderTypeConfigUIState;
        return instrumentTradingViewModel$validationErrorAlertFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TradingValidationErrorUseCase tradingValidationErrorUseCase;
        TradingInstrumentBaseConfig tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) this.L$0;
        LiveDataResult<InstrumentTradingRulesRepository.Rules> liveDataResult = (LiveDataResult) this.L$1;
        TradingEstimateUIModel tradingEstimateUIModel = (TradingEstimateUIModel) this.L$2;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) this.L$3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            tradingValidationErrorUseCase = this.this$0.tradingValidationErrorUseCase;
            return tradingValidationErrorUseCase.invoke(this.this$0.getType(), tradingInstrumentBaseConfig, liveDataResult, tradingEstimateUIModel, tradingOrderTypeConfigUIState.getSelectedType());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
