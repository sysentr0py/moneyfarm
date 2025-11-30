package com.moneyfarm.data;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.datasource.UserDataSourceImpl;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.account.AccountMapper;
import com.moneyfarm.data.mappers.account.AccountProductMapper;
import com.moneyfarm.data.mappers.account.AccountSeriesMapper;
import com.moneyfarm.data.mappers.account.AllowanceMapper;
import com.moneyfarm.data.mappers.account.InvestmentStrategyMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentCallTypeMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentCategoryMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentCategoryTypeMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentHostTypeMapper;
import com.moneyfarm.data.mappers.appointment.AppointmentMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceLegalRequirementsResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceResponsePolicyTypeMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceResponseStatusMapper;
import com.moneyfarm.data.mappers.lifeinsurance.PatchLifeInsuranceEntityMapper;
import com.moneyfarm.data.mappers.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntityMapper;
import com.moneyfarm.data.mappers.packages.PackagesMapper;
import com.moneyfarm.data.mappers.payment.BankAccountMapper;
import com.moneyfarm.data.mappers.payment.CreateInvestmentOrderRequestMapper;
import com.moneyfarm.data.mappers.payment.CreatePaymentOrderRequestMapper;
import com.moneyfarm.data.mappers.payment.InvestmentOrderFrequencyMapper;
import com.moneyfarm.data.mappers.payment.InvestmentOrdersMapper;
import com.moneyfarm.data.mappers.payment.InvoicesMapper;
import com.moneyfarm.data.mappers.payment.NewTransferMapper;
import com.moneyfarm.data.mappers.payment.PaymentMethodTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderFrequencyMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderFrequencyTypeMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderPaymentMethodMapper;
import com.moneyfarm.data.mappers.payment.PaymentOrderStatusMapper;
import com.moneyfarm.data.mappers.payment.PaymentsMapper;
import com.moneyfarm.data.mappers.payment.RecurringContributionMapper;
import com.moneyfarm.data.mappers.payment.TransferMapper;
import com.moneyfarm.data.mappers.pension.FindCheckTransferMapper;
import com.moneyfarm.data.mappers.pension.FindCheckTransferRequestMapper;
import com.moneyfarm.data.mappers.portfolio.BenchmarkMapper;
import com.moneyfarm.data.mappers.portfolio.BenchmarkPerformanceHistoryMapper;
import com.moneyfarm.data.mappers.portfolio.ModelPortfolioBreakdownMapper;
import com.moneyfarm.data.mappers.portfolio.ModelPortfolioMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationRequestMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationStatusMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioCompositionMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestStatusMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioHistoricalAnnualizedPerformanceMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioMarketValueBreakdownMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioPerformanceMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioPromotionInterestsMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioReportMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioSuitabilityMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioTypeMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.DetailedInstrumentMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.mappers.product.ExpectedPerformancesMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.product.ManagementFeesMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.mappers.products.ProductsMapper;
import com.moneyfarm.data.mappers.provider.ProviderMapper;
import com.moneyfarm.data.mappers.recommendations.ModelPortfolioComponentsMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsCostsAndChargesMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsExAnteSuitabilityReportMapper;
import com.moneyfarm.data.mappers.recommendations.PortfolioRecommendationsMapper;
import com.moneyfarm.data.mappers.series.SeriesMapper;
import com.moneyfarm.data.mappers.series.TimeFramedSeriesMapper;
import com.moneyfarm.data.mappers.trading.TradingTypeMapper;
import com.moneyfarm.data.mappers.user.CitizenshipIdentifierMapper;
import com.moneyfarm.data.mappers.user.CitizenshipMapper;
import com.moneyfarm.data.mappers.user.ConsultantMapper;
import com.moneyfarm.data.mappers.user.DocumentTypeMapper;
import com.moneyfarm.data.mappers.user.DocumentsMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentRequestTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentStatusMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentsResponseMapper;
import com.moneyfarm.data.mappers.user.PlatformMapper;
import com.moneyfarm.data.mappers.user.TaxResidenceMapper;
import com.moneyfarm.data.mappers.user.TermsAndConditionsMapper;
import com.moneyfarm.data.mappers.user.UserMapper;
import com.moneyfarm.data.mappers.user.UserRequiredActionMapper;
import com.moneyfarm.data.mappers.user.UserSignatureMapper;
import com.moneyfarm.data.mappers.user.taxRelief.AvailableTaxReliefDocumentMapper;
import com.moneyfarm.data.mappers.user.taxRelief.TaxReliefMapper;
import com.moneyfarm.data.mappers.wizard.PersonalDetailsStatusMapper;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.KoinNetworkModulesKt;
import com.moneyfarm.data.network.client.MfClient;
import com.moneyfarm.data.network.client.MfClientApiPublic;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.client.RefreshTokenRepository;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.moneyfarm.data.repositories.AccountRepositoryImpl;
import com.moneyfarm.data.repositories.AllowanceRepositoryImpl;
import com.moneyfarm.data.repositories.AppointmentRepositoryImpl;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.data.repositories.InstrumentRepositoryImpl;
import com.moneyfarm.data.repositories.InstrumentTradingRulesRepositoryDetailedImpl;
import com.moneyfarm.data.repositories.LifeInsuranceRepositoryImpl;
import com.moneyfarm.data.repositories.PackagesRepositoryImpl;
import com.moneyfarm.data.repositories.PaymentRepositoryImpl;
import com.moneyfarm.data.repositories.PensionInboxRepositoryImpl;
import com.moneyfarm.data.repositories.PensionRepositoryImpl;
import com.moneyfarm.data.repositories.PortfolioRecommendationRepositoryImpl;
import com.moneyfarm.data.repositories.PortfolioRepositoryImpl;
import com.moneyfarm.data.repositories.ProductsRepositoryImpl;
import com.moneyfarm.data.repositories.PromotionsRepositoryImpl;
import com.moneyfarm.data.repositories.ReportRepositoryImpl;
import com.moneyfarm.data.repositories.SippRepositoryImpl;
import com.moneyfarm.data.repositories.TradingRepositoryImpl;
import com.moneyfarm.data.repositories.TransferIsaRepositoryImpl;
import com.moneyfarm.data.repositories.UserRepositoryImpl;
import com.moneyfarm.data.repositories.UserSignatureRepositoryImpl;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.cache.MemoryCacheService;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.AccountRepository;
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
import com.moneyfarm.domain.repository.ProductsRepository;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.domain.repository.ReportRepository;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.dsl.OptionDSLKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.DefinitionBindingKt;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: KoinDataModules.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0014\u0010\b\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u0014\u0010\n\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0003\"\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"CacheModule", "Lorg/koin/core/module/Module;", "getCacheModule", "()Lorg/koin/core/module/Module;", "DataSourceModule", "getDataSourceModule", "MapperModule", "getMapperModule", "RepositoryModule", "getRepositoryModule", "ApiModule", "getApiModule", "DataModules", "", "getDataModules", "()Ljava/util/List;", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class KoinDataModulesKt {
    private static final Module ApiModule;
    private static final Module CacheModule;
    private static final List<Module> DataModules;
    private static final Module DataSourceModule;
    private static final Module MapperModule;
    private static final Module RepositoryModule;

    static {
        Module module$default = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit CacheModule$lambda$4;
                CacheModule$lambda$4 = KoinDataModulesKt.CacheModule$lambda$4((Module) obj);
                return CacheModule$lambda$4;
            }
        }, 1, null);
        CacheModule = module$default;
        Module module$default2 = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda78
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit DataSourceModule$lambda$8;
                DataSourceModule$lambda$8 = KoinDataModulesKt.DataSourceModule$lambda$8((Module) obj);
                return DataSourceModule$lambda$8;
            }
        }, 1, null);
        DataSourceModule = module$default2;
        Module module$default3 = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda79
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit MapperModule$lambda$97;
                MapperModule$lambda$97 = KoinDataModulesKt.MapperModule$lambda$97((Module) obj);
                return MapperModule$lambda$97;
            }
        }, 1, null);
        MapperModule = module$default3;
        Module module$default4 = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit RepositoryModule$lambda$119;
                RepositoryModule$lambda$119 = KoinDataModulesKt.RepositoryModule$lambda$119((Module) obj);
                return RepositoryModule$lambda$119;
            }
        }, 1, null);
        RepositoryModule = module$default4;
        Module module$default5 = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit ApiModule$lambda$123;
                ApiModule$lambda$123 = KoinDataModulesKt.ApiModule$lambda$123((Module) obj);
                return ApiModule$lambda$123;
            }
        }, 1, null);
        ApiModule = module$default5;
        DataModules = CollectionsKt.listOf((Object[]) new Module[]{module$default, module$default2, module$default3, module$default4, KoinNetworkModulesKt.getNetworkModule(), module$default5});
    }

    public static final Module getCacheModule() {
        return CacheModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CacheModule$lambda$4(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda82
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CacheService CacheModule$lambda$4$lambda$0;
                CacheModule$lambda$4$lambda$0 = KoinDataModulesKt.CacheModule$lambda$4$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return CacheModule$lambda$4$lambda$0;
            }
        };
        StringQualifier named = QualifierKt.named(Reflection.typeOf(DetailedInstrumentEntity.class).toString());
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CacheService.class), named, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda83
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CacheService CacheModule$lambda$4$lambda$1;
                CacheModule$lambda$4$lambda$1 = KoinDataModulesKt.CacheModule$lambda$4$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return CacheModule$lambda$4$lambda$1;
            }
        };
        StringQualifier named2 = QualifierKt.named(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ManagementFeesEntity.class))).toString());
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CacheService.class), named2, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CacheService CacheModule$lambda$4$lambda$2;
                CacheModule$lambda$4$lambda$2 = KoinDataModulesKt.CacheModule$lambda$4$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return CacheModule$lambda$4$lambda$2;
            }
        };
        StringQualifier named3 = QualifierKt.named(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(HistoryMarketPriceEntity.class))).toString());
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CacheService.class), named3, function23, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CacheService CacheModule$lambda$4$lambda$3;
                CacheModule$lambda$4$lambda$3 = KoinDataModulesKt.CacheModule$lambda$4$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return CacheModule$lambda$4$lambda$3;
            }
        };
        StringQualifier named4 = QualifierKt.named(Reflection.typeOf(PortfolioConstraintCreation[].class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PortfolioConstraintCreation.class))).toString());
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CacheService.class), named4, function24, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheService CacheModule$lambda$4$lambda$0(Scope singleStoreService, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(singleStoreService, "$this$singleStoreService");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MemoryCacheService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheService CacheModule$lambda$4$lambda$1(Scope singleStoreService, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(singleStoreService, "$this$singleStoreService");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MemoryCacheService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheService CacheModule$lambda$4$lambda$2(Scope singleStoreService, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(singleStoreService, "$this$singleStoreService");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MemoryCacheService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CacheService CacheModule$lambda$4$lambda$3(Scope singleStoreService, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(singleStoreService, "$this$singleStoreService");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MemoryCacheService();
    }

    public static final Module getDataSourceModule() {
        return DataSourceModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DataSourceModule$lambda$8(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserDataSource DataSourceModule$lambda$8$lambda$5;
                DataSourceModule$lambda$8$lambda$5 = KoinDataModulesKt.DataSourceModule$lambda$8$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return DataSourceModule$lambda$8$lambda$5;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserDataSource.class), null, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2<Scope, ParametersHolder, PinManager> function22 = new Function2<Scope, ParametersHolder, PinManager>() { // from class: com.moneyfarm.data.KoinDataModulesKt$DataSourceModule$lambda$8$$inlined$singleOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final PinManager invoke(Scope single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PinManager((SharedPreferences) single.get(Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, null));
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PinManager.class), null, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        OptionDSLKt.onOptions(new KoinDefinition(module, singleInstanceFactory4), null);
        Function2<Scope, ParametersHolder, EnrollmentManager> function23 = new Function2<Scope, ParametersHolder, EnrollmentManager>() { // from class: com.moneyfarm.data.KoinDataModulesKt$DataSourceModule$lambda$8$$inlined$singleOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final EnrollmentManager invoke(Scope single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new EnrollmentManager((SharedPreferences) single.get(Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, null));
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, function23, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        OptionDSLKt.onOptions(new KoinDefinition(module, singleInstanceFactory6), null);
        Function2<Scope, ParametersHolder, PlatformManager> function24 = new Function2<Scope, ParametersHolder, PlatformManager>() { // from class: com.moneyfarm.data.KoinDataModulesKt$DataSourceModule$lambda$8$$inlined$singleOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final PlatformManager invoke(Scope single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PlatformManager((SharedPreferences) single.get(Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, null));
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PlatformManager.class), null, function24, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        OptionDSLKt.onOptions(new KoinDefinition(module, singleInstanceFactory8), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserDataSource DataSourceModule$lambda$8$lambda$5(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserDataSourceImpl((UserRepository) single.get(Reflection.getOrCreateKotlinClass(UserRepository.class), null, null), (AccountRepository) single.get(Reflection.getOrCreateKotlinClass(AccountRepository.class), null, null), (PortfolioRepository) single.get(Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, null), (ProductsRepository) single.get(Reflection.getOrCreateKotlinClass(ProductsRepository.class), null, null), (ProductMapper) single.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null));
    }

    public static final Module getMapperModule() {
        return MapperModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AllowanceMapper MapperModule$lambda$97$lambda$11(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AllowanceMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiExceptionMapper MapperModule$lambda$97$lambda$13(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ApiExceptionMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppointmentCategoryMapper MapperModule$lambda$97$lambda$15(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AppointmentCategoryMapper((AppointmentCategoryTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(AppointmentCategoryTypeMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppointmentCategoryTypeMapper MapperModule$lambda$97$lambda$16(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AppointmentCategoryTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppointmentCallTypeMapper MapperModule$lambda$97$lambda$17(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AppointmentCallTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppointmentHostTypeMapper MapperModule$lambda$97$lambda$18(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AppointmentHostTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BankAccountMapper MapperModule$lambda$97$lambda$19(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BankAccountMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConsultantMapper MapperModule$lambda$97$lambda$20(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConsultantMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailedInstrumentMapper MapperModule$lambda$97$lambda$21(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DetailedInstrumentMapper((InstrumentAssetTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(InstrumentAssetTypeMapper.class), null, null), (TradingTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(TradingTypeMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DocumentTypeMapper MapperModule$lambda$97$lambda$22(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DocumentTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DocumentsMapper MapperModule$lambda$97$lambda$23(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DocumentsMapper((DocumentTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(DocumentTypeMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExpectedPerformancesMapper MapperModule$lambda$97$lambda$33(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ExpectedPerformancesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvestmentStyleMapper MapperModule$lambda$97$lambda$34(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InvestmentStyleMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvestmentAllocationMapper MapperModule$lambda$97$lambda$35(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InvestmentAllocationMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentAssetTypeMapper MapperModule$lambda$97$lambda$36(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InstrumentAssetTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoicesMapper MapperModule$lambda$97$lambda$39(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InvoicesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelPortfolioComponentsMapper MapperModule$lambda$97$lambda$41(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ModelPortfolioComponentsMapper((InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null), (InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelPortfolioBreakdownMapper MapperModule$lambda$97$lambda$42(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ModelPortfolioBreakdownMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelPortfolioMapper MapperModule$lambda$97$lambda$43(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ModelPortfolioMapper((InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioPerformanceMapper MapperModule$lambda$97$lambda$44(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioPerformanceMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentsMapper MapperModule$lambda$97$lambda$45(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PaymentsMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductsMapper MapperModule$lambda$97$lambda$46(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProductsMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesMapper MapperModule$lambda$97$lambda$47(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PackagesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioApplicationStatusMapper MapperModule$lambda$97$lambda$66(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioApplicationStatusMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioApplicationMapper MapperModule$lambda$97$lambda$67(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioApplicationMapper((InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null), (ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null), (PortfolioApplicationStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioApplicationStatusMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioCompositionMapper MapperModule$lambda$97$lambda$68(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioCompositionMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioDisinvestmentRequestMapper MapperModule$lambda$97$lambda$69(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioDisinvestmentRequestMapper((PortfolioDisinvestmentRequestStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioDisinvestmentRequestStatusMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioDisinvestmentRequestStatusMapper MapperModule$lambda$97$lambda$70(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioDisinvestmentRequestStatusMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioRecommendationsMapper MapperModule$lambda$97$lambda$71(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioRecommendationsMapper((PortfolioSuitabilityMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioSuitabilityMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioRecommendationsCostsAndChargesMapper MapperModule$lambda$97$lambda$72(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioRecommendationsCostsAndChargesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioRecommendationsExAnteSuitabilityReportMapper MapperModule$lambda$97$lambda$73(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioRecommendationsExAnteSuitabilityReportMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioSuitabilityMapper MapperModule$lambda$97$lambda$74(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioSuitabilityMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioTypeMapper MapperModule$lambda$97$lambda$75(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioTypeMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductMapper MapperModule$lambda$97$lambda$76(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProductMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserRequiredActionMapper MapperModule$lambda$97$lambda$77(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserRequiredActionMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecurringContributionMapper MapperModule$lambda$97$lambda$78(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecurringContributionMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformMapper MapperModule$lambda$97$lambda$79(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PlatformMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SeriesMapper MapperModule$lambda$97$lambda$80(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SeriesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeFramedSeriesMapper MapperModule$lambda$97$lambda$81(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TimeFramedSeriesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioHistoricalAnnualizedPerformanceMapper MapperModule$lambda$97$lambda$82(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioHistoricalAnnualizedPerformanceMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioMarketValueBreakdownMapper MapperModule$lambda$97$lambda$83(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioMarketValueBreakdownMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioPromotionInterestsMapper MapperModule$lambda$97$lambda$84(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioPromotionInterestsMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountSeriesMapper MapperModule$lambda$97$lambda$85(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AccountSeriesMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserMapper MapperModule$lambda$97$lambda$86(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransferMapper MapperModule$lambda$97$lambda$87(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TransferMapper("https://api.moneyfarm.com/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BenchmarkMapper MapperModule$lambda$97$lambda$88(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BenchmarkMapper((ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BenchmarkPerformanceHistoryMapper MapperModule$lambda$97$lambda$89(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BenchmarkPerformanceHistoryMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FindCheckTransferMapper MapperModule$lambda$97$lambda$90(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FindCheckTransferMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FindCheckTransferRequestMapper MapperModule$lambda$97$lambda$91(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FindCheckTransferRequestMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserSignatureMapper MapperModule$lambda$97$lambda$92(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserSignatureMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TermsAndConditionsMapper MapperModule$lambda$97$lambda$93(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TermsAndConditionsMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderMapper MapperModule$lambda$97$lambda$94(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProviderMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioApplicationRequestMapper MapperModule$lambda$97$lambda$95(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioApplicationRequestMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioReportMapper MapperModule$lambda$97$lambda$96(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioReportMapper();
    }

    public static final Module getRepositoryModule() {
        return RepositoryModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepositoryModule$lambda$119(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioRepository RepositoryModule$lambda$119$lambda$98;
                RepositoryModule$lambda$119$lambda$98 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$98((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$98;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioRepository.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PaymentRepository RepositoryModule$lambda$119$lambda$99;
                RepositoryModule$lambda$119$lambda$99 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$99((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$99;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SippRepository RepositoryModule$lambda$119$lambda$100;
                RepositoryModule$lambda$119$lambda$100 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$100((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$100;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SippRepository.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppointmentRepository RepositoryModule$lambda$119$lambda$101;
                RepositoryModule$lambda$119$lambda$101 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$101((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$101;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentRepository.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioRecommendationRepository RepositoryModule$lambda$119$lambda$102;
                RepositoryModule$lambda$119$lambda$102 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$102((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$102;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioRecommendationRepository.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InstrumentRepository RepositoryModule$lambda$119$lambda$103;
                RepositoryModule$lambda$119$lambda$103 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$103((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$103;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserRepository RepositoryModule$lambda$119$lambda$104;
                RepositoryModule$lambda$119$lambda$104 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$104((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$104;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserRepository.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AccountRepository RepositoryModule$lambda$119$lambda$105;
                RepositoryModule$lambda$119$lambda$105 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$105((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$105;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountRepository.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AllowanceRepository RepositoryModule$lambda$119$lambda$106;
                RepositoryModule$lambda$119$lambda$106 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$106((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$106;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AllowanceRepository.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TradingRepository RepositoryModule$lambda$119$lambda$107;
                RepositoryModule$lambda$119$lambda$107 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$107((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$107;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingRepository.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InstrumentTradingRulesRepository RepositoryModule$lambda$119$lambda$108;
                RepositoryModule$lambda$119$lambda$108 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$108((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$108;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentTradingRulesRepository.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        new KoinDefinition(module, factoryInstanceFactory11);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PackagesRepository RepositoryModule$lambda$119$lambda$109;
                RepositoryModule$lambda$119$lambda$109 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$109((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$109;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PackagesRepository.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        new KoinDefinition(module, factoryInstanceFactory12);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductsRepository RepositoryModule$lambda$119$lambda$110;
                RepositoryModule$lambda$119$lambda$110 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$110((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$110;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductsRepository.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        new KoinDefinition(module, factoryInstanceFactory13);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda55
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PromotionsRepository RepositoryModule$lambda$119$lambda$111;
                RepositoryModule$lambda$119$lambda$111 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$111((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$111;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PromotionsRepository.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        new KoinDefinition(module, factoryInstanceFactory14);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda66
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                LifeInsuranceRepository RepositoryModule$lambda$119$lambda$112;
                RepositoryModule$lambda$119$lambda$112 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$112((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$112;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceRepository.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        new KoinDefinition(module, factoryInstanceFactory15);
        Function2 function216 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda77
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ReportRepository RepositoryModule$lambda$119$lambda$113;
                RepositoryModule$lambda$119$lambda$113 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$113((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$113;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ReportRepository.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        new KoinDefinition(module, factoryInstanceFactory16);
        Function2 function217 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserSignatureRepository RepositoryModule$lambda$119$lambda$114;
                RepositoryModule$lambda$119$lambda$114 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$114((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$114;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserSignatureRepository.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        new KoinDefinition(module, factoryInstanceFactory17);
        Function2 function218 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PensionRepository RepositoryModule$lambda$119$lambda$115;
                RepositoryModule$lambda$119$lambda$115 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$115((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$115;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PensionRepository.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        new KoinDefinition(module, factoryInstanceFactory18);
        Function2 function219 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PensionInboxRepository RepositoryModule$lambda$119$lambda$116;
                RepositoryModule$lambda$119$lambda$116 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$116((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$116;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PensionInboxRepository.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        new KoinDefinition(module, factoryInstanceFactory19);
        Function2 function220 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TransferIsaRepository RepositoryModule$lambda$119$lambda$117;
                RepositoryModule$lambda$119$lambda$117 = KoinDataModulesKt.RepositoryModule$lambda$119$lambda$117((Scope) obj, (ParametersHolder) obj2);
                return RepositoryModule$lambda$119$lambda$117;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransferIsaRepository.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        new KoinDefinition(module, factoryInstanceFactory20);
        Function2<Scope, ParametersHolder, ForeignTaxFormRepositoryImpl> function221 = new Function2<Scope, ParametersHolder, ForeignTaxFormRepositoryImpl>() { // from class: com.moneyfarm.data.KoinDataModulesKt$RepositoryModule$lambda$119$$inlined$singleOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final ForeignTaxFormRepositoryImpl invoke(Scope single, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = single.get(Reflection.getOrCreateKotlinClass(Context.class), null, null);
                Object obj2 = single.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null);
                Object obj3 = single.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null);
                Object obj4 = single.get(Reflection.getOrCreateKotlinClass(TaxReliefMapper.class), null, null);
                Object obj5 = single.get(Reflection.getOrCreateKotlinClass(AvailableTaxReliefDocumentMapper.class), null, null);
                Object obj6 = single.get(Reflection.getOrCreateKotlinClass(CitizenshipMapper.class), null, null);
                Object obj7 = single.get(Reflection.getOrCreateKotlinClass(TaxResidenceMapper.class), null, null);
                return new ForeignTaxFormRepositoryImpl((Context) obj, (ApiExceptionMapper) obj2, (ErrorTracker) obj3, (TaxReliefMapper) obj4, (AvailableTaxReliefDocumentMapper) obj5, (CitizenshipMapper) obj6, (TaxResidenceMapper) obj7, (UserDataSource) single.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (MfClientManagerDelegate) single.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null));
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ForeignTaxFormRepositoryImpl.class), null, function221, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        DefinitionBindingKt.bind(OptionDSLKt.onOptions(new KoinDefinition(module, singleInstanceFactory2), null), Reflection.getOrCreateKotlinClass(ForeignTaxFormRepository.class));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioRepository RepositoryModule$lambda$119$lambda$98(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (PortfolioMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioMapper.class), null, null), (PortfolioPerformanceMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioPerformanceMapper.class), null, null), (PortfolioApplicationMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioApplicationMapper.class), null, null), (PortfolioApplicationStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioApplicationStatusMapper.class), null, null), (SeriesMapper) factory.get(Reflection.getOrCreateKotlinClass(SeriesMapper.class), null, null), (TimeFramedSeriesMapper) factory.get(Reflection.getOrCreateKotlinClass(TimeFramedSeriesMapper.class), null, null), (PortfolioHistoricalAnnualizedPerformanceMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioHistoricalAnnualizedPerformanceMapper.class), null, null), (PortfolioMarketValueBreakdownMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioMarketValueBreakdownMapper.class), null, null), (PortfolioDisinvestmentRequestMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioDisinvestmentRequestMapper.class), null, null), (PortfolioDisinvestmentRequestStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioDisinvestmentRequestStatusMapper.class), null, null), (ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null), (BenchmarkMapper) factory.get(Reflection.getOrCreateKotlinClass(BenchmarkMapper.class), null, null), (BenchmarkPerformanceHistoryMapper) factory.get(Reflection.getOrCreateKotlinClass(BenchmarkPerformanceHistoryMapper.class), null, null), (PortfolioPromotionInterestsMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioPromotionInterestsMapper.class), null, null), (PortfolioApplicationRequestMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioApplicationRequestMapper.class), null, null), (PortfolioReportMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioReportMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PortfolioRecommendationRepository RepositoryModule$lambda$119$lambda$102(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PortfolioRecommendationRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null), (InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (PortfolioRecommendationsMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationsMapper.class), null, null), (ModelPortfolioMapper) factory.get(Reflection.getOrCreateKotlinClass(ModelPortfolioMapper.class), null, null), (ExpectedPerformancesMapper) factory.get(Reflection.getOrCreateKotlinClass(ExpectedPerformancesMapper.class), null, null), (ModelPortfolioComponentsMapper) factory.get(Reflection.getOrCreateKotlinClass(ModelPortfolioComponentsMapper.class), null, null), (PortfolioRecommendationsCostsAndChargesMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationsCostsAndChargesMapper.class), null, null), (PortfolioRecommendationsExAnteSuitabilityReportMapper) factory.get(Reflection.getOrCreateKotlinClass(PortfolioRecommendationsExAnteSuitabilityReportMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentRepository RepositoryModule$lambda$119$lambda$103(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InstrumentRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (DetailedInstrumentMapper) factory.get(Reflection.getOrCreateKotlinClass(DetailedInstrumentMapper.class), null, null), null, null, null, null, null, null, (CacheService) factory.get(Reflection.getOrCreateKotlinClass(CacheService.class), QualifierKt.named(Reflection.typeOf(DetailedInstrumentEntity.class).toString()), null), (CacheService) factory.get(Reflection.getOrCreateKotlinClass(CacheService.class), QualifierKt.named(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(HistoryMarketPriceEntity.class))).toString()), null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserRepository RepositoryModule$lambda$119$lambda$104(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (UserMapper) factory.get(Reflection.getOrCreateKotlinClass(UserMapper.class), null, null), (UserRequiredActionMapper) factory.get(Reflection.getOrCreateKotlinClass(UserRequiredActionMapper.class), null, null), (DocumentsMapper) factory.get(Reflection.getOrCreateKotlinClass(DocumentsMapper.class), null, null), (DocumentTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(DocumentTypeMapper.class), null, null), (IdentificationDocumentsResponseMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentsResponseMapper.class), null, null), (IdentificationDocumentStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentStatusMapper.class), null, null), (IdentificationDocumentTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentTypeMapper.class), null, null), (IdentificationDocumentRequestTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentRequestTypeMapper.class), null, null), (PerformanceTracer) factory.get(Reflection.getOrCreateKotlinClass(PerformanceTracer.class), null, null), (PersonalDetailsStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PersonalDetailsStatusMapper.class), null, null), (TermsAndConditionsMapper) factory.get(Reflection.getOrCreateKotlinClass(TermsAndConditionsMapper.class), null, null), (ConsultantMapper) factory.get(Reflection.getOrCreateKotlinClass(ConsultantMapper.class), null, null), Dispatchers.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountRepository RepositoryModule$lambda$119$lambda$105(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AccountRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (AccountMapper) factory.get(Reflection.getOrCreateKotlinClass(AccountMapper.class), null, null), (AccountSeriesMapper) factory.get(Reflection.getOrCreateKotlinClass(AccountSeriesMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AllowanceRepository RepositoryModule$lambda$119$lambda$106(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AllowanceRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (AllowanceMapper) factory.get(Reflection.getOrCreateKotlinClass(AllowanceMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentTradingRulesRepository RepositoryModule$lambda$119$lambda$108(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InstrumentTradingRulesRepositoryDetailedImpl((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesRepository RepositoryModule$lambda$119$lambda$109(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PackagesRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (PackagesMapper) factory.get(Reflection.getOrCreateKotlinClass(PackagesMapper.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductsRepository RepositoryModule$lambda$119$lambda$110(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProductsRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ProductsMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductsMapper.class), null, null), (CacheService) factory.get(Reflection.getOrCreateKotlinClass(CacheService.class), QualifierKt.named(Reflection.typeOf(PortfolioConstraintCreation[].class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PortfolioConstraintCreation.class))).toString()), null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PromotionsRepository RepositoryModule$lambda$119$lambda$111(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PromotionsRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifeInsuranceRepository RepositoryModule$lambda$119$lambda$112(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new LifeInsuranceRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (LifeInsuranceResponseMapper) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceResponseMapper.class), null, null), (PatchLifeInsuranceEntityMapper) factory.get(Reflection.getOrCreateKotlinClass(PatchLifeInsuranceEntityMapper.class), null, null), (LifeInsuranceLegalRequirementsResponseMapper) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceLegalRequirementsResponseMapper.class), null, null), (UpdateLifeInsuranceLegalRequirementsEntityMapper) factory.get(Reflection.getOrCreateKotlinClass(UpdateLifeInsuranceLegalRequirementsEntityMapper.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReportRepository RepositoryModule$lambda$119$lambda$113(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ReportRepositoryImpl((ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null));
    }

    public static final Module getApiModule() {
        return ApiModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiModule$lambda$123(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RefreshTokenRepository ApiModule$lambda$123$lambda$120;
                ApiModule$lambda$123$lambda$120 = KoinDataModulesKt.ApiModule$lambda$123$lambda$120((Scope) obj, (ParametersHolder) obj2);
                return ApiModule$lambda$123$lambda$120;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RefreshTokenRepository.class), null, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfClientManagerDelegate ApiModule$lambda$123$lambda$121;
                ApiModule$lambda$123$lambda$121 = KoinDataModulesKt.ApiModule$lambda$123$lambda$121((Scope) obj, (ParametersHolder) obj2);
                return ApiModule$lambda$123$lambda$121;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfClientManager ApiModule$lambda$123$lambda$122;
                ApiModule$lambda$123$lambda$122 = KoinDataModulesKt.ApiModule$lambda$123$lambda$122((Scope) obj, (ParametersHolder) obj2);
                return ApiModule$lambda$123$lambda$122;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfClientManager.class), null, function23, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RefreshTokenRepository ApiModule$lambda$123$lambda$120(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RefreshTokenRepository((SharedPreferences) single.get(Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, null));
    }

    public static final List<Module> getDataModules() {
        return DataModules;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ManagementFeesMapper MapperModule$lambda$97$lambda$40(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ManagementFeesMapper((InvestmentStyleMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null), (InvestmentAllocationMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null), (ProductMapper) factory.get(Reflection.getOrCreateKotlinClass(ProductMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapperModule$lambda$97(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2<Scope, ParametersHolder, AccountProductMapper> function2 = new Function2<Scope, ParametersHolder, AccountProductMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final AccountProductMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AccountProductMapper((InvestmentStrategyMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentStrategyMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountProductMapper.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory), null);
        Function2<Scope, ParametersHolder, AccountMapper> function22 = new Function2<Scope, ParametersHolder, AccountMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final AccountMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AccountMapper((AccountProductMapper) factory.get(Reflection.getOrCreateKotlinClass(AccountProductMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountMapper.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory2), null);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AllowanceMapper MapperModule$lambda$97$lambda$11;
                MapperModule$lambda$97$lambda$11 = KoinDataModulesKt.MapperModule$lambda$97$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$11;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AllowanceMapper.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2<Scope, ParametersHolder, InvestmentStrategyMapper> function24 = new Function2<Scope, ParametersHolder, InvestmentStrategyMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final InvestmentStrategyMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InvestmentStrategyMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentStrategyMapper.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory4), null);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ApiExceptionMapper MapperModule$lambda$97$lambda$13;
                MapperModule$lambda$97$lambda$13 = KoinDataModulesKt.MapperModule$lambda$97$lambda$13((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$13;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2<Scope, ParametersHolder, AppointmentMapper> function26 = new Function2<Scope, ParametersHolder, AppointmentMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$4
            @Override // kotlin.jvm.functions.Function2
            public final AppointmentMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(AppointmentCategoryTypeMapper.class), null, null);
                return new AppointmentMapper((AppointmentCategoryTypeMapper) obj, (AppointmentCallTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(AppointmentCallTypeMapper.class), null, null), (AppointmentHostTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(AppointmentHostTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentMapper.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory6), null);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppointmentCategoryMapper MapperModule$lambda$97$lambda$15;
                MapperModule$lambda$97$lambda$15 = KoinDataModulesKt.MapperModule$lambda$97$lambda$15((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$15;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentCategoryMapper.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppointmentCategoryTypeMapper MapperModule$lambda$97$lambda$16;
                MapperModule$lambda$97$lambda$16 = KoinDataModulesKt.MapperModule$lambda$97$lambda$16((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$16;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentCategoryTypeMapper.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda61
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppointmentCallTypeMapper MapperModule$lambda$97$lambda$17;
                MapperModule$lambda$97$lambda$17 = KoinDataModulesKt.MapperModule$lambda$97$lambda$17((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$17;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentCallTypeMapper.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda68
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppointmentHostTypeMapper MapperModule$lambda$97$lambda$18;
                MapperModule$lambda$97$lambda$18 = KoinDataModulesKt.MapperModule$lambda$97$lambda$18((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$18;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppointmentHostTypeMapper.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda69
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BankAccountMapper MapperModule$lambda$97$lambda$19;
                MapperModule$lambda$97$lambda$19 = KoinDataModulesKt.MapperModule$lambda$97$lambda$19((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$19;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BankAccountMapper.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        new KoinDefinition(module, factoryInstanceFactory11);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda70
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ConsultantMapper MapperModule$lambda$97$lambda$20;
                MapperModule$lambda$97$lambda$20 = KoinDataModulesKt.MapperModule$lambda$97$lambda$20((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$20;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory12 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ConsultantMapper.class), null, function212, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory12);
        new KoinDefinition(module, factoryInstanceFactory12);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DetailedInstrumentMapper MapperModule$lambda$97$lambda$21;
                MapperModule$lambda$97$lambda$21 = KoinDataModulesKt.MapperModule$lambda$97$lambda$21((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$21;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory13 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DetailedInstrumentMapper.class), null, function213, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory13);
        new KoinDefinition(module, factoryInstanceFactory13);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DocumentTypeMapper MapperModule$lambda$97$lambda$22;
                MapperModule$lambda$97$lambda$22 = KoinDataModulesKt.MapperModule$lambda$97$lambda$22((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$22;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory14 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DocumentTypeMapper.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory14);
        new KoinDefinition(module, factoryInstanceFactory14);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DocumentsMapper MapperModule$lambda$97$lambda$23;
                MapperModule$lambda$97$lambda$23 = KoinDataModulesKt.MapperModule$lambda$97$lambda$23((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$23;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory15 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(DocumentsMapper.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory15);
        new KoinDefinition(module, factoryInstanceFactory15);
        Function2<Scope, ParametersHolder, CitizenshipIdentifierMapper> function216 = new Function2<Scope, ParametersHolder, CitizenshipIdentifierMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$5
            @Override // kotlin.jvm.functions.Function2
            public final CitizenshipIdentifierMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CitizenshipIdentifierMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory16 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CitizenshipIdentifierMapper.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory16);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory16), null);
        Function2<Scope, ParametersHolder, CitizenshipMapper> function217 = new Function2<Scope, ParametersHolder, CitizenshipMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$6
            @Override // kotlin.jvm.functions.Function2
            public final CitizenshipMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CitizenshipMapper((CitizenshipIdentifierMapper) factory.get(Reflection.getOrCreateKotlinClass(CitizenshipIdentifierMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory17 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CitizenshipMapper.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory17);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory17), null);
        Function2<Scope, ParametersHolder, TaxResidenceMapper> function218 = new Function2<Scope, ParametersHolder, TaxResidenceMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$7
            @Override // kotlin.jvm.functions.Function2
            public final TaxResidenceMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TaxResidenceMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory18 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TaxResidenceMapper.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory18);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory18), null);
        Function2<Scope, ParametersHolder, AvailableTaxReliefDocumentMapper> function219 = new Function2<Scope, ParametersHolder, AvailableTaxReliefDocumentMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$8
            @Override // kotlin.jvm.functions.Function2
            public final AvailableTaxReliefDocumentMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AvailableTaxReliefDocumentMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory19 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AvailableTaxReliefDocumentMapper.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory19);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory19), null);
        Function2<Scope, ParametersHolder, TaxReliefMapper> function220 = new Function2<Scope, ParametersHolder, TaxReliefMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$9
            @Override // kotlin.jvm.functions.Function2
            public final TaxReliefMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TaxReliefMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory20 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TaxReliefMapper.class), null, function220, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory20);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory20), null);
        Function2<Scope, ParametersHolder, IdentificationDocumentStatusMapper> function221 = new Function2<Scope, ParametersHolder, IdentificationDocumentStatusMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$10
            @Override // kotlin.jvm.functions.Function2
            public final IdentificationDocumentStatusMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new IdentificationDocumentStatusMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory21 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IdentificationDocumentStatusMapper.class), null, function221, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory21);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory21), null);
        Function2<Scope, ParametersHolder, IdentificationDocumentTypeMapper> function222 = new Function2<Scope, ParametersHolder, IdentificationDocumentTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$11
            @Override // kotlin.jvm.functions.Function2
            public final IdentificationDocumentTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new IdentificationDocumentTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory22 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IdentificationDocumentTypeMapper.class), null, function222, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory22);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory22), null);
        Function2<Scope, ParametersHolder, IdentificationDocumentRequestTypeMapper> function223 = new Function2<Scope, ParametersHolder, IdentificationDocumentRequestTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$12
            @Override // kotlin.jvm.functions.Function2
            public final IdentificationDocumentRequestTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new IdentificationDocumentRequestTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory23 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IdentificationDocumentRequestTypeMapper.class), null, function223, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory23);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory23), null);
        Function2<Scope, ParametersHolder, IdentificationDocumentsResponseMapper> function224 = new Function2<Scope, ParametersHolder, IdentificationDocumentsResponseMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$13
            @Override // kotlin.jvm.functions.Function2
            public final IdentificationDocumentsResponseMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new IdentificationDocumentsResponseMapper((IdentificationDocumentStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentStatusMapper.class), null, null), (IdentificationDocumentTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(IdentificationDocumentTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory24 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IdentificationDocumentsResponseMapper.class), null, function224, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory24);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory24), null);
        Function2 function225 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ExpectedPerformancesMapper MapperModule$lambda$97$lambda$33;
                MapperModule$lambda$97$lambda$33 = KoinDataModulesKt.MapperModule$lambda$97$lambda$33((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$33;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory25 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ExpectedPerformancesMapper.class), null, function225, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory25);
        new KoinDefinition(module, factoryInstanceFactory25);
        Function2 function226 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InvestmentStyleMapper MapperModule$lambda$97$lambda$34;
                MapperModule$lambda$97$lambda$34 = KoinDataModulesKt.MapperModule$lambda$97$lambda$34((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$34;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory26 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, function226, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory26);
        new KoinDefinition(module, factoryInstanceFactory26);
        Function2 function227 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InvestmentAllocationMapper MapperModule$lambda$97$lambda$35;
                MapperModule$lambda$97$lambda$35 = KoinDataModulesKt.MapperModule$lambda$97$lambda$35((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$35;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory27 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, function227, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory27);
        new KoinDefinition(module, factoryInstanceFactory27);
        Function2 function228 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InstrumentAssetTypeMapper MapperModule$lambda$97$lambda$36;
                MapperModule$lambda$97$lambda$36 = KoinDataModulesKt.MapperModule$lambda$97$lambda$36((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$36;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory28 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InstrumentAssetTypeMapper.class), null, function228, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory28);
        new KoinDefinition(module, factoryInstanceFactory28);
        Function2<Scope, ParametersHolder, TradingTypeMapper> function229 = new Function2<Scope, ParametersHolder, TradingTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$14
            @Override // kotlin.jvm.functions.Function2
            public final TradingTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new TradingTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory29 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TradingTypeMapper.class), null, function229, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory29);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory29), null);
        Function2<Scope, ParametersHolder, InvestmentOrdersMapper> function230 = new Function2<Scope, ParametersHolder, InvestmentOrdersMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$15
            @Override // kotlin.jvm.functions.Function2
            public final InvestmentOrdersMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InvestmentOrdersMapper((InvestmentOrderFrequencyMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentOrderFrequencyMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory30 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentOrdersMapper.class), null, function230, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory30);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory30), null);
        Function2 function231 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InvoicesMapper MapperModule$lambda$97$lambda$39;
                MapperModule$lambda$97$lambda$39 = KoinDataModulesKt.MapperModule$lambda$97$lambda$39((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$39;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory31 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoicesMapper.class), null, function231, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory31);
        new KoinDefinition(module, factoryInstanceFactory31);
        Function2 function232 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ManagementFeesMapper MapperModule$lambda$97$lambda$40;
                MapperModule$lambda$97$lambda$40 = KoinDataModulesKt.MapperModule$lambda$97$lambda$40((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$40;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory32 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ManagementFeesMapper.class), null, function232, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory32);
        new KoinDefinition(module, factoryInstanceFactory32);
        Function2 function233 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ModelPortfolioComponentsMapper MapperModule$lambda$97$lambda$41;
                MapperModule$lambda$97$lambda$41 = KoinDataModulesKt.MapperModule$lambda$97$lambda$41((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$41;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory33 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ModelPortfolioComponentsMapper.class), null, function233, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory33);
        new KoinDefinition(module, factoryInstanceFactory33);
        Function2 function234 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ModelPortfolioBreakdownMapper MapperModule$lambda$97$lambda$42;
                MapperModule$lambda$97$lambda$42 = KoinDataModulesKt.MapperModule$lambda$97$lambda$42((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$42;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory34 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ModelPortfolioBreakdownMapper.class), null, function234, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory34);
        new KoinDefinition(module, factoryInstanceFactory34);
        Function2 function235 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ModelPortfolioMapper MapperModule$lambda$97$lambda$43;
                MapperModule$lambda$97$lambda$43 = KoinDataModulesKt.MapperModule$lambda$97$lambda$43((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$43;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory35 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ModelPortfolioMapper.class), null, function235, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory35);
        new KoinDefinition(module, factoryInstanceFactory35);
        Function2 function236 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioPerformanceMapper MapperModule$lambda$97$lambda$44;
                MapperModule$lambda$97$lambda$44 = KoinDataModulesKt.MapperModule$lambda$97$lambda$44((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$44;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory36 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioPerformanceMapper.class), null, function236, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory36);
        new KoinDefinition(module, factoryInstanceFactory36);
        Function2 function237 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PaymentsMapper MapperModule$lambda$97$lambda$45;
                MapperModule$lambda$97$lambda$45 = KoinDataModulesKt.MapperModule$lambda$97$lambda$45((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$45;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory37 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentsMapper.class), null, function237, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory37);
        new KoinDefinition(module, factoryInstanceFactory37);
        Function2 function238 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductsMapper MapperModule$lambda$97$lambda$46;
                MapperModule$lambda$97$lambda$46 = KoinDataModulesKt.MapperModule$lambda$97$lambda$46((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$46;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory38 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductsMapper.class), null, function238, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory38);
        new KoinDefinition(module, factoryInstanceFactory38);
        Function2 function239 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PackagesMapper MapperModule$lambda$97$lambda$47;
                MapperModule$lambda$97$lambda$47 = KoinDataModulesKt.MapperModule$lambda$97$lambda$47((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$47;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory39 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PackagesMapper.class), null, function239, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory39);
        new KoinDefinition(module, factoryInstanceFactory39);
        Function2<Scope, ParametersHolder, PaymentOrderPaymentMethodMapper> function240 = new Function2<Scope, ParametersHolder, PaymentOrderPaymentMethodMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$16
            @Override // kotlin.jvm.functions.Function2
            public final PaymentOrderPaymentMethodMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PaymentOrderPaymentMethodMapper((PaymentMethodTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentMethodTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory40 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderPaymentMethodMapper.class), null, function240, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory40);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory40), null);
        Function2<Scope, ParametersHolder, PaymentMethodTypeMapper> function241 = new Function2<Scope, ParametersHolder, PaymentMethodTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$17
            @Override // kotlin.jvm.functions.Function2
            public final PaymentMethodTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PaymentMethodTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory41 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentMethodTypeMapper.class), null, function241, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory41);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory41), null);
        Function2<Scope, ParametersHolder, PaymentOrderFrequencyTypeMapper> function242 = new Function2<Scope, ParametersHolder, PaymentOrderFrequencyTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$18
            @Override // kotlin.jvm.functions.Function2
            public final PaymentOrderFrequencyTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PaymentOrderFrequencyTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory42 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyTypeMapper.class), null, function242, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory42);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory42), null);
        Function2<Scope, ParametersHolder, PaymentOrderFrequencyMapper> function243 = new Function2<Scope, ParametersHolder, PaymentOrderFrequencyMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$19
            @Override // kotlin.jvm.functions.Function2
            public final PaymentOrderFrequencyMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PaymentOrderFrequencyMapper((PaymentOrderFrequencyTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory43 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyMapper.class), null, function243, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory43);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory43), null);
        Function2<Scope, ParametersHolder, PaymentOrderStatusMapper> function244 = new Function2<Scope, ParametersHolder, PaymentOrderStatusMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$20
            @Override // kotlin.jvm.functions.Function2
            public final PaymentOrderStatusMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PaymentOrderStatusMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory44 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderStatusMapper.class), null, function244, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory44);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory44), null);
        Function2<Scope, ParametersHolder, PaymentOrderMapper> function245 = new Function2<Scope, ParametersHolder, PaymentOrderMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$21
            @Override // kotlin.jvm.functions.Function2
            public final PaymentOrderMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderPaymentMethodMapper.class), null, null);
                return new PaymentOrderMapper((PaymentOrderPaymentMethodMapper) obj, (PaymentOrderFrequencyMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyMapper.class), null, null), (PaymentOrderStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderStatusMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory45 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PaymentOrderMapper.class), null, function245, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory45);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory45), null);
        Function2<Scope, ParametersHolder, CreatePaymentOrderRequestMapper> function246 = new Function2<Scope, ParametersHolder, CreatePaymentOrderRequestMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$22
            @Override // kotlin.jvm.functions.Function2
            public final CreatePaymentOrderRequestMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CreatePaymentOrderRequestMapper((PaymentOrderPaymentMethodMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderPaymentMethodMapper.class), null, null), (PaymentOrderFrequencyMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory46 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CreatePaymentOrderRequestMapper.class), null, function246, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory46);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory46), null);
        Function2<Scope, ParametersHolder, InvestmentOrderFrequencyMapper> function247 = new Function2<Scope, ParametersHolder, InvestmentOrderFrequencyMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$23
            @Override // kotlin.jvm.functions.Function2
            public final InvestmentOrderFrequencyMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new InvestmentOrderFrequencyMapper((PaymentOrderFrequencyTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory47 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvestmentOrderFrequencyMapper.class), null, function247, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory47);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory47), null);
        Function2<Scope, ParametersHolder, CreateInvestmentOrderRequestMapper> function248 = new Function2<Scope, ParametersHolder, CreateInvestmentOrderRequestMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$24
            @Override // kotlin.jvm.functions.Function2
            public final CreateInvestmentOrderRequestMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CreateInvestmentOrderRequestMapper((InvestmentOrderFrequencyMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentOrderFrequencyMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory48 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CreateInvestmentOrderRequestMapper.class), null, function248, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory48);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory48), null);
        Function2<Scope, ParametersHolder, LifeInsuranceResponseMapper> function249 = new Function2<Scope, ParametersHolder, LifeInsuranceResponseMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$25
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceResponseMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceResponseMapper((LifeInsuranceResponseStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceResponseStatusMapper.class), null, null), (LifeInsuranceResponsePolicyTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(LifeInsuranceResponsePolicyTypeMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory49 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceResponseMapper.class), null, function249, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory49);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory49), null);
        Function2<Scope, ParametersHolder, LifeInsuranceResponseStatusMapper> function250 = new Function2<Scope, ParametersHolder, LifeInsuranceResponseStatusMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$26
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceResponseStatusMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceResponseStatusMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory50 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceResponseStatusMapper.class), null, function250, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory50);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory50), null);
        Function2<Scope, ParametersHolder, LifeInsuranceResponsePolicyTypeMapper> function251 = new Function2<Scope, ParametersHolder, LifeInsuranceResponsePolicyTypeMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$27
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceResponsePolicyTypeMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceResponsePolicyTypeMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory51 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceResponsePolicyTypeMapper.class), null, function251, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory51);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory51), null);
        Function2<Scope, ParametersHolder, LifeInsuranceLegalRequirementsResponseMapper> function252 = new Function2<Scope, ParametersHolder, LifeInsuranceLegalRequirementsResponseMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$28
            @Override // kotlin.jvm.functions.Function2
            public final LifeInsuranceLegalRequirementsResponseMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new LifeInsuranceLegalRequirementsResponseMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory52 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(LifeInsuranceLegalRequirementsResponseMapper.class), null, function252, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory52);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory52), null);
        Function2<Scope, ParametersHolder, NewTransferMapper> function253 = new Function2<Scope, ParametersHolder, NewTransferMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$29
            @Override // kotlin.jvm.functions.Function2
            public final NewTransferMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new NewTransferMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory53 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(NewTransferMapper.class), null, function253, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory53);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory53), null);
        Function2<Scope, ParametersHolder, UpdateLifeInsuranceLegalRequirementsEntityMapper> function254 = new Function2<Scope, ParametersHolder, UpdateLifeInsuranceLegalRequirementsEntityMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$30
            @Override // kotlin.jvm.functions.Function2
            public final UpdateLifeInsuranceLegalRequirementsEntityMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new UpdateLifeInsuranceLegalRequirementsEntityMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory54 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UpdateLifeInsuranceLegalRequirementsEntityMapper.class), null, function254, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory54);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory54), null);
        Function2<Scope, ParametersHolder, PatchLifeInsuranceEntityMapper> function255 = new Function2<Scope, ParametersHolder, PatchLifeInsuranceEntityMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$31
            @Override // kotlin.jvm.functions.Function2
            public final PatchLifeInsuranceEntityMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PatchLifeInsuranceEntityMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory55 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PatchLifeInsuranceEntityMapper.class), null, function255, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory55);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory55), null);
        Function2<Scope, ParametersHolder, PersonalDetailsStatusMapper> function256 = new Function2<Scope, ParametersHolder, PersonalDetailsStatusMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$32
            @Override // kotlin.jvm.functions.Function2
            public final PersonalDetailsStatusMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new PersonalDetailsStatusMapper();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory56 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PersonalDetailsStatusMapper.class), null, function256, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory56);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory56), null);
        Function2<Scope, ParametersHolder, PortfolioMapper> function257 = new Function2<Scope, ParametersHolder, PortfolioMapper>() { // from class: com.moneyfarm.data.KoinDataModulesKt$MapperModule$lambda$97$$inlined$factoryOf$default$33
            @Override // kotlin.jvm.functions.Function2
            public final PortfolioMapper invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = factory.get(Reflection.getOrCreateKotlinClass(PortfolioSuitabilityMapper.class), null, null);
                Object obj2 = factory.get(Reflection.getOrCreateKotlinClass(InvestmentAllocationMapper.class), null, null);
                Object obj3 = factory.get(Reflection.getOrCreateKotlinClass(InvestmentStyleMapper.class), null, null);
                return new PortfolioMapper((PortfolioSuitabilityMapper) obj, (InvestmentAllocationMapper) obj2, (InvestmentStyleMapper) obj3, (InstrumentAssetTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(InstrumentAssetTypeMapper.class), null, null), (AccountProductMapper) factory.get(Reflection.getOrCreateKotlinClass(AccountProductMapper.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory57 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioMapper.class), null, function257, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory57);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory57), null);
        Function2 function258 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioApplicationStatusMapper MapperModule$lambda$97$lambda$66;
                MapperModule$lambda$97$lambda$66 = KoinDataModulesKt.MapperModule$lambda$97$lambda$66((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$66;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory58 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioApplicationStatusMapper.class), null, function258, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory58);
        new KoinDefinition(module, factoryInstanceFactory58);
        Function2 function259 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioApplicationMapper MapperModule$lambda$97$lambda$67;
                MapperModule$lambda$97$lambda$67 = KoinDataModulesKt.MapperModule$lambda$97$lambda$67((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$67;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory59 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioApplicationMapper.class), null, function259, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory59);
        new KoinDefinition(module, factoryInstanceFactory59);
        Function2 function260 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioCompositionMapper MapperModule$lambda$97$lambda$68;
                MapperModule$lambda$97$lambda$68 = KoinDataModulesKt.MapperModule$lambda$97$lambda$68((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$68;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory60 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioCompositionMapper.class), null, function260, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory60);
        new KoinDefinition(module, factoryInstanceFactory60);
        Function2 function261 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioDisinvestmentRequestMapper MapperModule$lambda$97$lambda$69;
                MapperModule$lambda$97$lambda$69 = KoinDataModulesKt.MapperModule$lambda$97$lambda$69((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$69;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory61 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioDisinvestmentRequestMapper.class), null, function261, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory61);
        new KoinDefinition(module, factoryInstanceFactory61);
        Function2 function262 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioDisinvestmentRequestStatusMapper MapperModule$lambda$97$lambda$70;
                MapperModule$lambda$97$lambda$70 = KoinDataModulesKt.MapperModule$lambda$97$lambda$70((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$70;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory62 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioDisinvestmentRequestStatusMapper.class), null, function262, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory62);
        new KoinDefinition(module, factoryInstanceFactory62);
        Function2 function263 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioRecommendationsMapper MapperModule$lambda$97$lambda$71;
                MapperModule$lambda$97$lambda$71 = KoinDataModulesKt.MapperModule$lambda$97$lambda$71((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$71;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory63 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioRecommendationsMapper.class), null, function263, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory63);
        new KoinDefinition(module, factoryInstanceFactory63);
        Function2 function264 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioRecommendationsCostsAndChargesMapper MapperModule$lambda$97$lambda$72;
                MapperModule$lambda$97$lambda$72 = KoinDataModulesKt.MapperModule$lambda$97$lambda$72((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$72;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory64 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioRecommendationsCostsAndChargesMapper.class), null, function264, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory64);
        new KoinDefinition(module, factoryInstanceFactory64);
        Function2 function265 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioRecommendationsExAnteSuitabilityReportMapper MapperModule$lambda$97$lambda$73;
                MapperModule$lambda$97$lambda$73 = KoinDataModulesKt.MapperModule$lambda$97$lambda$73((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$73;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory65 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioRecommendationsExAnteSuitabilityReportMapper.class), null, function265, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory65);
        new KoinDefinition(module, factoryInstanceFactory65);
        Function2 function266 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioSuitabilityMapper MapperModule$lambda$97$lambda$74;
                MapperModule$lambda$97$lambda$74 = KoinDataModulesKt.MapperModule$lambda$97$lambda$74((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$74;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory66 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioSuitabilityMapper.class), null, function266, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory66);
        new KoinDefinition(module, factoryInstanceFactory66);
        Function2 function267 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioTypeMapper MapperModule$lambda$97$lambda$75;
                MapperModule$lambda$97$lambda$75 = KoinDataModulesKt.MapperModule$lambda$97$lambda$75((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$75;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory67 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioTypeMapper.class), null, function267, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory67);
        new KoinDefinition(module, factoryInstanceFactory67);
        Function2 function268 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProductMapper MapperModule$lambda$97$lambda$76;
                MapperModule$lambda$97$lambda$76 = KoinDataModulesKt.MapperModule$lambda$97$lambda$76((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$76;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory68 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProductMapper.class), null, function268, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory68);
        new KoinDefinition(module, factoryInstanceFactory68);
        Function2 function269 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserRequiredActionMapper MapperModule$lambda$97$lambda$77;
                MapperModule$lambda$97$lambda$77 = KoinDataModulesKt.MapperModule$lambda$97$lambda$77((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$77;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory69 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserRequiredActionMapper.class), null, function269, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory69);
        new KoinDefinition(module, factoryInstanceFactory69);
        Function2 function270 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RecurringContributionMapper MapperModule$lambda$97$lambda$78;
                MapperModule$lambda$97$lambda$78 = KoinDataModulesKt.MapperModule$lambda$97$lambda$78((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$78;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory70 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringContributionMapper.class), null, function270, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory70);
        new KoinDefinition(module, factoryInstanceFactory70);
        Function2 function271 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PlatformMapper MapperModule$lambda$97$lambda$79;
                MapperModule$lambda$97$lambda$79 = KoinDataModulesKt.MapperModule$lambda$97$lambda$79((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$79;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory71 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PlatformMapper.class), null, function271, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory71);
        new KoinDefinition(module, factoryInstanceFactory71);
        Function2 function272 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SeriesMapper MapperModule$lambda$97$lambda$80;
                MapperModule$lambda$97$lambda$80 = KoinDataModulesKt.MapperModule$lambda$97$lambda$80((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$80;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory72 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SeriesMapper.class), null, function272, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory72);
        new KoinDefinition(module, factoryInstanceFactory72);
        Function2 function273 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TimeFramedSeriesMapper MapperModule$lambda$97$lambda$81;
                MapperModule$lambda$97$lambda$81 = KoinDataModulesKt.MapperModule$lambda$97$lambda$81((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$81;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory73 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TimeFramedSeriesMapper.class), null, function273, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory73);
        new KoinDefinition(module, factoryInstanceFactory73);
        Function2 function274 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioHistoricalAnnualizedPerformanceMapper MapperModule$lambda$97$lambda$82;
                MapperModule$lambda$97$lambda$82 = KoinDataModulesKt.MapperModule$lambda$97$lambda$82((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$82;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory74 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioHistoricalAnnualizedPerformanceMapper.class), null, function274, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory74);
        new KoinDefinition(module, factoryInstanceFactory74);
        Function2 function275 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda51
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioMarketValueBreakdownMapper MapperModule$lambda$97$lambda$83;
                MapperModule$lambda$97$lambda$83 = KoinDataModulesKt.MapperModule$lambda$97$lambda$83((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$83;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory75 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioMarketValueBreakdownMapper.class), null, function275, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory75);
        new KoinDefinition(module, factoryInstanceFactory75);
        Function2 function276 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioPromotionInterestsMapper MapperModule$lambda$97$lambda$84;
                MapperModule$lambda$97$lambda$84 = KoinDataModulesKt.MapperModule$lambda$97$lambda$84((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$84;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory76 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioPromotionInterestsMapper.class), null, function276, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory76);
        new KoinDefinition(module, factoryInstanceFactory76);
        Function2 function277 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda53
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AccountSeriesMapper MapperModule$lambda$97$lambda$85;
                MapperModule$lambda$97$lambda$85 = KoinDataModulesKt.MapperModule$lambda$97$lambda$85((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$85;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory77 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AccountSeriesMapper.class), null, function277, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory77);
        new KoinDefinition(module, factoryInstanceFactory77);
        Function2 function278 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserMapper MapperModule$lambda$97$lambda$86;
                MapperModule$lambda$97$lambda$86 = KoinDataModulesKt.MapperModule$lambda$97$lambda$86((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$86;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory78 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserMapper.class), null, function278, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory78);
        new KoinDefinition(module, factoryInstanceFactory78);
        Function2 function279 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda56
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TransferMapper MapperModule$lambda$97$lambda$87;
                MapperModule$lambda$97$lambda$87 = KoinDataModulesKt.MapperModule$lambda$97$lambda$87((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$87;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory79 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TransferMapper.class), null, function279, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory79);
        new KoinDefinition(module, factoryInstanceFactory79);
        Function2 function280 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda57
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BenchmarkMapper MapperModule$lambda$97$lambda$88;
                MapperModule$lambda$97$lambda$88 = KoinDataModulesKt.MapperModule$lambda$97$lambda$88((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$88;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory80 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BenchmarkMapper.class), null, function280, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory80);
        new KoinDefinition(module, factoryInstanceFactory80);
        Function2 function281 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda58
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BenchmarkPerformanceHistoryMapper MapperModule$lambda$97$lambda$89;
                MapperModule$lambda$97$lambda$89 = KoinDataModulesKt.MapperModule$lambda$97$lambda$89((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$89;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory81 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BenchmarkPerformanceHistoryMapper.class), null, function281, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory81);
        new KoinDefinition(module, factoryInstanceFactory81);
        Function2 function282 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda59
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FindCheckTransferMapper MapperModule$lambda$97$lambda$90;
                MapperModule$lambda$97$lambda$90 = KoinDataModulesKt.MapperModule$lambda$97$lambda$90((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$90;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory82 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FindCheckTransferMapper.class), null, function282, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory82);
        new KoinDefinition(module, factoryInstanceFactory82);
        Function2 function283 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda60
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FindCheckTransferRequestMapper MapperModule$lambda$97$lambda$91;
                MapperModule$lambda$97$lambda$91 = KoinDataModulesKt.MapperModule$lambda$97$lambda$91((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$91;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory83 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FindCheckTransferRequestMapper.class), null, function283, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory83);
        new KoinDefinition(module, factoryInstanceFactory83);
        Function2 function284 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda62
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                UserSignatureMapper MapperModule$lambda$97$lambda$92;
                MapperModule$lambda$97$lambda$92 = KoinDataModulesKt.MapperModule$lambda$97$lambda$92((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$92;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory84 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserSignatureMapper.class), null, function284, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory84);
        new KoinDefinition(module, factoryInstanceFactory84);
        Function2 function285 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda63
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TermsAndConditionsMapper MapperModule$lambda$97$lambda$93;
                MapperModule$lambda$97$lambda$93 = KoinDataModulesKt.MapperModule$lambda$97$lambda$93((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$93;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory85 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TermsAndConditionsMapper.class), null, function285, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory85);
        new KoinDefinition(module, factoryInstanceFactory85);
        Function2 function286 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda64
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ProviderMapper MapperModule$lambda$97$lambda$94;
                MapperModule$lambda$97$lambda$94 = KoinDataModulesKt.MapperModule$lambda$97$lambda$94((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$94;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory86 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ProviderMapper.class), null, function286, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory86);
        new KoinDefinition(module, factoryInstanceFactory86);
        Function2 function287 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda65
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioApplicationRequestMapper MapperModule$lambda$97$lambda$95;
                MapperModule$lambda$97$lambda$95 = KoinDataModulesKt.MapperModule$lambda$97$lambda$95((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$95;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory87 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioApplicationRequestMapper.class), null, function287, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory87);
        new KoinDefinition(module, factoryInstanceFactory87);
        Function2 function288 = new Function2() { // from class: com.moneyfarm.data.KoinDataModulesKt$$ExternalSyntheticLambda67
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PortfolioReportMapper MapperModule$lambda$97$lambda$96;
                MapperModule$lambda$97$lambda$96 = KoinDataModulesKt.MapperModule$lambda$97$lambda$96((Scope) obj, (ParametersHolder) obj2);
                return MapperModule$lambda$97$lambda$96;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory88 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PortfolioReportMapper.class), null, function288, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory88);
        new KoinDefinition(module, factoryInstanceFactory88);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentRepository RepositoryModule$lambda$119$lambda$99(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        MfClientManagerDelegate mfClientManagerDelegate = (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null);
        ErrorTracker errorTracker = (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null);
        ApiExceptionMapper apiExceptionMapper = (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null);
        RecurringContributionMapper recurringContributionMapper = (RecurringContributionMapper) factory.get(Reflection.getOrCreateKotlinClass(RecurringContributionMapper.class), null, null);
        PaymentsMapper paymentsMapper = (PaymentsMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentsMapper.class), null, null);
        ManagementFeesMapper managementFeesMapper = (ManagementFeesMapper) factory.get(Reflection.getOrCreateKotlinClass(ManagementFeesMapper.class), null, null);
        CacheService cacheService = (CacheService) factory.get(Reflection.getOrCreateKotlinClass(CacheService.class), QualifierKt.named(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ManagementFeesEntity.class))).toString()), null);
        InvoicesMapper invoicesMapper = (InvoicesMapper) factory.get(Reflection.getOrCreateKotlinClass(InvoicesMapper.class), null, null);
        PaymentOrderMapper paymentOrderMapper = (PaymentOrderMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderMapper.class), null, null);
        PaymentMethodTypeMapper paymentMethodTypeMapper = (PaymentMethodTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentMethodTypeMapper.class), null, null);
        PaymentOrderStatusMapper paymentOrderStatusMapper = (PaymentOrderStatusMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderStatusMapper.class), null, null);
        return new PaymentRepositoryImpl(mfClientManagerDelegate, errorTracker, apiExceptionMapper, recurringContributionMapper, paymentOrderMapper, (PaymentOrderFrequencyTypeMapper) factory.get(Reflection.getOrCreateKotlinClass(PaymentOrderFrequencyTypeMapper.class), null, null), paymentMethodTypeMapper, paymentOrderStatusMapper, (CreatePaymentOrderRequestMapper) factory.get(Reflection.getOrCreateKotlinClass(CreatePaymentOrderRequestMapper.class), null, null), (InvestmentOrdersMapper) factory.get(Reflection.getOrCreateKotlinClass(InvestmentOrdersMapper.class), null, null), (CreateInvestmentOrderRequestMapper) factory.get(Reflection.getOrCreateKotlinClass(CreateInvestmentOrderRequestMapper.class), null, null), (BankAccountMapper) factory.get(Reflection.getOrCreateKotlinClass(BankAccountMapper.class), null, null), paymentsMapper, cacheService, managementFeesMapper, invoicesMapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SippRepository RepositoryModule$lambda$119$lambda$100(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SippRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (TransferMapper) factory.get(Reflection.getOrCreateKotlinClass(TransferMapper.class), null, null), (NewTransferMapper) factory.get(Reflection.getOrCreateKotlinClass(NewTransferMapper.class), null, null), (ProviderMapper) factory.get(Reflection.getOrCreateKotlinClass(ProviderMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppointmentRepository RepositoryModule$lambda$119$lambda$101(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        MfClientManagerDelegate mfClientManagerDelegate = (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null);
        return new AppointmentRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), mfClientManagerDelegate, (AppointmentMapper) factory.get(Reflection.getOrCreateKotlinClass(AppointmentMapper.class), null, null), (AppointmentCategoryMapper) factory.get(Reflection.getOrCreateKotlinClass(AppointmentCategoryMapper.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TradingRepository RepositoryModule$lambda$119$lambda$107(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TradingRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), new InstrumentAssetTypeMapper(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), 67108860, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserSignatureRepository RepositoryModule$lambda$119$lambda$114(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserSignatureRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PensionRepository RepositoryModule$lambda$119$lambda$115(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PensionRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), null, null, null, 56, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PensionInboxRepository RepositoryModule$lambda$119$lambda$116(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PensionInboxRepositoryImpl((ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null), (MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), null, null, null, null, MenuKt.InTransitionDuration, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TransferIsaRepository RepositoryModule$lambda$119$lambda$117(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        ErrorTracker errorTracker = (ErrorTracker) factory.get(Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, null);
        return new TransferIsaRepositoryImpl((MfClientManagerDelegate) factory.get(Reflection.getOrCreateKotlinClass(MfClientManagerDelegate.class), null, null), null, null, null, null, (ApiExceptionMapper) factory.get(Reflection.getOrCreateKotlinClass(ApiExceptionMapper.class), null, null), errorTracker, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfClientManagerDelegate ApiModule$lambda$123$lambda$121(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return (MfClientManagerDelegate) single.get(Reflection.getOrCreateKotlinClass(MfClientManager.class), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfClientManager ApiModule$lambda$123$lambda$122(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MfClientManager((RefreshTokenRepository) single.get(Reflection.getOrCreateKotlinClass(RefreshTokenRepository.class), null, null), (EnrollmentManager) single.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null), (PlatformManager) single.get(Reflection.getOrCreateKotlinClass(PlatformManager.class), null, null), (PinManager) single.get(Reflection.getOrCreateKotlinClass(PinManager.class), null, null), (AppModuleDelegator) single.get(Reflection.getOrCreateKotlinClass(AppModuleDelegator.class), null, null), (MfClient) single.get(Reflection.getOrCreateKotlinClass(MfClient.class), null, null), (MfClientApiPublic) single.get(Reflection.getOrCreateKotlinClass(MfClientApiPublic.class), null, null), (MfLoginManager) single.get(Reflection.getOrCreateKotlinClass(MfLoginManager.class), null, null));
    }
}
