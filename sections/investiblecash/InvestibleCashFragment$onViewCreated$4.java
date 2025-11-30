package com.moneyfarm.sections.investiblecash;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.ListAdapter;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenInvestibleCashBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.investiblecash.models.AbsInvestibleCashUiModel;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: InvestibleCashFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.investiblecash.InvestibleCashFragment$onViewCreated$4", f = "InvestibleCashFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestibleCashFragment$onViewCreated$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InvestibleCashFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestibleCashFragment$onViewCreated$4(InvestibleCashFragment investibleCashFragment, Continuation<? super InvestibleCashFragment$onViewCreated$4> continuation) {
        super(2, continuation);
        this.this$0 = investibleCashFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestibleCashFragment$onViewCreated$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestibleCashFragment$onViewCreated$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvestibleCashFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.investiblecash.InvestibleCashFragment$onViewCreated$4$1", f = "InvestibleCashFragment.kt", i = {}, l = {MenuKt.InTransitionDuration}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.investiblecash.InvestibleCashFragment$onViewCreated$4$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ InvestibleCashFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InvestibleCashFragment investibleCashFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = investibleCashFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InvestibleCashViewModel vm;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                vm = this.this$0.getVm();
                StateFlow<LiveDataResult<List<AbsInvestibleCashUiModel>>> contentsFlow = vm.getContentsFlow();
                final InvestibleCashFragment investibleCashFragment = this.this$0;
                this.label = 1;
                if (contentsFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashFragment.onViewCreated.4.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<List<AbsInvestibleCashUiModel>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<List<AbsInvestibleCashUiModel>> liveDataResult, Continuation<? super Unit> continuation) {
                        ScreenInvestibleCashBinding screenInvestibleCashBinding;
                        ScreenInvestibleCashBinding screenInvestibleCashBinding2;
                        ScreenInvestibleCashBinding screenInvestibleCashBinding3;
                        ScreenInvestibleCashBinding screenInvestibleCashBinding4;
                        ListAdapter adapter;
                        ScreenInvestibleCashBinding screenInvestibleCashBinding5 = null;
                        if (liveDataResult instanceof LiveDataResult.Success) {
                            InvestibleCashFragment investibleCashFragment2 = InvestibleCashFragment.this;
                            screenInvestibleCashBinding4 = investibleCashFragment2.binding;
                            if (screenInvestibleCashBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenInvestibleCashBinding5 = screenInvestibleCashBinding4;
                            }
                            SwipeRefreshLayout investibleCashRecyclerViewRefresh = screenInvestibleCashBinding5.investibleCashRecyclerViewRefresh;
                            Intrinsics.checkNotNullExpressionValue(investibleCashRecyclerViewRefresh, "investibleCashRecyclerViewRefresh");
                            investibleCashFragment2.setIsRefreshing(investibleCashRecyclerViewRefresh, false);
                            adapter = InvestibleCashFragment.this.getAdapter();
                            adapter.submitList((List) ((LiveDataResult.Success) liveDataResult).getData());
                        } else if (liveDataResult instanceof LiveDataResult.Failure) {
                            InvestibleCashFragment investibleCashFragment3 = InvestibleCashFragment.this;
                            screenInvestibleCashBinding2 = investibleCashFragment3.binding;
                            if (screenInvestibleCashBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                screenInvestibleCashBinding2 = null;
                            }
                            SwipeRefreshLayout investibleCashRecyclerViewRefresh2 = screenInvestibleCashBinding2.investibleCashRecyclerViewRefresh;
                            Intrinsics.checkNotNullExpressionValue(investibleCashRecyclerViewRefresh2, "investibleCashRecyclerViewRefresh");
                            investibleCashFragment3.setIsRefreshing(investibleCashRecyclerViewRefresh2, false);
                            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                            screenInvestibleCashBinding3 = InvestibleCashFragment.this.binding;
                            if (screenInvestibleCashBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenInvestibleCashBinding5 = screenInvestibleCashBinding3;
                            }
                            companion.showError(screenInvestibleCashBinding5.getRoot().getContext(), ((LiveDataResult.Failure) liveDataResult).getErr());
                        } else if (liveDataResult instanceof LiveDataResult.Loading) {
                            InvestibleCashFragment investibleCashFragment4 = InvestibleCashFragment.this;
                            screenInvestibleCashBinding = investibleCashFragment4.binding;
                            if (screenInvestibleCashBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenInvestibleCashBinding5 = screenInvestibleCashBinding;
                            }
                            SwipeRefreshLayout investibleCashRecyclerViewRefresh3 = screenInvestibleCashBinding5.investibleCashRecyclerViewRefresh;
                            Intrinsics.checkNotNullExpressionValue(investibleCashRecyclerViewRefresh3, "investibleCashRecyclerViewRefresh");
                            investibleCashFragment4.setIsRefreshing(investibleCashRecyclerViewRefresh3, ((LiveDataResult.Loading) liveDataResult).getLoading());
                        } else if (!(liveDataResult instanceof LiveDataResult.ErrorException)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.STARTED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
