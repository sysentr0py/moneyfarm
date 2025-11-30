package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010-\u001a\u00020.H\u0082@¢\u0006\u0002\u0010/J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u000203J\b\u0010*\u001a\u000201H\u0002J\b\u00104\u001a\u000201H\u0002J\u001a\u00105\u001a\u0002012\u0006\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u00020.H\u0002J\b\u00109\u001a\u000201H\u0002J?\u0010:\u001a\u0002012\f\u0010;\u001a\b\u0012\u0004\u0012\u0002010<2!\u0010=\u001a\u001d\u0012\u0013\u0012\u001107¢\u0006\f\b?\u0012\b\b@\u0012\u0004\b\b(A\u0012\u0004\u0012\u0002010>H\u0082@¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u000201H\u0002J\u0010\u0010D\u001a\u0002012\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010E\u001a\u000201H\u0002J\u0014\u0010F\u001a\u0004\u0018\u0001072\b\u0010G\u001a\u0004\u0018\u000107H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u001c¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "pensionRepository", "Lcom/moneyfarm/domain/repository/PensionRepository;", "userSignatureRepository", "Lcom/moneyfarm/domain/repository/UserSignatureRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "pensionsUseCase", "Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/PensionRepository;Lcom/moneyfarm/domain/repository/UserSignatureRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", BookACallContext.KEY_PENSION, "Lcom/moneyfarm/sections/pension/add/Pension;", "signature", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "startStep", "Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "Lcom/moneyfarm/sections/pension/add/NavigationDirection;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "event", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_currentRequests", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "currentRequests", "getCurrentRequests", "navigationHistory", "", "shouldShowTransferInfoItem", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onIntent", "", "intent", "Lcom/moneyfarm/sections/pension/add/AddPensionIntent;", "addRequest", "cancelRequest", "fctRequestId", "", "createNewAfterCancel", "confirmFctRequests", "createDraftPortfolio", "onFail", "Lkotlin/Function0;", "onSuccess", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "applicationId", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSignature", "navigateTo", "navigateBack", "formatYearToFirstDay", "year", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AddPensionViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<List<FindCheckTransferEntity>> _currentRequests;
    private final MutableSharedFlow<AddPensionEvent> _event;
    private final MutableStateFlow<Pair<AddPensionState, NavigationDirection>> _state;
    private final StateFlow<List<FindCheckTransferEntity>> currentRequests;
    private final SharedFlow<AddPensionEvent> event;
    private final List<AddPensionState> navigationHistory;
    private Pension pension;
    private final PensionRepository pensionRepository;
    private final PensionsUseCase pensionsUseCase;
    private UserSignatureEntity signature;
    private final AppRoute.RouteToFindCheckAndTransferJourney.Step startStep;
    private final StateFlow<Pair<AddPensionState, NavigationDirection>> state;
    private final Trackers trackers;
    private final UserDataSource userDataSource;
    private final UserSignatureRepository userSignatureRepository;

    /* compiled from: AddPensionViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppRoute.RouteToFindCheckAndTransferJourney.Step.values().length];
            try {
                iArr[AppRoute.RouteToFindCheckAndTransferJourney.Step.ManualProvider.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppRoute.RouteToFindCheckAndTransferJourney.Step.CurrentlyContributing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AddPensionViewModel(SavedStateHandle savedStateHandle, PensionRepository pensionRepository, UserSignatureRepository userSignatureRepository, UserDataSource userDataSource, PensionsUseCase pensionsUseCase, Trackers trackers) {
        Pair pair;
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(pensionRepository, "pensionRepository");
        Intrinsics.checkNotNullParameter(userSignatureRepository, "userSignatureRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(pensionsUseCase, "pensionsUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.pensionRepository = pensionRepository;
        this.userSignatureRepository = userSignatureRepository;
        this.userDataSource = userDataSource;
        this.pensionsUseCase = pensionsUseCase;
        this.trackers = trackers;
        this.pension = new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
        AppRoute.RouteToFindCheckAndTransferJourney.Step step = (AppRoute.RouteToFindCheckAndTransferJourney.Step) savedStateHandle.get(AddPensionActivity.STEP_ID);
        this.startStep = step;
        int i = step == null ? -1 : WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i == 1) {
            pair = TuplesKt.to(new AddPensionState.PensionProviderManual(this.pension, true), NavigationDirection.Forward);
        } else if (i == 2) {
            Pension pension = this.pension;
            String str = (String) savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_NAME);
            String str2 = (String) savedStateHandle.get(TransferOnlyRoute.ARG_POLICY_NUMBER);
            String str3 = (String) savedStateHandle.get(TransferOnlyRoute.ARG_TOTAL_VALUE);
            this.pension = Pension.copy$default(pension, str, true, str2, StringsKt.toBigDecimalOrNull(str3 == null ? ServerSentEventsService.DEFAULT_LAST_EVENT_ID : str3), null, null, null, null, null, null, null, 2032, null);
            pair = TuplesKt.to(new AddPensionState.EmployerCurrentContribution(this.pension, true), NavigationDirection.Forward);
        } else {
            pair = TuplesKt.to(new AddPensionState.Loading(false), NavigationDirection.Forward);
        }
        MutableStateFlow<Pair<AddPensionState, NavigationDirection>> MutableStateFlow = StateFlowKt.MutableStateFlow(pair);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        MutableSharedFlow<AddPensionEvent> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
        this._event = MutableSharedFlow$default;
        this.event = MutableSharedFlow$default;
        MutableStateFlow<List<FindCheckTransferEntity>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._currentRequests = MutableStateFlow2;
        this.currentRequests = FlowKt.asStateFlow(MutableStateFlow2);
        this.navigationHistory = new ArrayList();
        getCurrentRequests();
    }

    public final StateFlow<Pair<AddPensionState, NavigationDirection>> getState() {
        return this.state;
    }

    public final SharedFlow<AddPensionEvent> getEvent() {
        return this.event;
    }

    /* renamed from: getCurrentRequests, reason: collision with other method in class */
    public final StateFlow<List<FindCheckTransferEntity>> m19999getCurrentRequests() {
        return this.currentRequests;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object shouldShowTransferInfoItem(Continuation<? super Boolean> continuation) {
        AddPensionViewModel$shouldShowTransferInfoItem$1 addPensionViewModel$shouldShowTransferInfoItem$1;
        int i;
        boolean z;
        int i2;
        if (continuation instanceof AddPensionViewModel$shouldShowTransferInfoItem$1) {
            addPensionViewModel$shouldShowTransferInfoItem$1 = (AddPensionViewModel$shouldShowTransferInfoItem$1) continuation;
            if ((addPensionViewModel$shouldShowTransferInfoItem$1.label & Integer.MIN_VALUE) != 0) {
                addPensionViewModel$shouldShowTransferInfoItem$1.label -= Integer.MIN_VALUE;
                Object obj = addPensionViewModel$shouldShowTransferInfoItem$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = addPensionViewModel$shouldShowTransferInfoItem$1.label;
                z = false;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    int i3 = !FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2()) ? 1 : 0;
                    UserDataSource userDataSource = this.userDataSource;
                    ProductEntity[] productEntityArr = {ProductEntity.SIPPDiscretionary};
                    addPensionViewModel$shouldShowTransferInfoItem$1.I$0 = i3;
                    addPensionViewModel$shouldShowTransferInfoItem$1.label = 1;
                    Object hasNoPortfolio = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource, productEntityArr, addPensionViewModel$shouldShowTransferInfoItem$1);
                    if (hasNoPortfolio == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i3;
                    obj = hasNoPortfolio;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = addPensionViewModel$shouldShowTransferInfoItem$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (i2 != 0 && booleanValue) {
                    z = true;
                }
                return Boxing.boxBoolean(z);
            }
        }
        addPensionViewModel$shouldShowTransferInfoItem$1 = new AddPensionViewModel$shouldShowTransferInfoItem$1(this, continuation);
        Object obj2 = addPensionViewModel$shouldShowTransferInfoItem$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = addPensionViewModel$shouldShowTransferInfoItem$1.label;
        z = false;
        if (i != 0) {
        }
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        if (i2 != 0) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final void onIntent(AddPensionIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        TrackableEvent.PensionFctJourneySelected trackingData = AddPensionIntentKt.getTrackingData(intent);
        if (trackingData != null) {
            if (intent instanceof AddPensionIntent.TermsAccepted) {
                trackingData.setCustomParams(MapsKt.mapOf(TuplesKt.to("isAuthorised", Boolean.valueOf(((AddPensionIntent.TermsAccepted) intent).getAccepted()))));
            }
            this.trackers.trackEvent(trackingData);
        }
        if (intent instanceof AddPensionIntent.PensionJourneyStart) {
            this.pension = new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
            navigateTo(new AddPensionState.PensionProviderSelect(this.pension, false));
            return;
        }
        if (intent instanceof AddPensionIntent.PensionProviderSave) {
            this.pension.setProvider(((AddPensionIntent.PensionProviderSave) intent).getValue());
            navigateTo(new AddPensionState.PensionProviderPolicyNumber(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.PensionProviderManual) {
            navigateTo(new AddPensionState.PensionProviderManual(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.PensionProviderManualSave) {
            this.pension.setProvider(((AddPensionIntent.PensionProviderManualSave) intent).getValue());
            this.pension.setProviderManual(true);
            navigateTo(new AddPensionState.PensionOldProvider(this.pension, true));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.PensionProviderSkip.INSTANCE)) {
            this.pension.setProvider(null);
            navigateTo(new AddPensionState.EmployerName(this.pension, true, true));
            return;
        }
        if (intent instanceof AddPensionIntent.PensionPolicyNumberSave) {
            this.pension.setPolicyNumber(((AddPensionIntent.PensionPolicyNumberSave) intent).getValue());
            navigateTo(new AddPensionState.PensionEstimatedValue(this.pension, true));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.PensionPolicyNumberSkip.INSTANCE)) {
            navigateTo(new AddPensionState.PensionEstimatedValue(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.PensionOldProviderSave) {
            this.pension.setOldProvider(Boolean.valueOf(((AddPensionIntent.PensionOldProviderSave) intent).getOldPensionProvider()));
            if (Intrinsics.areEqual((Object) this.pension.isOldProvider(), (Object) true)) {
                navigateTo(new AddPensionState.EmployerName(this.pension, false, true));
                return;
            } else {
                navigateTo(new AddPensionState.PensionProviderPolicyNumber(this.pension, true));
                return;
            }
        }
        if (intent instanceof AddPensionIntent.PensionEstimatedValueSave) {
            this.pension.setEstimatedValue(((AddPensionIntent.PensionEstimatedValueSave) intent).getValue());
            navigateTo(new AddPensionState.EmployerCurrentContribution(this.pension, true));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.PensionEstimatedValueSkip.INSTANCE)) {
            navigateTo(new AddPensionState.EmployerCurrentContribution(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmployerNameSave) {
            this.pension.setEmployerName(((AddPensionIntent.EmployerNameSave) intent).getValue());
            navigateTo(new AddPensionState.EmployerLocation(this.pension, true));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.EmployerNameUnknown.INSTANCE)) {
            navigateTo(new AddPensionState.MoreInfoNeeded(true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmployerLocationSave) {
            this.pension.setEmployerLocation(((AddPensionIntent.EmployerLocationSave) intent).getValue());
            navigateTo(new AddPensionState.EmployerIndustry(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmployerIndustrySave) {
            this.pension.setEmployerIndustry(((AddPensionIntent.EmployerIndustrySave) intent).getValue());
            navigateTo(new AddPensionState.EmploymentTime(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmployerIndustrySkip) {
            navigateTo(new AddPensionState.EmploymentTime(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmploymentTimeSave) {
            AddPensionIntent.EmploymentTimeSave employmentTimeSave = (AddPensionIntent.EmploymentTimeSave) intent;
            this.pension.setEmployedFrom(employmentTimeSave.getValueFrom());
            this.pension.setEmployedTo(employmentTimeSave.getValueTo());
            navigateTo(new AddPensionState.EmployerCurrentContribution(this.pension, true));
            return;
        }
        if (intent instanceof AddPensionIntent.EmployerCurrentContributionSave) {
            this.pension.setEmployerCurrentlyContributing(Boolean.valueOf(((AddPensionIntent.EmployerCurrentContributionSave) intent).getCurrentlyContributing()));
            addRequest();
            return;
        }
        if (intent instanceof AddPensionIntent.CancelRequest) {
            cancelRequest$default(this, ((AddPensionIntent.CancelRequest) intent).getFctRequestId(), false, 2, null);
            return;
        }
        if (intent instanceof AddPensionIntent.EditRequest) {
            cancelRequest(((AddPensionIntent.EditRequest) intent).getFctRequestId(), true);
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.AddAnotherFctRequest.INSTANCE)) {
            this.pension = new Pension(null, false, null, null, null, null, null, null, null, null, null, 2047, null);
            navigateTo(new AddPensionState.PensionProviderSelect(this.pension, true));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.ConfirmFctRequests.INSTANCE)) {
            confirmFctRequests();
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.LoadSignature.INSTANCE)) {
            getSignature();
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.TryLoadingAgain.INSTANCE)) {
            navigateTo(new AddPensionState.Loading(false));
            getCurrentRequests();
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.NavigateBack.INSTANCE)) {
            navigateBack();
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.ConfirmedFctRequestBackToDashboard.INSTANCE) || Intrinsics.areEqual(intent, AddPensionIntent.BackToDashboard.INSTANCE)) {
            navigateTo(new AddPensionState.FinishActivity(false, false, 2, null));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.ShowSignatureBottomSheet.INSTANCE)) {
            this.trackers.trackEvent(new TrackableEvent.PensionFctJourneyStarted("signature-pad", "signature pad"));
            return;
        }
        if (Intrinsics.areEqual(intent, AddPensionIntent.TryApplicationDraftAgain.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$onIntent$2(this, null), 3, null);
        } else if (!(intent instanceof AddPensionIntent.TermsAccepted) && !Intrinsics.areEqual(intent, AddPensionIntent.ConfirmedFctRequestAddNewRequest.INSTANCE) && !Intrinsics.areEqual(intent, AddPensionIntent.ConfirmedFctRequestGoToSipp.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void getCurrentRequests() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$getCurrentRequests$1(this, null), 3, null);
    }

    private final void addRequest() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$addRequest$1(this, null), 3, null);
    }

    static /* synthetic */ void cancelRequest$default(AddPensionViewModel addPensionViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        addPensionViewModel.cancelRequest(str, z);
    }

    private final void cancelRequest(String fctRequestId, boolean createNewAfterCancel) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$cancelRequest$1(this, fctRequestId, createNewAfterCancel, null), 3, null);
    }

    private final void confirmFctRequests() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$confirmFctRequests$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createDraftPortfolio(Function0<Unit> function0, Function1<? super String, Unit> function1, Continuation<? super Unit> continuation) {
        AddPensionViewModel$createDraftPortfolio$1 addPensionViewModel$createDraftPortfolio$1;
        int i;
        Either either;
        if (continuation instanceof AddPensionViewModel$createDraftPortfolio$1) {
            addPensionViewModel$createDraftPortfolio$1 = (AddPensionViewModel$createDraftPortfolio$1) continuation;
            if ((addPensionViewModel$createDraftPortfolio$1.label & Integer.MIN_VALUE) != 0) {
                addPensionViewModel$createDraftPortfolio$1.label -= Integer.MIN_VALUE;
                AddPensionViewModel$createDraftPortfolio$1 addPensionViewModel$createDraftPortfolio$12 = addPensionViewModel$createDraftPortfolio$1;
                Object obj = addPensionViewModel$createDraftPortfolio$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = addPensionViewModel$createDraftPortfolio$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16684getProductIntroSippApplicationDefaultNameJxLJQgU(), new MfSParam[0]);
                    ProductEntity productEntity = ProductEntity.SIPPDiscretionary;
                    Boolean boxBoolean = Boxing.boxBoolean(true);
                    Boolean boxBoolean2 = Boxing.boxBoolean(true);
                    addPensionViewModel$createDraftPortfolio$12.L$0 = function0;
                    addPensionViewModel$createDraftPortfolio$12.L$1 = function1;
                    addPensionViewModel$createDraftPortfolio$12.label = 1;
                    obj = PortfolioRepository.postPortfolioApplications$default(userDataSource, m12700smithersCeaDx_A, productEntity, boxBoolean, boxBoolean2, null, null, null, addPensionViewModel$createDraftPortfolio$12, b.p, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function1 = (Function1) addPensionViewModel$createDraftPortfolio$12.L$1;
                    function0 = (Function0) addPensionViewModel$createDraftPortfolio$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    String applicationId = ((PortfolioApplicationEntity) ((Either.Right) either).getValue()).getApplicationId();
                    if (applicationId != null) {
                        function1.invoke(applicationId);
                    } else {
                        function0.invoke();
                    }
                } else if (either instanceof Either.Left) {
                    function0.invoke();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
        }
        addPensionViewModel$createDraftPortfolio$1 = new AddPensionViewModel$createDraftPortfolio$1(this, continuation);
        AddPensionViewModel$createDraftPortfolio$1 addPensionViewModel$createDraftPortfolio$122 = addPensionViewModel$createDraftPortfolio$1;
        Object obj2 = addPensionViewModel$createDraftPortfolio$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = addPensionViewModel$createDraftPortfolio$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        return Unit.INSTANCE;
    }

    private final void getSignature() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AddPensionViewModel$getSignature$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateTo(AddPensionState state) {
        if (!(this._state.getValue().getFirst() instanceof AddPensionState.Loading) && !(this._state.getValue().getFirst() instanceof AddPensionState.Empty) && !(state instanceof AddPensionState.TransferInProgressSIPP) && !(state instanceof AddPensionState.TransferInProgressNoSIPP)) {
            this.navigationHistory.add(this._state.getValue().getFirst());
        }
        TrackableEvent.PensionFctJourneyStarted trackingData = AddPensionStateKt.getTrackingData(state);
        if (trackingData != null) {
            this.trackers.trackEvent(trackingData);
        }
        this._state.setValue(TuplesKt.to(state, NavigationDirection.Forward));
    }

    private final void navigateBack() {
        if (!this.navigationHistory.isEmpty()) {
            AddPensionStateKt.removeValue(this._state.getValue().getFirst(), this.pension);
            List<AddPensionState> list = this.navigationHistory;
            this._state.setValue(TuplesKt.to(AddPensionStateKt.updatePension(list.remove(list.size() - 1), this.pension), NavigationDirection.Backward));
            return;
        }
        this._state.setValue(TuplesKt.to(new AddPensionState.FinishActivity(false, (this.startStep == AppRoute.RouteToFindCheckAndTransferJourney.Step.ManualProvider || this.startStep == AppRoute.RouteToFindCheckAndTransferJourney.Step.CurrentlyContributing) && ((this._state.getValue().getFirst() instanceof AddPensionState.Review) || (this._state.getValue().getFirst() instanceof AddPensionState.TransferInProgressSIPP) || (this._state.getValue().getFirst() instanceof AddPensionState.TransferInProgressNoSIPP))), NavigationDirection.Backward));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatYearToFirstDay(String year) {
        if (year == null) {
            return null;
        }
        return LocalDate.of(Integer.parseInt(year), 1, 1).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }
}
