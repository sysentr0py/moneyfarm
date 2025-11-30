package com.moneyfarm.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.interactor.certificates.GetCertificatePurchaseEligibilityUseCase;
import com.moneyfarm.domain.interactor.certificates.GetCertificatesListUseCase;
import com.moneyfarm.domain.interactor.payment.CombinePaymentOrdersWithBankAccountsUseCase;
import com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.AssetTypeRecurringPlanSupportUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetActiveRecurringTopUpUseCase;
import com.moneyfarm.domain.interactor.recurringOrder.GetRecurringPlanPaymentsUseCase;
import com.moneyfarm.domain.interactor.trading.CalculateEstimatedQuantityUseCase;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.domain.interactor.trading.RecurringOrderNextPurchaseEstimateUseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.domain.repository.UserRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.module.dsl.OptionDSLKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: KoinDomainModules.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"useCasesModule", "Lorg/koin/core/module/Module;", "KoinDomainModules", "", "getKoinDomainModules", "()Ljava/util/List;", "domain_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class KoinDomainModulesKt {
    private static final List<Module> KoinDomainModules;
    private static final Module useCasesModule;

    static {
        Module module$default = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit useCasesModule$lambda$10;
                useCasesModule$lambda$10 = KoinDomainModulesKt.useCasesModule$lambda$10((Module) obj);
                return useCasesModule$lambda$10;
            }
        }, 1, null);
        useCasesModule = module$default;
        KoinDomainModules = CollectionsKt.listOf(module$default);
    }

    public static final List<Module> getKoinDomainModules() {
        return KoinDomainModules;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit useCasesModule$lambda$10(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2<Scope, ParametersHolder, GetCertificatesListUseCase> function2 = new Function2<Scope, ParametersHolder, GetCertificatesListUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$1
            @Override // kotlin.jvm.functions.Function2
            public final GetCertificatesListUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetCertificatesListUseCase((TradingRepository) factory.get(Reflection.getOrCreateKotlinClass(TradingRepository.class), null, null), (InstrumentRepository) factory.get(Reflection.getOrCreateKotlinClass(InstrumentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetCertificatesListUseCase.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory), null);
        Function2<Scope, ParametersHolder, GetCertificatePurchaseEligibilityUseCase> function22 = new Function2<Scope, ParametersHolder, GetCertificatePurchaseEligibilityUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$2
            @Override // kotlin.jvm.functions.Function2
            public final GetCertificatePurchaseEligibilityUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetCertificatePurchaseEligibilityUseCase((UserRepository) factory.get(Reflection.getOrCreateKotlinClass(UserRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetCertificatePurchaseEligibilityUseCase.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory2), null);
        Function2<Scope, ParametersHolder, FindXOProductPortfolioUseCase> function23 = new Function2<Scope, ParametersHolder, FindXOProductPortfolioUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$3
            @Override // kotlin.jvm.functions.Function2
            public final FindXOProductPortfolioUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new FindXOProductPortfolioUseCase((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FindXOProductPortfolioUseCase.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory3), null);
        Function2<Scope, ParametersHolder, CalculateEstimatedQuantityUseCase> function24 = new Function2<Scope, ParametersHolder, CalculateEstimatedQuantityUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$4
            @Override // kotlin.jvm.functions.Function2
            public final CalculateEstimatedQuantityUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CalculateEstimatedQuantityUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CalculateEstimatedQuantityUseCase.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory4), null);
        Function2<Scope, ParametersHolder, RecurringOrderNextPurchaseEstimateUseCase> function25 = new Function2<Scope, ParametersHolder, RecurringOrderNextPurchaseEstimateUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$5
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderNextPurchaseEstimateUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RecurringOrderNextPurchaseEstimateUseCase((CalculateEstimatedQuantityUseCase) factory.get(Reflection.getOrCreateKotlinClass(CalculateEstimatedQuantityUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderNextPurchaseEstimateUseCase.class), null, function25, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory5), null);
        Function2<Scope, ParametersHolder, RecurringOrderFirstExecutionDateUseCase> function26 = new Function2<Scope, ParametersHolder, RecurringOrderFirstExecutionDateUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$6
            @Override // kotlin.jvm.functions.Function2
            public final RecurringOrderFirstExecutionDateUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new RecurringOrderFirstExecutionDateUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringOrderFirstExecutionDateUseCase.class), null, function26, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory6), null);
        Function2<Scope, ParametersHolder, GetActiveRecurringTopUpUseCase> function27 = new Function2<Scope, ParametersHolder, GetActiveRecurringTopUpUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$7
            @Override // kotlin.jvm.functions.Function2
            public final GetActiveRecurringTopUpUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetActiveRecurringTopUpUseCase((PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetActiveRecurringTopUpUseCase.class), null, function27, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory7);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory7), null);
        Function2<Scope, ParametersHolder, AssetTypeRecurringPlanSupportUseCase> function28 = new Function2<Scope, ParametersHolder, AssetTypeRecurringPlanSupportUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$8
            @Override // kotlin.jvm.functions.Function2
            public final AssetTypeRecurringPlanSupportUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new AssetTypeRecurringPlanSupportUseCase();
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AssetTypeRecurringPlanSupportUseCase.class), null, function28, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory8);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory8), null);
        Function2<Scope, ParametersHolder, CombinePaymentOrdersWithBankAccountsUseCase> function29 = new Function2<Scope, ParametersHolder, CombinePaymentOrdersWithBankAccountsUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$9
            @Override // kotlin.jvm.functions.Function2
            public final CombinePaymentOrdersWithBankAccountsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new CombinePaymentOrdersWithBankAccountsUseCase((PaymentRepository) factory.get(Reflection.getOrCreateKotlinClass(PaymentRepository.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CombinePaymentOrdersWithBankAccountsUseCase.class), null, function29, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory9);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory9), null);
        Function2<Scope, ParametersHolder, GetRecurringPlanPaymentsUseCase> function210 = new Function2<Scope, ParametersHolder, GetRecurringPlanPaymentsUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$10
            @Override // kotlin.jvm.functions.Function2
            public final GetRecurringPlanPaymentsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetRecurringPlanPaymentsUseCase((CombinePaymentOrdersWithBankAccountsUseCase) factory.get(Reflection.getOrCreateKotlinClass(CombinePaymentOrdersWithBankAccountsUseCase.class), null, null), (GetActiveRecurringTopUpUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetActiveRecurringTopUpUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetRecurringPlanPaymentsUseCase.class), null, function210, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory10);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory10), null);
        Function2<Scope, ParametersHolder, GetRecurringPlanPaymentsUseCase> function211 = new Function2<Scope, ParametersHolder, GetRecurringPlanPaymentsUseCase>() { // from class: com.moneyfarm.domain.KoinDomainModulesKt$useCasesModule$lambda$10$$inlined$factoryOf$default$11
            @Override // kotlin.jvm.functions.Function2
            public final GetRecurringPlanPaymentsUseCase invoke(Scope factory, ParametersHolder it) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(it, "it");
                return new GetRecurringPlanPaymentsUseCase((CombinePaymentOrdersWithBankAccountsUseCase) factory.get(Reflection.getOrCreateKotlinClass(CombinePaymentOrdersWithBankAccountsUseCase.class), null, null), (GetActiveRecurringTopUpUseCase) factory.get(Reflection.getOrCreateKotlinClass(GetActiveRecurringTopUpUseCase.class), null, null));
            }
        };
        FactoryInstanceFactory factoryInstanceFactory11 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GetRecurringPlanPaymentsUseCase.class), null, function211, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory11);
        OptionDSLKt.onOptions(new KoinDefinition(module, factoryInstanceFactory11), null);
        return Unit.INSTANCE;
    }
}
