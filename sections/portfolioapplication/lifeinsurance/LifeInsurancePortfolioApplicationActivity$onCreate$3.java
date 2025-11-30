package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.navigation.NavController;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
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

/* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity$onCreate$3", f = "LifeInsurancePortfolioApplicationActivity.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class LifeInsurancePortfolioApplicationActivity$onCreate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsurancePortfolioApplicationActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioApplicationActivity$onCreate$3(LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity, Continuation<? super LifeInsurancePortfolioApplicationActivity$onCreate$3> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsurancePortfolioApplicationActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsurancePortfolioApplicationActivity$onCreate$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsurancePortfolioApplicationActivity$onCreate$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity$onCreate$3$1", f = "LifeInsurancePortfolioApplicationActivity.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity$onCreate$3$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LifeInsurancePortfolioApplicationActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lifeInsurancePortfolioApplicationActivity;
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
            LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                lifeInsurancePortfolioApplicationViewModel = this.this$0.viewModel;
                if (lifeInsurancePortfolioApplicationViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    lifeInsurancePortfolioApplicationViewModel = null;
                }
                StateFlow<LiveDataResult<LifeInsurancePortfolioApplicationViewModel.ParentUIState>> uiStateFlow = lifeInsurancePortfolioApplicationViewModel.getUiStateFlow();
                final LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity = this.this$0;
                this.label = 1;
                if (uiStateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity.onCreate.3.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<LifeInsurancePortfolioApplicationViewModel.ParentUIState>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<LifeInsurancePortfolioApplicationViewModel.ParentUIState> liveDataResult, Continuation<? super Unit> continuation) {
                        NavController navController;
                        LifeInsurancePortfolioApplicationRoute targetRoute;
                        LifeInsurancePortfolioApplicationActivity.this.setLoading(liveDataResult instanceof LiveDataResult.Loading);
                        LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity2 = LifeInsurancePortfolioApplicationActivity.this;
                        LifeInsurancePortfolioApplicationActivity.Companion companion = LifeInsurancePortfolioApplicationActivity.INSTANCE;
                        navController = LifeInsurancePortfolioApplicationActivity.this.getNavController();
                        targetRoute = companion.getTargetRoute(liveDataResult, navController.getCurrentDestination());
                        lifeInsurancePortfolioApplicationActivity2.navigate(targetRoute);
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
