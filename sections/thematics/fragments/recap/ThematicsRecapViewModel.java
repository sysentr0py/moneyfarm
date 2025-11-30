package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.None;
import arrow.core.Option;
import arrow.core.OptionKt;
import arrow.core.Some;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.moneyfarm.sections.thematics.flow.ThematicState;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioAdditionalInformation;
import com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapAssetBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapComponentsBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapHeaderViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapPerformanceViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSuitabilityErrorViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSupportViewHolderModel;
import com.moneyfarm.ui.mappers.BreakdownMappersKt;
import com.moneyfarm.ui.mappers.PerformanceMappersKt;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceInfo;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002hiB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020BJ\u0006\u0010H\u001a\u00020FJ\u000e\u0010I\u001a\u00020F2\u0006\u0010J\u001a\u00020KJ\u0006\u0010L\u001a\u00020FJ\u000e\u0010M\u001a\u00020F2\u0006\u0010N\u001a\u00020>J\u000e\u0010O\u001a\u00020FH\u0082@¢\u0006\u0002\u0010PJ\u001e\u0010Q\u001a\u00020F2\u0006\u0010G\u001a\u00020B2\u0006\u0010R\u001a\u00020SH\u0082@¢\u0006\u0002\u0010TJ\u0018\u0010U\u001a\u00020F2\b\u0010V\u001a\u0004\u0018\u00010WH\u0082@¢\u0006\u0002\u0010XJ&\u0010Y\u001a\u00020F2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020K2\u0006\u0010]\u001a\u00020^H\u0082@¢\u0006\u0002\u0010_J\u0016\u0010`\u001a\u00020F2\u0006\u0010a\u001a\u00020bH\u0082@¢\u0006\u0002\u0010cJ\u0006\u0010d\u001a\u00020eJ\u0016\u0010f\u001a\u00020F2\u0006\u0010R\u001a\u00020SH\u0082@¢\u0006\u0002\u0010gR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0016¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0016¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0018R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0018R\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0018R\u0016\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u00168F¢\u0006\u0006\u001a\u0004\b8\u0010\u0018R\u0016\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u00168F¢\u0006\u0006\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u00168F¢\u0006\u0006\u001a\u0004\b@\u0010\u0018R\u0016\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0\u00168F¢\u0006\u0006\u001a\u0004\bD\u0010\u0018¨\u0006j"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel;", "Lcom/moneyfarm/MfViewModel;", "recommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "additionalInformationUseCase", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase;", "getPastPerformanceDataUseCase", "Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase;", "monthlyContributionsUseCase", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/MonthlyContributionsUseCase;", "portfolioSuitabilityReportPdfUseCase", "Lcom/moneyfarm/core/interactors/portfolio/PortfolioSuitabilityReportPdfUseCase;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase;Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase;Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/MonthlyContributionsUseCase;Lcom/moneyfarm/core/interactors/portfolio/PortfolioSuitabilityReportPdfUseCase;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "mHeaderModelStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapHeaderViewHolderModel;", "headerModelStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getHeaderModelStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "mSuitabilityErrorModelStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSuitabilityErrorViewHolderModel;", "suitabilityErrorModelStateFlow", "getSuitabilityErrorModelStateFlow", "mAssetBreakdownModelStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapAssetBreakdownViewHolderModel;", "assetBreakdownModelStateFlow", "getAssetBreakdownModelStateFlow", "mComponentsBreakdownModelStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapComponentsBreakdownViewHolderModel;", "componentsBreakdownModelStateFlow", "getComponentsBreakdownModelStateFlow", "mPerformanceModelStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapPerformanceViewHolderModel;", "performanceModelStateFlow", "getPerformanceModelStateFlow", "mConfirmStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState;", "confirmStateFlow", "getConfirmStateFlow", "mErrorStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState;", "errorStateFlow", "getErrorStateFlow", "mSupportModelStateFlow", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapSupportViewHolderModel;", "supportModelStateFlow", "getSupportModelStateFlow", "mSuitabilityReportFlow", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "suitabilityReportFlow", "getSuitabilityReportFlow", "mSuitabilityReportPdfFlow", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportPdfState;", "suitabilityReportPdfFlow", "getSuitabilityReportPdfFlow", "mSuitabilityCheckboxFlow", "", "suitabilityCheckboxFlow", "getSuitabilityCheckboxFlow", "mSharedThematicStateFlow", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "sharedThematicStateFlow", "getSharedThematicStateFlow", "renderRecap", "", "thematicState", "generateSuitabilityReport", "getSuitabilityReportPdf", "documentId", "", "resetSuitabilityReportPdfState", "setSuitabilityReportChecked", "value", "renderSupport", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitRenderingErrorState", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lcom/moneyfarm/sections/thematics/flow/ThematicState;Lcom/moneyfarm/domain/entities/error/MfErrorEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderSuitabilityError", "suitability", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderPerformance", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "modelPortfolioId", "promisedAmount", "", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderBreakdownSection", "modelPortfolioEntity", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "(Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmModel", "Lkotlinx/coroutines/Job;", "emitConfirmModelErrorState", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ConfirmState", "ErrorState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AdditionalInformationUseCase additionalInformationUseCase;
    private final StateFlow<ThematicsRecapAssetBreakdownViewHolderModel> assetBreakdownModelStateFlow;
    private final StateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> componentsBreakdownModelStateFlow;
    private final StateFlow<ConfirmState> confirmStateFlow;
    private final StateFlow<ErrorState> errorStateFlow;
    private final GetPastPerformanceDataUseCase getPastPerformanceDataUseCase;
    private final StateFlow<ThematicsRecapHeaderViewHolderModel> headerModelStateFlow;
    private final MutableStateFlow<ThematicsRecapAssetBreakdownViewHolderModel> mAssetBreakdownModelStateFlow;
    private final MutableStateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> mComponentsBreakdownModelStateFlow;
    private final MutableStateFlow<ConfirmState> mConfirmStateFlow;
    private final MutableStateFlow<ErrorState> mErrorStateFlow;
    private final MutableStateFlow<ThematicsRecapHeaderViewHolderModel> mHeaderModelStateFlow;
    private final MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mPerformanceModelStateFlow;
    private final MutableStateFlow<ThematicState> mSharedThematicStateFlow;
    private final MutableStateFlow<Boolean> mSuitabilityCheckboxFlow;
    private final MutableStateFlow<ThematicsRecapSuitabilityErrorViewHolderModel> mSuitabilityErrorModelStateFlow;
    private final MutableStateFlow<SuitabilityReportState> mSuitabilityReportFlow;
    private final MutableStateFlow<SuitabilityReportPdfState> mSuitabilityReportPdfFlow;
    private final MutableStateFlow<ThematicsRecapSupportViewHolderModel> mSupportModelStateFlow;
    private final MonthlyContributionsUseCase monthlyContributionsUseCase;
    private final StateFlow<ThematicsRecapPerformanceViewHolderModel> performanceModelStateFlow;
    private final PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase;
    private final PortfolioRecommendationRepository recommendationRepository;
    private final StateFlow<ThematicsRecapSuitabilityErrorViewHolderModel> suitabilityErrorModelStateFlow;
    private final StateFlow<ThematicsRecapSupportViewHolderModel> supportModelStateFlow;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public ThematicsRecapViewModel(PortfolioRecommendationRepository recommendationRepository, AdditionalInformationUseCase additionalInformationUseCase, GetPastPerformanceDataUseCase getPastPerformanceDataUseCase, MonthlyContributionsUseCase monthlyContributionsUseCase, PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase, UserDataSource userDataSource, Trackers trackers) {
        Intrinsics.checkNotNullParameter(recommendationRepository, "recommendationRepository");
        Intrinsics.checkNotNullParameter(additionalInformationUseCase, "additionalInformationUseCase");
        Intrinsics.checkNotNullParameter(getPastPerformanceDataUseCase, "getPastPerformanceDataUseCase");
        Intrinsics.checkNotNullParameter(monthlyContributionsUseCase, "monthlyContributionsUseCase");
        Intrinsics.checkNotNullParameter(portfolioSuitabilityReportPdfUseCase, "portfolioSuitabilityReportPdfUseCase");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.recommendationRepository = recommendationRepository;
        this.additionalInformationUseCase = additionalInformationUseCase;
        this.getPastPerformanceDataUseCase = getPastPerformanceDataUseCase;
        this.monthlyContributionsUseCase = monthlyContributionsUseCase;
        this.portfolioSuitabilityReportPdfUseCase = portfolioSuitabilityReportPdfUseCase;
        this.userDataSource = userDataSource;
        this.trackers = trackers;
        MutableStateFlow<ThematicsRecapHeaderViewHolderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new ThematicsRecapHeaderViewHolderModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17385getThematicsPagePortfolioRecapHeaderTitleJxLJQgU(), new MfSParam[0])));
        this.mHeaderModelStateFlow = MutableStateFlow;
        this.headerModelStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<ThematicsRecapSuitabilityErrorViewHolderModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState.NOT_READY, false, 2, null));
        this.mSuitabilityErrorModelStateFlow = MutableStateFlow2;
        this.suitabilityErrorModelStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<ThematicsRecapAssetBreakdownViewHolderModel> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null));
        this.mAssetBreakdownModelStateFlow = MutableStateFlow3;
        this.assetBreakdownModelStateFlow = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.NOT_READY, null, 2, null));
        this.mComponentsBreakdownModelStateFlow = MutableStateFlow4;
        this.componentsBreakdownModelStateFlow = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> MutableStateFlow5 = StateFlowKt.MutableStateFlow(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.NOT_READY, null, null, null, null, null, 62, null));
        this.mPerformanceModelStateFlow = MutableStateFlow5;
        this.performanceModelStateFlow = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<ConfirmState> MutableStateFlow6 = StateFlowKt.MutableStateFlow(ConfirmState.Idle.INSTANCE);
        this.mConfirmStateFlow = MutableStateFlow6;
        this.confirmStateFlow = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<ErrorState> MutableStateFlow7 = StateFlowKt.MutableStateFlow(ErrorState.Idle.INSTANCE);
        this.mErrorStateFlow = MutableStateFlow7;
        this.errorStateFlow = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow<ThematicsRecapSupportViewHolderModel> MutableStateFlow8 = StateFlowKt.MutableStateFlow(new ThematicsRecapSupportViewHolderModel(ViewHolderState.NOT_READY));
        this.mSupportModelStateFlow = MutableStateFlow8;
        this.supportModelStateFlow = FlowKt.asStateFlow(MutableStateFlow8);
        this.mSuitabilityReportFlow = StateFlowKt.MutableStateFlow(null);
        this.mSuitabilityReportPdfFlow = StateFlowKt.MutableStateFlow(null);
        this.mSuitabilityCheckboxFlow = StateFlowKt.MutableStateFlow(false);
        this.mSharedThematicStateFlow = StateFlowKt.MutableStateFlow(null);
    }

    public final StateFlow<ThematicsRecapHeaderViewHolderModel> getHeaderModelStateFlow() {
        return this.headerModelStateFlow;
    }

    public final StateFlow<ThematicsRecapSuitabilityErrorViewHolderModel> getSuitabilityErrorModelStateFlow() {
        return this.suitabilityErrorModelStateFlow;
    }

    public final StateFlow<ThematicsRecapAssetBreakdownViewHolderModel> getAssetBreakdownModelStateFlow() {
        return this.assetBreakdownModelStateFlow;
    }

    public final StateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> getComponentsBreakdownModelStateFlow() {
        return this.componentsBreakdownModelStateFlow;
    }

    public final StateFlow<ThematicsRecapPerformanceViewHolderModel> getPerformanceModelStateFlow() {
        return this.performanceModelStateFlow;
    }

    public final StateFlow<ConfirmState> getConfirmStateFlow() {
        return this.confirmStateFlow;
    }

    public final StateFlow<ErrorState> getErrorStateFlow() {
        return this.errorStateFlow;
    }

    public final StateFlow<ThematicsRecapSupportViewHolderModel> getSupportModelStateFlow() {
        return this.supportModelStateFlow;
    }

    public final StateFlow<SuitabilityReportState> getSuitabilityReportFlow() {
        return FlowKt.asStateFlow(this.mSuitabilityReportFlow);
    }

    public final StateFlow<SuitabilityReportPdfState> getSuitabilityReportPdfFlow() {
        return this.mSuitabilityReportPdfFlow;
    }

    public final StateFlow<Boolean> getSuitabilityCheckboxFlow() {
        return this.mSuitabilityCheckboxFlow;
    }

    public final StateFlow<ThematicState> getSharedThematicStateFlow() {
        return this.mSharedThematicStateFlow;
    }

    public final void renderRecap(ThematicState thematicState) {
        PortfolioEntity portfolio;
        Intrinsics.checkNotNullParameter(thematicState, "thematicState");
        if (this.mSharedThematicStateFlow.getValue() == null && (portfolio = thematicState.getPortfolio()) != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThematicsRecapViewModel$renderRecap$1(this, thematicState, portfolio, null), 3, null);
        }
    }

    public final void generateSuitabilityReport() {
        PortfolioRecommendationsEntity recommendation;
        ThematicState value;
        ModelPortfolioEntity portfolioModel;
        ThematicState value2 = getSharedThematicStateFlow().getValue();
        if (value2 == null || (recommendation = value2.getRecommendation()) == null || (value = getSharedThematicStateFlow().getValue()) == null || (portfolioModel = value.getPortfolioModel()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThematicsRecapViewModel$generateSuitabilityReport$1(this, recommendation, portfolioModel, null), 3, null);
    }

    public final void getSuitabilityReportPdf(String documentId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThematicsRecapViewModel$getSuitabilityReportPdf$1(this, documentId, null), 3, null);
    }

    public final void resetSuitabilityReportPdfState() {
        this.mSuitabilityReportPdfFlow.setValue(null);
    }

    public final void setSuitabilityReportChecked(boolean value) {
        this.mSuitabilityCheckboxFlow.tryEmit(Boolean.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderSupport(Continuation<? super Unit> continuation) {
        Object emit = this.mSupportModelStateFlow.emit(new ThematicsRecapSupportViewHolderModel(ViewHolderState.READY), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitRenderingErrorState(final ThematicState thematicState, MfErrorEntity mfErrorEntity, Continuation<? super Unit> continuation) {
        Object emit = this.mErrorStateFlow.emit(new ErrorState.FailAndRetry(mfErrorEntity, new Function0() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit emitRenderingErrorState$lambda$0;
                emitRenderingErrorState$lambda$0 = ThematicsRecapViewModel.emitRenderingErrorState$lambda$0(ThematicsRecapViewModel.this, thematicState);
                return emitRenderingErrorState$lambda$0;
            }
        }), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emitRenderingErrorState$lambda$0(ThematicsRecapViewModel thematicsRecapViewModel, ThematicState thematicState) {
        thematicsRecapViewModel.renderRecap(thematicState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderSuitabilityError(PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity, Continuation<? super Unit> continuation) {
        MutableStateFlow<ThematicsRecapSuitabilityErrorViewHolderModel> mutableStateFlow = this.mSuitabilityErrorModelStateFlow;
        ViewHolderState viewHolderState = ViewHolderState.READY;
        boolean z = false;
        if (portfolioSuitabilityTypeEntity != null && !portfolioSuitabilityTypeEntity.isSuitable()) {
            z = true;
        }
        Object emit = mutableStateFlow.emit(new ThematicsRecapSuitabilityErrorViewHolderModel(viewHolderState, !z), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0640, code lost:
    
        if (r8.emit(r0, r2) != r3) goto L174;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0025. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ac A[Catch: RaiseCancellationException -> 0x0597, all -> 0x05b2, TryCatch #13 {all -> 0x05b2, blocks: (B:20:0x0421, B:68:0x042d, B:24:0x043e, B:26:0x044a, B:28:0x0450, B:30:0x0459, B:33:0x046e, B:36:0x0476, B:39:0x0509, B:128:0x0295, B:131:0x02a8, B:133:0x02ac, B:134:0x02c6, B:136:0x02ca, B:139:0x02e1, B:148:0x0370, B:151:0x058b, B:152:0x0590, B:153:0x02b8, B:155:0x02bc, B:156:0x0591, B:157:0x0596, B:170:0x0226, B:172:0x0238, B:178:0x05a5, B:179:0x05ac, B:193:0x0211), top: B:192:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ca A[Catch: RaiseCancellationException -> 0x0597, all -> 0x05b2, TRY_LEAVE, TryCatch #13 {all -> 0x05b2, blocks: (B:20:0x0421, B:68:0x042d, B:24:0x043e, B:26:0x044a, B:28:0x0450, B:30:0x0459, B:33:0x046e, B:36:0x0476, B:39:0x0509, B:128:0x0295, B:131:0x02a8, B:133:0x02ac, B:134:0x02c6, B:136:0x02ca, B:139:0x02e1, B:148:0x0370, B:151:0x058b, B:152:0x0590, B:153:0x02b8, B:155:0x02bc, B:156:0x0591, B:157:0x0596, B:170:0x0226, B:172:0x0238, B:178:0x05a5, B:179:0x05ac, B:193:0x0211), top: B:192:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0370 A[Catch: RaiseCancellationException -> 0x0597, all -> 0x05b2, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x05b2, blocks: (B:20:0x0421, B:68:0x042d, B:24:0x043e, B:26:0x044a, B:28:0x0450, B:30:0x0459, B:33:0x046e, B:36:0x0476, B:39:0x0509, B:128:0x0295, B:131:0x02a8, B:133:0x02ac, B:134:0x02c6, B:136:0x02ca, B:139:0x02e1, B:148:0x0370, B:151:0x058b, B:152:0x0590, B:153:0x02b8, B:155:0x02bc, B:156:0x0591, B:157:0x0596, B:170:0x0226, B:172:0x0238, B:178:0x05a5, B:179:0x05ac, B:193:0x0211), top: B:192:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b8 A[Catch: RaiseCancellationException -> 0x0597, all -> 0x05b2, TryCatch #13 {all -> 0x05b2, blocks: (B:20:0x0421, B:68:0x042d, B:24:0x043e, B:26:0x044a, B:28:0x0450, B:30:0x0459, B:33:0x046e, B:36:0x0476, B:39:0x0509, B:128:0x0295, B:131:0x02a8, B:133:0x02ac, B:134:0x02c6, B:136:0x02ca, B:139:0x02e1, B:148:0x0370, B:151:0x058b, B:152:0x0590, B:153:0x02b8, B:155:0x02bc, B:156:0x0591, B:157:0x0596, B:170:0x0226, B:172:0x0238, B:178:0x05a5, B:179:0x05ac, B:193:0x0211), top: B:192:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0238 A[Catch: all -> 0x05b2, RaiseCancellationException -> 0x05b6, TRY_LEAVE, TryCatch #13 {all -> 0x05b2, blocks: (B:20:0x0421, B:68:0x042d, B:24:0x043e, B:26:0x044a, B:28:0x0450, B:30:0x0459, B:33:0x046e, B:36:0x0476, B:39:0x0509, B:128:0x0295, B:131:0x02a8, B:133:0x02ac, B:134:0x02c6, B:136:0x02ca, B:139:0x02e1, B:148:0x0370, B:151:0x058b, B:152:0x0590, B:153:0x02b8, B:155:0x02bc, B:156:0x0591, B:157:0x0596, B:170:0x0226, B:172:0x0238, B:178:0x05a5, B:179:0x05ac, B:193:0x0211), top: B:192:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x042d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03a6 A[Catch: RaiseCancellationException -> 0x0572, all -> 0x057a, TRY_LEAVE, TryCatch #19 {all -> 0x057a, blocks: (B:82:0x038c, B:85:0x039a, B:87:0x03a6, B:91:0x03ce), top: B:81:0x038c }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r0v72, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r13v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r14v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v30, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v4, types: [arrow.core.raise.Raise] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object renderPerformance(PortfolioEntity portfolioEntity, String str, double d, Continuation<? super Unit> continuation) {
        ThematicsRecapViewModel$renderPerformance$1 thematicsRecapViewModel$renderPerformance$1;
        DefaultRaise defaultRaise;
        PortfolioEntity portfolioEntity2;
        String str2;
        double d2;
        boolean z;
        ThematicState thematicState;
        int i;
        PortfolioEntity portfolioEntity3;
        String str3;
        ThematicState thematicState2;
        double d3;
        DefaultRaise defaultRaise2;
        Object user;
        DefaultRaise defaultRaise3;
        PortfolioEntity portfolioEntity4;
        String str4;
        int i2;
        int i3;
        Raise raise;
        Object obj;
        int i4;
        int i5;
        PlatformEntity platform;
        Double monthlyContributions;
        DefaultRaise defaultRaise4;
        double d4;
        int i6;
        int i7;
        double d5;
        Object obj2;
        DefaultRaise defaultRaise5;
        PortfolioAdditionalInformation portfolioAdditionalInformation;
        Option option;
        ThematicState thematicState3;
        Either right;
        PortfolioAdditionalInformation portfolioAdditionalInformation2;
        DefaultRaise defaultRaise6;
        int i8;
        int i9;
        int i10;
        double d6;
        DefaultRaise defaultRaise7;
        double d7;
        Object execute2;
        DefaultRaise defaultRaise8;
        PortfolioAdditionalInformation portfolioAdditionalInformation3;
        double d8;
        int i11;
        int i12;
        DefaultRaise defaultRaise9;
        ThematicState thematicState4;
        String str5;
        PortfolioEntity portfolioEntity5;
        PortfolioEntity portfolioEntity6;
        String str6;
        GetPastPerformanceDataUseCase.Result result;
        ThematicState thematicState5;
        MutableStateFlow<ThematicState> mutableStateFlow;
        ThematicState value;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances;
        DefaultRaise defaultRaise10;
        ThematicState thematicState6;
        Object obj3;
        GetPastPerformanceDataUseCase.Result result2;
        double d9;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances2;
        Either left;
        ThematicsRecapPerformanceViewHolderModel thematicsRecapPerformanceViewHolderModel;
        ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance expectedPerformance;
        int year;
        int i13;
        String str7;
        PortfolioEntity portfolioEntity7;
        ThematicState thematicState7;
        Number expectedValue;
        ThematicsRecapViewModel thematicsRecapViewModel = this;
        try {
            if (continuation instanceof ThematicsRecapViewModel$renderPerformance$1) {
                thematicsRecapViewModel$renderPerformance$1 = (ThematicsRecapViewModel$renderPerformance$1) continuation;
                if ((thematicsRecapViewModel$renderPerformance$1.label & Integer.MIN_VALUE) != 0) {
                    thematicsRecapViewModel$renderPerformance$1.label -= Integer.MIN_VALUE;
                    Object obj4 = thematicsRecapViewModel$renderPerformance$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (thematicsRecapViewModel$renderPerformance$1.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj4);
                            ThematicState value2 = thematicsRecapViewModel.getSharedThematicStateFlow().getValue();
                            if (value2 != null) {
                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow2 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                ThematicsRecapPerformanceViewHolderModel thematicsRecapPerformanceViewHolderModel2 = new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null);
                                portfolioEntity2 = portfolioEntity;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = portfolioEntity2;
                                str2 = str;
                                thematicsRecapViewModel$renderPerformance$1.L$1 = str2;
                                thematicsRecapViewModel$renderPerformance$1.L$2 = value2;
                                d2 = d;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d2;
                                z = false;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = 0;
                                thematicsRecapViewModel$renderPerformance$1.label = 1;
                                if (mutableStateFlow2.emit(thematicsRecapPerformanceViewHolderModel2, thematicsRecapViewModel$renderPerformance$1) != coroutine_suspended) {
                                    thematicState = value2;
                                    i = 0;
                                    defaultRaise = new DefaultRaise(z);
                                    try {
                                        defaultRaise2 = defaultRaise;
                                        UserDataSource userDataSource = thematicsRecapViewModel.userDataSource;
                                        thematicsRecapViewModel$renderPerformance$1.L$0 = portfolioEntity2;
                                        thematicsRecapViewModel$renderPerformance$1.L$1 = str2;
                                        thematicsRecapViewModel$renderPerformance$1.L$2 = thematicState;
                                        thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise;
                                        thematicsRecapViewModel$renderPerformance$1.L$4 = defaultRaise2;
                                        thematicsRecapViewModel$renderPerformance$1.L$5 = defaultRaise2;
                                        thematicsRecapViewModel$renderPerformance$1.D$0 = d2;
                                        thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                        thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                        thematicsRecapViewModel$renderPerformance$1.I$2 = 0;
                                        thematicsRecapViewModel$renderPerformance$1.I$3 = 0;
                                        thematicsRecapViewModel$renderPerformance$1.I$4 = 0;
                                        thematicsRecapViewModel$renderPerformance$1.label = 2;
                                    } catch (RaiseCancellationException e) {
                                        e = e;
                                        ThematicState thematicState8 = thematicState;
                                        portfolioEntity3 = portfolioEntity2;
                                        str3 = str2;
                                        thematicState2 = thematicState8;
                                        d3 = d2;
                                        defaultRaise.complete();
                                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                        if (left instanceof Either.Right) {
                                        }
                                        MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow3 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                        thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                        thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                        thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                        thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                        thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                        thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                        thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                        thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                        thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                        thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                        thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                        thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                        thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                        thematicsRecapViewModel$renderPerformance$1.label = 6;
                                        break;
                                    }
                                    try {
                                        user = userDataSource.getUser(thematicsRecapViewModel$renderPerformance$1);
                                        if (user != coroutine_suspended) {
                                            defaultRaise3 = defaultRaise2;
                                            portfolioEntity4 = portfolioEntity2;
                                            str4 = str2;
                                            d3 = d2;
                                            i2 = 0;
                                            i3 = 0;
                                            raise = defaultRaise3;
                                            thematicState2 = thematicState;
                                            obj = user;
                                            i4 = 0;
                                            i5 = 0;
                                            try {
                                                platform = ((UserEntity) raise.bind((Either) obj)).getPlatform();
                                                monthlyContributions = thematicState2.getMonthlyContributions();
                                            } catch (RaiseCancellationException e2) {
                                                e = e2;
                                                thematicsRecapViewModel = this;
                                            }
                                            if (monthlyContributions != null) {
                                                ThematicState thematicState9 = thematicState2;
                                                try {
                                                    throw new IllegalStateException("Invalid state");
                                                } catch (RaiseCancellationException e3) {
                                                    e = e3;
                                                    thematicsRecapViewModel = this;
                                                    thematicState2 = thematicState9;
                                                    portfolioEntity3 = portfolioEntity4;
                                                    str3 = str4;
                                                    defaultRaise.complete();
                                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                    if (left instanceof Either.Right) {
                                                    }
                                                    MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow32 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                    thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                    thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                    thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                    thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                    thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                    thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                    thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                    thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                    thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                }
                                            } else {
                                                double doubleValue = monthlyContributions.doubleValue();
                                                AdditionalInformationUseCase additionalInformationUseCase = thematicsRecapViewModel.additionalInformationUseCase;
                                                AdditionalInformationUseCase.Input input = new AdditionalInformationUseCase.Input(portfolioEntity4, str4, platform, portfolioEntity4.getMarketValue().doubleValue() + d3, doubleValue);
                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity4);
                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                                                thematicsRecapViewModel$renderPerformance$1.L$2 = thematicState2;
                                                thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise;
                                                thematicsRecapViewModel$renderPerformance$1.L$4 = defaultRaise3;
                                                thematicsRecapViewModel$renderPerformance$1.L$5 = defaultRaise3;
                                                thematicsRecapViewModel$renderPerformance$1.L$6 = SpillingKt.nullOutSpilledVariable(platform);
                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                thematicsRecapViewModel$renderPerformance$1.I$1 = i4;
                                                thematicsRecapViewModel$renderPerformance$1.I$2 = i2;
                                                thematicsRecapViewModel$renderPerformance$1.I$3 = i3;
                                                thematicsRecapViewModel$renderPerformance$1.I$4 = i5;
                                                thematicsRecapViewModel$renderPerformance$1.D$1 = doubleValue;
                                                thematicsRecapViewModel$renderPerformance$1.label = 3;
                                                Object execute22 = additionalInformationUseCase.execute2(input, (Continuation<? super Either<? extends MfErrorEntity, PortfolioAdditionalInformation>>) thematicsRecapViewModel$renderPerformance$1);
                                                if (execute22 != coroutine_suspended) {
                                                    defaultRaise4 = defaultRaise3;
                                                    d4 = d3;
                                                    i6 = i4;
                                                    i7 = i2;
                                                    d5 = doubleValue;
                                                    obj2 = execute22;
                                                    defaultRaise5 = defaultRaise4;
                                                    try {
                                                        portfolioAdditionalInformation = (PortfolioAdditionalInformation) defaultRaise4.bind((Either) obj2);
                                                        option = OptionKt.toOption(thematicState2.getPortfolioModel());
                                                        thematicState3 = thematicState2;
                                                        try {
                                                            if (!(option instanceof None)) {
                                                                right = EitherKt.left(new Either.Left(MfErrorEntity.EmptyError.INSTANCE));
                                                            } else if (option instanceof Some) {
                                                                right = EitherKt.right(((Some) option).getValue());
                                                            } else {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        } catch (RaiseCancellationException e4) {
                                                            e = e4;
                                                        }
                                                    } catch (RaiseCancellationException e5) {
                                                        e = e5;
                                                        thematicsRecapViewModel = this;
                                                    }
                                                    if (!(right instanceof Either.Right)) {
                                                        ModelPortfolioEntity modelPortfolioEntity = (ModelPortfolioEntity) ((Either.Right) right).getValue();
                                                        Either either = right;
                                                        GetPastPerformanceDataUseCase getPastPerformanceDataUseCase = this.getPastPerformanceDataUseCase;
                                                        List<ModelPortfolioEntity.HistoricalPerformance> historicalPerformance = modelPortfolioEntity.getHistoricalPerformance();
                                                        try {
                                                            thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity4);
                                                            thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                                                            thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState3);
                                                            thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise;
                                                            thematicsRecapViewModel$renderPerformance$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise5);
                                                            thematicsRecapViewModel$renderPerformance$1.L$5 = defaultRaise5;
                                                            thematicsRecapViewModel$renderPerformance$1.L$6 = SpillingKt.nullOutSpilledVariable(platform);
                                                            thematicsRecapViewModel$renderPerformance$1.L$7 = portfolioAdditionalInformation;
                                                            thematicsRecapViewModel$renderPerformance$1.L$8 = SpillingKt.nullOutSpilledVariable(either);
                                                            thematicsRecapViewModel$renderPerformance$1.L$9 = SpillingKt.nullOutSpilledVariable(modelPortfolioEntity);
                                                            thematicsRecapViewModel$renderPerformance$1.D$0 = d4;
                                                            thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                            thematicsRecapViewModel$renderPerformance$1.I$1 = i6;
                                                            thematicsRecapViewModel$renderPerformance$1.I$2 = i7;
                                                            thematicsRecapViewModel$renderPerformance$1.I$3 = i3;
                                                            thematicsRecapViewModel$renderPerformance$1.I$4 = i5;
                                                            thematicsRecapViewModel$renderPerformance$1.D$1 = d5;
                                                            thematicsRecapViewModel$renderPerformance$1.I$5 = 0;
                                                            thematicsRecapViewModel$renderPerformance$1.I$6 = 0;
                                                            thematicsRecapViewModel$renderPerformance$1.label = 4;
                                                            execute2 = getPastPerformanceDataUseCase.execute2(historicalPerformance, (Continuation<? super Either<? extends MfErrorEntity, GetPastPerformanceDataUseCase.Result>>) thematicsRecapViewModel$renderPerformance$1);
                                                            coroutine_suspended = coroutine_suspended;
                                                        } catch (RaiseCancellationException e6) {
                                                            e = e6;
                                                            coroutine_suspended = coroutine_suspended;
                                                            thematicsRecapViewModel = this;
                                                            thematicState2 = thematicState3;
                                                            d3 = d4;
                                                            portfolioEntity3 = portfolioEntity4;
                                                            str3 = str4;
                                                            defaultRaise.complete();
                                                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                            if (left instanceof Either.Right) {
                                                            }
                                                            MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow322 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                            thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                            thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                            thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                            thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                            thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                            thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                            thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                            thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                            thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                        }
                                                        if (execute2 != coroutine_suspended) {
                                                            thematicState2 = thematicState3;
                                                            defaultRaise8 = defaultRaise;
                                                            portfolioAdditionalInformation3 = portfolioAdditionalInformation;
                                                            d8 = d4;
                                                            i11 = i6;
                                                            i12 = i7;
                                                            defaultRaise9 = defaultRaise5;
                                                            try {
                                                                right = (Either) execute2;
                                                                DefaultRaise defaultRaise11 = defaultRaise5;
                                                                defaultRaise5 = defaultRaise9;
                                                                i7 = i12;
                                                                int i14 = i3;
                                                                defaultRaise6 = defaultRaise11;
                                                                int i15 = i5;
                                                                i8 = i14;
                                                                double d10 = d8;
                                                                i9 = i15;
                                                                double d11 = d5;
                                                                i10 = i11;
                                                                d6 = d11;
                                                                defaultRaise7 = defaultRaise8;
                                                                portfolioAdditionalInformation2 = portfolioAdditionalInformation3;
                                                                d7 = d10;
                                                                portfolioEntity6 = portfolioEntity4;
                                                                str6 = str4;
                                                                try {
                                                                    try {
                                                                        result = (GetPastPerformanceDataUseCase.Result) defaultRaise5.bind(right);
                                                                        ModelPortfolioEntity.ExpectedPerformances performanceAfter = portfolioAdditionalInformation2.getPerformanceAfter();
                                                                        thematicState5 = thematicState2;
                                                                        try {
                                                                            mutableStateFlow = this.mSharedThematicStateFlow;
                                                                            value = mutableStateFlow.getValue();
                                                                            if (value != null) {
                                                                                expectedPerformances = performanceAfter;
                                                                                defaultRaise10 = defaultRaise6;
                                                                                thematicState6 = ThematicState.copy$default(value, null, null, null, null, null, null, performanceAfter, null, null, null, 959, null);
                                                                            } else {
                                                                                expectedPerformances = performanceAfter;
                                                                                defaultRaise10 = defaultRaise6;
                                                                                thematicState6 = null;
                                                                            }
                                                                            obj3 = coroutine_suspended;
                                                                            try {
                                                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity6);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState5);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise7;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise10);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$5 = SpillingKt.nullOutSpilledVariable(platform);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$6 = SpillingKt.nullOutSpilledVariable(portfolioAdditionalInformation2);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$7 = expectedPerformances;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$8 = result;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d7;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$1 = i10;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$2 = i7;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$3 = i8;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$4 = i9;
                                                                                thematicsRecapViewModel$renderPerformance$1.D$1 = d6;
                                                                                thematicsRecapViewModel$renderPerformance$1.label = 5;
                                                                                coroutine_suspended = obj3;
                                                                            } catch (RaiseCancellationException e7) {
                                                                                e = e7;
                                                                                coroutine_suspended = obj3;
                                                                                thematicsRecapViewModel = this;
                                                                                str3 = str6;
                                                                                thematicState2 = thematicState5;
                                                                                d3 = d7;
                                                                                defaultRaise = defaultRaise7;
                                                                                portfolioEntity3 = portfolioEntity6;
                                                                                defaultRaise.complete();
                                                                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                                                if (left instanceof Either.Right) {
                                                                                }
                                                                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow3222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                                            }
                                                                        } catch (RaiseCancellationException e8) {
                                                                            e = e8;
                                                                        }
                                                                    } catch (RaiseCancellationException e9) {
                                                                        e = e9;
                                                                        thematicsRecapViewModel = this;
                                                                        str3 = str6;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    defaultRaise = defaultRaise7;
                                                                    defaultRaise.complete();
                                                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                                }
                                                            } catch (RaiseCancellationException e10) {
                                                                e = e10;
                                                                thematicsRecapViewModel = this;
                                                                d3 = d8;
                                                                defaultRaise = defaultRaise8;
                                                                portfolioEntity3 = portfolioEntity4;
                                                                str3 = str4;
                                                                defaultRaise.complete();
                                                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                                if (left instanceof Either.Right) {
                                                                }
                                                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow32222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                defaultRaise = defaultRaise8;
                                                                defaultRaise.complete();
                                                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                            }
                                                            if (mutableStateFlow.emit(thematicState6, thematicsRecapViewModel$renderPerformance$1) != coroutine_suspended) {
                                                                str3 = str6;
                                                                thematicState2 = thematicState5;
                                                                result2 = result;
                                                                d9 = d6;
                                                                d3 = d7;
                                                                defaultRaise = defaultRaise7;
                                                                expectedPerformances2 = expectedPerformances;
                                                                portfolioEntity3 = portfolioEntity6;
                                                                try {
                                                                    expectedPerformance = (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) CollectionsKt.lastOrNull((List) expectedPerformances2.getPercentage0025());
                                                                    if (expectedPerformance == null) {
                                                                        try {
                                                                            year = expectedPerformance.getYear();
                                                                        } catch (RaiseCancellationException e11) {
                                                                            e = e11;
                                                                            thematicsRecapViewModel = this;
                                                                            defaultRaise.complete();
                                                                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                                            if (left instanceof Either.Right) {
                                                                            }
                                                                            MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow322222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                                            thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                                            thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                                            thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                                            thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                            thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                                            thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                            thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                                            thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                                        }
                                                                    } else {
                                                                        year = 0;
                                                                    }
                                                                    double d12 = 12.0d * d9 * 10.0d;
                                                                    ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance expectedPerformance2 = (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) CollectionsKt.firstOrNull((List) expectedPerformances2.getMean());
                                                                    double doubleValue2 = d12 + ((expectedPerformance2 != null || (expectedValue = expectedPerformance2.getExpectedValue()) == null) ? 0.0d : expectedValue.doubleValue());
                                                                    ViewHolderState viewHolderState = ViewHolderState.READY;
                                                                    PerformanceInfo performanceInfo = PerformanceMappersKt.toPerformanceInfo(expectedPerformances2, d9);
                                                                    MfS.Companion companion = MfS.INSTANCE;
                                                                    String m17400xd38177c6 = MfSSmithersKey.INSTANCE.m17400xd38177c6();
                                                                    i13 = i;
                                                                    try {
                                                                        MfSParam[] mfSParamArr = new MfSParam[1];
                                                                        str7 = str3;
                                                                        try {
                                                                            mfSParamArr[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, year);
                                                                            String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m17400xd38177c6, mfSParamArr);
                                                                            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17386x75f4d0e4(), new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, year), new MfSParam(MfSParam.Key.Contribution.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, doubleValue2, false, false, (String) null, false, 28, (Object) null)));
                                                                            List<PerformanceHistory> history = result2.getHistory();
                                                                            MfS.Companion companion2 = MfS.INSTANCE;
                                                                            String m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU = MfSSmithersKey.INSTANCE.m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU();
                                                                            MfSParam[] mfSParamArr2 = new MfSParam[2];
                                                                            mfSParamArr2[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, result2.getWorstYearPerformance().getFirst().intValue());
                                                                            portfolioEntity7 = portfolioEntity3;
                                                                            thematicState7 = thematicState2;
                                                                            try {
                                                                                mfSParamArr2[1] = new MfSParam(MfSParam.Key.Performance.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, result2.getWorstYearPerformance().getSecond(), false, 2, null));
                                                                                ThematicsRecapPerformanceViewHolderModel thematicsRecapPerformanceViewHolderModel3 = new ThematicsRecapPerformanceViewHolderModel(viewHolderState, performanceInfo, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, history, companion2.m12700smithersCeaDx_A(m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU, mfSParamArr2));
                                                                                defaultRaise.complete();
                                                                                i = i13;
                                                                                str3 = str7;
                                                                                left = new Either.Right(thematicsRecapPerformanceViewHolderModel3);
                                                                                thematicState2 = thematicState7;
                                                                                portfolioEntity3 = portfolioEntity7;
                                                                                thematicsRecapViewModel = this;
                                                                            } catch (RaiseCancellationException e12) {
                                                                                e = e12;
                                                                                thematicsRecapViewModel = this;
                                                                                i = i13;
                                                                                str3 = str7;
                                                                                thematicState2 = thematicState7;
                                                                                portfolioEntity3 = portfolioEntity7;
                                                                                defaultRaise.complete();
                                                                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                                                if (left instanceof Either.Right) {
                                                                                }
                                                                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow3222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                                            }
                                                                        } catch (RaiseCancellationException e13) {
                                                                            e = e13;
                                                                            thematicsRecapViewModel = this;
                                                                            i = i13;
                                                                            str3 = str7;
                                                                        }
                                                                    } catch (RaiseCancellationException e14) {
                                                                        e = e14;
                                                                        thematicsRecapViewModel = this;
                                                                        i = i13;
                                                                    }
                                                                } catch (RaiseCancellationException e15) {
                                                                    e = e15;
                                                                }
                                                                if (left instanceof Either.Right) {
                                                                    thematicsRecapPerformanceViewHolderModel = (ThematicsRecapPerformanceViewHolderModel) ((Either.Right) left).getValue();
                                                                } else if (left instanceof Either.Left) {
                                                                    ((Either.Left) left).getValue();
                                                                    thematicsRecapPerformanceViewHolderModel = new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.NOT_READY, null, null, null, null, null, 62, null);
                                                                } else {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow32222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                                            }
                                                        }
                                                    } else if (right instanceof Either.Left) {
                                                        thematicState2 = thematicState3;
                                                        portfolioAdditionalInformation2 = portfolioAdditionalInformation;
                                                        int i16 = i3;
                                                        defaultRaise6 = defaultRaise5;
                                                        int i17 = i5;
                                                        i8 = i16;
                                                        i9 = i17;
                                                        double d13 = d5;
                                                        i10 = i6;
                                                        d6 = d13;
                                                        defaultRaise7 = defaultRaise;
                                                        d7 = d4;
                                                        portfolioEntity6 = portfolioEntity4;
                                                        str6 = str4;
                                                        result = (GetPastPerformanceDataUseCase.Result) defaultRaise5.bind(right);
                                                        ModelPortfolioEntity.ExpectedPerformances performanceAfter2 = portfolioAdditionalInformation2.getPerformanceAfter();
                                                        thematicState5 = thematicState2;
                                                        mutableStateFlow = this.mSharedThematicStateFlow;
                                                        value = mutableStateFlow.getValue();
                                                        if (value != null) {
                                                        }
                                                        obj3 = coroutine_suspended;
                                                        thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity6);
                                                        thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                                        thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState5);
                                                        thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise7;
                                                        thematicsRecapViewModel$renderPerformance$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise10);
                                                        thematicsRecapViewModel$renderPerformance$1.L$5 = SpillingKt.nullOutSpilledVariable(platform);
                                                        thematicsRecapViewModel$renderPerformance$1.L$6 = SpillingKt.nullOutSpilledVariable(portfolioAdditionalInformation2);
                                                        thematicsRecapViewModel$renderPerformance$1.L$7 = expectedPerformances;
                                                        thematicsRecapViewModel$renderPerformance$1.L$8 = result;
                                                        thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                                        thematicsRecapViewModel$renderPerformance$1.D$0 = d7;
                                                        thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                                        thematicsRecapViewModel$renderPerformance$1.I$1 = i10;
                                                        thematicsRecapViewModel$renderPerformance$1.I$2 = i7;
                                                        thematicsRecapViewModel$renderPerformance$1.I$3 = i8;
                                                        thematicsRecapViewModel$renderPerformance$1.I$4 = i9;
                                                        thematicsRecapViewModel$renderPerformance$1.D$1 = d6;
                                                        thematicsRecapViewModel$renderPerformance$1.label = 5;
                                                        coroutine_suspended = obj3;
                                                        if (mutableStateFlow.emit(thematicState6, thematicsRecapViewModel$renderPerformance$1) != coroutine_suspended) {
                                                        }
                                                    } else {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        defaultRaise.complete();
                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                    }
                                }
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 1:
                            int i18 = thematicsRecapViewModel$renderPerformance$1.I$0;
                            double d14 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            thematicState = (ThematicState) thematicsRecapViewModel$renderPerformance$1.L$2;
                            str2 = (String) thematicsRecapViewModel$renderPerformance$1.L$1;
                            PortfolioEntity portfolioEntity8 = (PortfolioEntity) thematicsRecapViewModel$renderPerformance$1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            portfolioEntity2 = portfolioEntity8;
                            d2 = d14;
                            i = i18;
                            z = false;
                            defaultRaise = new DefaultRaise(z);
                            defaultRaise2 = defaultRaise;
                            UserDataSource userDataSource2 = thematicsRecapViewModel.userDataSource;
                            thematicsRecapViewModel$renderPerformance$1.L$0 = portfolioEntity2;
                            thematicsRecapViewModel$renderPerformance$1.L$1 = str2;
                            thematicsRecapViewModel$renderPerformance$1.L$2 = thematicState;
                            thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise;
                            thematicsRecapViewModel$renderPerformance$1.L$4 = defaultRaise2;
                            thematicsRecapViewModel$renderPerformance$1.L$5 = defaultRaise2;
                            thematicsRecapViewModel$renderPerformance$1.D$0 = d2;
                            thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                            thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                            thematicsRecapViewModel$renderPerformance$1.I$2 = 0;
                            thematicsRecapViewModel$renderPerformance$1.I$3 = 0;
                            thematicsRecapViewModel$renderPerformance$1.I$4 = 0;
                            thematicsRecapViewModel$renderPerformance$1.label = 2;
                            user = userDataSource2.getUser(thematicsRecapViewModel$renderPerformance$1);
                            if (user != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        case 2:
                            int i19 = thematicsRecapViewModel$renderPerformance$1.I$4;
                            int i20 = thematicsRecapViewModel$renderPerformance$1.I$3;
                            i2 = thematicsRecapViewModel$renderPerformance$1.I$2;
                            i4 = thematicsRecapViewModel$renderPerformance$1.I$1;
                            int i21 = thematicsRecapViewModel$renderPerformance$1.I$0;
                            d3 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            raise = (Raise) thematicsRecapViewModel$renderPerformance$1.L$5;
                            ?? r9 = (Raise) thematicsRecapViewModel$renderPerformance$1.L$4;
                            defaultRaise = (DefaultRaise) thematicsRecapViewModel$renderPerformance$1.L$3;
                            ThematicState thematicState10 = (ThematicState) thematicsRecapViewModel$renderPerformance$1.L$2;
                            String str8 = (String) thematicsRecapViewModel$renderPerformance$1.L$1;
                            PortfolioEntity portfolioEntity9 = (PortfolioEntity) thematicsRecapViewModel$renderPerformance$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                str4 = str8;
                                portfolioEntity4 = portfolioEntity9;
                                defaultRaise3 = r9;
                                i3 = i20;
                                i = i21;
                                thematicState2 = thematicState10;
                                i5 = i19;
                                obj = obj4;
                                platform = ((UserEntity) raise.bind((Either) obj)).getPlatform();
                                monthlyContributions = thematicState2.getMonthlyContributions();
                                if (monthlyContributions != null) {
                                }
                            } catch (RaiseCancellationException e16) {
                                e = e16;
                                i = i21;
                                thematicState2 = thematicState10;
                                str3 = str8;
                                portfolioEntity3 = portfolioEntity9;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow322222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                break;
                            }
                            break;
                        case 3:
                            double d15 = thematicsRecapViewModel$renderPerformance$1.D$1;
                            int i22 = thematicsRecapViewModel$renderPerformance$1.I$4;
                            int i23 = thematicsRecapViewModel$renderPerformance$1.I$3;
                            int i24 = thematicsRecapViewModel$renderPerformance$1.I$2;
                            int i25 = thematicsRecapViewModel$renderPerformance$1.I$1;
                            int i26 = thematicsRecapViewModel$renderPerformance$1.I$0;
                            d3 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            PlatformEntity platformEntity = (PlatformEntity) thematicsRecapViewModel$renderPerformance$1.L$6;
                            ?? r13 = (Raise) thematicsRecapViewModel$renderPerformance$1.L$5;
                            ?? r14 = (Raise) thematicsRecapViewModel$renderPerformance$1.L$4;
                            defaultRaise = (DefaultRaise) thematicsRecapViewModel$renderPerformance$1.L$3;
                            thematicState4 = (ThematicState) thematicsRecapViewModel$renderPerformance$1.L$2;
                            str5 = (String) thematicsRecapViewModel$renderPerformance$1.L$1;
                            portfolioEntity5 = (PortfolioEntity) thematicsRecapViewModel$renderPerformance$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                i3 = i23;
                                d5 = d15;
                                i = i26;
                                i6 = i25;
                                defaultRaise5 = r14;
                                defaultRaise4 = r13;
                                d4 = d3;
                                i7 = i24;
                                obj2 = obj4;
                                thematicState2 = thematicState4;
                                str4 = str5;
                                platform = platformEntity;
                                i5 = i22;
                                portfolioEntity4 = portfolioEntity5;
                                portfolioAdditionalInformation = (PortfolioAdditionalInformation) defaultRaise4.bind((Either) obj2);
                                option = OptionKt.toOption(thematicState2.getPortfolioModel());
                                thematicState3 = thematicState2;
                                if (!(option instanceof None)) {
                                }
                                if (!(right instanceof Either.Right)) {
                                }
                            } catch (RaiseCancellationException e17) {
                                e = e17;
                                i = i26;
                                thematicState2 = thematicState4;
                                str3 = str5;
                                portfolioEntity3 = portfolioEntity5;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow3222222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                break;
                            }
                            break;
                        case 4:
                            int i27 = thematicsRecapViewModel$renderPerformance$1.I$6;
                            int i28 = thematicsRecapViewModel$renderPerformance$1.I$5;
                            double d16 = thematicsRecapViewModel$renderPerformance$1.D$1;
                            int i29 = thematicsRecapViewModel$renderPerformance$1.I$4;
                            int i30 = thematicsRecapViewModel$renderPerformance$1.I$3;
                            int i31 = thematicsRecapViewModel$renderPerformance$1.I$2;
                            int i32 = thematicsRecapViewModel$renderPerformance$1.I$1;
                            int i33 = thematicsRecapViewModel$renderPerformance$1.I$0;
                            double d17 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            PortfolioAdditionalInformation portfolioAdditionalInformation4 = (PortfolioAdditionalInformation) thematicsRecapViewModel$renderPerformance$1.L$7;
                            PlatformEntity platformEntity2 = (PlatformEntity) thematicsRecapViewModel$renderPerformance$1.L$6;
                            ?? r8 = (Raise) thematicsRecapViewModel$renderPerformance$1.L$5;
                            ?? r0 = (Raise) thematicsRecapViewModel$renderPerformance$1.L$4;
                            DefaultRaise defaultRaise12 = (DefaultRaise) thematicsRecapViewModel$renderPerformance$1.L$3;
                            thematicState4 = (ThematicState) thematicsRecapViewModel$renderPerformance$1.L$2;
                            str5 = (String) thematicsRecapViewModel$renderPerformance$1.L$1;
                            portfolioEntity5 = (PortfolioEntity) thematicsRecapViewModel$renderPerformance$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                i5 = i29;
                                d5 = d16;
                                i = i33;
                                i12 = i31;
                                i3 = i30;
                                thematicState2 = thematicState4;
                                str4 = str5;
                                platform = platformEntity2;
                                portfolioAdditionalInformation3 = portfolioAdditionalInformation4;
                                d8 = d17;
                                i11 = i32;
                                defaultRaise9 = r8;
                                execute2 = obj4;
                                defaultRaise8 = defaultRaise12;
                                portfolioEntity4 = portfolioEntity5;
                                defaultRaise5 = r0;
                                right = (Either) execute2;
                                DefaultRaise defaultRaise112 = defaultRaise5;
                                defaultRaise5 = defaultRaise9;
                                i7 = i12;
                                int i142 = i3;
                                defaultRaise6 = defaultRaise112;
                                int i152 = i5;
                                i8 = i142;
                                double d102 = d8;
                                i9 = i152;
                                double d112 = d5;
                                i10 = i11;
                                d6 = d112;
                                defaultRaise7 = defaultRaise8;
                                portfolioAdditionalInformation2 = portfolioAdditionalInformation3;
                                d7 = d102;
                                portfolioEntity6 = portfolioEntity4;
                                str6 = str4;
                                result = (GetPastPerformanceDataUseCase.Result) defaultRaise5.bind(right);
                                ModelPortfolioEntity.ExpectedPerformances performanceAfter22 = portfolioAdditionalInformation2.getPerformanceAfter();
                                thematicState5 = thematicState2;
                                mutableStateFlow = this.mSharedThematicStateFlow;
                                value = mutableStateFlow.getValue();
                                if (value != null) {
                                }
                                obj3 = coroutine_suspended;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity6);
                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState5);
                                thematicsRecapViewModel$renderPerformance$1.L$3 = defaultRaise7;
                                thematicsRecapViewModel$renderPerformance$1.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise10);
                                thematicsRecapViewModel$renderPerformance$1.L$5 = SpillingKt.nullOutSpilledVariable(platform);
                                thematicsRecapViewModel$renderPerformance$1.L$6 = SpillingKt.nullOutSpilledVariable(portfolioAdditionalInformation2);
                                thematicsRecapViewModel$renderPerformance$1.L$7 = expectedPerformances;
                                thematicsRecapViewModel$renderPerformance$1.L$8 = result;
                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d7;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                thematicsRecapViewModel$renderPerformance$1.I$1 = i10;
                                thematicsRecapViewModel$renderPerformance$1.I$2 = i7;
                                thematicsRecapViewModel$renderPerformance$1.I$3 = i8;
                                thematicsRecapViewModel$renderPerformance$1.I$4 = i9;
                                thematicsRecapViewModel$renderPerformance$1.D$1 = d6;
                                thematicsRecapViewModel$renderPerformance$1.label = 5;
                                coroutine_suspended = obj3;
                                if (mutableStateFlow.emit(thematicState6, thematicsRecapViewModel$renderPerformance$1) != coroutine_suspended) {
                                }
                            } catch (RaiseCancellationException e18) {
                                e = e18;
                                i = i33;
                                d3 = d17;
                                defaultRaise = defaultRaise12;
                                thematicState2 = thematicState4;
                                str3 = str5;
                                portfolioEntity3 = portfolioEntity5;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow32222222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                defaultRaise = defaultRaise12;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            return coroutine_suspended;
                        case 5:
                            d9 = thematicsRecapViewModel$renderPerformance$1.D$1;
                            int i34 = thematicsRecapViewModel$renderPerformance$1.I$4;
                            int i35 = thematicsRecapViewModel$renderPerformance$1.I$3;
                            int i36 = thematicsRecapViewModel$renderPerformance$1.I$2;
                            int i37 = thematicsRecapViewModel$renderPerformance$1.I$1;
                            i = thematicsRecapViewModel$renderPerformance$1.I$0;
                            d3 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            result2 = (GetPastPerformanceDataUseCase.Result) thematicsRecapViewModel$renderPerformance$1.L$8;
                            expectedPerformances2 = (ModelPortfolioEntity.ExpectedPerformances) thematicsRecapViewModel$renderPerformance$1.L$7;
                            defaultRaise = (DefaultRaise) thematicsRecapViewModel$renderPerformance$1.L$3;
                            thematicState2 = (ThematicState) thematicsRecapViewModel$renderPerformance$1.L$2;
                            str3 = (String) thematicsRecapViewModel$renderPerformance$1.L$1;
                            portfolioEntity3 = (PortfolioEntity) thematicsRecapViewModel$renderPerformance$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                                expectedPerformance = (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) CollectionsKt.lastOrNull((List) expectedPerformances2.getPercentage0025());
                                if (expectedPerformance == null) {
                                }
                                double d122 = 12.0d * d9 * 10.0d;
                                ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance expectedPerformance22 = (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) CollectionsKt.firstOrNull((List) expectedPerformances2.getMean());
                                if (expectedPerformance22 != null) {
                                    break;
                                }
                                double doubleValue22 = d122 + ((expectedPerformance22 != null || (expectedValue = expectedPerformance22.getExpectedValue()) == null) ? 0.0d : expectedValue.doubleValue());
                                ViewHolderState viewHolderState2 = ViewHolderState.READY;
                                PerformanceInfo performanceInfo2 = PerformanceMappersKt.toPerformanceInfo(expectedPerformances2, d9);
                                MfS.Companion companion3 = MfS.INSTANCE;
                                String m17400xd38177c62 = MfSSmithersKey.INSTANCE.m17400xd38177c6();
                                i13 = i;
                                MfSParam[] mfSParamArr3 = new MfSParam[1];
                                str7 = str3;
                                mfSParamArr3[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, year);
                                String m12700smithersCeaDx_A3 = companion3.m12700smithersCeaDx_A(m17400xd38177c62, mfSParamArr3);
                                String m12700smithersCeaDx_A22 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17386x75f4d0e4(), new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, year), new MfSParam(MfSParam.Key.Contribution.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, doubleValue22, false, false, (String) null, false, 28, (Object) null)));
                                List<PerformanceHistory> history2 = result2.getHistory();
                                MfS.Companion companion22 = MfS.INSTANCE;
                                String m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU2 = MfSSmithersKey.INSTANCE.m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU();
                                MfSParam[] mfSParamArr22 = new MfSParam[2];
                                mfSParamArr22[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, result2.getWorstYearPerformance().getFirst().intValue());
                                portfolioEntity7 = portfolioEntity3;
                                thematicState7 = thematicState2;
                                mfSParamArr22[1] = new MfSParam(MfSParam.Key.Performance.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, result2.getWorstYearPerformance().getSecond(), false, 2, null));
                                ThematicsRecapPerformanceViewHolderModel thematicsRecapPerformanceViewHolderModel32 = new ThematicsRecapPerformanceViewHolderModel(viewHolderState2, performanceInfo2, m12700smithersCeaDx_A3, m12700smithersCeaDx_A22, history2, companion22.m12700smithersCeaDx_A(m17412getThematicsPagePortfolioRecapPerformancePastFooterJxLJQgU2, mfSParamArr22));
                                defaultRaise.complete();
                                i = i13;
                                str3 = str7;
                                left = new Either.Right(thematicsRecapPerformanceViewHolderModel32);
                                thematicState2 = thematicState7;
                                portfolioEntity3 = portfolioEntity7;
                                thematicsRecapViewModel = this;
                            } catch (RaiseCancellationException e19) {
                                e = e19;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                                MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow322222222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                                thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                                thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                                thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                                thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                                thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                                thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                                thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                                thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                                thematicsRecapViewModel$renderPerformance$1.label = 6;
                                break;
                            }
                            if (left instanceof Either.Right) {
                            }
                            MutableStateFlow<ThematicsRecapPerformanceViewHolderModel> mutableStateFlow3222222222222 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                            thematicsRecapViewModel$renderPerformance$1.L$0 = SpillingKt.nullOutSpilledVariable(portfolioEntity3);
                            thematicsRecapViewModel$renderPerformance$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            thematicsRecapViewModel$renderPerformance$1.L$2 = SpillingKt.nullOutSpilledVariable(thematicState2);
                            thematicsRecapViewModel$renderPerformance$1.L$3 = SpillingKt.nullOutSpilledVariable(thematicsRecapPerformanceViewHolderModel);
                            thematicsRecapViewModel$renderPerformance$1.L$4 = null;
                            thematicsRecapViewModel$renderPerformance$1.L$5 = null;
                            thematicsRecapViewModel$renderPerformance$1.L$6 = null;
                            thematicsRecapViewModel$renderPerformance$1.L$7 = null;
                            thematicsRecapViewModel$renderPerformance$1.L$8 = null;
                            thematicsRecapViewModel$renderPerformance$1.L$9 = null;
                            thematicsRecapViewModel$renderPerformance$1.D$0 = d3;
                            thematicsRecapViewModel$renderPerformance$1.I$0 = i;
                            thematicsRecapViewModel$renderPerformance$1.I$1 = 0;
                            thematicsRecapViewModel$renderPerformance$1.label = 6;
                            break;
                        case 6:
                            int i38 = thematicsRecapViewModel$renderPerformance$1.I$1;
                            int i39 = thematicsRecapViewModel$renderPerformance$1.I$0;
                            double d18 = thematicsRecapViewModel$renderPerformance$1.D$0;
                            ResultKt.throwOnFailure(obj4);
                            Unit unit = Unit.INSTANCE;
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (thematicsRecapViewModel$renderPerformance$1.label) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
        thematicsRecapViewModel$renderPerformance$1 = new ThematicsRecapViewModel$renderPerformance$1(thematicsRecapViewModel, continuation);
        Object obj42 = thematicsRecapViewModel$renderPerformance$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        if (r13.emit(r2, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r13.emit(r5, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object renderBreakdownSection(ModelPortfolioEntity modelPortfolioEntity, Continuation<? super Unit> continuation) {
        ThematicsRecapViewModel$renderBreakdownSection$1 thematicsRecapViewModel$renderBreakdownSection$1;
        int i;
        if (continuation instanceof ThematicsRecapViewModel$renderBreakdownSection$1) {
            thematicsRecapViewModel$renderBreakdownSection$1 = (ThematicsRecapViewModel$renderBreakdownSection$1) continuation;
            if ((thematicsRecapViewModel$renderBreakdownSection$1.label & Integer.MIN_VALUE) != 0) {
                thematicsRecapViewModel$renderBreakdownSection$1.label -= Integer.MIN_VALUE;
                Object obj = thematicsRecapViewModel$renderBreakdownSection$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = thematicsRecapViewModel$renderBreakdownSection$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ThematicsRecapAssetBreakdownViewHolderModel thematicsRecapAssetBreakdownViewHolderModel = new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.READY, null, BreakdownMappersKt.toBreakdownItemUI(modelPortfolioEntity.getAssetClasses()), 2, null);
                    MutableStateFlow<ThematicsRecapAssetBreakdownViewHolderModel> mutableStateFlow = this.mAssetBreakdownModelStateFlow;
                    thematicsRecapViewModel$renderBreakdownSection$1.L$0 = modelPortfolioEntity;
                    thematicsRecapViewModel$renderBreakdownSection$1.L$1 = SpillingKt.nullOutSpilledVariable(thematicsRecapAssetBreakdownViewHolderModel);
                    thematicsRecapViewModel$renderBreakdownSection$1.I$0 = 0;
                    thematicsRecapViewModel$renderBreakdownSection$1.label = 1;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    int i2 = thematicsRecapViewModel$renderBreakdownSection$1.I$0;
                    modelPortfolioEntity = (ModelPortfolioEntity) thematicsRecapViewModel$renderBreakdownSection$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> mutableStateFlow2 = this.mComponentsBreakdownModelStateFlow;
                ThematicsRecapComponentsBreakdownViewHolderModel thematicsRecapComponentsBreakdownViewHolderModel = new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.READY, PortfolioComponentsBreakdownView.INSTANCE.uiModelFromComponentEntities(modelPortfolioEntity.getComponents()));
                thematicsRecapViewModel$renderBreakdownSection$1.L$0 = SpillingKt.nullOutSpilledVariable(modelPortfolioEntity);
                thematicsRecapViewModel$renderBreakdownSection$1.L$1 = null;
                thematicsRecapViewModel$renderBreakdownSection$1.label = 2;
            }
        }
        thematicsRecapViewModel$renderBreakdownSection$1 = new ThematicsRecapViewModel$renderBreakdownSection$1(this, continuation);
        Object obj2 = thematicsRecapViewModel$renderBreakdownSection$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = thematicsRecapViewModel$renderBreakdownSection$1.label;
        if (i != 0) {
        }
        MutableStateFlow<ThematicsRecapComponentsBreakdownViewHolderModel> mutableStateFlow22 = this.mComponentsBreakdownModelStateFlow;
        ThematicsRecapComponentsBreakdownViewHolderModel thematicsRecapComponentsBreakdownViewHolderModel2 = new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.READY, PortfolioComponentsBreakdownView.INSTANCE.uiModelFromComponentEntities(modelPortfolioEntity.getComponents()));
        thematicsRecapViewModel$renderBreakdownSection$1.L$0 = SpillingKt.nullOutSpilledVariable(modelPortfolioEntity);
        thematicsRecapViewModel$renderBreakdownSection$1.L$1 = null;
        thematicsRecapViewModel$renderBreakdownSection$1.label = 2;
    }

    public final Job confirmModel() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThematicsRecapViewModel$confirmModel$1(this, null), 3, null);
        return launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitConfirmModelErrorState(MfErrorEntity mfErrorEntity, Continuation<? super Unit> continuation) {
        Object emit = this.mErrorStateFlow.emit(new ErrorState.FailAndRetry(mfErrorEntity, new Function0() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit emitConfirmModelErrorState$lambda$9;
                emitConfirmModelErrorState$lambda$9 = ThematicsRecapViewModel.emitConfirmModelErrorState$lambda$9(ThematicsRecapViewModel.this);
                return emitConfirmModelErrorState$lambda$9;
            }
        }), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emitConfirmModelErrorState$lambda$9(ThematicsRecapViewModel thematicsRecapViewModel) {
        thematicsRecapViewModel.confirmModel();
        return Unit.INSTANCE;
    }

    /* compiled from: ThematicsRecapViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState;", "", "Idle", "Loading", "Success", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Idle;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Loading;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface ConfirmState {

        /* compiled from: ThematicsRecapViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Idle;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Idle implements ConfirmState {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1150262713;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* compiled from: ThematicsRecapViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Loading;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Loading implements ConfirmState {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 899775799;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: ThematicsRecapViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState$Success;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ConfirmState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Success implements ConfirmState {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1304044546;
            }

            public String toString() {
                return "Success";
            }

            private Success() {
            }
        }
    }

    /* compiled from: ThematicsRecapViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState;", "", "Idle", "FailAndRetry", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState$FailAndRetry;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState$Idle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface ErrorState {

        /* compiled from: ThematicsRecapViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState$Idle;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Idle implements ErrorState {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 378788097;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* compiled from: ThematicsRecapViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState$FailAndRetry;", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapViewModel$ErrorState;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "retryCallback", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getRetryCallback", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class FailAndRetry implements ErrorState {
            public static final int $stable = 8;
            private final MfErrorEntity error;
            private final Function0<Unit> retryCallback;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ FailAndRetry copy$default(FailAndRetry failAndRetry, MfErrorEntity mfErrorEntity, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    mfErrorEntity = failAndRetry.error;
                }
                if ((i & 2) != 0) {
                    function0 = failAndRetry.retryCallback;
                }
                return failAndRetry.copy(mfErrorEntity, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final MfErrorEntity getError() {
                return this.error;
            }

            public final Function0<Unit> component2() {
                return this.retryCallback;
            }

            public final FailAndRetry copy(MfErrorEntity error, Function0<Unit> retryCallback) {
                Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
                return new FailAndRetry(error, retryCallback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FailAndRetry)) {
                    return false;
                }
                FailAndRetry failAndRetry = (FailAndRetry) other;
                return Intrinsics.areEqual(this.error, failAndRetry.error) && Intrinsics.areEqual(this.retryCallback, failAndRetry.retryCallback);
            }

            public int hashCode() {
                MfErrorEntity mfErrorEntity = this.error;
                return ((mfErrorEntity == null ? 0 : mfErrorEntity.hashCode()) * 31) + this.retryCallback.hashCode();
            }

            public String toString() {
                return "FailAndRetry(error=" + this.error + ", retryCallback=" + this.retryCallback + ")";
            }

            public FailAndRetry(MfErrorEntity mfErrorEntity, Function0<Unit> retryCallback) {
                Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
                this.error = mfErrorEntity;
                this.retryCallback = retryCallback;
            }

            public /* synthetic */ FailAndRetry(MfErrorEntity mfErrorEntity, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : mfErrorEntity, function0);
            }

            public final MfErrorEntity getError() {
                return this.error;
            }

            public final Function0<Unit> getRetryCallback() {
                return this.retryCallback;
            }
        }
    }
}
