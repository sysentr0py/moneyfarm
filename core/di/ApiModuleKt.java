package com.moneyfarm.core.di;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.network.DatamanagerDelegateImpl;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.client.RefreshTokenRepository;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.ds.delegators.AppRouter;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.koin.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* compiled from: ApiModule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"apiModule", "Lorg/koin/core/module/Module;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ApiModuleKt {
    public static final Module apiModule() {
        return ModuleDSLKt.module(true, new Function1() { // from class: com.moneyfarm.core.di.ApiModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit apiModule$lambda$3;
                apiModule$lambda$3 = ApiModuleKt.apiModule$lambda$3((Module) obj);
                return apiModule$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit apiModule$lambda$3(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.ApiModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Datamanager apiModule$lambda$3$lambda$0;
                apiModule$lambda$3$lambda$0 = ApiModuleKt.apiModule$lambda$3$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return apiModule$lambda$3$lambda$0;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Datamanager.class), null, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.ApiModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppModuleDelegator apiModule$lambda$3$lambda$2;
                apiModule$lambda$3$lambda$2 = ApiModuleKt.apiModule$lambda$3$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return apiModule$lambda$3$lambda$2;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppModuleDelegator.class), null, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Datamanager apiModule$lambda$3$lambda$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new Datamanager(ModuleExtKt.androidContext(single), (MfClientManager) single.get(Reflection.getOrCreateKotlinClass(MfClientManager.class), null, null), (RefreshTokenRepository) single.get(Reflection.getOrCreateKotlinClass(RefreshTokenRepository.class), null, null), (PreferencesManager) single.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, null), (PlatformManager) single.get(Reflection.getOrCreateKotlinClass(PlatformManager.class), null, null), (PinManager) single.get(Reflection.getOrCreateKotlinClass(PinManager.class), null, null), (EnrollmentManager) single.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null), (UserDataSource) single.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (AppRouter) single.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppModuleDelegator apiModule$lambda$3$lambda$2(final Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DatamanagerDelegateImpl(LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.di.ApiModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Datamanager apiModule$lambda$3$lambda$2$lambda$1;
                apiModule$lambda$3$lambda$2$lambda$1 = ApiModuleKt.apiModule$lambda$3$lambda$2$lambda$1(Scope.this);
                return apiModule$lambda$3$lambda$2$lambda$1;
            }
        }), ModuleExtKt.androidContext(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Datamanager apiModule$lambda$3$lambda$2$lambda$1(Scope scope) {
        return (Datamanager) scope.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
    }
}
