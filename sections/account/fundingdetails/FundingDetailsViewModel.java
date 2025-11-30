package com.moneyfarm.sections.account.fundingdetails;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.payment.TransferInType;
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010/\u001a\u000200H\u0002J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203J\b\u00104\u001a\u000200H\u0002J\u0010\u00105\u001a\u0002002\u0006\u00106\u001a\u00020-H\u0002J\b\u00107\u001a\u000200H\u0002J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J \u0010:\u001a\u0002002\u0006\u00106\u001a\u00020-2\u0006\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020.H\u0002J\u0018\u0010=\u001a\u0002002\u0006\u00106\u001a\u00020-2\u0006\u0010>\u001a\u00020-H\u0002J\b\u0010?\u001a\u000200H\u0002J\b\u0010@\u001a\u000200H\u0002J\u0010\u0010A\u001a\u0002002\u0006\u00106\u001a\u00020-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010+\u001a\u0016\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "Lcom/moneyfarm/MfViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "pensionRepository", "Lcom/moneyfarm/domain/repository/PensionRepository;", "downloadFileUseCase", "Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;", "pensionsUseCase", "Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", "transferIsaRepository", "Lcom/moneyfarm/domain/repository/TransferIsaRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/domain/repository/PaymentRepository;Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/domain/repository/PensionRepository;Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;Lcom/moneyfarm/domain/repository/TransferIsaRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_event", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsEvent;", "event", "Lkotlinx/coroutines/flow/Flow;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "fctTransfers", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "sippTransfers", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "pensionTransfersCtaRoute", "Lcom/moneyfarm/router/AppRoute;", "fileToDownload", "Lkotlin/Triple;", "", "Lcom/moneyfarm/domain/entities/payment/TransferInType;", "startup", "", "onIntent", "intent", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsIntent;", "getRecurringContributions", "cancelRecurringContributions", "id", "getBankAccounts", "getPensionTransfers", "getIsaTransfers", "downloadTransferInPdf", "pdfUrl", "transferInType", "downloadIsaTransferPdf", "documentKey", "downloadFile", "getWithdrawals", "cancelWithdrawal", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel extends MfViewModel {
    private final Channel<FundingDetailsEvent> _event;
    private final MutableStateFlow<FundingDetailsState> _state;
    private final DownloadFileUseCase downloadFileUseCase;
    private final Flow<FundingDetailsEvent> event;
    private List<FindCheckTransferEntity> fctTransfers;
    private Triple<String, String, ? extends TransferInType> fileToDownload;
    private final PaymentRepository paymentRepository;
    private final PensionRepository pensionRepository;
    private AppRoute pensionTransfersCtaRoute;
    private final PensionsUseCase pensionsUseCase;
    private final SavedStateHandle savedStateHandle;
    private final SippRepository sippRepository;
    private List<TransferEntity> sippTransfers;
    private final StateFlow<FundingDetailsState> state;
    private final Trackers trackers;
    private final TransferIsaRepository transferIsaRepository;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;
    private static final Comparator<WithdrawalEntity> WITHDRAWALS_ORDER = ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable WITHDRAWALS_ORDER$lambda$0;
            WITHDRAWALS_ORDER$lambda$0 = FundingDetailsViewModel.WITHDRAWALS_ORDER$lambda$0((WithdrawalEntity) obj);
            return WITHDRAWALS_ORDER$lambda$0;
        }
    }, new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable WITHDRAWALS_ORDER$lambda$1;
            WITHDRAWALS_ORDER$lambda$1 = FundingDetailsViewModel.WITHDRAWALS_ORDER$lambda$1((WithdrawalEntity) obj);
            return WITHDRAWALS_ORDER$lambda$1;
        }
    });

    /* compiled from: FundingDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FundingDetailsActivity.Section.values().length];
            try {
                iArr[FundingDetailsActivity.Section.RecurringContributions.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FundingDetailsActivity.Section.BankAccounts.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FundingDetailsActivity.Section.Withdrawals.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FundingDetailsActivity.Section.Transfers.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FundingDetailsActivity.Section.IsaTransfers.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FundingDetailsViewModel(SavedStateHandle savedStateHandle, UserDataSource userDataSource, PaymentRepository paymentRepository, SippRepository sippRepository, PensionRepository pensionRepository, DownloadFileUseCase downloadFileUseCase, PensionsUseCase pensionsUseCase, TransferIsaRepository transferIsaRepository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(pensionRepository, "pensionRepository");
        Intrinsics.checkNotNullParameter(downloadFileUseCase, "downloadFileUseCase");
        Intrinsics.checkNotNullParameter(pensionsUseCase, "pensionsUseCase");
        Intrinsics.checkNotNullParameter(transferIsaRepository, "transferIsaRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.savedStateHandle = savedStateHandle;
        this.userDataSource = userDataSource;
        this.paymentRepository = paymentRepository;
        this.sippRepository = sippRepository;
        this.pensionRepository = pensionRepository;
        this.downloadFileUseCase = downloadFileUseCase;
        this.pensionsUseCase = pensionsUseCase;
        this.transferIsaRepository = transferIsaRepository;
        this.trackers = trackers;
        MutableStateFlow<FundingDetailsState> MutableStateFlow = StateFlowKt.MutableStateFlow(FundingDetailsState.FundingDetailsList.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        Channel<FundingDetailsEvent> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._event = Channel$default;
        this.event = FlowKt.receiveAsFlow(Channel$default);
        this.fctTransfers = CollectionsKt.emptyList();
        this.sippTransfers = CollectionsKt.emptyList();
        startup();
    }

    public final StateFlow<FundingDetailsState> getState() {
        return this.state;
    }

    public final Flow<FundingDetailsEvent> getEvent() {
        return this.event;
    }

    private final void startup() {
        FundingDetailsActivity.Section section = (FundingDetailsActivity.Section) this.savedStateHandle.get(FundingDetailsActivity.PARAM_SECTION);
        int i = section == null ? -1 : WhenMappings.$EnumSwitchMapping$0[section.ordinal()];
        if (i != -1) {
            if (i == 1) {
                getRecurringContributions();
                return;
            }
            if (i == 2) {
                getBankAccounts();
                return;
            }
            if (i == 3) {
                getWithdrawals();
            } else if (i == 4) {
                getPensionTransfers();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                getIsaTransfers();
            }
        }
    }

    public final void onIntent(FundingDetailsIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GetRecurringContributions.INSTANCE)) {
            getRecurringContributions();
            return;
        }
        if (intent instanceof FundingDetailsIntent.CancelRecurringContribution) {
            cancelRecurringContributions(((FundingDetailsIntent.CancelRecurringContribution) intent).getId());
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GetBankAccounts.INSTANCE)) {
            getBankAccounts();
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GetPensionTransfers.INSTANCE)) {
            getPensionTransfers();
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GetRequestedISATransfers.INSTANCE)) {
            getIsaTransfers();
            return;
        }
        if (intent instanceof FundingDetailsIntent.DownloadPDF) {
            FundingDetailsIntent.DownloadPDF downloadPDF = (FundingDetailsIntent.DownloadPDF) intent;
            downloadTransferInPdf(downloadPDF.getId(), downloadPDF.getPdfUrl(), downloadPDF.getTransferInType());
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GetWithdrawals.INSTANCE)) {
            getWithdrawals();
            return;
        }
        if (intent instanceof FundingDetailsIntent.CancelWithdrawal) {
            cancelWithdrawal(((FundingDetailsIntent.CancelWithdrawal) intent).getId());
            return;
        }
        if (intent instanceof FundingDetailsIntent.ReadWritePermissionGranted) {
            downloadFile();
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.ReadWritePermissionDenied.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$onIntent$1(this, null), 3, null);
            return;
        }
        if (intent instanceof FundingDetailsIntent.Refresh) {
            SavedStateHandle savedStateHandle = this.savedStateHandle;
            Bundle extras = ((FundingDetailsIntent.Refresh) intent).getIntent().getExtras();
            savedStateHandle.set(FundingDetailsActivity.PARAM_SECTION, extras != null ? (FundingDetailsActivity.Section) ((Parcelable) BundleCompat.getParcelable(extras, FundingDetailsActivity.PARAM_SECTION, FundingDetailsActivity.Section.class)) : null);
            startup();
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GoToSippOnboarding.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$onIntent$2(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, FundingDetailsIntent.GoToFindCheckTransfer.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$onIntent$3(this, null), 3, null);
        } else {
            if (!(intent instanceof FundingDetailsIntent.DownloadISADocument)) {
                throw new NoWhenBranchMatchedException();
            }
            FundingDetailsIntent.DownloadISADocument downloadISADocument = (FundingDetailsIntent.DownloadISADocument) intent;
            downloadIsaTransferPdf(downloadISADocument.getId(), downloadISADocument.getDocumentKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getRecurringContributions() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$getRecurringContributions$1(this, null), 3, null);
    }

    private final void cancelRecurringContributions(String id) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$cancelRecurringContributions$1(this, id, null), 3, null);
    }

    private final void getBankAccounts() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$getBankAccounts$1(this, null), 3, null);
    }

    private final void getPensionTransfers() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$getPensionTransfers$1(this, null), 3, null);
    }

    private final void getIsaTransfers() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$getIsaTransfers$1(this, null), 3, null);
    }

    private final void downloadTransferInPdf(String id, String pdfUrl, TransferInType transferInType) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$downloadTransferInPdf$1(this, id, pdfUrl, transferInType, null), 3, null);
    }

    private final void downloadIsaTransferPdf(String id, String documentKey) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$downloadIsaTransferPdf$1(this, id, documentKey, null), 3, null);
    }

    private final void downloadFile() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$downloadFile$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getWithdrawals() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$getWithdrawals$1(this, null), 3, null);
    }

    private final void cancelWithdrawal(String id) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FundingDetailsViewModel$cancelWithdrawal$1(this, id, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable WITHDRAWALS_ORDER$lambda$0(WithdrawalEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getStatus() == WithdrawalEntity.Status.Pending ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable WITHDRAWALS_ORDER$lambda$1(WithdrawalEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRequestDate();
    }
}
