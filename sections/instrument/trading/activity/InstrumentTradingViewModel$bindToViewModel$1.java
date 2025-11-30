package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$bindToViewModel$1", f = "InstrumentTradingViewModel.kt", i = {}, l = {1454}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModel$bindToViewModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InstrumentTradingRulesRepository $this_bindToViewModel;
    int label;
    final /* synthetic */ InstrumentTradingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingViewModel$bindToViewModel$1(InstrumentTradingViewModel instrumentTradingViewModel, InstrumentTradingRulesRepository instrumentTradingRulesRepository, Continuation<? super InstrumentTradingViewModel$bindToViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentTradingViewModel;
        this.$this_bindToViewModel = instrumentTradingRulesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentTradingViewModel$bindToViewModel$1(this.this$0, this.$this_bindToViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentTradingViewModel$bindToViewModel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._orderTypeFlow;
            this.label = 1;
            if (FlowKt.transformLatest(mutableStateFlow, new InstrumentTradingViewModel$bindToViewModel$1$invokeSuspend$$inlined$flatMapLatest$1(null, this.this$0)).collect(new AnonymousClass2(this.$this_bindToViewModel), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InstrumentTradingViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel$bindToViewModel$1$2, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass2 implements FlowCollector, FunctionAdapter {
        final /* synthetic */ InstrumentTradingRulesRepository $tmp0;

        AnonymousClass2(InstrumentTradingRulesRepository instrumentTradingRulesRepository) {
            this.$tmp0 = instrumentTradingRulesRepository;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new AdaptedFunctionReference(2, this.$tmp0, InstrumentTradingRulesRepository.class, "setTradingConfig", "setTradingConfig(Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;)V", 4);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final Object emit(InstrumentTradingRulesRepository.TradingConfig tradingConfig, Continuation<? super Unit> continuation) {
            Object invokeSuspend$setTradingConfig = InstrumentTradingViewModel$bindToViewModel$1.invokeSuspend$setTradingConfig(this.$tmp0, tradingConfig, continuation);
            return invokeSuspend$setTradingConfig == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? invokeSuspend$setTradingConfig : Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((InstrumentTradingRulesRepository.TradingConfig) obj, (Continuation<? super Unit>) continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$setTradingConfig(InstrumentTradingRulesRepository instrumentTradingRulesRepository, InstrumentTradingRulesRepository.TradingConfig tradingConfig, Continuation continuation) {
        instrumentTradingRulesRepository.setTradingConfig(tradingConfig);
        return Unit.INSTANCE;
    }
}
