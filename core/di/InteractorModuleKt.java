package com.moneyfarm.core.di;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.messaging.FirebaseMessaging;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.core.interactors.apppreferences.GetAppPreferencesUseCase;
import com.moneyfarm.core.interactors.apppreferences.UpdateAppPreferencesUseCase;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianAllowAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDeleteUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDenyAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianWrapper;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.interactors.portfolio.GetModelPortfolioBreakdownUseCase;
import com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase;
import com.moneyfarm.core.interactors.push.DeletePushDeviceUseCase;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.core.interactors.trading.CanTradeFxInstrumentUseCase;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.core.interactors.trading.GetEtnAppropriatenessUseCase;
import com.moneyfarm.core.interactors.trading.HoldingsForInstrumentUseCase;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.core.interactors.trading.RequireW8BenSubmissionUseCase;
import com.moneyfarm.core.interactors.trading.StockDetailUIModelUseCase;
import com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrderUseCase;
import com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase;
import com.moneyfarm.core.interactors.trading.UIMarketStatusUseCase;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCase;
import com.moneyfarm.domain.interactor.trading.ComputeVolatilityReserveUseCase;
import com.moneyfarm.domain.interactor.trading.GetInstrumentFeesUseCase;
import com.moneyfarm.domain.interactor.trading.ShouldShowEtnAlertUseCase;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.ProductsRepository;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.recap.interactors.GetPastPerformanceDataUseCase;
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
import kotlinx.coroutines.Dispatchers;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.dsl.OptionDSLKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: InteractorModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"interactorModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InteractorModuleKt {
    public static final Module interactorModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit interactorModule$lambda$39;
                interactorModule$lambda$39 = InteractorModuleKt.interactorModule$lambda$39((Module) obj);
                return interactorModule$lambda$39;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit interactorModule$lambda$39(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AdditionalInformationUseCase interactorModule$lambda$39$lambda$0;
                interactorModule$lambda$39$lambda$0 = InteractorModuleKt.interactorModule$lambda$39$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$0;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AdditionalInformationUseCase.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DeletePushDeviceUseCase interactorModule$lambda$39$lambda$1;
                interactorModule$lambda$39$lambda$1 = InteractorModuleKt.interactorModule$lambda$39$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$1;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DeletePushDeviceUseCase.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DownloadFileUseCase interactorModule$lambda$39$lambda$2;
                interactorModule$lambda$39$lambda$2 = InteractorModuleKt.interactorModule$lambda$39$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$2;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DownloadFileUseCase.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetActivitiesUseCase interactorModule$lambda$39$lambda$3;
                interactorModule$lambda$39$lambda$3 = InteractorModuleKt.interactorModule$lambda$39$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$3;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetActivitiesUseCase.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetAppPreferencesUseCase interactorModule$lambda$39$lambda$4;
                interactorModule$lambda$39$lambda$4 = InteractorModuleKt.interactorModule$lambda$39$lambda$4((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$4;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetAppPreferencesUseCase.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetCustomManagementFeesUseCase interactorModule$lambda$39$lambda$5;
                interactorModule$lambda$39$lambda$5 = InteractorModuleKt.interactorModule$lambda$39$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$5;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetCustomManagementFeesUseCase.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetModelPortfolioBreakdownUseCase interactorModule$lambda$39$lambda$6;
                interactorModule$lambda$39$lambda$6 = InteractorModuleKt.interactorModule$lambda$39$lambda$6((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$6;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetModelPortfolioBreakdownUseCase.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetStaticFeesUseCase interactorModule$lambda$39$lambda$7;
                interactorModule$lambda$39$lambda$7 = InteractorModuleKt.interactorModule$lambda$39$lambda$7((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$7;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetPastPerformanceDataUseCase interactorModule$lambda$39$lambda$8;
                interactorModule$lambda$39$lambda$8 = InteractorModuleKt.interactorModule$lambda$39$lambda$8((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$8;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetPastPerformanceDataUseCase.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetPortfolioModelUseCase interactorModule$lambda$39$lambda$9;
                interactorModule$lambda$39$lambda$9 = InteractorModuleKt.interactorModule$lambda$39$lambda$9((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$9;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetPortfolioModelUseCase.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianAllowAuthorizationUseCase interactorModule$lambda$39$lambda$10;
                interactorModule$lambda$39$lambda$10 = InteractorModuleKt.interactorModule$lambda$39$lambda$10((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$10;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianAllowAuthorizationUseCase.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        new KoinDefinition(module, factoryInstanceFactory11);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianDeleteUseCase interactorModule$lambda$39$lambda$11;
                interactorModule$lambda$39$lambda$11 = InteractorModuleKt.interactorModule$lambda$39$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$11;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianDeleteUseCase.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        new KoinDefinition(module, factoryInstanceFactory12);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianDenyAuthorizationUseCase interactorModule$lambda$39$lambda$12;
                interactorModule$lambda$39$lambda$12 = InteractorModuleKt.interactorModule$lambda$39$lambda$12((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$12;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianDenyAuthorizationUseCase.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        new KoinDefinition(module, factoryInstanceFactory13);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianEnrollUseCase interactorModule$lambda$39$lambda$13;
                interactorModule$lambda$39$lambda$13 = InteractorModuleKt.interactorModule$lambda$39$lambda$13((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$13;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianEnrollUseCase.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        new KoinDefinition(module, factoryInstanceFactory14);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianUpdateEnrollUseCase interactorModule$lambda$39$lambda$14;
                interactorModule$lambda$39$lambda$14 = InteractorModuleKt.interactorModule$lambda$39$lambda$14((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$14;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianUpdateEnrollUseCase.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        new KoinDefinition(module, factoryInstanceFactory15);
        Function2 function216 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PensionsUseCase interactorModule$lambda$39$lambda$15;
                interactorModule$lambda$39$lambda$15 = InteractorModuleKt.interactorModule$lambda$39$lambda$15((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$15;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        new KoinDefinition(module, factoryInstanceFactory16);
        Function2 function217 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RequiredActionsUseCase interactorModule$lambda$39$lambda$16;
                interactorModule$lambda$39$lambda$16 = InteractorModuleKt.interactorModule$lambda$39$lambda$16((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$16;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RequiredActionsUseCase.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        new KoinDefinition(module, factoryInstanceFactory17);
        Function2 function218 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TradingOrderUseCase interactorModule$lambda$39$lambda$17;
                interactorModule$lambda$39$lambda$17 = InteractorModuleKt.interactorModule$lambda$39$lambda$17((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$17;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingOrderUseCase.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        new KoinDefinition(module, factoryInstanceFactory18);
        Function2 function219 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TradingOrdersListUseCase interactorModule$lambda$39$lambda$18;
                interactorModule$lambda$39$lambda$18 = InteractorModuleKt.interactorModule$lambda$39$lambda$18((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$18;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingOrdersListUseCase.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        new KoinDefinition(module, factoryInstanceFactory19);
        Function2 function220 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UpdateAppPreferencesUseCase interactorModule$lambda$39$lambda$19;
                interactorModule$lambda$39$lambda$19 = InteractorModuleKt.interactorModule$lambda$39$lambda$19((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$19;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UpdateAppPreferencesUseCase.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        new KoinDefinition(module, factoryInstanceFactory20);
        Function2 function221 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InstrumentDetailsUseCase interactorModule$lambda$39$lambda$20;
                interactorModule$lambda$39$lambda$20 = InteractorModuleKt.interactorModule$lambda$39$lambda$20((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$20;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentDetailsUseCase.class), null, function221, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory21);
        new KoinDefinition(module, factoryInstanceFactory21);
        Function2<Scope, ParametersHolder, GetComplexProductMetaDataUseCase> function222 = new Function2<Scope, ParametersHolder, GetComplexProductMetaDataUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final GetComplexProductMetaDataUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetComplexProductMetaDataUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetComplexProductMetaDataUseCase.class), null, function222, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory22);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory22), null);
        Function2<Scope, ParametersHolder, LifeInsuranceApplicationBreadcrumbsUseCase> function223 = new Function2<Scope, ParametersHolder, LifeInsuranceApplicationBreadcrumbsUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceApplicationBreadcrumbsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceApplicationBreadcrumbsUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceApplicationBreadcrumbsUseCase.class), null, function223, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory23);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory23), null);
        Function2<Scope, ParametersHolder, MonthlyContributionsUseCase> function224 = new Function2<Scope, ParametersHolder, MonthlyContributionsUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final MonthlyContributionsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new MonthlyContributionsUseCase((PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MonthlyContributionsUseCase.class), null, function224, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory24);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory24), null);
        Function2<Scope, ParametersHolder, PortfolioSuitabilityReportPdfUseCase> function225 = new Function2<Scope, ParametersHolder, PortfolioSuitabilityReportPdfUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$4
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioSuitabilityReportPdfUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PortfolioSuitabilityReportPdfUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioSuitabilityReportPdfUseCase.class), null, function225, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory25);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory25), null);
        Function2<Scope, ParametersHolder, ThematicThresholdUseCase> function226 = new Function2<Scope, ParametersHolder, ThematicThresholdUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$5
            @Override // kotlin.jvm.functions.Function2
            public final ThematicThresholdUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ThematicThresholdUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (ProductsRepository) factory.get(Reflection.getOrCreateKotlinClass(ProductsRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), null, function226, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory26);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory26), null);
        Function2<Scope, ParametersHolder, StockDetailUIModelUseCase> function227 = new Function2<Scope, ParametersHolder, StockDetailUIModelUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$6
            @Override // kotlin.jvm.functions.Function2
            public final StockDetailUIModelUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new StockDetailUIModelUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(StockDetailUIModelUseCase.class), null, function227, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory27);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory27), null);
        Function2<Scope, ParametersHolder, TradingInstrumentBaseConfigUseCase> function228 = new Function2<Scope, ParametersHolder, TradingInstrumentBaseConfigUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$7
            @Override // kotlin.jvm.functions.Function2
            public final TradingInstrumentBaseConfigUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                Object obj4 = factory.get(Reflection.getOrCreateKotlinClass(StockDetailUIModelUseCase.class), null, null);
                Object obj5 = factory.get(Reflection.getOrCreateKotlinClass(UIMarketStatusUseCase.class), null, null);
                Object obj6 = factory.get(Reflection.getOrCreateKotlinClass(GetFxRateUseCase.class), null, null);
                return new TradingInstrumentBaseConfigUseCase((InstrumentRepository) obj, (TradingRepository) obj2, (UserDataSource) obj3, (StockDetailUIModelUseCase) obj4, (UIMarketStatusUseCase) obj5, (GetFxRateUseCase) obj6, (HoldingsForInstrumentUseCase) factory.get(Reflection.getOrCreateKotlinClass(HoldingsForInstrumentUseCase.class), null, null), (CanTradeFxInstrumentUseCase) factory.get(Reflection.getOrCreateKotlinClass(CanTradeFxInstrumentUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingInstrumentBaseConfigUseCase.class), null, function228, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory28);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory28), null);
        Function2<Scope, ParametersHolder, UIMarketStatusUseCase> function229 = new Function2<Scope, ParametersHolder, UIMarketStatusUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$8
            @Override // kotlin.jvm.functions.Function2
            public final UIMarketStatusUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new UIMarketStatusUseCase((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UIMarketStatusUseCase.class), null, function229, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory29);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory29), null);
        Function2<Scope, ParametersHolder, GetRecommendationReviewStateUseCase> function230 = new Function2<Scope, ParametersHolder, GetRecommendationReviewStateUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$9
            @Override // kotlin.jvm.functions.Function2
            public final GetRecommendationReviewStateUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null);
                return new GetRecommendationReviewStateUseCase((UserDataSource) obj, (PortfolioRecommendationRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null), (PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetRecommendationReviewStateUseCase.class), null, function230, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory30);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory30), null);
        Function2 function231 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PromoFreeFeesUseCase interactorModule$lambda$39$lambda$29;
                interactorModule$lambda$39$lambda$29 = InteractorModuleKt.interactorModule$lambda$39$lambda$29((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$29;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PromoFreeFeesUseCase.class), null, function231, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory31);
        new KoinDefinition(module, factoryInstanceFactory31);
        Function2<Scope, ParametersHolder, HoldingsForInstrumentUseCase> function232 = new Function2<Scope, ParametersHolder, HoldingsForInstrumentUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$10
            @Override // kotlin.jvm.functions.Function2
            public final HoldingsForInstrumentUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new HoldingsForInstrumentUseCase((PortfolioRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HoldingsForInstrumentUseCase.class), null, function232, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory32);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory32), null);
        Function2<Scope, ParametersHolder, RequireW8BenSubmissionUseCase> function233 = new Function2<Scope, ParametersHolder, RequireW8BenSubmissionUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$11
            @Override // kotlin.jvm.functions.Function2
            public final RequireW8BenSubmissionUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RequireW8BenSubmissionUseCase((ForeignTaxFormRepository) factory.get(Reflection.getOrCreateKotlinClass(ForeignTaxFormRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RequireW8BenSubmissionUseCase.class), null, function233, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory33);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory33), null);
        Function2 function234 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetInstrumentFeesUseCase interactorModule$lambda$39$lambda$32;
                interactorModule$lambda$39$lambda$32 = InteractorModuleKt.interactorModule$lambda$39$lambda$32((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$32;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetInstrumentFeesUseCase.class), null, function234, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory34);
        new KoinDefinition(module, factoryInstanceFactory34);
        Function2 function235 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GetFxRateUseCase interactorModule$lambda$39$lambda$33;
                interactorModule$lambda$39$lambda$33 = InteractorModuleKt.interactorModule$lambda$39$lambda$33((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$33;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetFxRateUseCase.class), null, function235, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory35);
        new KoinDefinition(module, factoryInstanceFactory35);
        Function2 function236 = new Function2() { // from class: com.moneyfarm.core.di.InteractorModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CanTradeFxInstrumentUseCase interactorModule$lambda$39$lambda$34;
                interactorModule$lambda$39$lambda$34 = InteractorModuleKt.interactorModule$lambda$39$lambda$34((Scope) obj, (ParametersHolder) obj2);
                return interactorModule$lambda$39$lambda$34;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CanTradeFxInstrumentUseCase.class), null, function236, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory36);
        new KoinDefinition(module, factoryInstanceFactory36);
        Function2<Scope, ParametersHolder, ComputeVolatilityReserveUseCase> function237 = new Function2<Scope, ParametersHolder, ComputeVolatilityReserveUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$12
            @Override // kotlin.jvm.functions.Function2
            public final ComputeVolatilityReserveUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ComputeVolatilityReserveUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ComputeVolatilityReserveUseCase.class), null, function237, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory37);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory37), null);
        Function2<Scope, ParametersHolder, GeneratePotentialOfPacChartUseCase> function238 = new Function2<Scope, ParametersHolder, GeneratePotentialOfPacChartUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$13
            @Override // kotlin.jvm.functions.Function2
            public final GeneratePotentialOfPacChartUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null);
                return new GeneratePotentialOfPacChartUseCase((InstrumentRepository) obj, (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (InstrumentDetailsUseCase) factory.get(Reflection.getOrCreateKotlinClass(InstrumentDetailsUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GeneratePotentialOfPacChartUseCase.class), null, function238, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory38);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory38), null);
        Function2<Scope, ParametersHolder, ShouldShowEtnAlertUseCase> function239 = new Function2<Scope, ParametersHolder, ShouldShowEtnAlertUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$14
            @Override // kotlin.jvm.functions.Function2
            public final ShouldShowEtnAlertUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ShouldShowEtnAlertUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ShouldShowEtnAlertUseCase.class), null, function239, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory39);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory39), null);
        Function2<Scope, ParametersHolder, GetEtnAppropriatenessUseCase> function240 = new Function2<Scope, ParametersHolder, GetEtnAppropriatenessUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$$inlined$factoryOf$default$15
            @Override // kotlin.jvm.functions.Function2
            public final GetEtnAppropriatenessUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetEtnAppropriatenessUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetEtnAppropriatenessUseCase.class), null, function240, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory40);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory40), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdditionalInformationUseCase interactorModule$lambda$39$lambda$0(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AdditionalInformationUseCase((PortfolioRecommendationRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeletePushDeviceUseCase interactorModule$lambda$39$lambda$1(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DeletePushDeviceUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadFileUseCase interactorModule$lambda$39$lambda$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DownloadFileUseCase((Context) factory.get(Reflection.getOrCreateKotlinClass(Context.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetActivitiesUseCase interactorModule$lambda$39$lambda$3(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetActivitiesUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAppPreferencesUseCase interactorModule$lambda$39$lambda$4(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetAppPreferencesUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetCustomManagementFeesUseCase interactorModule$lambda$39$lambda$5(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetCustomManagementFeesUseCase((PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetModelPortfolioBreakdownUseCase interactorModule$lambda$39$lambda$6(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetModelPortfolioBreakdownUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetStaticFeesUseCase interactorModule$lambda$39$lambda$7(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetStaticFeesUseCase((Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetPastPerformanceDataUseCase interactorModule$lambda$39$lambda$8(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetPastPerformanceDataUseCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetPortfolioModelUseCase interactorModule$lambda$39$lambda$9(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetPortfolioModelUseCase((PortfolioRecommendationRepository) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianAllowAuthorizationUseCase interactorModule$lambda$39$lambda$10(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GuardianAllowAuthorizationUseCase((GuardianWrapper) factory.get(Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, null), (EnrollmentManager) factory.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianDeleteUseCase interactorModule$lambda$39$lambda$11(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GuardianDeleteUseCase((GuardianWrapper) factory.get(Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianDenyAuthorizationUseCase interactorModule$lambda$39$lambda$12(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GuardianDenyAuthorizationUseCase((GuardianWrapper) factory.get(Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, null), (EnrollmentManager) factory.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianEnrollUseCase interactorModule$lambda$39$lambda$13(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        GuardianWrapper guardianWrapper = (GuardianWrapper) factory.get(Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, null);
        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseMessaging, "getInstance(...)");
        return new GuardianEnrollUseCase(guardianWrapper, firebaseMessaging);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianUpdateEnrollUseCase interactorModule$lambda$39$lambda$14(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        GuardianWrapper guardianWrapper = (GuardianWrapper) factory.get(Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, null);
        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseMessaging, "getInstance(...)");
        return new GuardianUpdateEnrollUseCase(guardianWrapper, firebaseMessaging);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PensionsUseCase interactorModule$lambda$39$lambda$15(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PensionsUseCase((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequiredActionsUseCase interactorModule$lambda$39$lambda$16(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RequiredActionsUseCase((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null), (PensionRepository) factory.get(Reflection.getOrCreateKotlinClass(PensionRepository.class), null, null), (PensionInboxRepository) factory.get(Reflection.getOrCreateKotlinClass(PensionInboxRepository.class), null, null), (SippRepository) factory.get(Reflection.getOrCreateKotlinClass(SippRepository.class), null, null), (PensionsUseCase) factory.get(Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, null), (ForeignTaxFormRepository) factory.get(Reflection.getOrCreateKotlinClass(ForeignTaxFormRepository.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null), (Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null), Dispatchers.getIO());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TradingOrderUseCase interactorModule$lambda$39$lambda$17(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TradingOrderUseCase((InstrumentRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TradingOrdersListUseCase interactorModule$lambda$39$lambda$18(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TradingOrdersListUseCase((InstrumentRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null), (TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateAppPreferencesUseCase interactorModule$lambda$39$lambda$19(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UpdateAppPreferencesUseCase((PreferencesManager) factory.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final InstrumentDetailsUseCase interactorModule$lambda$39$lambda$20(final Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        final Qualifier qualifier = null;
        InstrumentRepository instrumentRepository = (InstrumentRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null);
        StockDetailUIModelUseCase stockDetailUIModelUseCase = (StockDetailUIModelUseCase) factory.get(Reflection.getOrCreateKotlinClass(StockDetailUIModelUseCase.class), null, null);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr = 0 == true ? 1 : 0;
        Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<UIMarketStatusUseCase>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$lambda$20$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v1, types: [com.moneyfarm.core.interactors.trading.UIMarketStatusUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UIMarketStatusUseCase invoke() {
                return Scope.this.get(Reflection.getOrCreateKotlinClass(UIMarketStatusUseCase.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        return new InstrumentDetailsUseCase(instrumentRepository, stockDetailUIModelUseCase, lazy, LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<TradingRepository>() { // from class: com.moneyfarm.core.di.InteractorModuleKt$interactorModule$lambda$39$lambda$20$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v1, types: [com.moneyfarm.domain.repository.TradingRepository, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final TradingRepository invoke() {
                return Scope.this.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), objArr2, objArr3);
            }
        }), (HoldingsForInstrumentUseCase) factory.get(Reflection.getOrCreateKotlinClass(HoldingsForInstrumentUseCase.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PromoFreeFeesUseCase interactorModule$lambda$39$lambda$29(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PromoFreeFeesUseCase((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetInstrumentFeesUseCase interactorModule$lambda$39$lambda$32(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetInstrumentFeesUseCase((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetFxRateUseCase interactorModule$lambda$39$lambda$33(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new GetFxRateUseCase((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CanTradeFxInstrumentUseCase interactorModule$lambda$39$lambda$34(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new CanTradeFxInstrumentUseCase();
    }
}
