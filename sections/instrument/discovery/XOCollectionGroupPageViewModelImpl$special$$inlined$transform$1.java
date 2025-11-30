package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: Emitters.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1", f = "XOCollectionGroupPageViewModelImpl.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super XOUIStateModel<? extends List<? extends XOCollectionGroupUIModel.Item>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ XOCollectionGroupPageViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1(Flow flow, Continuation continuation, XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = xOCollectionGroupPageViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1 xOCollectionGroupPageViewModelImpl$special$$inlined$transform$1 = new XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        xOCollectionGroupPageViewModelImpl$special$$inlined$transform$1.L$0 = obj;
        return xOCollectionGroupPageViewModelImpl$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super XOUIStateModel<? extends List<? extends XOCollectionGroupUIModel.Item>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ FlowCollector<XOUIStateModel<? extends List<? extends XOCollectionGroupUIModel.Item>>> $$this$flow;
        final /* synthetic */ XOCollectionGroupPageViewModelImpl this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1$1", f = "XOCollectionGroupPageViewModelImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {40, 41, 43, 44, 44}, m = "emit", n = {"value", "$completion", g.h, "$this$uiModelFlow_u24lambda_u240", "$i$a$-transform-XOCollectionGroupPageViewModelImpl$uiModelFlow$1", "value", "$completion", g.h, "$this$uiModelFlow_u24lambda_u240", "$i$a$-transform-XOCollectionGroupPageViewModelImpl$uiModelFlow$1", "value", "$completion", g.h, "$this$uiModelFlow_u24lambda_u240", "$i$a$-transform-XOCollectionGroupPageViewModelImpl$uiModelFlow$1", "value", "$completion", g.h, "$this$uiModelFlow_u24lambda_u240", "$i$a$-transform-XOCollectionGroupPageViewModelImpl$uiModelFlow$1", "value", "$completion", g.h, "$this$uiModelFlow_u24lambda_u240", "$i$a$-transform-XOCollectionGroupPageViewModelImpl$uiModelFlow$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
        /* renamed from: com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02561 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C02561(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl) {
            this.this$0 = xOCollectionGroupPageViewModelImpl;
            this.$$this$flow = flowCollector;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0118, code lost:
        
            if (r2.emit(r13, r0) != r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0143, code lost:
        
            if (r13.emit(r3, r0) == r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0168, code lost:
        
            if (r13.emit(r3, r0) == r1) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            C02561 c02561;
            int i;
            int i2;
            Continuation continuation2;
            LiveDataResult liveDataResult;
            FlowCollector flowCollector;
            Object obj;
            Object obj2;
            FlowCollector flowCollector2;
            int i3;
            FlowCollector flowCollector3;
            if (continuation instanceof C02561) {
                c02561 = (C02561) continuation;
                if ((c02561.label & Integer.MIN_VALUE) != 0) {
                    c02561.label -= Integer.MIN_VALUE;
                    Object obj3 = c02561.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = c02561.label;
                    if (i == 0) {
                        if (i != 1 && i != 2) {
                            if (i == 3) {
                                int i4 = c02561.I$0;
                                FlowCollector flowCollector4 = (FlowCollector) c02561.L$3;
                                liveDataResult = (LiveDataResult) c02561.L$2;
                                continuation2 = (Continuation) c02561.L$1;
                                Object obj4 = c02561.L$0;
                                ResultKt.throwOnFailure(obj3);
                                i2 = i4;
                                flowCollector = flowCollector4;
                                obj = (T) obj4;
                                XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl = this.this$0;
                                XODiscoveryParentModel xODiscoveryParentModel = (XODiscoveryParentModel) ((LiveDataResult.Success) liveDataResult).getData();
                                c02561.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                c02561.L$1 = SpillingKt.nullOutSpilledVariable(continuation2);
                                c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                c02561.L$4 = flowCollector;
                                c02561.I$0 = i2;
                                c02561.label = 4;
                                obj3 = xOCollectionGroupPageViewModelImpl.getUiModel(xODiscoveryParentModel, c02561);
                                if (obj3 != coroutine_suspended) {
                                    obj2 = obj;
                                    flowCollector2 = flowCollector;
                                    i3 = i2;
                                    flowCollector3 = flowCollector;
                                    c02561.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                                    c02561.L$1 = SpillingKt.nullOutSpilledVariable(continuation2);
                                    c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                    c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                    c02561.L$4 = null;
                                    c02561.I$0 = i3;
                                    c02561.label = 5;
                                }
                                return coroutine_suspended;
                            }
                            if (i == 4) {
                                i3 = c02561.I$0;
                                FlowCollector flowCollector5 = (FlowCollector) c02561.L$4;
                                flowCollector2 = (FlowCollector) c02561.L$3;
                                liveDataResult = (LiveDataResult) c02561.L$2;
                                continuation2 = (Continuation) c02561.L$1;
                                obj2 = c02561.L$0;
                                ResultKt.throwOnFailure(obj3);
                                flowCollector3 = flowCollector5;
                                c02561.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                                c02561.L$1 = SpillingKt.nullOutSpilledVariable(continuation2);
                                c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                c02561.L$4 = null;
                                c02561.I$0 = i3;
                                c02561.label = 5;
                            } else if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        int i5 = c02561.I$0;
                        Object obj5 = c02561.L$0;
                        ResultKt.throwOnFailure(obj3);
                    } else {
                        ResultKt.throwOnFailure(obj3);
                        FlowCollector flowCollector6 = this.$$this$flow;
                        C02561 c025612 = c02561;
                        LiveDataResult liveDataResult2 = (LiveDataResult) t;
                        i2 = 0;
                        if ((liveDataResult2 instanceof LiveDataResult.ErrorException) || (liveDataResult2 instanceof LiveDataResult.Failure)) {
                            XOUIStateModel.Error error = XOUIStateModel.Error.INSTANCE;
                            c02561.L$0 = SpillingKt.nullOutSpilledVariable(t);
                            c02561.L$1 = SpillingKt.nullOutSpilledVariable(c025612);
                            c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult2);
                            c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector6);
                            c02561.I$0 = 0;
                            c02561.label = 1;
                        } else {
                            if ((liveDataResult2 instanceof LiveDataResult.Loading) || liveDataResult2 == null) {
                                XOUIStateModel.Loading loading = XOUIStateModel.Loading.INSTANCE;
                                c02561.L$0 = SpillingKt.nullOutSpilledVariable(t);
                                c02561.L$1 = SpillingKt.nullOutSpilledVariable(c025612);
                                c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult2);
                                c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector6);
                                c02561.I$0 = 0;
                                c02561.label = 2;
                            } else {
                                if (!(liveDataResult2 instanceof LiveDataResult.Success)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                XOUIStateModel.Loading loading2 = XOUIStateModel.Loading.INSTANCE;
                                c02561.L$0 = SpillingKt.nullOutSpilledVariable(t);
                                c02561.L$1 = SpillingKt.nullOutSpilledVariable(c025612);
                                c02561.L$2 = liveDataResult2;
                                c02561.L$3 = flowCollector6;
                                c02561.I$0 = 0;
                                c02561.label = 3;
                                if (flowCollector6.emit(loading2, c02561) != coroutine_suspended) {
                                    continuation2 = c025612;
                                    liveDataResult = liveDataResult2;
                                    flowCollector = flowCollector6;
                                    obj = t;
                                    XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl2 = this.this$0;
                                    XODiscoveryParentModel xODiscoveryParentModel2 = (XODiscoveryParentModel) ((LiveDataResult.Success) liveDataResult).getData();
                                    c02561.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    c02561.L$1 = SpillingKt.nullOutSpilledVariable(continuation2);
                                    c02561.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                    c02561.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    c02561.L$4 = flowCollector;
                                    c02561.I$0 = i2;
                                    c02561.label = 4;
                                    obj3 = xOCollectionGroupPageViewModelImpl2.getUiModel(xODiscoveryParentModel2, c02561);
                                    if (obj3 != coroutine_suspended) {
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            c02561 = new C02561(continuation);
            Object obj32 = c02561.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = c02561.label;
            if (i == 0) {
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (this.$this_transform.collect(new AnonymousClass1(flowCollector, this.this$0), this) == coroutine_suspended) {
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
