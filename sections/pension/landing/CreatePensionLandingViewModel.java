package com.moneyfarm.sections.pension.landing;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.pension.GetSippResult;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingIntent;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CreatePensionLandingViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingViewModel;", "Landroidx/lifecycle/ViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "pensionsUseCase", "Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_navigationEvents", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "navigationEvents", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvents", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "sippAccounts", "", "onIntent", "", "intent", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingIntent;", "openCreateSipp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CreatePensionLandingViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<AppRoute.RouteTo> _navigationEvents;
    private final MutableStateFlow<CreatePensionLandingState> _state;
    private final Flow<AppRoute.RouteTo> navigationEvents;
    private final PensionsUseCase pensionsUseCase;
    private int sippAccounts;
    private final StateFlow<CreatePensionLandingState> state;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public CreatePensionLandingViewModel(UserDataSource userDataSource, PensionsUseCase pensionsUseCase, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(pensionsUseCase, "pensionsUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userDataSource = userDataSource;
        this.pensionsUseCase = pensionsUseCase;
        this.trackers = trackers;
        Channel<AppRoute.RouteTo> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvents = Channel$default;
        this.navigationEvents = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<CreatePensionLandingState> MutableStateFlow = StateFlowKt.MutableStateFlow(CreatePensionLandingState.Loading.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final Flow<AppRoute.RouteTo> getNavigationEvents() {
        return this.navigationEvents;
    }

    public final StateFlow<CreatePensionLandingState> getState() {
        return this.state;
    }

    public final void onIntent(CreatePensionLandingIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, CreatePensionLandingIntent.Refresh.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreatePensionLandingViewModel$onIntent$1(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, CreatePensionLandingIntent.OpenFindCheckAndTransfer.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreatePensionLandingViewModel$onIntent$2(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, CreatePensionLandingIntent.OpenTransferOnly.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreatePensionLandingViewModel$onIntent$3(this, null), 3, null);
        } else if (Intrinsics.areEqual(intent, CreatePensionLandingIntent.OpenCreateSipp.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreatePensionLandingViewModel$onIntent$4(this, null), 3, null);
        } else {
            if (Intrinsics.areEqual(intent, CreatePensionLandingIntent.OpenPensionServices.INSTANCE)) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreatePensionLandingViewModel$onIntent$5(this, null), 3, null);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (r2.emit(r3, r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
    
        if (r2.send(r3, r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ef, code lost:
    
        if (r2.send(r4, r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0075, code lost:
    
        if (r12 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0069, code lost:
    
        if (r12.emit(r2, r0) == r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object openCreateSipp(Continuation<? super Unit> continuation) {
        CreatePensionLandingViewModel$openCreateSipp$1 createPensionLandingViewModel$openCreateSipp$1;
        int i;
        if (continuation instanceof CreatePensionLandingViewModel$openCreateSipp$1) {
            createPensionLandingViewModel$openCreateSipp$1 = (CreatePensionLandingViewModel$openCreateSipp$1) continuation;
            if ((createPensionLandingViewModel$openCreateSipp$1.label & Integer.MIN_VALUE) != 0) {
                createPensionLandingViewModel$openCreateSipp$1.label -= Integer.MIN_VALUE;
                Object obj = createPensionLandingViewModel$openCreateSipp$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = createPensionLandingViewModel$openCreateSipp$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<CreatePensionLandingState> mutableStateFlow = this._state;
                    CreatePensionLandingState.Loading loading = CreatePensionLandingState.Loading.INSTANCE;
                    createPensionLandingViewModel$openCreateSipp$1.label = 1;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            if (i == 4) {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        GetSippResult getSippResult = (GetSippResult) obj;
                        if (Intrinsics.areEqual(getSippResult, GetSippResult.Failed.INSTANCE)) {
                            MutableStateFlow<CreatePensionLandingState> mutableStateFlow2 = this._state;
                            CreatePensionLandingState.Error error = CreatePensionLandingState.Error.INSTANCE;
                            createPensionLandingViewModel$openCreateSipp$1.L$0 = SpillingKt.nullOutSpilledVariable(getSippResult);
                            createPensionLandingViewModel$openCreateSipp$1.label = 3;
                        } else if (getSippResult instanceof GetSippResult.Success) {
                            Channel<AppRoute.RouteTo> channel = this._navigationEvents;
                            AppRoute.RouteToCreateSipp routeToCreateSipp = new AppRoute.RouteToCreateSipp("?applicationId=" + ((GetSippResult.Success) getSippResult).getApplicationId());
                            createPensionLandingViewModel$openCreateSipp$1.L$0 = SpillingKt.nullOutSpilledVariable(getSippResult);
                            createPensionLandingViewModel$openCreateSipp$1.label = 4;
                        } else {
                            if (!Intrinsics.areEqual(getSippResult, GetSippResult.NoApplication.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Channel<AppRoute.RouteTo> channel2 = this._navigationEvents;
                            AppRoute.RouteToNewProductIntroPage routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPPv2, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null);
                            createPensionLandingViewModel$openCreateSipp$1.L$0 = SpillingKt.nullOutSpilledVariable(getSippResult);
                            createPensionLandingViewModel$openCreateSipp$1.label = 5;
                        }
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PensionsUseCase pensionsUseCase = this.pensionsUseCase;
                createPensionLandingViewModel$openCreateSipp$1.label = 2;
                obj = pensionsUseCase.getSippApplication(createPensionLandingViewModel$openCreateSipp$1);
            }
        }
        createPensionLandingViewModel$openCreateSipp$1 = new CreatePensionLandingViewModel$openCreateSipp$1(this, continuation);
        Object obj2 = createPensionLandingViewModel$openCreateSipp$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = createPensionLandingViewModel$openCreateSipp$1.label;
        if (i != 0) {
        }
        PensionsUseCase pensionsUseCase2 = this.pensionsUseCase;
        createPensionLandingViewModel$openCreateSipp$1.label = 2;
        obj2 = pensionsUseCase2.getSippApplication(createPensionLandingViewModel$openCreateSipp$1);
    }
}
