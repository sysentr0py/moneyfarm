package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$sendOrder$1", f = "InstrumentTradingViewModel.kt", i = {0, 1}, l = {986, 991}, m = "invokeSuspend", n = {"tradingAmount", "tradingAmount"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$sendOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TradingOrderTypeConfigUIState.Type $selectedOrderType;
    final /* synthetic */ TradingEstimateUIModel $tradingEstimateUIModel;
    Object L$0;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$sendOrder$1(InstrumentTradingViewModel instrumentTradingViewModel, TradingEstimateUIModel tradingEstimateUIModel, TradingOrderTypeConfigUIState.Type type, Continuation<? super InstrumentTradingViewModel$sendOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentTradingViewModel;
        this.$tradingEstimateUIModel = tradingEstimateUIModel;
        this.$selectedOrderType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentTradingViewModel$sendOrder$1(this.this$0, this.$tradingEstimateUIModel, this.$selectedOrderType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentTradingViewModel$sendOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r2 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        if (r2 == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        Object sendRegularOrder;
        Object sendRecurringOrder;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._stockDetailUIModelFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, TradingInstrumentBaseConfig.copy$default((TradingInstrumentBaseConfig) value, true, null, null, null, null, null, null, false, 254, null)));
            TradingAmountEntity tradingAmountEntity = TradingEstimateUIModel.INSTANCE.toTradingAmountEntity(this.$tradingEstimateUIModel, true);
            TradingOrderTypeConfigUIState.Type type = this.$selectedOrderType;
            if (!(type instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                this.label = 2;
                sendRegularOrder = this.this$0.sendRegularOrder(tradingAmountEntity, this);
            } else {
                this.L$0 = SpillingKt.nullOutSpilledVariable(tradingAmountEntity);
                this.label = 1;
                sendRecurringOrder = this.this$0.sendRecurringOrder(tradingAmountEntity, ((TradingOrderTypeConfigUIState.Type.RecurringOrder) type).getUpdate(), this);
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableStateFlow2 = this.this$0._stockDetailUIModelFlow;
        do {
            value2 = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value2, TradingInstrumentBaseConfig.copy$default((TradingInstrumentBaseConfig) value2, false, null, null, null, null, null, null, false, 254, null)));
        return Unit.INSTANCE;
    }
}
