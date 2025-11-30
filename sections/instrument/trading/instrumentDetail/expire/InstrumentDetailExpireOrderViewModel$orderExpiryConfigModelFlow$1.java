package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.authentication.ParameterBuilder;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailExpireOrderViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1", f = "InstrumentDetailExpireOrderViewModel.kt", i = {0, 0}, l = {62}, m = "invokeSuspend", n = {"$this$channelFlow", "job"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super OrderExpiryConfigModel>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InstrumentDetailExpireOrderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1(InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, Continuation<? super InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailExpireOrderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1 instrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1 = new InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1(this.this$0, continuation);
        instrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1.L$0 = obj;
        return instrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super OrderExpiryConfigModel> producerScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            mutableStateFlow = this.this$0._selectedExpiryTypeFlow;
            final InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
            this.label = 1;
            if (mutableStateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1.1

                /* compiled from: InstrumentDetailExpireOrderViewModel.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$WhenMappings */
                /* loaded from: classes10.dex */
                public static final /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[InstrumentDetailExpireOrderViewModel.ExpiryType.values().length];
                        try {
                            iArr[InstrumentDetailExpireOrderViewModel.ExpiryType.GoodTillCancelled.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[InstrumentDetailExpireOrderViewModel.ExpiryType.Day.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[InstrumentDetailExpireOrderViewModel.ExpiryType.GoodTillDate.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((InstrumentDetailExpireOrderViewModel.ExpiryType) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(InstrumentDetailExpireOrderViewModel.ExpiryType expiryType, Continuation<? super Unit> continuation) {
                    MutableStateFlow mutableStateFlow2;
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    objectRef.element = null;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[expiryType.ordinal()];
                    if (i2 == 1) {
                        Object send = producerScope.send(OrderExpiryConfigModel.GoodTillCancelled.INSTANCE, continuation);
                        return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
                    }
                    if (i2 == 2) {
                        Object send2 = producerScope.send(OrderExpiryConfigModel.Day.INSTANCE, continuation);
                        return send2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send2 : Unit.INSTANCE;
                    }
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Ref.ObjectRef<Job> objectRef2 = objectRef;
                    mutableStateFlow2 = instrumentDetailExpireOrderViewModel._expirationForGoodTillDateFlow;
                    final MutableStateFlow mutableStateFlow3 = mutableStateFlow2;
                    objectRef2.element = (T) FlowKt.launchIn(FlowKt.onEach(new Flow<OrderExpiryConfigModel.GoodTillDate>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$emit$$inlined$map$1

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                        /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$emit$$inlined$map$1$2, reason: invalid class name */
                        /* loaded from: classes10.dex */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                            @DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$emit$$inlined$map$1$2", f = "InstrumentDetailExpireOrderViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$emit$$inlined$map$1$2$1, reason: invalid class name */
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

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.$this_unsafeFlow = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                int i;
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
                                            Date date = (Date) obj;
                                            OrderExpiryConfigModel.GoodTillDate goodTillDate = date != null ? new OrderExpiryConfigModel.GoodTillDate(date) : null;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(goodTillDate, anonymousClass1) == coroutine_suspended) {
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

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super OrderExpiryConfigModel.GoodTillDate> flowCollector, Continuation continuation2) {
                            Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation2);
                            return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                        }
                    }, new AnonymousClass2(producerScope)), producerScope);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: InstrumentDetailExpireOrderViewModel.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1$1$2, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<OrderExpiryConfigModel, Continuation<? super Unit>, Object>, SuspendFunction {
                    AnonymousClass2(Object obj) {
                        super(2, obj, ProducerScope.class, ParameterBuilder.SEND_KEY, "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(OrderExpiryConfigModel orderExpiryConfigModel, Continuation<? super Unit> continuation) {
                        return ((ProducerScope) this.receiver).send(orderExpiryConfigModel, continuation);
                    }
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
