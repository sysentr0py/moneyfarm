package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.DashboardViewModel;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import java.util.List;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: InvestmentsFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5", f = "InvestmentsFragment.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestmentsFragment$onViewCreated$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InvestmentsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsFragment$onViewCreated$5(InvestmentsFragment investmentsFragment, Continuation<? super InvestmentsFragment$onViewCreated$5> continuation) {
        super(2, continuation);
        this.this$0 = investmentsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsFragment$onViewCreated$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsFragment$onViewCreated$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DashboardViewModel mDashboardViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mDashboardViewModel = this.this$0.getMDashboardViewModel();
            this.label = 1;
            if (FlowExtKt.flowWithLifecycle(mDashboardViewModel.getDashboardVariantFlow(), this.this$0.getViewLifecycleOwner().getLifecycle(), Lifecycle.State.RESUMED).collect(new AnonymousClass1(this.this$0), this) == coroutine_suspended) {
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
    /* compiled from: InvestmentsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ InvestmentsFragment this$0;

        AnonymousClass1(InvestmentsFragment investmentsFragment) {
            this.this$0 = investmentsFragment;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(AppRoute.RouteToDashboard.VariantType variantType, Continuation<? super Unit> continuation) {
            InvestmentsFragment$onViewCreated$5$1$emit$1 investmentsFragment$onViewCreated$5$1$emit$1;
            int i;
            if (continuation instanceof InvestmentsFragment$onViewCreated$5$1$emit$1) {
                investmentsFragment$onViewCreated$5$1$emit$1 = (InvestmentsFragment$onViewCreated$5$1$emit$1) continuation;
                if ((investmentsFragment$onViewCreated$5$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    investmentsFragment$onViewCreated$5$1$emit$1.label -= Integer.MIN_VALUE;
                    Object obj = investmentsFragment$onViewCreated$5$1$emit$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = investmentsFragment$onViewCreated$5$1$emit$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        if (variantType.getWaitContentLoaded()) {
                            final StateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> dashboardCardsFlow = this.this$0.getMInvestmentsViewModel().getDashboardCardsFlow();
                            Flow<LiveDataResult<List<? extends AbsDashboardViewHolderModel>>> flow = new Flow<LiveDataResult<List<? extends AbsDashboardViewHolderModel>>>() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1$emit$$inlined$filter$1
                                @Override // kotlinx.coroutines.flow.Flow
                                public Object collect(FlowCollector<? super LiveDataResult<List<? extends AbsDashboardViewHolderModel>>> flowCollector, Continuation continuation2) {
                                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation2);
                                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                                }

                                /* compiled from: Emitters.kt */
                                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                /* renamed from: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1$emit$$inlined$filter$1$2, reason: invalid class name */
                                /* loaded from: classes10.dex */
                                public static final class AnonymousClass2<T> implements FlowCollector {
                                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                                    @DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1$emit$$inlined$filter$1$2", f = "InvestmentsFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                                    /* renamed from: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1$emit$$inlined$filter$1$2$1, reason: invalid class name */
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
                                                    if (!(((LiveDataResult) obj) instanceof LiveDataResult.Loading)) {
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                                        anonymousClass1.I$0 = 0;
                                                        anonymousClass1.label = 1;
                                                        if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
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
                            investmentsFragment$onViewCreated$5$1$emit$1.L$0 = variantType;
                            investmentsFragment$onViewCreated$5$1$emit$1.label = 1;
                            if (FlowKt.first(flow, investmentsFragment$onViewCreated$5$1$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        variantType = (AppRoute.RouteToDashboard.VariantType) investmentsFragment$onViewCreated$5$1$emit$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.getMInvestmentsViewModel().onDashboardVariant(variantType);
                    return Unit.INSTANCE;
                }
            }
            investmentsFragment$onViewCreated$5$1$emit$1 = new InvestmentsFragment$onViewCreated$5$1$emit$1(this, continuation);
            Object obj2 = investmentsFragment$onViewCreated$5$1$emit$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = investmentsFragment$onViewCreated$5$1$emit$1.label;
            if (i != 0) {
            }
            this.this$0.getMInvestmentsViewModel().onDashboardVariant(variantType);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((AppRoute.RouteToDashboard.VariantType) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
