package com.moneyfarm.core.di;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.preference.PreferenceManager;
import com.bandyer.android_sdk.client.BandyerSDK;
import com.bandyer.android_sdk.client.BandyerSDKInstance;
import com.google.firebase.Firebase;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigKt;
import com.moneyfarm.MfApplication;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.core.facilities.tracking.ViewTrackingImpl;
import com.moneyfarm.core.interactors.mfa.GuardianWrapper;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase;
import com.moneyfarm.core.push.PlatformPushNotificationManager;
import com.moneyfarm.core.reporting.ErrorTrackerImpl;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.scopes.MainCoroutineScope;
import com.moneyfarm.core.strings.MfSmithers;
import com.moneyfarm.core.strings.SmithersProvider;
import com.moneyfarm.core.utils.BiometricUtils;
import com.moneyfarm.core.utils.FirebaseRemoteConfigUtil;
import com.moneyfarm.core.utils.NotificationHelper;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.performance.impl.FirebasePerformanceImpl;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import com.moneyfarm.router.AppRouterImpl;
import com.moneyfarm.sections.mfa.MFAManager;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.wizard.WizardManager;
import com.prof18.rssparser.RssParser;
import com.prof18.rssparser.RssParserBuilder;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* compiled from: CommonModule.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"commonModule", "Lorg/koin/core/module/Module;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/MfApplication;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CommonModuleKt {
    public static final Module commonModule(final MfApplication application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit commonModule$lambda$21;
                commonModule$lambda$21 = CommonModuleKt.commonModule$lambda$21(MfApplication.this, (Module) obj);
                return commonModule$lambda$21;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit commonModule$lambda$21(final MfApplication mfApplication, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BandyerSDKInstance commonModule$lambda$21$lambda$0;
                commonModule$lambda$21$lambda$0 = CommonModuleKt.commonModule$lambda$21$lambda$0((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$0;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BandyerSDKInstance.class), null, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FeatureProviders commonModule$lambda$21$lambda$1;
                commonModule$lambda$21$lambda$1 = CommonModuleKt.commonModule$lambda$21$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$1;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FeatureProviders.class), null, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FirebaseRemoteConfig commonModule$lambda$21$lambda$2;
                commonModule$lambda$21$lambda$2 = CommonModuleKt.commonModule$lambda$21$lambda$2((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$2;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FirebaseRemoteConfig.class), null, function23, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                FirebaseRemoteConfigUtil commonModule$lambda$21$lambda$3;
                commonModule$lambda$21$lambda$3 = CommonModuleKt.commonModule$lambda$21$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$3;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FirebaseRemoteConfigUtil.class), null, function24, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MainCoroutineScope commonModule$lambda$21$lambda$5;
                commonModule$lambda$21$lambda$5 = CommonModuleKt.commonModule$lambda$21$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$5;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MainCoroutineScope.class), null, function25, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
        module.indexPrimaryType(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MFAManager commonModule$lambda$21$lambda$6;
                commonModule$lambda$21$lambda$6 = CommonModuleKt.commonModule$lambda$21$lambda$6(MfApplication.this, (Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$6;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MFAManager.class), null, function26, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
        module.indexPrimaryType(singleInstanceFactory12);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        new KoinDefinition(module, singleInstanceFactory12);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SharedPreferences commonModule$lambda$21$lambda$7;
                commonModule$lambda$21$lambda$7 = CommonModuleKt.commonModule$lambda$21$lambda$7(MfApplication.this, (Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$7;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, function27, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
        module.indexPrimaryType(singleInstanceFactory14);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory13);
        }
        new KoinDefinition(module, singleInstanceFactory14);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PreferencesManager commonModule$lambda$21$lambda$8;
                commonModule$lambda$21$lambda$8 = CommonModuleKt.commonModule$lambda$21$lambda$8((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$8;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory15 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PreferencesManager.class), null, function28, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory16 = singleInstanceFactory15;
        module.indexPrimaryType(singleInstanceFactory16);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory15);
        }
        new KoinDefinition(module, singleInstanceFactory16);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SalesForceMessagingManager commonModule$lambda$21$lambda$9;
                commonModule$lambda$21$lambda$9 = CommonModuleKt.commonModule$lambda$21$lambda$9(MfApplication.this, (Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$9;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory17 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SalesForceMessagingManager.class), null, function29, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory18 = singleInstanceFactory17;
        module.indexPrimaryType(singleInstanceFactory18);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory17);
        }
        new KoinDefinition(module, singleInstanceFactory18);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Trackers commonModule$lambda$21$lambda$10;
                commonModule$lambda$21$lambda$10 = CommonModuleKt.commonModule$lambda$21$lambda$10((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$10;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory19 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Trackers.class), null, function210, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory20 = singleInstanceFactory19;
        module.indexPrimaryType(singleInstanceFactory20);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory19);
        }
        new KoinDefinition(module, singleInstanceFactory20);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AppRouter commonModule$lambda$21$lambda$11;
                commonModule$lambda$21$lambda$11 = CommonModuleKt.commonModule$lambda$21$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$11;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory21 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AppRouter.class), null, function211, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory22 = singleInstanceFactory21;
        module.indexPrimaryType(singleInstanceFactory22);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory21);
        }
        new KoinDefinition(module, singleInstanceFactory22);
        Function2 function212 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ErrorTracker commonModule$lambda$21$lambda$12;
                commonModule$lambda$21$lambda$12 = CommonModuleKt.commonModule$lambda$21$lambda$12((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$12;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory23 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ErrorTracker.class), null, function212, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory24 = singleInstanceFactory23;
        module.indexPrimaryType(singleInstanceFactory24);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory23);
        }
        new KoinDefinition(module, singleInstanceFactory24);
        Function2 function213 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PerformanceTracer commonModule$lambda$21$lambda$13;
                commonModule$lambda$21$lambda$13 = CommonModuleKt.commonModule$lambda$21$lambda$13((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$13;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory25 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PerformanceTracer.class), null, function213, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory26 = singleInstanceFactory25;
        module.indexPrimaryType(singleInstanceFactory26);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory25);
        }
        new KoinDefinition(module, singleInstanceFactory26);
        Function2 function214 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                BiometricUtils commonModule$lambda$21$lambda$14;
                commonModule$lambda$21$lambda$14 = CommonModuleKt.commonModule$lambda$21$lambda$14((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$14;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(BiometricUtils.class), null, function214, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function215 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                GuardianWrapper commonModule$lambda$21$lambda$15;
                commonModule$lambda$21$lambda$15 = CommonModuleKt.commonModule$lambda$21$lambda$15(MfApplication.this, (Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$15;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(GuardianWrapper.class), null, function215, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function216 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                RssParser commonModule$lambda$21$lambda$16;
                commonModule$lambda$21$lambda$16 = CommonModuleKt.commonModule$lambda$21$lambda$16((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$16;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(RssParser.class), null, function216, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function217 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PlatformPushNotificationManager commonModule$lambda$21$lambda$17;
                commonModule$lambda$21$lambda$17 = CommonModuleKt.commonModule$lambda$21$lambda$17(MfApplication.this, (Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$17;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PlatformPushNotificationManager.class), null, function217, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function218 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                WizardManager commonModule$lambda$21$lambda$18;
                commonModule$lambda$21$lambda$18 = CommonModuleKt.commonModule$lambda$21$lambda$18((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$18;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(WizardManager.class), null, function218, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function219 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ViewTracking commonModule$lambda$21$lambda$19;
                commonModule$lambda$21$lambda$19 = CommonModuleKt.commonModule$lambda$21$lambda$19((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$19;
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ViewTracking.class), null, function219, Kind.Factory, CollectionsKt.emptyList()));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function220 = new Function2() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SmithersProvider commonModule$lambda$21$lambda$20;
                commonModule$lambda$21$lambda$20 = CommonModuleKt.commonModule$lambda$21$lambda$20((Scope) obj, (ParametersHolder) obj2);
                return commonModule$lambda$21$lambda$20;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory27 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SmithersProvider.class), null, function220, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory28 = singleInstanceFactory27;
        module.indexPrimaryType(singleInstanceFactory28);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory27);
        }
        new KoinDefinition(module, singleInstanceFactory28);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BandyerSDKInstance commonModule$lambda$21$lambda$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return BandyerSDK.INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeatureProviders commonModule$lambda$21$lambda$1(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeatureProviders();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseRemoteConfig commonModule$lambda$21$lambda$2(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseRemoteConfigUtil commonModule$lambda$21$lambda$3(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FirebaseRemoteConfigUtil((FirebaseRemoteConfig) single.get(Reflection.getOrCreateKotlinClass(FirebaseRemoteConfig.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MainCoroutineScope commonModule$lambda$21$lambda$5(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MainCoroutineScope() { // from class: com.moneyfarm.core.di.CommonModuleKt$$ExternalSyntheticLambda0
            @Override // com.moneyfarm.core.scopes.MainCoroutineScope
            public final CoroutineScope scope() {
                CoroutineScope commonModule$lambda$21$lambda$5$lambda$4;
                commonModule$lambda$21$lambda$5$lambda$4 = CommonModuleKt.commonModule$lambda$21$lambda$5$lambda$4();
                return commonModule$lambda$21$lambda$5$lambda$4;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope commonModule$lambda$21$lambda$5$lambda$4() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MFAManager commonModule$lambda$21$lambda$6(MfApplication mfApplication, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = (Context) single.get(Reflection.getOrCreateKotlinClass(Context.class), null, null);
        String string = mfApplication.getApplicationContext().getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new MFAManager(new NotificationHelper(context, "mf_2fa", string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences commonModule$lambda$21$lambda$7(MfApplication mfApplication, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mfApplication);
        Intrinsics.checkNotNull(defaultSharedPreferences, "null cannot be cast to non-null type android.content.SharedPreferences");
        return defaultSharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreferencesManager commonModule$lambda$21$lambda$8(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PreferencesManager((SharedPreferences) single.get(Reflection.getOrCreateKotlinClass(SharedPreferences.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SalesForceMessagingManager commonModule$lambda$21$lambda$9(MfApplication mfApplication, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        UserRepository userRepository = (UserRepository) single.get(Reflection.getOrCreateKotlinClass(UserRepository.class), null, null);
        Context context = (Context) single.get(Reflection.getOrCreateKotlinClass(Context.class), null, null);
        String string = mfApplication.getApplicationContext().getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new SalesForceMessagingManager(userRepository, new NotificationHelper(context, "mf_chat", string), (MainCoroutineScope) single.get(Reflection.getOrCreateKotlinClass(MainCoroutineScope.class), null, null), (Trackers) single.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Trackers commonModule$lambda$21$lambda$10(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new Trackers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ErrorTracker commonModule$lambda$21$lambda$12(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ErrorTrackerImpl((Trackers) single.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PerformanceTracer commonModule$lambda$21$lambda$13(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FirebasePerformanceImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BiometricUtils commonModule$lambda$21$lambda$14(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new BiometricUtils();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuardianWrapper commonModule$lambda$21$lambda$15(MfApplication mfApplication, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        GuardianWrapper.Builder builder = new GuardianWrapper.Builder((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
        String string = mfApplication.getApplicationContext().getString(R.string.com_auth0_guardian_tenant);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return builder.domain(string).debugMode(false).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RssParser commonModule$lambda$21$lambda$16(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RssParserBuilder(null, null, 3, null).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformPushNotificationManager commonModule$lambda$21$lambda$17(MfApplication mfApplication, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = (Context) factory.get(Reflection.getOrCreateKotlinClass(Context.class), null, null);
        String string = mfApplication.getApplicationContext().getString(R.string.app_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new PlatformPushNotificationManager(new NotificationHelper(context, "mf_platform_push", string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WizardManager commonModule$lambda$21$lambda$18(Scope factory, ParametersHolder params) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(params, "params");
        Datamanager datamanager = (Datamanager) factory.get(Reflection.getOrCreateKotlinClass(Datamanager.class), null, null);
        Object orNull = params.getOrNull(Reflection.getOrCreateKotlinClass(LifecycleCoroutineScope.class));
        if (orNull != null) {
            return new WizardManager(datamanager, (LifecycleCoroutineScope) orNull, (AppRouter) factory.get(Reflection.getOrCreateKotlinClass(AppRouter.class), null, null));
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(LifecycleCoroutineScope.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewTracking commonModule$lambda$21$lambda$19(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ViewTrackingImpl((Trackers) factory.get(Reflection.getOrCreateKotlinClass(Trackers.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmithersProvider commonModule$lambda$21$lambda$20(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MfSmithers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AppRouter commonModule$lambda$21$lambda$11(final Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        return new AppRouterImpl(LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ThematicThresholdUseCase>() { // from class: com.moneyfarm.core.di.CommonModuleKt$commonModule$lambda$21$lambda$11$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v1, types: [com.moneyfarm.core.interactors.thematics.ThematicThresholdUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ThematicThresholdUseCase invoke() {
                return Scope.this.get(Reflection.getOrCreateKotlinClass(ThematicThresholdUseCase.class), qualifier, objArr);
            }
        }), (UserDataSource) single.get(Reflection.getOrCreateKotlinClass(UserDataSource.class), null, null), (PensionRepository) single.get(Reflection.getOrCreateKotlinClass(PensionRepository.class), null, null), (PensionsUseCase) single.get(Reflection.getOrCreateKotlinClass(PensionsUseCase.class), null, null), (SalesForceMessagingManager) single.get(Reflection.getOrCreateKotlinClass(SalesForceMessagingManager.class), null, null), (MainCoroutineScope) single.get(Reflection.getOrCreateKotlinClass(MainCoroutineScope.class), null, null));
    }
}
