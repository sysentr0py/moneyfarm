package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$getInstrumentDetail$1", f = "InstrumentTradingViewModel.kt", i = {0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1224, 1234, 1262}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "newDetails", "$this$launch", "newDetails", "newOrderTypesConfig", "$this$update$iv", "prevValue$iv", g.h, "$i$f$update", "$i$a$-update-InstrumentTradingViewModel$getInstrumentDetail$1$1"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$getInstrumentDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$getInstrumentDetail$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$getInstrumentDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstrumentTradingViewModel$getInstrumentDetail$1 instrumentTradingViewModel$getInstrumentDetail$1 = new InstrumentTradingViewModel$getInstrumentDetail$1(this.this$0, continuation);
        instrumentTradingViewModel$getInstrumentDetail$1.L$0 = obj;
        return instrumentTradingViewModel$getInstrumentDetail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentTradingViewModel$getInstrumentDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x017e, code lost:
    
        if (r13 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0180, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c0, code lost:
    
        if (r13 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0075, code lost:
    
        if (r13 == r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0122  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x017e -> B:7:0x0181). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase;
        TradingInstrumentBaseConfig tradingInstrumentBaseConfig;
        Object verifyW8BenEligibility;
        Channel channel;
        MutableStateFlow mutableStateFlow;
        InstrumentTradingViewModel instrumentTradingViewModel;
        Object value;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState;
        AssetTypeRecurringPlanSupportUseCase assetTypeRecurringPlanSupportUseCase;
        List<TradingOrderTypeConfigUIState.Type> availableOrderTypes;
        TradingOrderTypeConfigUIState.Type selectedType;
        TradingOrderTypeConfigUIState buildOrderTypeConfigForNewDetails;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        TradingInstrumentBaseConfig tradingInstrumentBaseConfig2;
        InstrumentTradingViewModel instrumentTradingViewModel2;
        int i;
        PromoFreeFeesUseCase promoFreeFeesUseCase;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            tradingInstrumentBaseConfigUseCase = this.this$0.tradingInstrumentBaseConfigUseCase;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = tradingInstrumentBaseConfigUseCase.invoke(this.this$0.getPortfolioId(), this.this$0.getInstrumentId(), FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()), this);
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i2 == 2) {
            tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) this.L$1;
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._orderTypeFlow;
            instrumentTradingViewModel = this.this$0;
            do {
                value = mutableStateFlow.getValue();
                tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) value;
                boolean z = instrumentTradingViewModel.getType() != InstrumentTradingFlowTypeUI.Buy && FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()) && tradingInstrumentBaseConfig.getCanTradeFxInstruments();
                assetTypeRecurringPlanSupportUseCase = instrumentTradingViewModel.assetTypeRecurringPlanSupportUseCase;
                availableOrderTypes = InstrumentTradingViewModelKt.availableOrderTypes(tradingInstrumentBaseConfig, z, assetTypeRecurringPlanSupportUseCase);
                if ((tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) && ((TradingOrderTypeConfigUIState.Type.RecurringOrder) tradingOrderTypeConfigUIState.getSelectedType()).getUpdate()) {
                    availableOrderTypes = CollectionsKt.listOf(tradingOrderTypeConfigUIState.getSelectedType());
                }
                selectedType = tradingOrderTypeConfigUIState.getSelectedType();
                if (!availableOrderTypes.contains(selectedType)) {
                    selectedType = null;
                }
                buildOrderTypeConfigForNewDetails = InstrumentTradingViewModelKt.buildOrderTypeConfigForNewDetails(availableOrderTypes, selectedType, tradingInstrumentBaseConfig);
            } while (!mutableStateFlow.compareAndSet(value, buildOrderTypeConfigForNewDetails));
            this.this$0.setOrderType(buildOrderTypeConfigForNewDetails.getSelectedType());
            mutableStateFlow2 = this.this$0._stockDetailUIModelFlow;
            mutableStateFlow2.setValue(tradingInstrumentBaseConfig);
            mutableStateFlow3 = this.this$0.promoFreeFees;
            mutableStateFlow4 = mutableStateFlow3;
            tradingInstrumentBaseConfig2 = tradingInstrumentBaseConfig;
            instrumentTradingViewModel2 = this.this$0;
            i = 0;
            r4 = mutableStateFlow4.getValue();
            promoFreeFeesUseCase = instrumentTradingViewModel2.promoFreeFeesUseCase;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(tradingInstrumentBaseConfig2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(buildOrderTypeConfigForNewDetails);
            this.L$3 = mutableStateFlow4;
            this.L$4 = instrumentTradingViewModel2;
            this.L$5 = r4;
            this.L$6 = SpillingKt.nullOutSpilledVariable((PromoFreeFeesEntity) r4);
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 3;
            obj = promoFreeFeesUseCase.invoke(this);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            Object value2 = this.L$5;
            instrumentTradingViewModel2 = (InstrumentTradingViewModel) this.L$4;
            mutableStateFlow4 = (MutableStateFlow) this.L$3;
            buildOrderTypeConfigForNewDetails = (TradingOrderTypeConfigUIState) this.L$2;
            tradingInstrumentBaseConfig2 = (TradingInstrumentBaseConfig) this.L$1;
            ResultKt.throwOnFailure(obj);
            if (mutableStateFlow4.compareAndSet(value2, (PromoFreeFeesEntity) ((Either) obj).getOrNull())) {
                return Unit.INSTANCE;
            }
            value2 = mutableStateFlow4.getValue();
            promoFreeFeesUseCase = instrumentTradingViewModel2.promoFreeFeesUseCase;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(tradingInstrumentBaseConfig2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(buildOrderTypeConfigForNewDetails);
            this.L$3 = mutableStateFlow4;
            this.L$4 = instrumentTradingViewModel2;
            this.L$5 = value2;
            this.L$6 = SpillingKt.nullOutSpilledVariable((PromoFreeFeesEntity) value2);
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 3;
            obj = promoFreeFeesUseCase.invoke(this);
        }
        tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) ((Either) obj).getOrNull();
        if (tradingInstrumentBaseConfig == null) {
            channel = this.this$0.mNavigateAlertErrorLiveData;
            channel.mo9388trySendJP2dKIU(InstrumentAlertErrorTypeUI.NoAvailable.INSTANCE);
            return Unit.INSTANCE;
        }
        if (this.this$0.getType() == InstrumentTradingFlowTypeUI.Buy) {
            InstrumentTradingViewModel instrumentTradingViewModel3 = this.this$0;
            String id = tradingInstrumentBaseConfig.getInstrument().getId();
            boolean z2 = tradingInstrumentBaseConfig.getFxRate() != null;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = tradingInstrumentBaseConfig;
            this.label = 2;
            verifyW8BenEligibility = instrumentTradingViewModel3.verifyW8BenEligibility(id, z2, this);
        }
        mutableStateFlow = this.this$0._orderTypeFlow;
        instrumentTradingViewModel = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) value;
            if (instrumentTradingViewModel.getType() != InstrumentTradingFlowTypeUI.Buy) {
            }
            assetTypeRecurringPlanSupportUseCase = instrumentTradingViewModel.assetTypeRecurringPlanSupportUseCase;
            availableOrderTypes = InstrumentTradingViewModelKt.availableOrderTypes(tradingInstrumentBaseConfig, z, assetTypeRecurringPlanSupportUseCase);
            if (tradingOrderTypeConfigUIState.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                availableOrderTypes = CollectionsKt.listOf(tradingOrderTypeConfigUIState.getSelectedType());
            }
            selectedType = tradingOrderTypeConfigUIState.getSelectedType();
            if (!availableOrderTypes.contains(selectedType)) {
            }
            buildOrderTypeConfigForNewDetails = InstrumentTradingViewModelKt.buildOrderTypeConfigForNewDetails(availableOrderTypes, selectedType, tradingInstrumentBaseConfig);
        } while (!mutableStateFlow.compareAndSet(value, buildOrderTypeConfigForNewDetails));
        this.this$0.setOrderType(buildOrderTypeConfigForNewDetails.getSelectedType());
        mutableStateFlow2 = this.this$0._stockDetailUIModelFlow;
        mutableStateFlow2.setValue(tradingInstrumentBaseConfig);
        mutableStateFlow3 = this.this$0.promoFreeFees;
        mutableStateFlow4 = mutableStateFlow3;
        tradingInstrumentBaseConfig2 = tradingInstrumentBaseConfig;
        instrumentTradingViewModel2 = this.this$0;
        i = 0;
        value2 = mutableStateFlow4.getValue();
        promoFreeFeesUseCase = instrumentTradingViewModel2.promoFreeFeesUseCase;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(tradingInstrumentBaseConfig2);
        this.L$2 = SpillingKt.nullOutSpilledVariable(buildOrderTypeConfigForNewDetails);
        this.L$3 = mutableStateFlow4;
        this.L$4 = instrumentTradingViewModel2;
        this.L$5 = value2;
        this.L$6 = SpillingKt.nullOutSpilledVariable((PromoFreeFeesEntity) value2);
        this.I$0 = i;
        this.I$1 = 0;
        this.label = 3;
        obj = promoFreeFeesUseCase.invoke(this);
    }
}
