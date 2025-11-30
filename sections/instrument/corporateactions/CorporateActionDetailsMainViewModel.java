package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.SavedStateHandleKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsEntryUIModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenState;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.utils.InstantExtKt;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\u0006\u0010'\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0015¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "downloadFileUseCase", "Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "route", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "getRoute", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "_isBusyFlow", "", "isBusyFlow", "downloadNarrativeFile", "", "url", "", "fileName", "reload", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isBusyFlow;
    private final MutableStateFlow<LiveDataResult<CorporateActionDetailsMainScreenState>> _uiStateFlow;
    private final DownloadFileUseCase downloadFileUseCase;
    private final InstrumentRepository instrumentRepository;
    private final StateFlow<Boolean> isBusyFlow;
    private final CorporateActionDetailsRoute.Main route;
    private final Channel<CorporateActionDetailsMainSideEffect> sideEffectChannel;
    private final StateFlow<LiveDataResult<CorporateActionDetailsMainScreenState>> uiStateFlow;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public CorporateActionDetailsMainViewModel(SavedStateHandle savedStateHandle, InstrumentRepository instrumentRepository, DownloadFileUseCase downloadFileUseCase, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(downloadFileUseCase, "downloadFileUseCase");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.instrumentRepository = instrumentRepository;
        this.downloadFileUseCase = downloadFileUseCase;
        this.userDataSource = userDataSource;
        this.route = (CorporateActionDetailsRoute.Main) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.Main.class), MapsKt.emptyMap());
        MutableStateFlow<LiveDataResult<CorporateActionDetailsMainScreenState>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
        this.sideEffectChannel = ChannelKt.Channel$default(0, null, null, 7, null);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._isBusyFlow = MutableStateFlow2;
        this.isBusyFlow = MutableStateFlow2;
        reload();
    }

    public final CorporateActionDetailsRoute.Main getRoute() {
        return this.route;
    }

    public final StateFlow<LiveDataResult<CorporateActionDetailsMainScreenState>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Flow<CorporateActionDetailsMainSideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final StateFlow<Boolean> isBusyFlow() {
        return this.isBusyFlow;
    }

    public final void downloadNarrativeFile(String url, String fileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CorporateActionDetailsMainViewModel$downloadNarrativeFile$1(this, url, fileName, null), 3, null);
    }

    public final void reload() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CorporateActionDetailsMainViewModel$reload$1(this, null), 3, null);
    }

    /* compiled from: CorporateActionDetailsMainViewModel.kt */
    @Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000bj\u0002`\u000f0\tJ\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J\f\u0010\u0011\u001a\u00020\u0005*\u00020\u000eH\u0002JN\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u0014\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000bj\u0002`\u000f0\t0\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\n\u0010\u001c\u001a\u00020\u001d*\u00020\u000eJ*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u001a\u0010%\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u001f0'2\u0006\u0010 \u001a\u00020!H\u0002J$\u0010(\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u001f0'2\u0006\u0010)\u001a\u00020*2\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010+\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u001f0'2\u0006\u0010,\u001a\u00020-H\u0002J\u001a\u0010.\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u001f0'2\u0006\u0010/\u001a\u000200H\u0002J\f\u00101\u001a\u000202*\u000203H\u0002R\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007¨\u00064"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainViewModel$Companion;", "", "<init>", "()V", "isExpired", "", "Ljava/time/Instant;", "(Ljava/time/Instant;)Z", "mapToUIModels", "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel;", "Lkotlin/Triple;", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "Lcom/moneyfarm/sections/instrument/corporateactions/ProductPortfolioElectionOption;", "takeDefaultOption", "checkValidOption", "getProductPortfolioElectionOptions", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "route", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$Main;Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapToUIModel", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "mapToEntries", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel;", "corporateAction", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "replyDeadline", "uiStateElectOptions", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$ElectOptions;", "addEventSpecificEntries", "", "", "addStatus", "status", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "addEventTypeEntry", "event", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "addCorporateActionType", "actionType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Type;", "mapToHeader", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsMainScreenState$Header;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: CorporateActionDetailsMainViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;
            public static final /* synthetic */ int[] $EnumSwitchMapping$3;
            public static final /* synthetic */ int[] $EnumSwitchMapping$4;

            static {
                int[] iArr = new int[CorporateActionElectionOptionEntity.CashMovementType.values().length];
                try {
                    iArr[CorporateActionElectionOptionEntity.CashMovementType.Debit.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[CorporateActionEntity.Status.values().length];
                try {
                    iArr2[CorporateActionEntity.Status.Upcoming.ordinal()] = 1;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr2[CorporateActionEntity.Status.Active.ordinal()] = 2;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[CorporateActionEntity.Status.Complete.ordinal()] = 3;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[CorporateActionEntity.Event.Maturity.Type.values().length];
                try {
                    iArr3[CorporateActionEntity.Event.Maturity.Type.Final.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr3[CorporateActionEntity.Event.Maturity.Type.Partial.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr3[CorporateActionEntity.Event.Maturity.Type.Early.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$2 = iArr3;
                int[] iArr4 = new int[CorporateActionEntity.Event.Simple.Type.values().length];
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.CallOnIntermediateSecurity.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Consent.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Disclosure.ordinal()] = 3;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.DividendReinvestment.ordinal()] = 4;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.RepurchaseOffer.ordinal()] = 5;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.DividendOption.ordinal()] = 6;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Conversion.ordinal()] = 7;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Exchange.ordinal()] = 8;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.ExtraOrdinaryGeneralMeeting.ordinal()] = 9;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.WarrantExercise.ordinal()] = 10;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.AnnualGeneralMeeting.ordinal()] = 11;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.OrdinaryGeneralMeeting.ordinal()] = 12;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.TenderOffer.ordinal()] = 13;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.IntermediateSecurityDistribution.ordinal()] = 14;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.StockSplit.ordinal()] = 15;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.ReverseStockSplit.ordinal()] = 16;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Merger.ordinal()] = 17;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.CapitalIncrease.ordinal()] = 18;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.Delisting.ordinal()] = 19;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr4[CorporateActionEntity.Event.Simple.Type.BonusIssue.ordinal()] = 20;
                } catch (NoSuchFieldError unused27) {
                }
                $EnumSwitchMapping$3 = iArr4;
                int[] iArr5 = new int[CorporateActionEntity.Type.values().length];
                try {
                    iArr5[CorporateActionEntity.Type.Mandatory.ordinal()] = 1;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr5[CorporateActionEntity.Type.Voluntary.ordinal()] = 2;
                } catch (NoSuchFieldError unused29) {
                }
                $EnumSwitchMapping$4 = iArr5;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isExpired(Instant instant) {
            Intrinsics.checkNotNullParameter(instant, "<this>");
            return Instant.now().compareTo(instant) > 0;
        }

        public final List<CorporateActionPortfolioElectOptionsUIModel> mapToUIModels(List<Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Triple triple = (Triple) it.next();
                AccountProductEntity accountProductEntity = (AccountProductEntity) triple.component1();
                AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) triple.component2();
                arrayList.add(new CorporateActionPortfolioElectOptionsUIModel(portfolioPreview.getId(), portfolioPreview.getName(), isNotAttached.getDescription(DomainmodelExtensionsKt.toProductEntity(accountProductEntity)), CorporateActionDetailsMainViewModel.INSTANCE.mapToUIModel((CorporateActionElectionOptionEntity) triple.component3())));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CorporateActionElectionOptionEntity takeDefaultOption(List<CorporateActionElectionOptionEntity> list) {
            Object obj;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((CorporateActionElectionOptionEntity) obj).isDefaultOption()) {
                    break;
                }
            }
            CorporateActionElectionOptionEntity corporateActionElectionOptionEntity = (CorporateActionElectionOptionEntity) obj;
            if (corporateActionElectionOptionEntity == null || !CorporateActionDetailsMainViewModel.INSTANCE.checkValidOption(corporateActionElectionOptionEntity)) {
                return null;
            }
            return corporateActionElectionOptionEntity;
        }

        private final boolean checkValidOption(CorporateActionElectionOptionEntity corporateActionElectionOptionEntity) {
            CorporateActionElectionOptionEntity.CashMovementType cashMovementType = corporateActionElectionOptionEntity.getCashMovementType();
            return ((cashMovementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[cashMovementType.ordinal()]) == 1 && corporateActionElectionOptionEntity.getPrice() == null) ? false : true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
        /* JADX WARN: Type inference failed for: r10v5, types: [arrow.core.raise.Raise] */
        /* JADX WARN: Type inference failed for: r9v5, types: [arrow.core.raise.Raise] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object getProductPortfolioElectionOptions(CorporateActionDetailsRoute.Main main, InstrumentRepository instrumentRepository, UserDataSource userDataSource, Continuation<? super Either<? extends MfErrorEntity, ? extends List<Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>> continuation) {
            CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1 corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1;
            Object obj;
            Object coroutine_suspended;
            int i;
            DefaultRaise defaultRaise;
            UserDataSource userDataSource2;
            CorporateActionDetailsRoute.Main main2;
            InstrumentRepository instrumentRepository2;
            DefaultRaise defaultRaise2;
            DefaultRaise defaultRaise3;
            int i2;
            int i3;
            int i4;
            int i5;
            DefaultRaise defaultRaise4;
            if (continuation instanceof CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1) {
                corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1 = (CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1) continuation;
                if ((corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label & Integer.MIN_VALUE) != 0) {
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label -= Integer.MIN_VALUE;
                    obj = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        defaultRaise = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise5 = defaultRaise;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$0 = main;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$1 = instrumentRepository;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(userDataSource);
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$3 = defaultRaise;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$4 = defaultRaise5;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$5 = defaultRaise5;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$0 = 0;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$1 = 0;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$2 = 0;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$3 = 0;
                            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label = 1;
                            userDataSource2 = userDataSource;
                            Object accounts = userDataSource2.getAccounts(corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1);
                            if (accounts == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            main2 = main;
                            instrumentRepository2 = instrumentRepository;
                            defaultRaise2 = defaultRaise5;
                            defaultRaise3 = defaultRaise2;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            obj = accounts;
                            i5 = 0;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise4 = defaultRaise;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise4 = defaultRaise;
                            defaultRaise4.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i6 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$3;
                            int i7 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$2;
                            int i8 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$1;
                            int i9 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$0;
                            defaultRaise4 = (DefaultRaise) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$3;
                            try {
                                ResultKt.throwOnFailure(obj);
                                defaultRaise4.complete();
                                return new Either.Right((List) obj);
                            } catch (RaiseCancellationException e2) {
                                e = e2;
                                defaultRaise4.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                            } catch (Throwable th2) {
                                th = th2;
                                defaultRaise4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        }
                        int i10 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$3;
                        int i11 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$2;
                        int i12 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$1;
                        int i13 = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$0;
                        ?? r9 = (Raise) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$5;
                        ?? r10 = (Raise) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$4;
                        DefaultRaise defaultRaise6 = (DefaultRaise) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$3;
                        UserDataSource userDataSource3 = (UserDataSource) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$2;
                        InstrumentRepository instrumentRepository3 = (InstrumentRepository) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$1;
                        CorporateActionDetailsRoute.Main main3 = (CorporateActionDetailsRoute.Main) corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i2 = i10;
                            defaultRaise = defaultRaise6;
                            defaultRaise2 = r9;
                            i4 = i12;
                            instrumentRepository2 = instrumentRepository3;
                            main2 = main3;
                            defaultRaise3 = r10;
                            i5 = i13;
                            i3 = i11;
                            userDataSource2 = userDataSource3;
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            defaultRaise4 = defaultRaise6;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise4 = defaultRaise6;
                            defaultRaise4.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    List list = (List) defaultRaise2.bind((Either) obj);
                    ArrayList arrayList = new ArrayList();
                    CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 = new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1(list, defaultRaise3, arrayList, instrumentRepository2, main2, null);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$0 = SpillingKt.nullOutSpilledVariable(main2);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$1 = SpillingKt.nullOutSpilledVariable(instrumentRepository2);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(userDataSource2);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$3 = defaultRaise;
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$5 = SpillingKt.nullOutSpilledVariable(list);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$6 = SpillingKt.nullOutSpilledVariable(arrayList);
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$0 = i5;
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$1 = i4;
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$2 = i3;
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$3 = i2;
                    corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label = 2;
                    obj = CoroutineScopeKt.coroutineScope(corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1, corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1);
                    if (obj != coroutine_suspended) {
                        defaultRaise4 = defaultRaise;
                        defaultRaise4.complete();
                        return new Either.Right((List) obj);
                    }
                    return coroutine_suspended;
                }
            }
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1 = new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1(this, continuation);
            obj = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.result;
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label;
            if (i != 0) {
            }
            List list2 = (List) defaultRaise2.bind((Either) obj);
            ArrayList arrayList2 = new ArrayList();
            CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$12 = new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1(list2, defaultRaise3, arrayList2, instrumentRepository2, main2, null);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$0 = SpillingKt.nullOutSpilledVariable(main2);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$1 = SpillingKt.nullOutSpilledVariable(instrumentRepository2);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$2 = SpillingKt.nullOutSpilledVariable(userDataSource2);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$3 = defaultRaise;
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$5 = SpillingKt.nullOutSpilledVariable(list2);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.L$6 = SpillingKt.nullOutSpilledVariable(arrayList2);
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$0 = i5;
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$1 = i4;
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$2 = i3;
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.I$3 = i2;
            corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1.label = 2;
            obj = CoroutineScopeKt.coroutineScope(corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$12, corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$1);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }

        public final CorporateActionElectOptionUIModel mapToUIModel(CorporateActionElectionOptionEntity corporateActionElectionOptionEntity) {
            Intrinsics.checkNotNullParameter(corporateActionElectionOptionEntity, "<this>");
            String id = corporateActionElectionOptionEntity.getId();
            BigDecimal totalAvailableCash = corporateActionElectionOptionEntity.getTotalAvailableCash();
            if (totalAvailableCash == null) {
                totalAvailableCash = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal = totalAvailableCash;
            Intrinsics.checkNotNull(bigDecimal);
            BigDecimal totalHoldings = corporateActionElectionOptionEntity.getTotalHoldings();
            BigDecimal electedHoldings = corporateActionElectionOptionEntity.getElectedHoldings();
            BigDecimal unelectedHoldings = corporateActionElectionOptionEntity.getUnelectedHoldings();
            if (unelectedHoldings == null) {
                unelectedHoldings = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal2 = unelectedHoldings;
            Intrinsics.checkNotNull(bigDecimal2);
            BigDecimal minExercisableQuantity = corporateActionElectionOptionEntity.getMinExercisableQuantity();
            BigDecimal minExercisableMultipleQuantity = corporateActionElectionOptionEntity.getMinExercisableMultipleQuantity();
            BigDecimal price = corporateActionElectionOptionEntity.getPrice();
            if (price == null) {
                price = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal3 = price;
            Intrinsics.checkNotNull(bigDecimal3);
            return new CorporateActionElectOptionUIModel(id, bigDecimal, totalHoldings, electedHoldings, bigDecimal2, minExercisableQuantity, minExercisableMultipleQuantity, bigDecimal3, corporateActionElectionOptionEntity.getCashMovementType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<CorporateActionDetailsEntryUIModel> mapToEntries(CorporateActionEntity corporateAction, Instant replyDeadline, CorporateActionDetailsMainScreenState.ElectOptions uiStateElectOptions) {
            Date dateWithDefaultTimeZone;
            String formatDateMedium;
            List<CorporateActionDetailsEntryUIModel> createListBuilder = CollectionsKt.createListBuilder();
            CorporateActionDetailsMainViewModel.INSTANCE.addStatus(createListBuilder, corporateAction.getStatus(), replyDeadline);
            CorporateActionDetailsMainViewModel.INSTANCE.addEventTypeEntry(createListBuilder, corporateAction.getEvent());
            CorporateActionDetailsMainViewModel.INSTANCE.addCorporateActionType(createListBuilder, corporateAction.getType());
            CorporateActionDetailsMainViewModel.INSTANCE.addEventSpecificEntries(createListBuilder, corporateAction);
            String formatDateMedium2 = MfStringUtils.INSTANCE.formatDateMedium(corporateAction.getExDate());
            if (formatDateMedium2 != null) {
                createListBuilder.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15199x1a7040b5(), CorporateActionDetailsEntryUIModel.Value.Raw.m19066boximpl(CorporateActionDetailsEntryUIModel.Value.Raw.m19067constructorimpl(formatDateMedium2)), null, TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15198x7abed08b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15197xa1516e1b())), 4, null));
            }
            if (replyDeadline != null && (dateWithDefaultTimeZone = InstantExtKt.toDateWithDefaultTimeZone(replyDeadline)) != null && (formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(dateWithDefaultTimeZone)) != null) {
                createListBuilder.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15203x2c97e5a6(), CorporateActionDetailsEntryUIModel.Value.Raw.m19066boximpl(CorporateActionDetailsEntryUIModel.Value.Raw.m19067constructorimpl(formatDateMedium)), null, null, 12, null));
            }
            if (uiStateElectOptions instanceof CorporateActionDetailsMainScreenState.ElectOptions.Single) {
                CorporateActionDetailsMainScreenState.ElectOptions.Single single = (CorporateActionDetailsMainScreenState.ElectOptions.Single) uiStateElectOptions;
                createListBuilder.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15157x45e4851c(), CorporateActionDetailsEntryUIModel.Value.Raw.m19066boximpl(CorporateActionDetailsEntryUIModel.Value.Raw.m19067constructorimpl(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15158x9ea9ca99(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, single.getOption().getElectedQuantity(), 0, 0, 6, null)), new MfSParam(MfSParam.Key.Total.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, single.getOption().getTotalQuantity(), 0, 0, 6, null))))), null, null, 12, null));
            }
            return CollectionsKt.build(createListBuilder);
        }

        private final void addEventSpecificEntries(List<CorporateActionDetailsEntryUIModel> list, CorporateActionEntity corporateActionEntity) {
            String formatDateMedium;
            CorporateActionEntity.Event event = corporateActionEntity.getEvent();
            if (!(event instanceof CorporateActionEntity.Event.Maturity) || (formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(((CorporateActionEntity.Event.Maturity) event).getPayDate())) == null) {
                return;
            }
            list.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15202x4de684a8(), CorporateActionDetailsEntryUIModel.Value.Raw.m19066boximpl(CorporateActionDetailsEntryUIModel.Value.Raw.m19067constructorimpl(formatDateMedium)), null, null, 12, null));
        }

        private final void addStatus(List<CorporateActionDetailsEntryUIModel> list, CorporateActionEntity.Status status, Instant instant) {
            String m15208xe9fcf25;
            CorporateActionDetailsEntryUIModel.ValueStyle valueStyle;
            if (instant != null && isExpired(instant)) {
                m15208xe9fcf25 = MfSSmithersKey.INSTANCE.m15207x94d7fad1();
                valueStyle = CorporateActionDetailsEntryUIModel.ValueStyle.Regular;
            } else {
                int i = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
                if (i == 1) {
                    m15208xe9fcf25 = MfSSmithersKey.INSTANCE.m15208xe9fcf25();
                    valueStyle = CorporateActionDetailsEntryUIModel.ValueStyle.Info;
                } else if (i == 2) {
                    m15208xe9fcf25 = MfSSmithersKey.INSTANCE.m15204x6b670ffb();
                    valueStyle = CorporateActionDetailsEntryUIModel.ValueStyle.Info;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m15208xe9fcf25 = MfSSmithersKey.INSTANCE.m15205x91edfe28();
                    valueStyle = CorporateActionDetailsEntryUIModel.ValueStyle.Positive;
                }
            }
            list.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15206xdc881f64(), CorporateActionDetailsEntryUIModel.Value.Smithers.m19074boximpl(CorporateActionDetailsEntryUIModel.Value.Smithers.m19075constructorimpl(m15208xe9fcf25)), valueStyle, null, 8, null));
        }

        private final void addEventTypeEntry(List<CorporateActionDetailsEntryUIModel> list, CorporateActionEntity.Event event) {
            Triple triple;
            Pair pair = null;
            if (event instanceof CorporateActionEntity.Event.Maturity) {
                int i = WhenMappings.$EnumSwitchMapping$2[((CorporateActionEntity.Event.Maturity) event).getType().ordinal()];
                if (i == 1) {
                    triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15182x6a1f7c06()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15181x5d51bc5f()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15180x4587b7c7()));
                } else if (i == 2) {
                    triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15186x3143b5b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15185xe47cc934()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15184xef0d3c52()));
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15176x3bb60c39()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15175x63eefb12()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15174x45be56b4()));
                }
            } else {
                if (event instanceof CorporateActionEntity.Event.Simple) {
                    switch (WhenMappings.$EnumSwitchMapping$3[((CorporateActionEntity.Event.Simple) event).getType().ordinal()]) {
                        case 1:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15161x65a20acb()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15160xa3b560a4()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15159xc3abf6e2()));
                            break;
                        case 2:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15164xac8d4673()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15163xc5ca884c()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15162xabff3a3a()));
                            break;
                        case 3:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                            break;
                        case 4:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15173x33a201ac()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15172xf12cff05()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15171x31868861()));
                            break;
                        case 5:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15189xcdebb8c5()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15188x5323819e()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15187xd9d8cea8()));
                            break;
                        case 6:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15170x25c1e31d()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15169x24acbff6()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15168x7d826550()));
                            break;
                        case 7:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15167x4818fd8b()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15166xb7f4f364()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15165xb3cf0c22()));
                            break;
                        case 8:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15179x2c28e41e()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15178xadb95877()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15177x8a3038af()));
                            break;
                        case 10:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15196xffff0458()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15195x6cb0cbb1()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15194x2d407635()));
                            break;
                        case 13:
                            triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15192x9de7ee65()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15191xb8cbe73e()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15190x50bd3508()));
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else if (!Intrinsics.areEqual(event, CorporateActionEntity.Event.Unknown.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                triple = null;
            }
            if (triple == null) {
                triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15193xf473a843()), null, null);
            }
            String m12710unboximpl = ((MfSSmithersKey) triple.component1()).m12710unboximpl();
            MfSSmithersKey mfSSmithersKey = (MfSSmithersKey) triple.component2();
            String m12710unboximpl2 = mfSSmithersKey != null ? mfSSmithersKey.m12710unboximpl() : null;
            MfSSmithersKey mfSSmithersKey2 = (MfSSmithersKey) triple.component3();
            String m12710unboximpl3 = mfSSmithersKey2 != null ? mfSSmithersKey2.m12710unboximpl() : null;
            String m15183x83183604 = MfSSmithersKey.INSTANCE.m15183x83183604();
            CorporateActionDetailsEntryUIModel.Value.Smithers m19074boximpl = CorporateActionDetailsEntryUIModel.Value.Smithers.m19074boximpl(CorporateActionDetailsEntryUIModel.Value.Smithers.m19075constructorimpl(m12710unboximpl));
            if (m12710unboximpl2 != null && m12710unboximpl3 != null) {
                pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(m12710unboximpl2), MfSSmithersKey.m12702boximpl(m12710unboximpl3));
            }
            list.add(new CorporateActionDetailsEntryUIModel(m15183x83183604, m19074boximpl, null, pair, 4, null));
        }

        private final void addCorporateActionType(List<CorporateActionDetailsEntryUIModel> list, CorporateActionEntity.Type type) {
            Triple triple;
            int i = WhenMappings.$EnumSwitchMapping$4[type.ordinal()];
            if (i == 1) {
                triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15136xe23c6c8f()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15135xa5014068()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15134xf5430e9e()));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                triple = new Triple(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15139xcbc893a8()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15138xf823301()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m15137x21fce4e5()));
            }
            list.add(new CorporateActionDetailsEntryUIModel(MfSSmithersKey.INSTANCE.m15133x4ff300a9(), CorporateActionDetailsEntryUIModel.Value.Smithers.m19074boximpl(CorporateActionDetailsEntryUIModel.Value.Smithers.m19075constructorimpl(((MfSSmithersKey) triple.component1()).m12710unboximpl())), null, TuplesKt.to(MfSSmithersKey.m12702boximpl(((MfSSmithersKey) triple.component2()).m12710unboximpl()), MfSSmithersKey.m12702boximpl(((MfSSmithersKey) triple.component3()).m12710unboximpl())), 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CorporateActionDetailsMainScreenState.Header mapToHeader(DetailedInstrumentEntity detailedInstrumentEntity) {
            return new CorporateActionDetailsMainScreenState.Header(detailedInstrumentEntity.getLogo(), InstrumentUtilsKt.getInstrumentLogoPlaceholderRes(detailedInstrumentEntity.getAssetType()), detailedInstrumentEntity.getName(), detailedInstrumentEntity.getAssetType(), detailedInstrumentEntity.getIsin(), (DetailedInstrumentEntity.EtpType) detailedInstrumentEntity.getDetails().asEtpDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    DetailedInstrumentEntity.EtpType mapToHeader$lambda$8;
                    mapToHeader$lambda$8 = CorporateActionDetailsMainViewModel.Companion.mapToHeader$lambda$8((DetailedInstrumentEntity.Detail.Etp) obj);
                    return mapToHeader$lambda$8;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DetailedInstrumentEntity.EtpType mapToHeader$lambda$8(DetailedInstrumentEntity.Detail.Etp it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getEtpType();
        }
    }
}
