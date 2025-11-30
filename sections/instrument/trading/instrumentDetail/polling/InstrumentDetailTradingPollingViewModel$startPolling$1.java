package com.moneyfarm.sections.instrument.trading.instrumentDetail.polling;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.trading.model.InstrumentDetailTradingPollingSideEffect;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailTradingPollingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel$startPolling$1", f = "InstrumentDetailTradingPollingViewModel.kt", i = {0}, l = {27}, m = "invokeSuspend", n = {"order"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingPollingViewModel$startPolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ InstrumentDetailTradingPollingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailTradingPollingViewModel$startPolling$1(InstrumentDetailTradingPollingViewModel instrumentDetailTradingPollingViewModel, Continuation<? super InstrumentDetailTradingPollingViewModel$startPolling$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailTradingPollingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailTradingPollingViewModel$startPolling$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailTradingPollingViewModel$startPolling$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object obj2;
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            this.L$0 = objectRef2;
            this.label = 1;
            if (TimeoutKt.withTimeoutOrNull(10000L, new AnonymousClass1(this.this$0, objectRef2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        TradingOrderEntity tradingOrderEntity = (TradingOrderEntity) objectRef.element;
        if (tradingOrderEntity != null) {
            obj2 = InstrumentDetailTradingPollingSideEffect.PollingCompleted.m19705boximpl(InstrumentDetailTradingPollingSideEffect.PollingCompleted.m19706constructorimpl(tradingOrderEntity));
        } else {
            obj2 = (InstrumentDetailTradingPollingSideEffect) InstrumentDetailTradingPollingSideEffect.PollingFailed.INSTANCE;
        }
        mutableStateFlow = this.this$0._sideEffectFlow;
        mutableStateFlow.tryEmit(obj2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InstrumentDetailTradingPollingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel$startPolling$1$1", f = "InstrumentDetailTradingPollingViewModel.kt", i = {0, 1, 1, 1}, l = {29, 36}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "$this$withTimeoutOrNull", g.h, "$i$a$-let-InstrumentDetailTradingPollingViewModel$startPolling$1$1$1"}, s = {"L$0", "L$0", "L$1", "I$0"})
    /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel$startPolling$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<TradingOrderEntity> $order;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ InstrumentDetailTradingPollingViewModel this$0;

        /* compiled from: InstrumentDetailTradingPollingViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel$startPolling$1$1$WhenMappings */
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TradingStatus.values().length];
                try {
                    iArr[TradingStatus.Filled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TradingStatus.Rejected.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InstrumentDetailTradingPollingViewModel instrumentDetailTradingPollingViewModel, Ref.ObjectRef<TradingOrderEntity> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = instrumentDetailTradingPollingViewModel;
            this.$order = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$order, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
        
            if (r12 == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x008c, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r11) == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
        /* JADX WARN: Type inference failed for: r12v12, types: [T, com.moneyfarm.domain.entities.trading.TradingOrderEntity, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005d -> B:12:0x0026). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008a -> B:12:0x0026). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TradingRepository tradingRepository;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    ?? r12 = (TradingOrderEntity) ((Either) obj).getOrNull();
                    if (r12 != 0) {
                        this.$order.element = r12;
                        int i2 = WhenMappings.$EnumSwitchMapping$0[r12.getOrderStatus().getStatus().ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = coroutineScope;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(r12);
                        this.I$0 = 0;
                        this.label = 2;
                    }
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        tradingRepository = this.this$0.tradingRepository;
                        String orderId = this.this$0.getArgs().getOrderId();
                        Intrinsics.checkNotNullExpressionValue(orderId, "getOrderId(...)");
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.label = 1;
                        obj = TradingRepository.getTradingOrderById$default(tradingRepository, orderId, null, this, 2, null);
                    } else {
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }
}
