package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.router.AppRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/core/interactors/requiredactions/RequiredActionsUseCase$Action;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1", f = "InvestmentsViewModel.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RequiredActionsUseCase.Action>>, Object> {
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RequiredActionsUseCase.Action>> continuation) {
        return ((InvestmentsViewModel$fetchDashboardCards$1$requiredActionsDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RequiredActionsUseCase requiredActionsUseCase;
        LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent;
        LiveEvent<MfViewModel.SelectionDetailedBottomSheetUI> mShowBottomSheetWithOptionsLiveEvent;
        LiveEvent<MfViewModel.ActivityEvent> mActivityEventLiveEvent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        requiredActionsUseCase = this.this$0.requiredActionsUseCase;
        mAppRouterNavigationLiveEvent = this.this$0.getMAppRouterNavigationLiveEvent();
        mShowBottomSheetWithOptionsLiveEvent = this.this$0.getMShowBottomSheetWithOptionsLiveEvent();
        mActivityEventLiveEvent = this.this$0.getMActivityEventLiveEvent();
        this.label = 1;
        Object invoke = requiredActionsUseCase.invoke(mAppRouterNavigationLiveEvent, mShowBottomSheetWithOptionsLiveEvent, mActivityEventLiveEvent, this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}
