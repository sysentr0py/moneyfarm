package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.pension.GetOrCreateSippResult;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1", f = "RequiredActionsUseCase.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LiveEvent<MfViewModel.ActivityEvent> $activityEventLiveEvent;
    final /* synthetic */ LiveEvent<AppRoute.RouteTo> $appRouterNavigationLiveEvent;
    final /* synthetic */ boolean $useSippV2;
    int label;
    final /* synthetic */ RequiredActionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1(RequiredActionsUseCase requiredActionsUseCase, boolean z, LiveEvent<MfViewModel.ActivityEvent> liveEvent, LiveEvent<AppRoute.RouteTo> liveEvent2, Continuation<? super RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1> continuation) {
        super(2, continuation);
        this.this$0 = requiredActionsUseCase;
        this.$useSippV2 = z;
        this.$activityEventLiveEvent = liveEvent;
        this.$appRouterNavigationLiveEvent = liveEvent2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1(this.this$0, this.$useSippV2, this.$activityEventLiveEvent, this.$appRouterNavigationLiveEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RequiredActionsUseCase$fetchPensionPendingFindCheckTransfer$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PensionsUseCase pensionsUseCase;
        AppRoute.RouteToPensionMiniJourney routeToPensionMiniJourney;
        Trackers trackers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionsUseCase = this.this$0.pensionsUseCase;
            this.label = 1;
            obj = pensionsUseCase.getOrCreateSippApplicationId(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GetOrCreateSippResult getOrCreateSippResult = (GetOrCreateSippResult) obj;
        if (Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.CreateApplicationFailed.INSTANCE)) {
            routeToPensionMiniJourney = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer, null, null, 12, null);
        } else if (Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE)) {
            routeToPensionMiniJourney = new AppRoute.RouteToDashboard(null, 1, null);
        } else {
            if (!(getOrCreateSippResult instanceof GetOrCreateSippResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.$useSippV2) {
                routeToPensionMiniJourney = new AppRoute.RouteToCreateSipp("?applicationId=" + ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId());
            } else {
                routeToPensionMiniJourney = new AppRoute.RouteToPensionMiniJourney("?applicationId=" + ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId());
            }
        }
        trackers = this.this$0.trackers;
        trackers.trackEvent(new TrackableEvent.RequiredActionSelected(TrackableEvent.RequiredActionSelected.Action.FctNoSipp));
        this.$activityEventLiveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        this.$appRouterNavigationLiveEvent.postValue(routeToPensionMiniJourney);
        return Unit.INSTANCE;
    }
}
