package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.salesforce.marketingcloud.push.g;
import java.math.BigDecimal;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Ljava/math/BigDecimal;", g.h, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$priceForOrderType$1", f = "InstrumentTradingViewModel.kt", i = {0, 0, 1, 1}, l = {271, 273}, m = "invokeSuspend", n = {"$this$transformLatest", g.h, "$this$transformLatest", g.h}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$priceForOrderType$1 extends SuspendLambda implements Function3<FlowCollector<? super BigDecimal>, TradingOrderTypeConfigUIState, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$priceForOrderType$1(InstrumentTradingViewModel instrumentTradingViewModel, Continuation<? super InstrumentTradingViewModel$priceForOrderType$1> continuation) {
        super(3, continuation);
        this.this$0 = instrumentTradingViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super BigDecimal> flowCollector, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, Continuation<? super Unit> continuation) {
        InstrumentTradingViewModel$priceForOrderType$1 instrumentTradingViewModel$priceForOrderType$1 = new InstrumentTradingViewModel$priceForOrderType$1(this.this$0, continuation);
        instrumentTradingViewModel$priceForOrderType$1.L$0 = flowCollector;
        instrumentTradingViewModel$priceForOrderType$1.L$1 = tradingOrderTypeConfigUIState;
        return instrumentTradingViewModel$priceForOrderType$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r7.collect(new com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$priceForOrderType$1.AnonymousClass1(r0), r6) == r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r0.emit(com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel.INSTANCE.getLatestPriceRounded(r6.this$0.getStockDetailUIModel()), r6) == r2) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        }
        ResultKt.throwOnFailure(obj);
        TradingOrderTypeConfigUIState.Type selectedType = tradingOrderTypeConfigUIState.getSelectedType();
        if ((selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) || Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(tradingOrderTypeConfigUIState);
            this.label = 1;
        } else if (Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            mutableStateFlow = this.this$0._limitPriceFlow;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(tradingOrderTypeConfigUIState);
            this.label = 2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InstrumentTradingViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$priceForOrderType$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
        final /* synthetic */ FlowCollector<BigDecimal> $tmp0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(FlowCollector<? super BigDecimal> flowCollector) {
            this.$tmp0 = flowCollector;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, this.$tmp0, FlowCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((BigDecimal) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(BigDecimal bigDecimal, Continuation<? super Unit> continuation) {
            Object emit = this.$tmp0.emit(bigDecimal, continuation);
            return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
        }
    }
}
