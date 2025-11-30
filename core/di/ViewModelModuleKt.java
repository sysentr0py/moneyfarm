package com.moneyfarm.core.di;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.core.interactors.apppreferences.GetAppPreferencesUseCase;
import com.moneyfarm.core.interactors.apppreferences.UpdateAppPreferencesUseCase;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianAllowAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDeleteUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDenyAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.interactors.portfolio.GetModelPortfolioBreakdownUseCase;
import com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase;
import com.moneyfarm.core.interactors.push.DeletePushDeviceUseCase;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.core.interactors.trading.CanTradeFxInstrumentUseCase;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.core.interactors.trading.GetEtnAppropriatenessUseCase;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.core.interactors.trading.RequireW8BenSubmissionUseCase;
import com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrderUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.core.mappers.CuratedContentMapper;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.strings.SmithersProvider;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.core.utils.FirebaseRemoteConfigUtil;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.mappers.portfolio.PortfolioCompositionMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.mappers.user.PlatformMapper;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.interactor.certificates.GetCertificatePurchaseEligibilityUseCase;
import com.moneyfarm.domain.interactor.certificates.GetCertificatesListUseCase;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCase;
import com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase;
import com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetActiveRecurringTopUpUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetRecurringPlanPaymentsUseCase;
import com.moneyfarm.domain.interactor.trading.CalculateEstimatedQuantityUseCase;
import com.moneyfarm.domain.interactor.trading.ComputeVolatilityReserveUseCase;
import com.moneyfarm.domain.interactor.trading.GetInstrumentFeesUseCase;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.domain.interactor.trading.RecurringOrderNextPurchaseEstimateUseCase;
import com.moneyfarm.domain.interactor.trading.ShouldShowEtnAlertUseCase;
import com.moneyfarm.domain.repository.AllowanceRepository;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.domain.repository.PackagesRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.domain.repository.ReportRepository;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import com.moneyfarm.sections.account.account.AccountViewModel;
import com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import com.moneyfarm.sections.account.documents.DocumentsViewModel;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.invite.InviteViewModel;
import com.moneyfarm.sections.account.manageaccount.ManageAccountViewModel;
import com.moneyfarm.sections.account.pension.PensionInboxViewModel;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.activities.ActivitiesViewModel;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentViewModel;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailViewModel;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import com.moneyfarm.sections.applypromo.ApplyPromoViewModel;
import com.moneyfarm.sections.blog.BlogViewModel;
import com.moneyfarm.sections.certificates.GsProductShareViewModel;
import com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetViewModel;
import com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel;
import com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel;
import com.moneyfarm.sections.certificates.buy.review.ProductReviewViewModel;
import com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModel;
import com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel;
import com.moneyfarm.sections.certificates.sell.quantity.ProductSellViewModel;
import com.moneyfarm.sections.certificates.sell.review.ProductSellReviewViewModel;
import com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.consultant.ConsultantCardViewModel;
import com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment;
import com.moneyfarm.sections.dashboard.DashboardViewModel;
import com.moneyfarm.sections.dashboard.explore.ExploreViewModel;
import com.moneyfarm.sections.dashboard.investments.InvestmentsQuickActionsUseCase;
import com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel;
import com.moneyfarm.sections.discoverisa.DiscoverIsaViewModel;
import com.moneyfarm.sections.disinvestment.DisinvestmentViewModel;
import com.moneyfarm.sections.funding.FundingViewModel;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyFragmentArgs;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyViewModel;
import com.moneyfarm.sections.inbox.InboxViewModel;
import com.moneyfarm.sections.instrument.InstrumentDetailsViewModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel;
import com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer;
import com.moneyfarm.sections.instrument.discovery.SingleCollectionUIFlowProducer;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetViewModel;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModel;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModel;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModel;
import com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.instrument.order.OrderViewModel;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.RecurringOrderResultUIModelMapper;
import com.moneyfarm.sections.instrument.trading.TradingValidationErrorUseCase;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.etnForm.EtnFormViewModel;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailViewModel;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultViewModel;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserDetailViewModel;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderViewModel;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingViewModel;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderViewModel;
import com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetViewModel;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleViewModel;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetViewModel;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesUIModelMapper;
import com.moneyfarm.sections.intro.IntroViewModel;
import com.moneyfarm.sections.investiblecash.InvestibleCashViewModel;
import com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsViewModel;
import com.moneyfarm.sections.login.LoginViewModel;
import com.moneyfarm.sections.mfa.MFAManager;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import com.moneyfarm.sections.mfa.MFAViewModel;
import com.moneyfarm.sections.newproductintro.confirmation.ProductIntroConfirmationViewModel;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroXOCollectionUIFlowProducer;
import com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailViewModel;
import com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentViewModel;
import com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceCostsViewModel;
import com.moneyfarm.sections.newproductintro.name.ProductIntroNameViewModel;
import com.moneyfarm.sections.packages.PackagesViewModel;
import com.moneyfarm.sections.paymentorder.PaymentOrderDetailViewModel;
import com.moneyfarm.sections.pension.PensionViewModel;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import com.moneyfarm.sections.pension.add.signature.SignatureViewModel;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOLoadingViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOPolicyViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOProviderViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptViewModel;
import com.moneyfarm.sections.pinPrompt.PinPromptViewModel;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.PortfolioKeyPillarsUseCase;
import com.moneyfarm.sections.portfolio.PortfolioQuickActionsUseCase;
import com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisViewModel;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferViewModel;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockViewModel;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsViewModel;
import com.moneyfarm.sections.portfolioanalytics.modelportfoliobreakdown.ModelPortfolioBreakdownViewModel;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel;
import com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractIntroViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsIntroViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireConfirmViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire.LifeInsuranceQuestionnaireIntroViewModel;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel;
import com.moneyfarm.sections.productlist.ProductListViewModel;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel;
import com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel;
import com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.recurringOrder.RecurringOrderCancelViewModel;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel;
import com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateViewModel;
import com.moneyfarm.sections.requiredactions.RequiredActionsViewModel;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.sections.signup.SignupViewModel;
import com.moneyfarm.sections.stories.StoriesBottomSheetViewModel;
import com.moneyfarm.sections.suitability.SuitabilityViewModel;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentViewModel;
import com.moneyfarm.sections.thematics.ThemeDetailsViewModel;
import com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel;
import com.moneyfarm.sections.thematics.fragments.confirm.ThematicConfirmViewModel;
import com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountViewModel;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel;
import com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase;
import com.moneyfarm.sections.thematics.fragments.themeSelector.ThemeSelectorViewModel;
import com.moneyfarm.sections.transferin.TransferPortfolioViewModel;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
import com.moneyfarm.sections.transferout.TransferOutMoneyViewModel;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.showcase.WizardShowcaseViewModel;
import com.prof18.rssparser.RssParser;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowCollector;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.dsl.OptionDSLKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* compiled from: ViewModelModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"viewModelModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ViewModelModuleKt {
    public static final Module viewModelModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit viewModelModule$lambda$146;
                viewModelModule$lambda$146 = ViewModelModuleKt.viewModelModule$lambda$146((Module) obj);
                return viewModelModule$lambda$146;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetTransferViewModel viewModelModule$lambda$146$lambda$1(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
        }
        String str = (String) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull2 != null) {
            return new AssetTransferViewModel(str, (String) orNull2);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecurringPlanViewModel viewModelModule$lambda$146$lambda$85(Scope viewModel, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = it.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull != null) {
            return new RecurringPlanViewModel((String) orNull, (TradingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (PaymentRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null), (FindXOProductPortfolioUseCase) viewModel.get(Reflection.getOrCreateKotlinClass(FindXOProductPortfolioUseCase.class), null, null), (GetRecurringPlanPaymentsUseCase) viewModel.get(Reflection.getOrCreateKotlinClass(GetRecurringPlanPaymentsUseCase.class), null, null), (RecurringPlanMapper) viewModel.get(Reflection.getOrCreateKotlinClass(RecurringPlanMapper.class), null, null), (Datamanager) viewModel.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) viewModel.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecurringMoreDetailViewModel viewModelModule$lambda$146$lambda$86(Scope viewModel, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = it.getOrNull(Reflection.getOrCreateKotlinClass(RecurringRoutes.RecurringMoreDetails.class));
        if (orNull != null) {
            return new RecurringMoreDetailViewModel((RecurringRoutes.RecurringMoreDetails) orNull, (TradingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(RecurringRoutes.RecurringMoreDetails.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecurringPlanUpdatePeriodViewmodel viewModelModule$lambda$146$lambda$87(Scope viewModel, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = it.getOrNull(Reflection.getOrCreateKotlinClass(RecurringRoutes.UpdatePeriod.class));
        if (orNull != null) {
            return new RecurringPlanUpdatePeriodViewmodel((RecurringRoutes.UpdatePeriod) orNull, (RecurringOrderFirstExecutionDateUseCase) viewModel.get(Reflection.getOrCreateKotlinClass(RecurringOrderFirstExecutionDateUseCase.class), null, null), (TradingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(RecurringRoutes.UpdatePeriod.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivitiesViewModel viewModelModule$lambda$146$lambda$88(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ActivitiesViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (GetActivitiesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetActivitiesUseCase.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthorizationViewModel viewModelModule$lambda$146$lambda$89(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AuthorizationViewModel((Application) factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PromotionsRepository) factory.get(Reflection.getOrCreateKotlinClass(PromotionsRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (GetAppPreferencesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetAppPreferencesUseCase.class), null, null), (MFAManager) factory.get(Reflection.getOrCreateKotlinClass(MFAManager.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (EnrollmentManager) factory.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null), (PinManager) factory.get(Reflection.getOrCreateKotlinClass(PinManager.class), null, null), (GuardianAllowAuthorizationUseCase) factory.get(Reflection.getOrCreateKotlinClass(GuardianAllowAuthorizationUseCase.class), null, null), (GuardianDenyAuthorizationUseCase) factory.get(Reflection.getOrCreateKotlinClass(GuardianDenyAuthorizationUseCase.class), null, null), (GuardianDeleteUseCase) factory.get(Reflection.getOrCreateKotlinClass(GuardianDeleteUseCase.class), null, null), (GuardianUpdateEnrollUseCase) factory.get(Reflection.getOrCreateKotlinClass(GuardianUpdateEnrollUseCase.class), null, null), (DeletePushDeviceUseCase) factory.get(Reflection.getOrCreateKotlinClass(DeletePushDeviceUseCase.class), null, null), (Auth0ErrorMapper) factory.get(Reflection.getOrCreateKotlinClass(Auth0ErrorMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BillingViewModel viewModelModule$lambda$146$lambda$90(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BillingViewModel((PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BlogViewModel viewModelModule$lambda$146$lambda$91(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BlogViewModel((RssParser) factory.get(Reflection.getOrCreateKotlinClass(RssParser.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreatePensionLandingViewModel viewModelModule$lambda$146$lambda$92(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new CreatePensionLandingViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PensionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DashboardViewModel viewModelModule$lambda$146$lambda$93(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DashboardViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (RssParser) factory.get(Reflection.getOrCreateKotlinClass(RssParser.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (PlatformMapper) factory.get(Reflection.getOrCreateKotlinClass(PlatformMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DocumentsViewModel viewModelModule$lambda$146$lambda$94(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DocumentsViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserRepository) factory.get(Reflection.getOrCreateKotlinClass(UserRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntroViewModel viewModelModule$lambda$146$lambda$95(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new IntroViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (FirebaseRemoteConfigUtil) factory.get(Reflection.getOrCreateKotlinClass(FirebaseRemoteConfigUtil.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InviteViewModel viewModelModule$lambda$146$lambda$96(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InviteViewModel((PromotionsRepository) factory.get(Reflection.getOrCreateKotlinClass(PromotionsRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JisaThirdPartyContributionsViewModel viewModelModule$lambda$146$lambda$97(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new JisaThirdPartyContributionsViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ManageAccountViewModel viewModelModule$lambda$146$lambda$98(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ManageAccountViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MFAMethodsViewModel viewModelModule$lambda$146$lambda$99(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MFAMethodsViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MFAViewModel viewModelModule$lambda$146$lambda$100(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MFAViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PinManager) factory.get(Reflection.getOrCreateKotlinClass(PinManager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentOrderDetailViewModel viewModelModule$lambda$146$lambda$101(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PaymentOrderDetailViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PinPromptViewModel viewModelModule$lambda$146$lambda$102(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PinPromptViewModel((AuthorizationViewModel) factory.get(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (BiometricUtils) factory.get(Reflection.getOrCreateKotlinClass(BiometricUtils.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SettingsViewModel viewModelModule$lambda$146$lambda$105(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SettingsViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (EnrollmentManager) factory.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null), (PinManager) factory.get(Reflection.getOrCreateKotlinClass(PinManager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (GuardianEnrollUseCase) factory.get(Reflection.getOrCreateKotlinClass(GuardianEnrollUseCase.class), null, null), (Auth0ErrorMapper) factory.get(Reflection.getOrCreateKotlinClass(Auth0ErrorMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SignatureViewModel viewModelModule$lambda$146$lambda$106(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SignatureViewModel((UserSignatureRepository) factory.get(Reflection.getOrCreateKotlinClass(UserSignatureRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SignupViewModel viewModelModule$lambda$146$lambda$107(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SignupViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (AuthorizationViewModel) factory.get(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (FeatureProviders) factory.get(Reflection.getOrCreateKotlinClass(FeatureProviders.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SippTransferInViewModel viewModelModule$lambda$146$lambda$108(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SippTransferInViewModel((SippRepository) factory.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (DownloadFileUseCase) factory.get(Reflection.getOrCreateKotlinClass(DownloadFileUseCase.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoriesBottomSheetViewModel viewModelModule$lambda$146$lambda$109(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new StoriesBottomSheetViewModel((AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SuitabilityAssessmentViewModel viewModelModule$lambda$146$lambda$110(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SuitabilityAssessmentViewModel((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThematicAmountViewModel viewModelModule$lambda$146$lambda$111(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ThematicAmountViewModel((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThematicConfirmViewModel viewModelModule$lambda$146$lambda$112(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ThematicConfirmViewModel((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThemeDetailsViewModel viewModelModule$lambda$146$lambda$113(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ThemeDetailsViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransferPortfolioViewModel viewModelModule$lambda$146$lambda$114(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TransferPortfolioViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuidedJourneyViewModel viewModelModule$lambda$146$lambda$116(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
        }
        NavigationFlow navigationFlow = (NavigationFlow) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(GuidedJourneyFragmentArgs.class));
        if (orNull2 != null) {
            AssetManager assets = ((Context) factory.get(Reflection.getOrCreateKotlinClass(Context.class), null, null)).getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            return new GuidedJourneyViewModel(navigationFlow, (GuidedJourneyFragmentArgs) orNull2, assets, (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(GuidedJourneyFragmentArgs.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginViewModel viewModelModule$lambda$146$lambda$117(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(String.class));
        if (orNull != null) {
            return new LoginViewModel((String) orNull, (AuthorizationViewModel) factory.get(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (FeatureProviders) factory.get(Reflection.getOrCreateKotlinClass(FeatureProviders.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(String.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderHistoryViewModel viewModelModule$lambda$146$lambda$118(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        TradingOrdersListUseCase tradingOrdersListUseCase = (TradingOrdersListUseCase) factory.get(Reflection.getOrCreateKotlinClass(TradingOrdersListUseCase.class), null, null);
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull != null) {
            return new OrderHistoryViewModel(tradingOrdersListUseCase, (NavigationFlow) orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioAnalyticsViewModel viewModelModule$lambda$146$lambda$120(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(Set.class));
        if (orNull != null) {
            return new PortfolioAnalyticsViewModel((Set) orNull, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Set.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioInsightViewModel viewModelModule$lambda$146$lambda$121(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(Set.class));
        if (orNull != null) {
            return new PortfolioInsightViewModel((Set) orNull, (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (PortfolioRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Set.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductOrderExecutionViewModel viewModelModule$lambda$146$lambda$124(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
        }
        Bundle bundle = (Bundle) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull2 != null) {
            return new ProductOrderExecutionViewModel(bundle, (NavigationFlow) orNull2, (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (GetComplexProductMetaDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThematicsFlowViewModel viewModelModule$lambda$146$lambda$129(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull != null) {
            return new ThematicsFlowViewModel((NavigationFlow) orNull, null, 2, null);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransferOutMoneyViewModel viewModelModule$lambda$146$lambda$130(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        PortfolioRepository portfolioRepository = (PortfolioRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, null);
        UserDataSource userDataSource = (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull != null) {
            return new TransferOutMoneyViewModel(portfolioRepository, userDataSource, (NavigationFlow) orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VMPhoneAppointment viewModelModule$lambda$146$lambda$131(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull != null) {
            return new VMPhoneAppointment((Bundle) orNull, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (AppointmentRepository) factory.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WizardShowcaseViewModel viewModelModule$lambda$146$lambda$133(Scope factory, final ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        return new WizardShowcaseViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (WizardManager) factory.get(Reflection.getOrCreateKotlinClass(WizardManager.class), null, new Function0() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModelModule$lambda$146$lambda$133$lambda$132;
                viewModelModule$lambda$146$lambda$133$lambda$132 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$133$lambda$132(ParametersHolder.this);
                return viewModelModule$lambda$146$lambda$133$lambda$132;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XOAllAssetsFiltersSheetViewModel viewModelModule$lambda$146$lambda$139(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new XOAllAssetsFiltersSheetViewModel((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XOAllAssetsPageViewModel viewModelModule$lambda$146$lambda$140(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new XOAllAssetsPageViewModelImpl((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XOCollectionGroupPageViewModel viewModelModule$lambda$146$lambda$141(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new XOCollectionGroupPageViewModelImpl((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XODiscoveryHomePageViewModel viewModelModule$lambda$146$lambda$142(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new XODiscoveryHomePageViewModelImpl((Application) factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (SingleCollectionUIFlowProducer) factory.get(Reflection.getOrCreateKotlinClass(SingleCollectionUIFlowProducer.class), null, null), (CuratedCollectionsUIFlowProducer) factory.get(Reflection.getOrCreateKotlinClass(CuratedCollectionsUIFlowProducer.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XODiscoveryParentViewModel viewModelModule$lambda$146$lambda$143(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(XODiscoveryRootArgs.class));
        if (orNull != null) {
            return new XODiscoveryParentViewModelImpl((XODiscoveryRootArgs) orNull, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (FindXOProductPortfolioUseCase) factory.get(Reflection.getOrCreateKotlinClass(FindXOProductPortfolioUseCase.class), null, null), (AssetTypeRecurringPlanSupportUseCase) factory.get(Reflection.getOrCreateKotlinClass(AssetTypeRecurringPlanSupportUseCase.class), null, null), (PromoFreeFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(XODiscoveryRootArgs.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XOSearchPageViewModel viewModelModule$lambda$146$lambda$144(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new XOSearchPageViewModelImpl((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioUnlockViewModel viewModelModule$lambda$146$lambda$103(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioUnlockViewModel((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountViewModel viewModelModule$lambda$146$lambda$115(Scope factory, ParametersHolder param) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(param, "param");
        UserDataSource userDataSource = (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
        Object orNull = param.getOrNull(Reflection.getOrCreateKotlinClass(AccountViewModel.InteroperabilityDelegate.class));
        if (orNull != null) {
            return new AccountViewModel(userDataSource, (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (AccountViewModel.InteroperabilityDelegate) orNull, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(AccountViewModel.InteroperabilityDelegate.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderViewModel viewModelModule$lambda$146$lambda$119(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        UserDataSource userDataSource = (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
        TradingRepository tradingRepository = (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
        TradingOrderUseCase tradingOrderUseCase = (TradingOrderUseCase) factory.get(Reflection.getOrCreateKotlinClass(TradingOrderUseCase.class), null, null);
        PreferencesManager preferencesManager = (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null);
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull != null) {
            return new OrderViewModel(userDataSource, tradingRepository, tradingOrderUseCase, preferencesManager, (InstrumentDetailsUseCase) factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailsUseCase.class), null, null), (PromoFreeFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null), (PromoFreeCashbackMapper) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, null), (NavigationFlow) orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductReportViewModel viewModelModule$lambda$146$lambda$125(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
        }
        NavigationFlow navigationFlow = (NavigationFlow) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull2 != null) {
            return new ProductReportViewModel((Bundle) orNull2, (Application) factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null), navigationFlow, (ReportRepository) factory.get(Reflection.getOrCreateKotlinClass(ReportRepository.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductSellAboutViewModel viewModelModule$lambda$146$lambda$126(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
        }
        NavigationFlow navigationFlow = (NavigationFlow) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull2 != null) {
            return new ProductSellAboutViewModel((Bundle) orNull2, navigationFlow);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductSellReviewViewModel viewModelModule$lambda$146$lambda$127(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
        }
        NavigationFlow navigationFlow = (NavigationFlow) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull2 != null) {
            return new ProductSellReviewViewModel((Bundle) orNull2, navigationFlow, (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (GetComplexProductMetaDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductSellViewModel viewModelModule$lambda$146$lambda$128(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        if (orNull == null) {
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(NavigationFlow.class)) + '\'');
        }
        NavigationFlow navigationFlow = (NavigationFlow) orNull;
        Object orNull2 = params.getOrNull(Reflection.getOrCreateKotlinClass(Bundle.class));
        if (orNull2 != null) {
            return new ProductSellViewModel((Bundle) orNull2, navigationFlow, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (GetComplexProductMetaDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Bundle.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModelModule$lambda$146$lambda$133$lambda$132(ParametersHolder parametersHolder) {
        Object orNull = parametersHolder.getOrNull(Reflection.getOrCreateKotlinClass(Object.class));
        if (orNull != null) {
            return ParametersHolderKt.parametersOf(orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Object.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddPensionViewModel viewModelModule$lambda$146$lambda$134(Scope factory, ParametersHolder parametersHolder) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parametersHolder, "<destruct>");
        SavedStateHandle savedStateHandle = (SavedStateHandle) parametersHolder.elementAt(0, Reflection.getOrCreateKotlinClass(SavedStateHandle.class));
        PensionRepository pensionRepository = (PensionRepository) factory.get(Reflection.getOrCreateKotlinClass(PensionRepository.class), null, null);
        UserDataSource userDataSource = (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
        Trackers trackers = (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
        return new AddPensionViewModel(savedStateHandle, pensionRepository, (UserSignatureRepository) factory.get(Reflection.getOrCreateKotlinClass(UserSignatureRepository.class), null, null), userDataSource, (PensionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, null), trackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FundingDetailsViewModel viewModelModule$lambda$146$lambda$135(Scope factory, ParametersHolder parametersHolder) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parametersHolder, "<destruct>");
        return new FundingDetailsViewModel((SavedStateHandle) parametersHolder.elementAt(0, Reflection.getOrCreateKotlinClass(SavedStateHandle.class)), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null), (SippRepository) factory.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (PensionRepository) factory.get(Reflection.getOrCreateKotlinClass(PensionRepository.class), null, null), (DownloadFileUseCase) factory.get(Reflection.getOrCreateKotlinClass(DownloadFileUseCase.class), null, null), (PensionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, null), (TransferIsaRepository) factory.get(Reflection.getOrCreateKotlinClass(TransferIsaRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PensionInboxViewModel viewModelModule$lambda$146$lambda$136(Scope factory, ParametersHolder parametersHolder) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parametersHolder, "<destruct>");
        return new PensionInboxViewModel((SavedStateHandle) parametersHolder.elementAt(0, Reflection.getOrCreateKotlinClass(SavedStateHandle.class)), (PensionInboxRepository) factory.get(Reflection.getOrCreateKotlinClass(PensionInboxRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PensionViewModel viewModelModule$lambda$146$lambda$137(Scope factory, ParametersHolder parametersHolder) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parametersHolder, "<destruct>");
        return new PensionViewModel((SavedStateHandle) parametersHolder.elementAt(0, Reflection.getOrCreateKotlinClass(SavedStateHandle.class)), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final PortfolioDetailViewModel viewModelModule$lambda$146$lambda$138(final Scope factory, ParametersHolder parametersHolder) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parametersHolder, "<destruct>");
        String str = (String) parametersHolder.elementAt(0, Reflection.getOrCreateKotlinClass(String.class));
        PaymentEntity.Status status = (PaymentEntity.Status) parametersHolder.elementAt(1, Reflection.getOrCreateKotlinClass(PaymentEntity.Status.class));
        NavigationFlow navigationFlow = (NavigationFlow) parametersHolder.elementAt(2, Reflection.getOrCreateKotlinClass(NavigationFlow.class));
        final Qualifier qualifier = null;
        Application application = (Application) factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null);
        Datamanager datamanager = (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
        UserDataSource userDataSource = (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
        PreferencesManager preferencesManager = (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null);
        AllowanceRepository allowanceRepository = (AllowanceRepository) factory.get(Reflection.getOrCreateKotlinClass(AllowanceRepository.class), null, null);
        PortfolioRecommendationRepository portfolioRecommendationRepository = (PortfolioRecommendationRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null);
        GetModelPortfolioBreakdownUseCase getModelPortfolioBreakdownUseCase = (GetModelPortfolioBreakdownUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetModelPortfolioBreakdownUseCase.class), null, null);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<TradingRepository>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$lambda$138$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v1, types: [com.moneyfarm.domain.repository.TradingRepository, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final TradingRepository invoke() {
                return Scope.this.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), qualifier, objArr);
            }
        });
        UpdateAppPreferencesUseCase updateAppPreferencesUseCase = (UpdateAppPreferencesUseCase) factory.get(Reflection.getOrCreateKotlinClass(UpdateAppPreferencesUseCase.class), null, null);
        TradingOrdersListUseCase tradingOrdersListUseCase = (TradingOrdersListUseCase) factory.get(Reflection.getOrCreateKotlinClass(TradingOrdersListUseCase.class), null, null);
        PortfolioQuickActionsUseCase portfolioQuickActionsUseCase = (PortfolioQuickActionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PortfolioQuickActionsUseCase.class), null, null);
        PortfolioKeyPillarsUseCase portfolioKeyPillarsUseCase = (PortfolioKeyPillarsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PortfolioKeyPillarsUseCase.class), null, null);
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        return new PortfolioDetailViewModel(application, datamanager, userDataSource, preferencesManager, allowanceRepository, portfolioRecommendationRepository, getModelPortfolioBreakdownUseCase, lazy, updateAppPreferencesUseCase, tradingOrdersListUseCase, portfolioQuickActionsUseCase, portfolioKeyPillarsUseCase, LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<CuratedCollectionsUIFlowProducer>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$lambda$138$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v1, types: [com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CuratedCollectionsUIFlowProducer invoke() {
                return Scope.this.get(Reflection.getOrCreateKotlinClass(CuratedCollectionsUIFlowProducer.class), objArr2, objArr3);
            }
        }), (InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null), (PortfolioCompositionMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioCompositionMapper.class), null, null), (ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null), str, status, (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), navigationFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentTradingViewModel viewModelModule$lambda$146$lambda$145(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InstrumentTradingViewModel((Bundle) factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null), (TradingInstrumentBaseConfigUseCase) factory.get(Reflection.getOrCreateKotlinClass(TradingInstrumentBaseConfigUseCase.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (TradingRulesUIModelMapper) factory.get(Reflection.getOrCreateKotlinClass(TradingRulesUIModelMapper.class), null, null), (RecurringOrderResultUIModelMapper) factory.get(Reflection.getOrCreateKotlinClass(RecurringOrderResultUIModelMapper.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (TradingValidationErrorUseCase) factory.get(Reflection.getOrCreateKotlinClass(TradingValidationErrorUseCase.class), null, null), (CalculateEstimatedQuantityUseCase) factory.get(Reflection.getOrCreateKotlinClass(CalculateEstimatedQuantityUseCase.class), null, null), (RecurringOrderFirstExecutionDateUseCase) factory.get(Reflection.getOrCreateKotlinClass(RecurringOrderFirstExecutionDateUseCase.class), null, null), (AssetTypeRecurringPlanSupportUseCase) factory.get(Reflection.getOrCreateKotlinClass(AssetTypeRecurringPlanSupportUseCase.class), null, null), (PromoFreeFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null), (PromoFreeCashbackMapper) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, null), (GetInstrumentFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetInstrumentFeesUseCase.class), null, null), (ComputeVolatilityReserveUseCase) factory.get(Reflection.getOrCreateKotlinClass(ComputeVolatilityReserveUseCase.class), null, null), (RequireW8BenSubmissionUseCase) factory.get(Reflection.getOrCreateKotlinClass(RequireW8BenSubmissionUseCase.class), null, null), (ShouldShowEtnAlertUseCase) factory.get(Reflection.getOrCreateKotlinClass(ShouldShowEtnAlertUseCase.class), null, null), (InstrumentTradingRulesRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentTradingRulesRepository.class), null, null), (NavigationFlow) factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewModelModule$lambda$146(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2<Scope, ParametersHolder, AdviceCentreViewModel> function2 = new Function2<Scope, ParametersHolder, AdviceCentreViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final AdviceCentreViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new AdviceCentreViewModel((PreferencesManager) obj, (UserDataSource) obj2, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AdviceCentreViewModel.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory), null);
        Function2<Scope, ParametersHolder, AiAnalysisViewModel> function22 = new Function2<Scope, ParametersHolder, AiAnalysisViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final AiAnalysisViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AiAnalysisViewModel((PortfolioRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AiAnalysisViewModel.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory2), null);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AssetTransferViewModel viewModelModule$lambda$146$lambda$1;
                viewModelModule$lambda$146$lambda$1 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$1;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AssetTransferViewModel.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2<Scope, ParametersHolder, ApplyPromoViewModel> function24 = new Function2<Scope, ParametersHolder, ApplyPromoViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final ApplyPromoViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new ApplyPromoViewModel((Bundle) obj, (PromotionsRepository) factory.get(Reflection.getOrCreateKotlinClass(PromotionsRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ApplyPromoViewModel.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory4), null);
        Function2<Scope, ParametersHolder, ConsultantCardViewModel> function25 = new Function2<Scope, ParametersHolder, ConsultantCardViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$4
            @Override // kotlin.jvm.functions.Function2
            public final ConsultantCardViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ConsultantCardViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ConsultantCardViewModel.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory5), null);
        Function2<Scope, ParametersHolder, ContactUsViewModel> function26 = new Function2<Scope, ParametersHolder, ContactUsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$5
            @Override // kotlin.jvm.functions.Function2
            public final ContactUsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(AppointmentRepository.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(SalesForceMessagingManager.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(Boolean.class), null, null);
                return new ContactUsViewModel((UserDataSource) obj, (AppointmentRepository) obj2, (SalesForceMessagingManager) obj3, (Trackers) obj4, ((Boolean) obj5).booleanValue(), (ContactUsViewModel.Holder) factory.get(Reflection.getOrCreateKotlinClass(ContactUsViewModel.Holder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ContactUsViewModel.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory6), null);
        Function2<Scope, ParametersHolder, CorporateActionDetailsMainViewModel> function27 = new Function2<Scope, ParametersHolder, CorporateActionDetailsMainViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$6
            @Override // kotlin.jvm.functions.Function2
            public final CorporateActionDetailsMainViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null);
                return new CorporateActionDetailsMainViewModel((SavedStateHandle) obj, (InstrumentRepository) obj2, (DownloadFileUseCase) factory.get(Reflection.getOrCreateKotlinClass(DownloadFileUseCase.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CorporateActionDetailsMainViewModel.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory7), null);
        Function2<Scope, ParametersHolder, CorporateActionElectOptionViewModel> function28 = new Function2<Scope, ParametersHolder, CorporateActionElectOptionViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$7
            @Override // kotlin.jvm.functions.Function2
            public final CorporateActionElectOptionViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CorporateActionElectOptionViewModel((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (InstrumentRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CorporateActionElectOptionViewModel.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory8), null);
        Function2<Scope, ParametersHolder, CuratedCollectionsUIFlowProducer> function29 = new Function2<Scope, ParametersHolder, CuratedCollectionsUIFlowProducer>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$8
            @Override // kotlin.jvm.functions.Function2
            public final CuratedCollectionsUIFlowProducer invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CuratedCollectionsUIFlowProducer();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CuratedCollectionsUIFlowProducer.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory9), null);
        Function2<Scope, ParametersHolder, DiscoverIsaViewModel> function210 = new Function2<Scope, ParametersHolder, DiscoverIsaViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$9
            @Override // kotlin.jvm.functions.Function2
            public final DiscoverIsaViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new DiscoverIsaViewModel();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DiscoverIsaViewModel.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory10), null);
        Function2<Scope, ParametersHolder, DisinvestmentViewModel> function211 = new Function2<Scope, ParametersHolder, DisinvestmentViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$10
            @Override // kotlin.jvm.functions.Function2
            public final DisinvestmentViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                return new DisinvestmentViewModel((SavedStateHandle) obj, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DisinvestmentViewModel.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory11), null);
        Function2<Scope, ParametersHolder, ExploreViewModel> function212 = new Function2<Scope, ParametersHolder, ExploreViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$11
            @Override // kotlin.jvm.functions.Function2
            public final ExploreViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                return new ExploreViewModel((UserDataSource) obj, (Trackers) obj2, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (ThematicThresholdUseCase) factory.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ExploreViewModel.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory12), null);
        Function2<Scope, ParametersHolder, EtnFormViewModel> function213 = new Function2<Scope, ParametersHolder, EtnFormViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$12
            @Override // kotlin.jvm.functions.Function2
            public final EtnFormViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new EtnFormViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(EtnFormViewModel.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory13), null);
        Function2<Scope, ParametersHolder, FundingViewModel> function214 = new Function2<Scope, ParametersHolder, FundingViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$13
            @Override // kotlin.jvm.functions.Function2
            public final FundingViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new FundingViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FundingViewModel.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory14), null);
        Function2<Scope, ParametersHolder, GetAdviceAndExecutionProductFaqListUseCase> function215 = new Function2<Scope, ParametersHolder, GetAdviceAndExecutionProductFaqListUseCase>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$14
            @Override // kotlin.jvm.functions.Function2
            public final GetAdviceAndExecutionProductFaqListUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetAdviceAndExecutionProductFaqListUseCase((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetAdviceAndExecutionProductFaqListUseCase.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory15), null);
        Function2<Scope, ParametersHolder, GsProductShareViewModel> function216 = new Function2<Scope, ParametersHolder, GsProductShareViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$15
            @Override // kotlin.jvm.functions.Function2
            public final GsProductShareViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GsProductShareViewModel();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GsProductShareViewModel.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory16), null);
        Function2<Scope, ParametersHolder, InboxViewModel> function217 = new Function2<Scope, ParametersHolder, InboxViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$16
            @Override // kotlin.jvm.functions.Function2
            public final InboxViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InboxViewModel();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InboxViewModel.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory17), null);
        Function2<Scope, ParametersHolder, InstrumentDetailExpireOrderViewModel> function218 = new Function2<Scope, ParametersHolder, InstrumentDetailExpireOrderViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$17
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentDetailExpireOrderViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentDetailExpireOrderViewModel((InstrumentDetailExpireOrderFragmentArgs) factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailExpireOrderFragmentArgs.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailExpireOrderViewModel.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory18), null);
        Function2<Scope, ParametersHolder, InstrumentDetailLimitOrderViewModel> function219 = new Function2<Scope, ParametersHolder, InstrumentDetailLimitOrderViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$18
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentDetailLimitOrderViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentDetailLimitOrderViewModel((InstrumentDetailLimitOrderFragmentArgs) factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailLimitOrderFragmentArgs.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailLimitOrderViewModel.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory19), null);
        Function2<Scope, ParametersHolder, InstrumentDetailsViewModel> function220 = new Function2<Scope, ParametersHolder, InstrumentDetailsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$19
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentDetailsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailsPageArgs.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailsUseCase.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj7 = factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null);
                Object obj8 = factory.get(Reflection.getOrCreateKotlinClass(FindXOProductPortfolioUseCase.class), null, null);
                Object obj9 = factory.get(Reflection.getOrCreateKotlinClass(AssetTypeRecurringPlanSupportUseCase.class), null, null);
                Object obj10 = factory.get(Reflection.getOrCreateKotlinClass(GetFxRateUseCase.class), null, null);
                Object obj11 = factory.get(Reflection.getOrCreateKotlinClass(CanTradeFxInstrumentUseCase.class), null, null);
                Object obj12 = factory.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null);
                Object obj13 = factory.get(Reflection.getOrCreateKotlinClass(GeneratePotentialOfPacChartUseCase.class), null, null);
                Object obj14 = factory.get(Reflection.getOrCreateKotlinClass(ShouldShowEtnAlertUseCase.class), null, null);
                return new InstrumentDetailsViewModel((InstrumentDetailsPageArgs) obj, (InstrumentRepository) obj2, (PreferencesManager) obj3, (InstrumentDetailsUseCase) obj4, (Trackers) obj5, (UserDataSource) obj6, (GetComplexProductMetaDataUseCase) obj7, (FindXOProductPortfolioUseCase) obj8, (AssetTypeRecurringPlanSupportUseCase) obj9, (GetFxRateUseCase) obj10, (CanTradeFxInstrumentUseCase) obj11, (PromoFreeFeesUseCase) obj12, (GeneratePotentialOfPacChartUseCase) obj13, (ShouldShowEtnAlertUseCase) obj14, (GetEtnAppropriatenessUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetEtnAppropriatenessUseCase.class), null, null), (PromoFreeCashbackMapper) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailsViewModel.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory20), null);
        Function2<Scope, ParametersHolder, InstrumentDetailReviewOrderViewModel> function221 = new Function2<Scope, ParametersHolder, InstrumentDetailReviewOrderViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$20
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentDetailReviewOrderViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentDetailReviewOrderViewModel((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailReviewOrderViewModel.class), null, function221, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory21);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory21), null);
        Function2<Scope, ParametersHolder, InvestibleCashViewModel> function222 = new Function2<Scope, ParametersHolder, InvestibleCashViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$21
            @Override // kotlin.jvm.functions.Function2
            public final InvestibleCashViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                return new InvestibleCashViewModel((Trackers) obj, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestibleCashViewModel.class), null, function222, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory22);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory22), null);
        Function2<Scope, ParametersHolder, InvestmentsQuickActionsUseCase> function223 = new Function2<Scope, ParametersHolder, InvestmentsQuickActionsUseCase>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$22
            @Override // kotlin.jvm.functions.Function2
            public final InvestmentsQuickActionsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InvestmentsQuickActionsUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentsQuickActionsUseCase.class), null, function223, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory23);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory23), null);
        Function2<Scope, ParametersHolder, InvestmentsViewModel> function224 = new Function2<Scope, ParametersHolder, InvestmentsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$23
            @Override // kotlin.jvm.functions.Function2
            public final InvestmentsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(CuratedContentMapper.class), null, null);
                Object obj7 = factory.get(Reflection.getOrCreateKotlinClass(GetAppPreferencesUseCase.class), null, null);
                Object obj8 = factory.get(Reflection.getOrCreateKotlinClass(GetActivitiesUseCase.class), null, null);
                Object obj9 = factory.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, null);
                Object obj10 = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null);
                Object obj11 = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceApplicationBreadcrumbsUseCase.class), null, null);
                Object obj12 = factory.get(Reflection.getOrCreateKotlinClass(InvestmentsQuickActionsUseCase.class), null, null);
                return new InvestmentsViewModel((UserDataSource) obj, (PreferencesManager) obj2, (Datamanager) obj3, (Trackers) obj4, (PaymentRepository) obj5, (CuratedContentMapper) obj6, (GetAppPreferencesUseCase) obj7, (GetActivitiesUseCase) obj8, (ThematicThresholdUseCase) obj9, (LifeInsuranceRepository) obj10, (LifeInsuranceApplicationBreadcrumbsUseCase) obj11, (InvestmentsQuickActionsUseCase) obj12, (PerformanceTracer) factory.get(Reflection.getOrCreateKotlinClass(PerformanceTracer.class), null, null), (RequiredActionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(RequiredActionsUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentsViewModel.class), null, function224, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory24);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory24), null);
        Function2<Scope, ParametersHolder, LifeInsuranceAddFundsIntroViewModel> function225 = new Function2<Scope, ParametersHolder, LifeInsuranceAddFundsIntroViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$24
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceAddFundsIntroViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceAddFundsIntroViewModel((String) factory.get(Reflection.getOrCreateKotlinClass(String.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceAddFundsIntroViewModel.class), null, function225, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory25);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory25), null);
        Function2<Scope, ParametersHolder, LifeInsuranceAddFundsViewModel> function226 = new Function2<Scope, ParametersHolder, LifeInsuranceAddFundsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$25
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceAddFundsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new LifeInsuranceAddFundsViewModel((Bundle) obj, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceAddFundsViewModel.class), null, function226, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory26);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory26), null);
        Function2<Scope, ParametersHolder, LifeInsuranceBranchDetailViewModel> function227 = new Function2<Scope, ParametersHolder, LifeInsuranceBranchDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$26
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceBranchDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new LifeInsuranceBranchDetailViewModel((AppRouter) obj, (NavigationFlow) obj2, (UserDataSource) obj3, (GetStaticFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceBranchDetailViewModel.class), null, function227, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory27);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory27), null);
        Function2<Scope, ParametersHolder, LifeInsuranceConsentViewModel> function228 = new Function2<Scope, ParametersHolder, LifeInsuranceConsentViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$27
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceConsentViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new LifeInsuranceConsentViewModel((Bundle) obj, (AppRouter) obj2, (NavigationFlow) obj3, (UserDataSource) obj4, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceConsentViewModel.class), null, function228, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory28);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory28), null);
        Function2<Scope, ParametersHolder, LifeInsuranceContractConfirmViewModel> function229 = new Function2<Scope, ParametersHolder, LifeInsuranceContractConfirmViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$28
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceContractConfirmViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new LifeInsuranceContractConfirmViewModel((Bundle) obj, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceContractConfirmViewModel.class), null, function229, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory29);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory29), null);
        Function2<Scope, ParametersHolder, LifeInsuranceContractConsentViewModel> function230 = new Function2<Scope, ParametersHolder, LifeInsuranceContractConsentViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$29
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceContractConsentViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(DownloadFileUseCase.class), null, null);
                return new LifeInsuranceContractConsentViewModel((Bundle) obj, (LifeInsuranceRepository) obj2, (DownloadFileUseCase) obj3, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceContractConsentViewModel.class), null, function230, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory30);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory30), null);
        Function2<Scope, ParametersHolder, LifeInsuranceContractIntroViewModel> function231 = new Function2<Scope, ParametersHolder, LifeInsuranceContractIntroViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$30
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceContractIntroViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null);
                return new LifeInsuranceContractIntroViewModel((LifeInsuranceRepository) obj, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceContractIntroViewModel.class), null, function231, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory31);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory31), null);
        Function2<Scope, ParametersHolder, LifeInsuranceCostsViewModel> function232 = new Function2<Scope, ParametersHolder, LifeInsuranceCostsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$31
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceCostsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceCostsViewModel((GetStaticFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceCostsViewModel.class), null, function232, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory32);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory32), null);
        Function2<Scope, ParametersHolder, LifeInsurancePortfolioApplicationViewModel> function233 = new Function2<Scope, ParametersHolder, LifeInsurancePortfolioApplicationViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$32
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsurancePortfolioApplicationViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new LifeInsurancePortfolioApplicationViewModel((Bundle) obj, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsurancePortfolioApplicationViewModel.class), null, function233, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory33);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory33), null);
        Function2<Scope, ParametersHolder, LifeInsurancePortfolioPreviewViewModel> function234 = new Function2<Scope, ParametersHolder, LifeInsurancePortfolioPreviewViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$33
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsurancePortfolioPreviewViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(Application.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                return new LifeInsurancePortfolioPreviewViewModel((Bundle) obj, (Application) obj2, (Datamanager) obj3, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsurancePortfolioPreviewViewModel.class), null, function234, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory34);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory34), null);
        Function2<Scope, ParametersHolder, LifeInsuranceQuestionnaireConfirmViewModel> function235 = new Function2<Scope, ParametersHolder, LifeInsuranceQuestionnaireConfirmViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$34
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceQuestionnaireConfirmViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new LifeInsuranceQuestionnaireConfirmViewModel((Bundle) obj, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceQuestionnaireConfirmViewModel.class), null, function235, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory35);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory35), null);
        Function2<Scope, ParametersHolder, LifeInsuranceQuestionnaireIntroViewModel> function236 = new Function2<Scope, ParametersHolder, LifeInsuranceQuestionnaireIntroViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$35
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceQuestionnaireIntroViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceQuestionnaireIntroViewModel((String) factory.get(Reflection.getOrCreateKotlinClass(String.class), null, null), (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceQuestionnaireIntroViewModel.class), null, function236, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory36);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory36), null);
        Function2<Scope, ParametersHolder, LifeInsuranceSignBrokerageMandateViewModel> function237 = new Function2<Scope, ParametersHolder, LifeInsuranceSignBrokerageMandateViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$36
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceSignBrokerageMandateViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null);
                return new LifeInsuranceSignBrokerageMandateViewModel((Datamanager) obj, (LifeInsuranceRepository) obj2, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceSignBrokerageMandateViewModel.class), null, function237, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory37);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory37), null);
        Function2<Scope, ParametersHolder, ProductIntroConfirmationViewModel> function238 = new Function2<Scope, ParametersHolder, ProductIntroConfirmationViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$37
            @Override // kotlin.jvm.functions.Function2
            public final ProductIntroConfirmationViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null);
                return new ProductIntroConfirmationViewModel((Bundle) obj, (AppRouter) obj2, (NavigationFlow) obj3, (UserDataSource) obj4, (Trackers) obj5, (LifeInsuranceRepository) obj6, (LifeInsuranceApplicationBreadcrumbsUseCase) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceApplicationBreadcrumbsUseCase.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductIntroConfirmationViewModel.class), null, function238, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory38);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory38), null);
        Function2<Scope, ParametersHolder, ProductIntroDetailViewModel> function239 = new Function2<Scope, ParametersHolder, ProductIntroDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$38
            @Override // kotlin.jvm.functions.Function2
            public final ProductIntroDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(GetCustomManagementFeesUseCase.class), null, null);
                Object obj7 = factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null);
                return new ProductIntroDetailViewModel((AppRouter) obj, (NavigationFlow) obj2, (UserDataSource) obj3, (Trackers) obj4, (Datamanager) obj5, (GetCustomManagementFeesUseCase) obj6, (GetStaticFeesUseCase) obj7, (LifeInsuranceRepository) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, null), (ProductIntroXOCollectionUIFlowProducer) factory.get(Reflection.getOrCreateKotlinClass(ProductIntroXOCollectionUIFlowProducer.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductIntroDetailViewModel.class), null, function239, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory39);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory39), null);
        Function2<Scope, ParametersHolder, ProductIntroNameViewModel> function240 = new Function2<Scope, ParametersHolder, ProductIntroNameViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$39
            @Override // kotlin.jvm.functions.Function2
            public final ProductIntroNameViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                return new ProductIntroNameViewModel((Bundle) obj, (AppRouter) obj2, (NavigationFlow) obj3, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductIntroNameViewModel.class), null, function240, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory40);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory40), null);
        Function2<Scope, ParametersHolder, NotificationsPermissionPromptViewModel> function241 = new Function2<Scope, ParametersHolder, NotificationsPermissionPromptViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$40
            @Override // kotlin.jvm.functions.Function2
            public final NotificationsPermissionPromptViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new NotificationsPermissionPromptViewModel((AuthorizationViewModel) factory.get(Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory41 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(NotificationsPermissionPromptViewModel.class), null, function241, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory41);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory41), null);
        Function2<Scope, ParametersHolder, PackagesViewModel> function242 = new Function2<Scope, ParametersHolder, PackagesViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$41
            @Override // kotlin.jvm.functions.Function2
            public final PackagesViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PackagesViewModel((PackagesRepository) factory.get(Reflection.getOrCreateKotlinClass(PackagesRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory42 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PackagesViewModel.class), null, function242, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory42);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory42), null);
        Function2<Scope, ParametersHolder, PortfolioApplicationDetailViewModel> function243 = new Function2<Scope, ParametersHolder, PortfolioApplicationDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$42
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioApplicationDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PortfolioApplicationDetailViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Bundle) factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory43 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioApplicationDetailViewModel.class), null, function243, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory43);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory43), null);
        Function2<Scope, ParametersHolder, PortfolioKeyPillarsUseCase> function244 = new Function2<Scope, ParametersHolder, PortfolioKeyPillarsUseCase>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$43
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioKeyPillarsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PortfolioKeyPillarsUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory44 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioKeyPillarsUseCase.class), null, function244, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory44);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory44), null);
        Function2<Scope, ParametersHolder, PortfolioQuickActionsUseCase> function245 = new Function2<Scope, ParametersHolder, PortfolioQuickActionsUseCase>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$44
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioQuickActionsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PortfolioQuickActionsUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory45 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioQuickActionsUseCase.class), null, function245, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory45);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory45), null);
        Function2<Scope, ParametersHolder, PortfolioSelectorViewModel> function246 = new Function2<Scope, ParametersHolder, PortfolioSelectorViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$45
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioSelectorViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(AdditionalInformationUseCase.class), null, null);
                return new PortfolioSelectorViewModel((UserDataSource) obj, (PortfolioRecommendationRepository) obj2, (AdditionalInformationUseCase) obj3, (MonthlyContributionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(MonthlyContributionsUseCase.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory46 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioSelectorViewModel.class), null, function246, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory46);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory46), null);
        Function2<Scope, ParametersHolder, PotentialOfPacViewModel> function247 = new Function2<Scope, ParametersHolder, PotentialOfPacViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$46
            @Override // kotlin.jvm.functions.Function2
            public final PotentialOfPacViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.PotentialOfPacScreen.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new PotentialOfPacViewModel((InstrumentDetailRoute.PotentialOfPacScreen) obj, (UserDataSource) obj2, (InstrumentDetailsUseCase) factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailsUseCase.class), null, null), (GeneratePotentialOfPacChartUseCase) factory.get(Reflection.getOrCreateKotlinClass(GeneratePotentialOfPacChartUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory47 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PotentialOfPacViewModel.class), null, function247, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory47);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory47), null);
        Function2<Scope, ParametersHolder, ProductDetailViewModel> function248 = new Function2<Scope, ParametersHolder, ProductDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$47
            @Override // kotlin.jvm.functions.Function2
            public final ProductDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(GetCertificatePurchaseEligibilityUseCase.class), null, null);
                return new ProductDetailViewModel((Bundle) obj, (NavigationFlow) obj2, (GetCertificatePurchaseEligibilityUseCase) obj3, (GetAdviceAndExecutionProductFaqListUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetAdviceAndExecutionProductFaqListUseCase.class), null, null), (GetComplexProductMetaDataUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory48 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductDetailViewModel.class), null, function248, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory48);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory48), null);
        Function2<Scope, ParametersHolder, com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel> function249 = new Function2<Scope, ParametersHolder, com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$48
            @Override // kotlin.jvm.functions.Function2
            public final com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                return new com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel((UserDataSource) obj, (Trackers) obj2, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null), (ThematicThresholdUseCase) factory.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory49 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(com.moneyfarm.sections.productintro.detail.ProductIntroDetailViewModel.class), null, function249, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory49);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory49), null);
        Function2<Scope, ParametersHolder, ProductIntroXOCollectionUIFlowProducer> function250 = new Function2<Scope, ParametersHolder, ProductIntroXOCollectionUIFlowProducer>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$49
            @Override // kotlin.jvm.functions.Function2
            public final ProductIntroXOCollectionUIFlowProducer invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
                return new ProductIntroXOCollectionUIFlowProducer((TradingRepository) obj, (SingleCollectionUIFlowProducer) factory.get(Reflection.getOrCreateKotlinClass(SingleCollectionUIFlowProducer.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory50 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductIntroXOCollectionUIFlowProducer.class), null, function250, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory50);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory50), null);
        Function2<Scope, ParametersHolder, ProductListViewModel> function251 = new Function2<Scope, ParametersHolder, ProductListViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$50
            @Override // kotlin.jvm.functions.Function2
            public final ProductListViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ProductListViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory51 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductListViewModel.class), null, function251, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory51);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory51), null);
        Function2<Scope, ParametersHolder, ProductPurchaseCashBreakdownSheetViewModel> function252 = new Function2<Scope, ParametersHolder, ProductPurchaseCashBreakdownSheetViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$51
            @Override // kotlin.jvm.functions.Function2
            public final ProductPurchaseCashBreakdownSheetViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ProductPurchaseCashBreakdownSheetViewModel((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory52 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductPurchaseCashBreakdownSheetViewModel.class), null, function252, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory52);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory52), null);
        Function2<Scope, ParametersHolder, ProductReviewViewModel> function253 = new Function2<Scope, ParametersHolder, ProductReviewViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$52
            @Override // kotlin.jvm.functions.Function2
            public final ProductReviewViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null);
                return new ProductReviewViewModel((SavedStateHandle) obj, (GetComplexProductMetaDataUseCase) obj2, (NavigationFlow) factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory53 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductReviewViewModel.class), null, function253, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory53);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory53), null);
        Function2<Scope, ParametersHolder, ProductSelectionViewModel> function254 = new Function2<Scope, ParametersHolder, ProductSelectionViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$53
            @Override // kotlin.jvm.functions.Function2
            public final ProductSelectionViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(GetCertificatesListUseCase.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null);
                return new ProductSelectionViewModel((Bundle) obj, (NavigationFlow) obj2, (GetCertificatesListUseCase) obj3, (GetComplexProductMetaDataUseCase) obj4, (GetAdviceAndExecutionProductFaqListUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetAdviceAndExecutionProductFaqListUseCase.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory54 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductSelectionViewModel.class), null, function254, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory54);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory54), null);
        Function2<Scope, ParametersHolder, RecommendationReviewViewModel> function255 = new Function2<Scope, ParametersHolder, RecommendationReviewViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$54
            @Override // kotlin.jvm.functions.Function2
            public final RecommendationReviewViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(GetRecommendationReviewStateUseCase.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(GetPortfolioModelUseCase.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(PortfolioSuitabilityReportPdfUseCase.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null);
                Object obj7 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new RecommendationReviewViewModel((NavigationFlow) obj, (GetRecommendationReviewStateUseCase) obj2, (GetPortfolioModelUseCase) obj3, (PortfolioSuitabilityReportPdfUseCase) obj4, (ThematicThresholdUseCase) obj5, (PortfolioRecommendationRepository) obj6, (UserDataSource) obj7, (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory55 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecommendationReviewViewModel.class), null, function255, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory55);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory55), null);
        Function2<Scope, ParametersHolder, RequiredActionsViewModel> function256 = new Function2<Scope, ParametersHolder, RequiredActionsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$55
            @Override // kotlin.jvm.functions.Function2
            public final RequiredActionsViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RequiredActionsViewModel((RequiredActionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(RequiredActionsUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory56 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RequiredActionsViewModel.class), null, function256, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory56);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory56), null);
        Function2<Scope, ParametersHolder, SingleCollectionUIFlowProducer> function257 = new Function2<Scope, ParametersHolder, SingleCollectionUIFlowProducer>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$56
            @Override // kotlin.jvm.functions.Function2
            public final SingleCollectionUIFlowProducer invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
                return new SingleCollectionUIFlowProducer((TradingRepository) obj, (PromoFreeFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null), (PromoFreeCashbackMapper) factory.get(Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory57 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SingleCollectionUIFlowProducer.class), null, function257, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory57);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory57), null);
        Function2<Scope, ParametersHolder, SippV2IntroViewModel> function258 = new Function2<Scope, ParametersHolder, SippV2IntroViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$57
            @Override // kotlin.jvm.functions.Function2
            public final SippV2IntroViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(SmithersProvider.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new SippV2IntroViewModel((SmithersProvider) obj, (Trackers) obj2, (UserDataSource) obj3, (GetStaticFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, null), (FlowCollector) factory.get(Reflection.getOrCreateKotlinClass(FlowCollector.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory58 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SippV2IntroViewModel.class), null, function258, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory58);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory58), null);
        Function2<Scope, ParametersHolder, SuitabilityViewModel> function259 = new Function2<Scope, ParametersHolder, SuitabilityViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$58
            @Override // kotlin.jvm.functions.Function2
            public final SuitabilityViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new SuitabilityViewModel((Bundle) factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null), (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory59 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SuitabilityViewModel.class), null, function259, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory59);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory59), null);
        Function2<Scope, ParametersHolder, ThematicsRecapViewModel> function260 = new Function2<Scope, ParametersHolder, ThematicsRecapViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$59
            @Override // kotlin.jvm.functions.Function2
            public final ThematicsRecapViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(AdditionalInformationUseCase.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(GetPastPerformanceDataUseCase.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(MonthlyContributionsUseCase.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(PortfolioSuitabilityReportPdfUseCase.class), null, null);
                return new ThematicsRecapViewModel((PortfolioRecommendationRepository) obj, (AdditionalInformationUseCase) obj2, (GetPastPerformanceDataUseCase) obj3, (MonthlyContributionsUseCase) obj4, (PortfolioSuitabilityReportPdfUseCase) obj5, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory60 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThematicsRecapViewModel.class), null, function260, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory60);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory60), null);
        Function2<Scope, ParametersHolder, ThemeSelectorViewModel> function261 = new Function2<Scope, ParametersHolder, ThemeSelectorViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$60
            @Override // kotlin.jvm.functions.Function2
            public final ThemeSelectorViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null);
                return new ThemeSelectorViewModel((Datamanager) obj, (PortfolioRecommendationRepository) obj2, (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), (ThematicThresholdUseCase) factory.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory61 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThemeSelectorViewModel.class), null, function261, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory61);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory61), null);
        Function2<Scope, ParametersHolder, TOSafeguardViewModel> function262 = new Function2<Scope, ParametersHolder, TOSafeguardViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final TOSafeguardViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                return new TOSafeguardViewModel((SavedStateHandle) obj, (SippRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory62 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOSafeguardViewModel.class), null, function262, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory62);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory62), null);
        Function2<Scope, ParametersHolder, TOLoadingViewModel> function263 = new Function2<Scope, ParametersHolder, TOLoadingViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final TOLoadingViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOLoadingViewModel((SippRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory63 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOLoadingViewModel.class), null, function263, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory63);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory63), null);
        Function2<Scope, ParametersHolder, TOPolicyViewModel> function264 = new Function2<Scope, ParametersHolder, TOPolicyViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final TOPolicyViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOPolicyViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory64 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOPolicyViewModel.class), null, function264, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory64);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory64), null);
        Function2<Scope, ParametersHolder, TOProviderViewModel> function265 = new Function2<Scope, ParametersHolder, TOProviderViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$4
            @Override // kotlin.jvm.functions.Function2
            public final TOProviderViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOProviderViewModel((TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory65 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOProviderViewModel.class), null, function265, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory65);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory65), null);
        Function2<Scope, ParametersHolder, TOReviewViewModel> function266 = new Function2<Scope, ParametersHolder, TOReviewViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$5
            @Override // kotlin.jvm.functions.Function2
            public final TOReviewViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOReviewViewModel((SippRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory66 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOReviewViewModel.class), null, function266, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory66);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory66), null);
        Function2<Scope, ParametersHolder, TOSearchProviderViewModel> function267 = new Function2<Scope, ParametersHolder, TOSearchProviderViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$6
            @Override // kotlin.jvm.functions.Function2
            public final TOSearchProviderViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOSearchProviderViewModel((TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null), (SippRepository) viewModel.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory67 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOSearchProviderViewModel.class), null, function267, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory67);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory67), null);
        Function2<Scope, ParametersHolder, TOValueViewModel> function268 = new Function2<Scope, ParametersHolder, TOValueViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$7
            @Override // kotlin.jvm.functions.Function2
            public final TOValueViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TOValueViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TransferOnlyStateHolder) viewModel.get(Reflection.getOrCreateKotlinClass(TransferOnlyStateHolder.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory68 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TOValueViewModel.class), null, function268, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory68);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory68), null);
        Function2<Scope, ParametersHolder, TradingRulesUIModelMapper> function269 = new Function2<Scope, ParametersHolder, TradingRulesUIModelMapper>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$61
            @Override // kotlin.jvm.functions.Function2
            public final TradingRulesUIModelMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TradingRulesUIModelMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory69 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingRulesUIModelMapper.class), null, function269, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory69);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory69), null);
        Function2<Scope, ParametersHolder, TransferIsaViewModel> function270 = new Function2<Scope, ParametersHolder, TransferIsaViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$62
            @Override // kotlin.jvm.functions.Function2
            public final TransferIsaViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(TransferIsaRepository.class), null, null);
                return new TransferIsaViewModel((SavedStateHandle) obj, (UserDataSource) obj2, (Datamanager) obj3, (TransferIsaRepository) obj4, (UserSignatureRepository) factory.get(Reflection.getOrCreateKotlinClass(UserSignatureRepository.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory70 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransferIsaViewModel.class), null, function270, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory70);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory70), null);
        Function2<Scope, ParametersHolder, XODiscoveryPickerSheetViewModel> function271 = new Function2<Scope, ParametersHolder, XODiscoveryPickerSheetViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$63
            @Override // kotlin.jvm.functions.Function2
            public final XODiscoveryPickerSheetViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new XODiscoveryPickerSheetViewModel((PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory71 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XODiscoveryPickerSheetViewModel.class), null, function271, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory71);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory71), null);
        Function2<Scope, ParametersHolder, TradingValidationErrorUseCase> function272 = new Function2<Scope, ParametersHolder, TradingValidationErrorUseCase>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$64
            @Override // kotlin.jvm.functions.Function2
            public final TradingValidationErrorUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TradingValidationErrorUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory72 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingValidationErrorUseCase.class), null, function272, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory72);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory72), null);
        Function2<Scope, ParametersHolder, InstrumentTradingOrderTypePickerSheetViewModel> function273 = new Function2<Scope, ParametersHolder, InstrumentTradingOrderTypePickerSheetViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$65
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentTradingOrderTypePickerSheetViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentTradingOrderTypePickerSheetViewModel((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory73 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentTradingOrderTypePickerSheetViewModel.class), null, function273, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory73);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory73), null);
        Function2<Scope, ParametersHolder, InstrumentTradingRecurringScheduleViewModel> function274 = new Function2<Scope, ParametersHolder, InstrumentTradingRecurringScheduleViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$66
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentTradingRecurringScheduleViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentTradingRecurringScheduleViewModel((RecurringOrderFirstExecutionDateUseCase) factory.get(Reflection.getOrCreateKotlinClass(RecurringOrderFirstExecutionDateUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory74 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentTradingRecurringScheduleViewModel.class), null, function274, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory74);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory74), null);
        Function2<Scope, ParametersHolder, InstrumentDetailTradingPollingViewModel> function275 = new Function2<Scope, ParametersHolder, InstrumentDetailTradingPollingViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$67
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentDetailTradingPollingViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentDetailTradingPollingViewModel((SavedStateHandle) factory.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory75 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailTradingPollingViewModel.class), null, function275, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory75);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory75), null);
        Function2<Scope, ParametersHolder, RecurringOrderDetailsViewModel> function276 = new Function2<Scope, ParametersHolder, RecurringOrderDetailsViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$8
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderDetailsViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null);
                Object obj2 = viewModel.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
                Object obj3 = viewModel.get(Reflection.getOrCreateKotlinClass(RecurringOrderNextPurchaseEstimateUseCase.class), null, null);
                Object obj4 = viewModel.get(Reflection.getOrCreateKotlinClass(TradingInstrumentBaseConfigUseCase.class), null, null);
                return new RecurringOrderDetailsViewModel((SavedStateHandle) obj, (TradingRepository) obj2, (RecurringOrderNextPurchaseEstimateUseCase) obj3, (TradingInstrumentBaseConfigUseCase) obj4, (PromoFreeFeesUseCase) viewModel.get(Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, null), (PromoFreeCashbackMapper) viewModel.get(Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory76 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderDetailsViewModel.class), null, function276, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory76);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory76), null);
        Function2<Scope, ParametersHolder, RecurringOrderNextPurchaseEstimateViewModel> function277 = new Function2<Scope, ParametersHolder, RecurringOrderNextPurchaseEstimateViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$9
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderNextPurchaseEstimateViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RecurringOrderNextPurchaseEstimateViewModel((Either) viewModel.get(Reflection.getOrCreateKotlinClass(Either.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory77 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderNextPurchaseEstimateViewModel.class), null, function277, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory77);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory77), null);
        Function2<Scope, ParametersHolder, RecurringOrderCancelViewModel> function278 = new Function2<Scope, ParametersHolder, RecurringOrderCancelViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$10
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderCancelViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RecurringOrderCancelViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null), (TradingRepository) viewModel.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory78 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderCancelViewModel.class), null, function278, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory78);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory78), null);
        Function2<Scope, ParametersHolder, RecurringOrderResultUIModelMapper> function279 = new Function2<Scope, ParametersHolder, RecurringOrderResultUIModelMapper>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$68
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderResultUIModelMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(CombinePaymentOrdersWithBankAccountsUseCase.class), null, null);
                return new RecurringOrderResultUIModelMapper((TradingRepository) obj, (CombinePaymentOrdersWithBankAccountsUseCase) obj2, (GetActiveRecurringTopUpUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetActiveRecurringTopUpUseCase.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory79 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderResultUIModelMapper.class), null, function279, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory79);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory79), null);
        Function2<Scope, ParametersHolder, ForeignTaxFormUserDetailViewModel> function280 = new Function2<Scope, ParametersHolder, ForeignTaxFormUserDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$69
            @Override // kotlin.jvm.functions.Function2
            public final ForeignTaxFormUserDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ForeignTaxFormUserDetailViewModel((ForeignTaxFormRepository) factory.get(Reflection.getOrCreateKotlinClass(ForeignTaxFormRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory80 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ForeignTaxFormUserDetailViewModel.class), null, function280, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory80);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory80), null);
        Function2<Scope, ParametersHolder, FormDetailViewModel> function281 = new Function2<Scope, ParametersHolder, FormDetailViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$70
            @Override // kotlin.jvm.functions.Function2
            public final FormDetailViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new FormDetailViewModel((ForeignTaxFormRepository) factory.get(Reflection.getOrCreateKotlinClass(ForeignTaxFormRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory81 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FormDetailViewModel.class), null, function281, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory81);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory81), null);
        Function2<Scope, ParametersHolder, FormResultViewModel> function282 = new Function2<Scope, ParametersHolder, FormResultViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$71
            @Override // kotlin.jvm.functions.Function2
            public final FormResultViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new FormResultViewModel();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory82 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FormResultViewModel.class), null, function282, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory82);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory82), null);
        Function2<Scope, ParametersHolder, InstrumentTradingUpdateRecurringPaymentSheetViewModel> function283 = new Function2<Scope, ParametersHolder, InstrumentTradingUpdateRecurringPaymentSheetViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$11
            @Override // kotlin.jvm.functions.Function2
            public final InstrumentTradingUpdateRecurringPaymentSheetViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InstrumentTradingUpdateRecurringPaymentSheetViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory83 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentTradingUpdateRecurringPaymentSheetViewModel.class), null, function283, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory83);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory83), null);
        Function2<Scope, ParametersHolder, UpdateRecurringPaymentOrderMainViewModel> function284 = new Function2<Scope, ParametersHolder, UpdateRecurringPaymentOrderMainViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$12
            @Override // kotlin.jvm.functions.Function2
            public final UpdateRecurringPaymentOrderMainViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = viewModel.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new UpdateRecurringPaymentOrderMainViewModel((Bundle) obj, (Datamanager) viewModel.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PaymentRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory84 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderMainViewModel.class), null, function284, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory84);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory84), null);
        Function2<Scope, ParametersHolder, SetupRecurringPaymentViewModel> function285 = new Function2<Scope, ParametersHolder, SetupRecurringPaymentViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$13
            @Override // kotlin.jvm.functions.Function2
            public final SetupRecurringPaymentViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = viewModel.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                return new SetupRecurringPaymentViewModel((Bundle) obj, (PaymentRepository) viewModel.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null), (UserDataSource) viewModel.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory85 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SetupRecurringPaymentViewModel.class), null, function285, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory85);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory85), null);
        Function2<Scope, ParametersHolder, AdvancedFiltersViewModel> function286 = new Function2<Scope, ParametersHolder, AdvancedFiltersViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$14
            @Override // kotlin.jvm.functions.Function2
            public final AdvancedFiltersViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AdvancedFiltersViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory86 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AdvancedFiltersViewModel.class), null, function286, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory86);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory86), null);
        Function2 function287 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RecurringPlanViewModel viewModelModule$lambda$146$lambda$85;
                viewModelModule$lambda$146$lambda$85 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$85((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$85;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory87 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringPlanViewModel.class), null, function287, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory87);
        new KoinDefinition(module, factoryInstanceFactory87);
        Function2 function288 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RecurringMoreDetailViewModel viewModelModule$lambda$146$lambda$86;
                viewModelModule$lambda$146$lambda$86 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$86((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$86;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory88 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringMoreDetailViewModel.class), null, function288, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory88);
        new KoinDefinition(module, factoryInstanceFactory88);
        Function2 function289 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RecurringPlanUpdatePeriodViewmodel viewModelModule$lambda$146$lambda$87;
                viewModelModule$lambda$146$lambda$87 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$87((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$87;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory89 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringPlanUpdatePeriodViewmodel.class), null, function289, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory89);
        new KoinDefinition(module, factoryInstanceFactory89);
        Function2 function290 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ActivitiesViewModel viewModelModule$lambda$146$lambda$88;
                viewModelModule$lambda$146$lambda$88 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$88((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$88;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory90 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ActivitiesViewModel.class), null, function290, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory90);
        new KoinDefinition(module, factoryInstanceFactory90);
        Function2 function291 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AuthorizationViewModel viewModelModule$lambda$146$lambda$89;
                viewModelModule$lambda$146$lambda$89 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$89((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$89;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory91 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AuthorizationViewModel.class), null, function291, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory91);
        new KoinDefinition(module, factoryInstanceFactory91);
        Function2 function292 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BillingViewModel viewModelModule$lambda$146$lambda$90;
                viewModelModule$lambda$146$lambda$90 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$90((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$90;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory92 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BillingViewModel.class), null, function292, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory92);
        new KoinDefinition(module, factoryInstanceFactory92);
        Function2 function293 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BlogViewModel viewModelModule$lambda$146$lambda$91;
                viewModelModule$lambda$146$lambda$91 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$91((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$91;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory93 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BlogViewModel.class), null, function293, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory93);
        new KoinDefinition(module, factoryInstanceFactory93);
        Function2 function294 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda53
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CreatePensionLandingViewModel viewModelModule$lambda$146$lambda$92;
                viewModelModule$lambda$146$lambda$92 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$92((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$92;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory94 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CreatePensionLandingViewModel.class), null, function294, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory94);
        new KoinDefinition(module, factoryInstanceFactory94);
        Function2 function295 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DashboardViewModel viewModelModule$lambda$146$lambda$93;
                viewModelModule$lambda$146$lambda$93 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$93((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$93;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory95 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DashboardViewModel.class), null, function295, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory95);
        new KoinDefinition(module, factoryInstanceFactory95);
        Function2 function296 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DocumentsViewModel viewModelModule$lambda$146$lambda$94;
                viewModelModule$lambda$146$lambda$94 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$94((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$94;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory96 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DocumentsViewModel.class), null, function296, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory96);
        new KoinDefinition(module, factoryInstanceFactory96);
        Function2 function297 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                IntroViewModel viewModelModule$lambda$146$lambda$95;
                viewModelModule$lambda$146$lambda$95 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$95((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$95;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory97 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IntroViewModel.class), null, function297, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory97);
        new KoinDefinition(module, factoryInstanceFactory97);
        Function2 function298 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda55
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InviteViewModel viewModelModule$lambda$146$lambda$96;
                viewModelModule$lambda$146$lambda$96 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$96((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$96;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory98 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InviteViewModel.class), null, function298, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory98);
        new KoinDefinition(module, factoryInstanceFactory98);
        Function2 function299 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda56
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                JisaThirdPartyContributionsViewModel viewModelModule$lambda$146$lambda$97;
                viewModelModule$lambda$146$lambda$97 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$97((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$97;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory99 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(JisaThirdPartyContributionsViewModel.class), null, function299, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory99);
        new KoinDefinition(module, factoryInstanceFactory99);
        Function2 function2100 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda57
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ManageAccountViewModel viewModelModule$lambda$146$lambda$98;
                viewModelModule$lambda$146$lambda$98 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$98((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$98;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory100 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ManageAccountViewModel.class), null, function2100, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory100);
        new KoinDefinition(module, factoryInstanceFactory100);
        Function2 function2101 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda58
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MFAMethodsViewModel viewModelModule$lambda$146$lambda$99;
                viewModelModule$lambda$146$lambda$99 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$99((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$99;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory101 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MFAMethodsViewModel.class), null, function2101, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory101);
        new KoinDefinition(module, factoryInstanceFactory101);
        Function2 function2102 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda59
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MFAViewModel viewModelModule$lambda$146$lambda$100;
                viewModelModule$lambda$146$lambda$100 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$100((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$100;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory102 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MFAViewModel.class), null, function2102, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory102);
        new KoinDefinition(module, factoryInstanceFactory102);
        Function2 function2103 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PaymentOrderDetailViewModel viewModelModule$lambda$146$lambda$101;
                viewModelModule$lambda$146$lambda$101 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$101((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$101;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory103 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderDetailViewModel.class), null, function2103, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory103);
        new KoinDefinition(module, factoryInstanceFactory103);
        Function2 function2104 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PinPromptViewModel viewModelModule$lambda$146$lambda$102;
                viewModelModule$lambda$146$lambda$102 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$102((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$102;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory104 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PinPromptViewModel.class), null, function2104, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory104);
        new KoinDefinition(module, factoryInstanceFactory104);
        Function2 function2105 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioUnlockViewModel viewModelModule$lambda$146$lambda$103;
                viewModelModule$lambda$146$lambda$103 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$103((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$103;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory105 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioUnlockViewModel.class), null, function2105, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory105);
        new KoinDefinition(module, factoryInstanceFactory105);
        Function2<Scope, ParametersHolder, ProductPurchaseViewModel> function2106 = new Function2<Scope, ParametersHolder, ProductPurchaseViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$72
            @Override // kotlin.jvm.functions.Function2
            public final ProductPurchaseViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Bundle.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(NavigationFlow.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(InstrumentTradingRulesRepository.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(TradingRulesUIModelMapper.class), null, null);
                return new ProductPurchaseViewModel((Bundle) obj, (NavigationFlow) obj2, (GetComplexProductMetaDataUseCase) obj3, (InstrumentTradingRulesRepository) obj4, (TradingRulesUIModelMapper) obj5, (GetInstrumentFeesUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetInstrumentFeesUseCase.class), null, null), (RequireW8BenSubmissionUseCase) factory.get(Reflection.getOrCreateKotlinClass(RequireW8BenSubmissionUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory106 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductPurchaseViewModel.class), null, function2106, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory106);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory106), null);
        Function2 function2107 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SettingsViewModel viewModelModule$lambda$146$lambda$105;
                viewModelModule$lambda$146$lambda$105 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$105((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$105;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory107 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SettingsViewModel.class), null, function2107, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory107);
        new KoinDefinition(module, factoryInstanceFactory107);
        Function2 function2108 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SignatureViewModel viewModelModule$lambda$146$lambda$106;
                viewModelModule$lambda$146$lambda$106 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$106((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$106;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory108 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SignatureViewModel.class), null, function2108, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory108);
        new KoinDefinition(module, factoryInstanceFactory108);
        Function2 function2109 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SignupViewModel viewModelModule$lambda$146$lambda$107;
                viewModelModule$lambda$146$lambda$107 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$107((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$107;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory109 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SignupViewModel.class), null, function2109, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory109);
        new KoinDefinition(module, factoryInstanceFactory109);
        Function2 function2110 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SippTransferInViewModel viewModelModule$lambda$146$lambda$108;
                viewModelModule$lambda$146$lambda$108 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$108((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$108;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory110 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SippTransferInViewModel.class), null, function2110, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory110);
        new KoinDefinition(module, factoryInstanceFactory110);
        Function2 function2111 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                StoriesBottomSheetViewModel viewModelModule$lambda$146$lambda$109;
                viewModelModule$lambda$146$lambda$109 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$109((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$109;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory111 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StoriesBottomSheetViewModel.class), null, function2111, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory111);
        new KoinDefinition(module, factoryInstanceFactory111);
        Function2 function2112 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SuitabilityAssessmentViewModel viewModelModule$lambda$146$lambda$110;
                viewModelModule$lambda$146$lambda$110 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$110((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$110;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory112 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SuitabilityAssessmentViewModel.class), null, function2112, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory112);
        new KoinDefinition(module, factoryInstanceFactory112);
        Function2 function2113 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ThematicAmountViewModel viewModelModule$lambda$146$lambda$111;
                viewModelModule$lambda$146$lambda$111 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$111((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$111;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory113 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThematicAmountViewModel.class), null, function2113, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory113);
        new KoinDefinition(module, factoryInstanceFactory113);
        Function2 function2114 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ThematicConfirmViewModel viewModelModule$lambda$146$lambda$112;
                viewModelModule$lambda$146$lambda$112 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$112((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$112;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory114 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThematicConfirmViewModel.class), null, function2114, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory114);
        new KoinDefinition(module, factoryInstanceFactory114);
        Function2 function2115 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ThemeDetailsViewModel viewModelModule$lambda$146$lambda$113;
                viewModelModule$lambda$146$lambda$113 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$113((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$113;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory115 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThemeDetailsViewModel.class), null, function2115, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory115);
        new KoinDefinition(module, factoryInstanceFactory115);
        Function2 function2116 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TransferPortfolioViewModel viewModelModule$lambda$146$lambda$114;
                viewModelModule$lambda$146$lambda$114 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$114((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$114;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory116 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransferPortfolioViewModel.class), null, function2116, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory116);
        new KoinDefinition(module, factoryInstanceFactory116);
        Function2 function2117 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AccountViewModel viewModelModule$lambda$146$lambda$115;
                viewModelModule$lambda$146$lambda$115 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$115((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$115;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory117 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountViewModel.class), null, function2117, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory117);
        new KoinDefinition(module, factoryInstanceFactory117);
        Function2 function2118 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuidedJourneyViewModel viewModelModule$lambda$146$lambda$116;
                viewModelModule$lambda$146$lambda$116 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$116((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$116;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory118 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuidedJourneyViewModel.class), null, function2118, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory118);
        new KoinDefinition(module, factoryInstanceFactory118);
        Function2 function2119 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                LoginViewModel viewModelModule$lambda$146$lambda$117;
                viewModelModule$lambda$146$lambda$117 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$117((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$117;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory119 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LoginViewModel.class), null, function2119, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory119);
        new KoinDefinition(module, factoryInstanceFactory119);
        Function2 function2120 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                OrderHistoryViewModel viewModelModule$lambda$146$lambda$118;
                viewModelModule$lambda$146$lambda$118 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$118((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$118;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory120 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OrderHistoryViewModel.class), null, function2120, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory120);
        new KoinDefinition(module, factoryInstanceFactory120);
        Function2 function2121 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                OrderViewModel viewModelModule$lambda$146$lambda$119;
                viewModelModule$lambda$146$lambda$119 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$119((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$119;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory121 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(OrderViewModel.class), null, function2121, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory121);
        new KoinDefinition(module, factoryInstanceFactory121);
        Function2 function2122 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioAnalyticsViewModel viewModelModule$lambda$146$lambda$120;
                viewModelModule$lambda$146$lambda$120 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$120((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$120;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory122 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioAnalyticsViewModel.class), null, function2122, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory122);
        new KoinDefinition(module, factoryInstanceFactory122);
        Function2 function2123 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioInsightViewModel viewModelModule$lambda$146$lambda$121;
                viewModelModule$lambda$146$lambda$121 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$121((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$121;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory123 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioInsightViewModel.class), null, function2123, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory123);
        new KoinDefinition(module, factoryInstanceFactory123);
        Function2<Scope, ParametersHolder, ProductDistributionViewModel> function2124 = new Function2<Scope, ParametersHolder, ProductDistributionViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$factoryOf$default$73
            @Override // kotlin.jvm.functions.Function2
            public final ProductDistributionViewModel invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
                return new ProductDistributionViewModel((Datamanager) obj, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory124 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductDistributionViewModel.class), null, function2124, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory124);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory124), null);
        Function2<Scope, ParametersHolder, ModelPortfolioBreakdownViewModel> function2125 = new Function2<Scope, ParametersHolder, ModelPortfolioBreakdownViewModel>() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$viewModelModule$lambda$146$$inlined$viewModelOf$default$15
            @Override // kotlin.jvm.functions.Function2
            public final ModelPortfolioBreakdownViewModel invoke(Scope viewModel, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ModelPortfolioBreakdownViewModel((SavedStateHandle) viewModel.get(Reflection.getOrCreateKotlinClass(SavedStateHandle.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory125 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ModelPortfolioBreakdownViewModel.class), null, function2125, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory125);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory125), null);
        Function2 function2126 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductOrderExecutionViewModel viewModelModule$lambda$146$lambda$124;
                viewModelModule$lambda$146$lambda$124 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$124((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$124;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory126 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductOrderExecutionViewModel.class), null, function2126, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory126);
        new KoinDefinition(module, factoryInstanceFactory126);
        Function2 function2127 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductReportViewModel viewModelModule$lambda$146$lambda$125;
                viewModelModule$lambda$146$lambda$125 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$125((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$125;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory127 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductReportViewModel.class), null, function2127, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory127);
        new KoinDefinition(module, factoryInstanceFactory127);
        Function2 function2128 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductSellAboutViewModel viewModelModule$lambda$146$lambda$126;
                viewModelModule$lambda$146$lambda$126 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$126((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$126;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory128 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductSellAboutViewModel.class), null, function2128, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory128);
        new KoinDefinition(module, factoryInstanceFactory128);
        Function2 function2129 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductSellReviewViewModel viewModelModule$lambda$146$lambda$127;
                viewModelModule$lambda$146$lambda$127 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$127((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$127;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory129 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductSellReviewViewModel.class), null, function2129, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory129);
        new KoinDefinition(module, factoryInstanceFactory129);
        Function2 function2130 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductSellViewModel viewModelModule$lambda$146$lambda$128;
                viewModelModule$lambda$146$lambda$128 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$128((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$128;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory130 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductSellViewModel.class), null, function2130, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory130);
        new KoinDefinition(module, factoryInstanceFactory130);
        Function2 function2131 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ThematicsFlowViewModel viewModelModule$lambda$146$lambda$129;
                viewModelModule$lambda$146$lambda$129 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$129((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$129;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory131 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThematicsFlowViewModel.class), null, function2131, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory131);
        new KoinDefinition(module, factoryInstanceFactory131);
        Function2 function2132 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TransferOutMoneyViewModel viewModelModule$lambda$146$lambda$130;
                viewModelModule$lambda$146$lambda$130 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$130((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$130;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory132 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransferOutMoneyViewModel.class), null, function2132, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory132);
        new KoinDefinition(module, factoryInstanceFactory132);
        Function2 function2133 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                VMPhoneAppointment viewModelModule$lambda$146$lambda$131;
                viewModelModule$lambda$146$lambda$131 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$131((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$131;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory133 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VMPhoneAppointment.class), null, function2133, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory133);
        new KoinDefinition(module, factoryInstanceFactory133);
        Function2 function2134 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                WizardShowcaseViewModel viewModelModule$lambda$146$lambda$133;
                viewModelModule$lambda$146$lambda$133 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$133((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$133;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory134 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(WizardShowcaseViewModel.class), null, function2134, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory134);
        new KoinDefinition(module, factoryInstanceFactory134);
        Function2 function2135 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AddPensionViewModel viewModelModule$lambda$146$lambda$134;
                viewModelModule$lambda$146$lambda$134 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$134((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$134;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory135 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AddPensionViewModel.class), null, function2135, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory135);
        new KoinDefinition(module, factoryInstanceFactory135);
        Function2 function2136 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FundingDetailsViewModel viewModelModule$lambda$146$lambda$135;
                viewModelModule$lambda$146$lambda$135 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$135((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$135;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory136 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FundingDetailsViewModel.class), null, function2136, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory136);
        new KoinDefinition(module, factoryInstanceFactory136);
        Function2 function2137 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PensionInboxViewModel viewModelModule$lambda$146$lambda$136;
                viewModelModule$lambda$146$lambda$136 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$136((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$136;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory137 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PensionInboxViewModel.class), null, function2137, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory137);
        new KoinDefinition(module, factoryInstanceFactory137);
        Function2 function2138 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PensionViewModel viewModelModule$lambda$146$lambda$137;
                viewModelModule$lambda$146$lambda$137 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$137((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$137;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory138 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PensionViewModel.class), null, function2138, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory138);
        new KoinDefinition(module, factoryInstanceFactory138);
        Function2 function2139 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioDetailViewModel viewModelModule$lambda$146$lambda$138;
                viewModelModule$lambda$146$lambda$138 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$138((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$138;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory139 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioDetailViewModel.class), null, function2139, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory139);
        new KoinDefinition(module, factoryInstanceFactory139);
        Function2 function2140 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XOAllAssetsFiltersSheetViewModel viewModelModule$lambda$146$lambda$139;
                viewModelModule$lambda$146$lambda$139 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$139((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$139;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory140 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XOAllAssetsFiltersSheetViewModel.class), null, function2140, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory140);
        new KoinDefinition(module, factoryInstanceFactory140);
        Function2 function2141 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XOAllAssetsPageViewModel viewModelModule$lambda$146$lambda$140;
                viewModelModule$lambda$146$lambda$140 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$140((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$140;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory141 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XOAllAssetsPageViewModel.class), null, function2141, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory141);
        new KoinDefinition(module, factoryInstanceFactory141);
        Function2 function2142 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XOCollectionGroupPageViewModel viewModelModule$lambda$146$lambda$141;
                viewModelModule$lambda$146$lambda$141 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$141((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$141;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory142 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XOCollectionGroupPageViewModel.class), null, function2142, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory142);
        new KoinDefinition(module, factoryInstanceFactory142);
        Function2 function2143 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XODiscoveryHomePageViewModel viewModelModule$lambda$146$lambda$142;
                viewModelModule$lambda$146$lambda$142 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$142((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$142;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory143 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XODiscoveryHomePageViewModel.class), null, function2143, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory143);
        new KoinDefinition(module, factoryInstanceFactory143);
        Function2 function2144 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XODiscoveryParentViewModel viewModelModule$lambda$146$lambda$143;
                viewModelModule$lambda$146$lambda$143 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$143((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$143;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory144 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XODiscoveryParentViewModel.class), null, function2144, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory144);
        new KoinDefinition(module, factoryInstanceFactory144);
        Function2 function2145 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                XOSearchPageViewModel viewModelModule$lambda$146$lambda$144;
                viewModelModule$lambda$146$lambda$144 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$144((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$144;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory145 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(XOSearchPageViewModel.class), null, function2145, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory145);
        new KoinDefinition(module, factoryInstanceFactory145);
        Function2 function2146 = new Function2() { // from class: com.moneyfarm.core.di.ViewModelModuleKt$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InstrumentTradingViewModel viewModelModule$lambda$146$lambda$145;
                viewModelModule$lambda$146$lambda$145 = ViewModelModuleKt.viewModelModule$lambda$146$lambda$145((Scope) obj, (ParametersHolder) obj2);
                return viewModelModule$lambda$146$lambda$145;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory146 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentTradingViewModel.class), null, function2146, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory146);
        new KoinDefinition(module, factoryInstanceFactory146);
        return Unit.INSTANCE;
    }
}
