package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.mvi.Intent;
import com.moneyfarm.navigation.AbsNavigationFlowViewModel;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.thematics.ThematicsRoute;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ThematicsFlowViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowViewModel;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "thematicsFlowIntentFactory", "Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowIntentFactory;", "<init>", "(Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowIntentFactory;)V", "mIntentQueue", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/core/mvi/Intent;", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "mStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "flowState", "Lkotlinx/coroutines/flow/StateFlow;", "getFlowState", "()Lkotlinx/coroutines/flow/StateFlow;", "dispatch", "Lkotlinx/coroutines/Job;", "thematicsAction", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsFlowViewModel extends AbsNavigationFlowViewModel<ThematicsRoute> {
    public static final int $stable = 8;
    private final Channel<Intent<ThematicState>> mIntentQueue;
    private final MutableStateFlow<ThematicState> mStateFlow;
    private final ThematicsFlowIntentFactory thematicsFlowIntentFactory;

    public /* synthetic */ ThematicsFlowViewModel(NavigationFlow navigationFlow, ThematicsFlowIntentFactory thematicsFlowIntentFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationFlow, (i & 2) != 0 ? new ThematicsFlowIntentFactory(navigationFlow) : thematicsFlowIntentFactory);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsFlowViewModel(NavigationFlow<ThematicsRoute> navigationFlow, ThematicsFlowIntentFactory thematicsFlowIntentFactory) {
        super(navigationFlow);
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(thematicsFlowIntentFactory, "thematicsFlowIntentFactory");
        this.thematicsFlowIntentFactory = thematicsFlowIntentFactory;
        Channel<Intent<ThematicState>> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this.mIntentQueue = Channel$default;
        this.mStateFlow = StateFlowKt.MutableStateFlow(new ThematicState(null, null, null, null, null, null, null, null, null, null, 1023, null));
        final Flow consumeAsFlow = FlowKt.consumeAsFlow(Channel$default);
        FlowKt.launchIn(FlowKt.onEach(new Flow<ThematicState>() { // from class: com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes11.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ThematicsFlowViewModel this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$special$$inlined$map$1$2", f = "ThematicsFlowViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "intent", "currentState", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-ThematicsFlowViewModel$1", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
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

                public AnonymousClass2(FlowCollector flowCollector, ThematicsFlowViewModel thematicsFlowViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = thematicsFlowViewModel;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x00ee, code lost:
                
                    if (r2.emit(r4, r0) != r1) goto L23;
                 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    int i2;
                    Object reduce;
                    Object obj2;
                    AnonymousClass1 anonymousClass12;
                    FlowCollector flowCollector;
                    FlowCollector flowCollector2;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj3 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj3);
                                FlowCollector flowCollector3 = this.$this_unsafeFlow;
                                Intent intent = (Intent) obj;
                                ThematicState thematicState = (ThematicState) this.this$0.mStateFlow.getValue();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                                anonymousClass1.L$4 = flowCollector3;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(intent);
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(thematicState);
                                i2 = 0;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.I$1 = 0;
                                anonymousClass1.label = 1;
                                reduce = intent.reduce(thematicState, anonymousClass1);
                                if (reduce != coroutine_suspended) {
                                    obj2 = obj;
                                    anonymousClass12 = anonymousClass1;
                                    flowCollector = flowCollector3;
                                    flowCollector2 = flowCollector3;
                                }
                                return coroutine_suspended;
                            }
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i3 = anonymousClass1.I$0;
                                Object obj4 = anonymousClass1.L$2;
                                Object obj5 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj3);
                                return Unit.INSTANCE;
                            }
                            int i4 = anonymousClass1.I$1;
                            int i5 = anonymousClass1.I$0;
                            FlowCollector flowCollector4 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector5 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            AnonymousClass1 anonymousClass13 = (AnonymousClass1) anonymousClass1.L$1;
                            Object obj6 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj3);
                            i2 = i5;
                            obj = obj6;
                            anonymousClass12 = anonymousClass13;
                            flowCollector = flowCollector5;
                            reduce = obj3;
                            flowCollector2 = flowCollector4;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.I$0 = i2;
                            anonymousClass1.label = 2;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj32 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass12);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ThematicState> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)), ViewModelKt.getViewModelScope(this));
    }

    public final StateFlow<ThematicState> getFlowState() {
        return this.mStateFlow;
    }

    /* compiled from: ThematicsFlowViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "newState", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$2", f = "ThematicsFlowViewModel.kt", i = {0}, l = {34}, m = "invokeSuspend", n = {"newState"}, s = {"L$0"})
    /* renamed from: com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel$2, reason: invalid class name */
    /* loaded from: classes11.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ThematicState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ThematicState thematicState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(thematicState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThematicState thematicState = (ThematicState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(thematicState);
                this.label = 1;
                if (ThematicsFlowViewModel.this.mStateFlow.emit(thematicState, this) == coroutine_suspended) {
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
    }

    public final Job dispatch(ThematicsAction thematicsAction) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(thematicsAction, "thematicsAction");
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThematicsFlowViewModel$dispatch$1(this, thematicsAction, null), 3, null);
        return launch$default;
    }
}
