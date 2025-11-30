package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.databinding.ScreenInvestmentsBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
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

/* compiled from: InvestmentsFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$3", f = "InvestmentsFragment.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestmentsFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InvestmentsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsFragment$onViewCreated$3(InvestmentsFragment investmentsFragment, Continuation<? super InvestmentsFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = investmentsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InvestmentsFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$3$1", f = "InvestmentsFragment.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$3$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ InvestmentsFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InvestmentsFragment investmentsFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = investmentsFragment;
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
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LiveDataResult<List<AbsDashboardViewHolderModel>>> dashboardCardsFlow = this.this$0.getMInvestmentsViewModel().getDashboardCardsFlow();
                final InvestmentsFragment investmentsFragment = this.this$0;
                this.label = 1;
                if (dashboardCardsFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment.onViewCreated.3.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<List<AbsDashboardViewHolderModel>>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<List<AbsDashboardViewHolderModel>> liveDataResult, Continuation<? super Unit> continuation) {
                        ScreenInvestmentsBinding screenInvestmentsBinding;
                        ScreenInvestmentsBinding screenInvestmentsBinding2;
                        ScreenInvestmentsBinding screenInvestmentsBinding3;
                        ScreenInvestmentsBinding screenInvestmentsBinding4 = null;
                        if (liveDataResult instanceof LiveDataResult.Success) {
                            screenInvestmentsBinding3 = InvestmentsFragment.this.mInvestmentsBinding;
                            if (screenInvestmentsBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
                            } else {
                                screenInvestmentsBinding4 = screenInvestmentsBinding3;
                            }
                            screenInvestmentsBinding4.refresh.setRefreshing(false);
                            InvestmentsFragment.this.updateCardList((List) ((LiveDataResult.Success) liveDataResult).getData());
                        } else if (liveDataResult instanceof LiveDataResult.Failure) {
                            screenInvestmentsBinding2 = InvestmentsFragment.this.mInvestmentsBinding;
                            if (screenInvestmentsBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
                            } else {
                                screenInvestmentsBinding4 = screenInvestmentsBinding2;
                            }
                            screenInvestmentsBinding4.refresh.setRefreshing(false);
                            MfAlertUtils.INSTANCE.showError(InvestmentsFragment.this.requireContext(), ((LiveDataResult.Failure) liveDataResult).getErr());
                        } else if (liveDataResult instanceof LiveDataResult.Loading) {
                            screenInvestmentsBinding = InvestmentsFragment.this.mInvestmentsBinding;
                            if (screenInvestmentsBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInvestmentsBinding");
                            } else {
                                screenInvestmentsBinding4 = screenInvestmentsBinding;
                            }
                            screenInvestmentsBinding4.refresh.setRefreshing(((LiveDataResult.Loading) liveDataResult).getLoading());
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
