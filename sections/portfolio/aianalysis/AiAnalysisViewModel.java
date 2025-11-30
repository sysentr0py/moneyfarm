package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.domain.entities.portfolio.PortfolioReportEntity;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysis;
import defpackage.isNotAttached;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AiAnalysisViewModel.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\"\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020\u001aH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysisViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$NavigationEvent;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent;", "portfolioRepository", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRepository;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "pollingJob", "Lkotlinx/coroutines/Job;", "startTime", "", "onIntent", "", "intent", "loadReport", "portfolioId", "", "createReport", "handleReportResponse", "reportEntity", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "isFromPolling", "", "startPolling", "stopPolling", "onCleared", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AiAnalysisViewModel extends MviViewModel<AiAnalysis.State, AiAnalysis.NavigationEvent, AiAnalysis.UserIntent> {
    public static final int $stable = 8;
    private final Channel<AiAnalysis.NavigationEvent> _navigationEvent;
    private final MutableStateFlow<AiAnalysis.State> _state;
    private final Flow<AiAnalysis.NavigationEvent> navigationEvent;
    private Job pollingJob;
    private final PortfolioRepository portfolioRepository;
    private long startTime;
    private final StateFlow<AiAnalysis.State> state;

    /* compiled from: AiAnalysisViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioReportEntity.Status.values().length];
            try {
                iArr[PortfolioReportEntity.Status.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioReportEntity.Status.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioReportEntity.Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AiAnalysisViewModel(PortfolioRepository portfolioRepository) {
        Intrinsics.checkNotNullParameter(portfolioRepository, "portfolioRepository");
        this.portfolioRepository = portfolioRepository;
        Channel<AiAnalysis.NavigationEvent> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<AiAnalysis.State> MutableStateFlow = StateFlowKt.MutableStateFlow(AiAnalysis.State.Generating.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<AiAnalysis.NavigationEvent> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<AiAnalysis.State> getState() {
        return this.state;
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(AiAnalysis.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof AiAnalysis.UserIntent.LoadReport) {
            loadReport(((AiAnalysis.UserIntent.LoadReport) intent).getPortfolioId());
        } else {
            if (!(intent instanceof AiAnalysis.UserIntent.CreateReport)) {
                throw new NoWhenBranchMatchedException();
            }
            createReport(((AiAnalysis.UserIntent.CreateReport) intent).getPortfolioId());
        }
    }

    private final void loadReport(String portfolioId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAnalysisViewModel$loadReport$1(this, portfolioId, null), 3, null);
    }

    private final void createReport(String portfolioId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAnalysisViewModel$createReport$1(this, portfolioId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void handleReportResponse$default(AiAnalysisViewModel aiAnalysisViewModel, PortfolioReportEntity portfolioReportEntity, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        aiAnalysisViewModel.handleReportResponse(portfolioReportEntity, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleReportResponse(PortfolioReportEntity reportEntity, String portfolioId, boolean isFromPolling) {
        int i = WhenMappings.$EnumSwitchMapping$0[reportEntity.getStatus().ordinal()];
        if (i == 1) {
            if (!(this._state.getValue() instanceof AiAnalysis.State.Generating) && !(this._state.getValue() instanceof AiAnalysis.State.Slow)) {
                this._state.setValue(AiAnalysis.State.Generating.INSTANCE);
                this.startTime = System.currentTimeMillis();
            }
            if (isFromPolling) {
                return;
            }
            startPolling(portfolioId);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            stopPolling();
            this._state.setValue(new AiAnalysis.State.Error("Failed to generate report", portfolioId, AiAnalysis.FailedOperation.CREATE_REPORT));
            return;
        }
        stopPolling();
        PortfolioReportEntity.Details details = reportEntity.getDetails();
        if (details != null) {
            MutableStateFlow<AiAnalysis.State> mutableStateFlow = this._state;
            String markdown = details.getMarkdown();
            String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(details.getCreatedAt());
            if (formatDateMedium == null) {
                formatDateMedium = "";
            }
            mutableStateFlow.setValue(new AiAnalysis.State.Ready(markdown, formatDateMedium, isNotAttached.calculateReadingTime(details.getMarkdown()), details.getCreatedAt()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPolling(String portfolioId) {
        Job launch$default;
        Job job = this.pollingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AiAnalysisViewModel$startPolling$1(this, portfolioId, null), 3, null);
        this.pollingJob = launch$default;
    }

    private final void stopPolling() {
        Job job = this.pollingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        stopPolling();
    }
}
