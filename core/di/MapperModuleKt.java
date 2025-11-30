package com.moneyfarm.core.di;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.core.mappers.CuratedContentMapper;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanMapper;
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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: MapperModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"mapperModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MapperModuleKt {
    public static final Module mapperModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.MapperModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mapperModule$lambda$4;
                mapperModule$lambda$4 = MapperModuleKt.mapperModule$lambda$4((Module) obj);
                return mapperModule$lambda$4;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapperModule$lambda$4(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.MapperModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Auth0ErrorMapper mapperModule$lambda$4$lambda$0;
                mapperModule$lambda$4$lambda$0 = MapperModuleKt.mapperModule$lambda$4$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return mapperModule$lambda$4$lambda$0;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Auth0ErrorMapper.class), null, function2, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.MapperModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CuratedContentMapper mapperModule$lambda$4$lambda$1;
                mapperModule$lambda$4$lambda$1 = MapperModuleKt.mapperModule$lambda$4$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return mapperModule$lambda$4$lambda$1;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(CuratedContentMapper.class), null, function22, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.MapperModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RecurringPlanMapper mapperModule$lambda$4$lambda$2;
                mapperModule$lambda$4$lambda$2 = MapperModuleKt.mapperModule$lambda$4$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return mapperModule$lambda$4$lambda$2;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RecurringPlanMapper.class), null, function23, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.core.di.MapperModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PromoFreeCashbackMapper mapperModule$lambda$4$lambda$3;
                mapperModule$lambda$4$lambda$3 = MapperModuleKt.mapperModule$lambda$4$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return mapperModule$lambda$4$lambda$3;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PromoFreeCashbackMapper.class), null, function24, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Auth0ErrorMapper mapperModule$lambda$4$lambda$0(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new Auth0ErrorMapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CuratedContentMapper mapperModule$lambda$4$lambda$1(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new CuratedContentMapper((UserDataSource) factory.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecurringPlanMapper mapperModule$lambda$4$lambda$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecurringPlanMapper((RecurringOrderFirstExecutionDateUseCase) factory.get(Reflection.getOrCreateKotlinClass(RecurringOrderFirstExecutionDateUseCase.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PromoFreeCashbackMapper mapperModule$lambda$4$lambda$3(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PromoFreeCashbackMapper();
    }
}
