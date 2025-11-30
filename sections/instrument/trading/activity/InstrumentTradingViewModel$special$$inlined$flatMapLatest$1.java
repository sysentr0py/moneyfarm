package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.VolatilityReserveUIModel;
import com.salesforce.marketingcloud.push.g;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: Merge.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$special$$inlined$flatMapLatest$1", f = "InstrumentTradingViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", g.h}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super TradingEstimateUIModel>, Pair<? extends BigDecimal, ? extends LiveDataResult<InstrumentTradingRulesRepository.Rules>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, InstrumentTradingViewModel instrumentTradingViewModel) {
        super(3, continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super TradingEstimateUIModel> flowCollector, Pair<? extends BigDecimal, ? extends LiveDataResult<InstrumentTradingRulesRepository.Rules>> pair, Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$special$$inlined$flatMapLatest$1 instrumentTradingViewModel$special$$inlined$flatMapLatest$1 = new InstrumentTradingViewModel$special$$inlined$flatMapLatest$1(continuation, this.this$0);
        instrumentTradingViewModel$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        instrumentTradingViewModel$special$$inlined$flatMapLatest$1.L$1 = pair;
        return instrumentTradingViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve;
        MutableStateFlow mutableStateFlow;
        Flow<TradingEstimateUIModel.Bond> transformLatest;
        InstrumentTradingRulesRepository.Rules rules;
        InstrumentTradingRulesEntity.AmountRule amountRule;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            InstrumentTradingViewModel$special$$inlined$flatMapLatest$1 instrumentTradingViewModel$special$$inlined$flatMapLatest$1 = this;
            Pair pair = (Pair) obj2;
            final BigDecimal bigDecimal = (BigDecimal) pair.component1();
            LiveDataResult liveDataResult = (LiveDataResult) pair.component2();
            LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
            if (success != null && (rules = (InstrumentTradingRulesRepository.Rules) success.getData()) != null) {
                InstrumentTradingRulesEntity m11253unboximpl = rules instanceof InstrumentTradingRulesRepository.Rules.Detailed ? ((InstrumentTradingRulesRepository.Rules.Detailed) rules).m11253unboximpl() : null;
                if (m11253unboximpl != null && m11253unboximpl != null && (amountRule = m11253unboximpl.getAmountRule()) != null) {
                    volatilityReserve = amountRule.getVolatilityReserve();
                    if (InstrumentTradingViewModel.WhenMappings.$EnumSwitchMapping$2[this.this$0.getStockDetailUIModel().getAssetType().ordinal()] == 1) {
                        mutableStateFlow = this.this$0._inputTypeFlow;
                        transformLatest = FlowKt.transformLatest(mutableStateFlow, new InstrumentTradingViewModel$tradingEstimateUIFlow$lambda$12$$inlined$flatMapLatest$1(null, this.this$0, volatilityReserve, bigDecimal));
                    } else {
                        final StateFlow<BigDecimal> quantityFlow = this.this$0.getQuantityFlow();
                        final InstrumentTradingViewModel instrumentTradingViewModel = this.this$0;
                        transformLatest = new Flow<TradingEstimateUIModel.Bond>() { // from class: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$tradingEstimateUIFlow$lambda$12$$inlined$map$1
                            @Override // kotlinx.coroutines.flow.Flow
                            public Object collect(FlowCollector<? super TradingEstimateUIModel.Bond> flowCollector2, Continuation continuation) {
                                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector2, instrumentTradingViewModel, volatilityReserve, bigDecimal), continuation);
                                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                            }

                            /* compiled from: Emitters.kt */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                            /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$tradingEstimateUIFlow$lambda$12$$inlined$map$1$2, reason: invalid class name */
                            /* loaded from: classes10.dex */
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ BigDecimal $price$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;
                                final /* synthetic */ InstrumentTradingRulesEntity.AmountRule.VolatilityReserve $volatilityReserve$inlined;
                                final /* synthetic */ InstrumentTradingViewModel this$0;

                                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$tradingEstimateUIFlow$lambda$12$$inlined$map$1$2", f = "InstrumentTradingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                                /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$tradingEstimateUIFlow$lambda$12$$inlined$map$1$2$1, reason: invalid class name */
                                /* loaded from: classes10.dex */
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int I$0;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, InstrumentTradingViewModel instrumentTradingViewModel, InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve, BigDecimal bigDecimal) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.this$0 = instrumentTradingViewModel;
                                    this.$volatilityReserve$inlined = volatilityReserve;
                                    this.$price$inlined = bigDecimal;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
                                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    int i;
                                    VolatilityReserveUIModel volatilityReserveUIModel;
                                    BigDecimal fxRate;
                                    DetailedInstrumentEntity detailedInstrumentEntity;
                                    BigDecimal adjustmentPercentage;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label -= Integer.MIN_VALUE;
                                            Object obj2 = anonymousClass1.result;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            i = anonymousClass1.label;
                                            if (i != 0) {
                                                ResultKt.throwOnFailure(obj2);
                                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                                BigDecimal bigDecimal = (BigDecimal) obj;
                                                Double calculateAccruedInterestAmount = this.this$0.getStockDetailUIModel().calculateAccruedInterestAmount(bigDecimal.doubleValue());
                                                BigDecimal bigDecimal2 = calculateAccruedInterestAmount != null ? new BigDecimal(String.valueOf(calculateAccruedInterestAmount.doubleValue())) : BigDecimal.ZERO;
                                                Intrinsics.checkNotNull(bigDecimal2);
                                                InstrumentTradingRulesEntity.AmountRule.VolatilityReserve volatilityReserve = this.$volatilityReserve$inlined;
                                                if (volatilityReserve == null || (adjustmentPercentage = volatilityReserve.getAdjustmentPercentage()) == null) {
                                                    volatilityReserveUIModel = null;
                                                } else {
                                                    BigDecimal multiply = adjustmentPercentage.multiply(this.$price$inlined);
                                                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                                                    BigDecimal multiply2 = multiply.multiply(bigDecimal);
                                                    Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
                                                    volatilityReserveUIModel = new VolatilityReserveUIModel(adjustmentPercentage, multiply2);
                                                }
                                                fxRate = this.this$0.getFxRate();
                                                detailedInstrumentEntity = this.this$0.getDetailedInstrumentEntity();
                                                TradingEstimateUIModel.Bond bond = new TradingEstimateUIModel.Bond(bigDecimal, this.$price$inlined, fxRate, bigDecimal2, detailedInstrumentEntity != null ? detailedInstrumentEntity.getCurrency() : null, volatilityReserveUIModel);
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                                anonymousClass1.I$0 = 0;
                                                anonymousClass1.label = 1;
                                                if (flowCollector.emit(bond, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                if (i != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                int i2 = anonymousClass1.I$0;
                                                Object obj3 = anonymousClass1.L$2;
                                                Object obj4 = anonymousClass1.L$0;
                                                ResultKt.throwOnFailure(obj2);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                    Object obj22 = anonymousClass1.result;
                                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    i = anonymousClass1.label;
                                    if (i != 0) {
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        };
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                    this.label = 1;
                    if (FlowKt.emitAll(flowCollector, transformLatest, instrumentTradingViewModel$special$$inlined$flatMapLatest$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            volatilityReserve = null;
            if (InstrumentTradingViewModel.WhenMappings.$EnumSwitchMapping$2[this.this$0.getStockDetailUIModel().getAssetType().ordinal()] == 1) {
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, transformLatest, instrumentTradingViewModel$special$$inlined$flatMapLatest$1) == coroutine_suspended) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
