package com.moneyfarm.data.network;

import android.app.Application;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chuckerteam.chucker.api.ChuckerCollector;
import com.chuckerteam.chucker.api.ChuckerInterceptor;
import com.chuckerteam.chucker.api.RetentionManager;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.data.R;
import com.moneyfarm.data.network.client.MfAuth0;
import com.moneyfarm.data.network.client.MfClient;
import com.moneyfarm.data.network.client.MfClientApiPublic;
import com.moneyfarm.data.network.client.NetworkClientFactory;
import com.moneyfarm.data.network.client.RefreshTokenRepository;
import com.moneyfarm.data.network.service.MfApi;
import com.moneyfarm.data.network.service.MfApiPublic;
import com.moneyfarm.data.network.service.MfAuth0MfaApi;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService;
import io.sentry.okhttp.SentryOkHttpInterceptor;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.koin.android.ext.koin.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import retrofit2.Retrofit;

/* compiled from: KoinNetworkModules.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"TRUST_CERTIFICATE_1", "", "TRUST_CERTIFICATE_2", "NetworkModule", "Lorg/koin/core/module/Module;", "getNetworkModule", "()Lorg/koin/core/module/Module;", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class KoinNetworkModulesKt {
    private static final Module NetworkModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit NetworkModule$lambda$13;
            NetworkModule$lambda$13 = KoinNetworkModulesKt.NetworkModule$lambda$13((Module) obj);
            return NetworkModule$lambda$13;
        }
    }, 1, null);
    private static final String TRUST_CERTIFICATE_1 = "certPin1";
    private static final String TRUST_CERTIFICATE_2 = "certPin2";

    public static final Module getNetworkModule() {
        return NetworkModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkModule$lambda$13(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        StringQualifier named = QualifierKt.named(TRUST_CERTIFICATE_1);
        Function2 function2 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                X509Certificate NetworkModule$lambda$13$lambda$1;
                NetworkModule$lambda$13$lambda$1 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$1((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$1;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(X509Certificate.class), named, function2, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        StringQualifier named2 = QualifierKt.named(TRUST_CERTIFICATE_2);
        Function2 function22 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                X509Certificate NetworkModule$lambda$13$lambda$3;
                NetworkModule$lambda$13$lambda$3 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$3((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$3;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(X509Certificate.class), named2, function22, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function23 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SentryOkHttpInterceptor NetworkModule$lambda$13$lambda$4;
                NetworkModule$lambda$13$lambda$4 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$4((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$4;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SentryOkHttpInterceptor.class), null, function23, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function24 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ChuckerInterceptor NetworkModule$lambda$13$lambda$5;
                NetworkModule$lambda$13$lambda$5 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$5((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$5;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ChuckerInterceptor.class), null, function24, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        Function2 function25 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfAuth0MfaApi NetworkModule$lambda$13$lambda$6;
                NetworkModule$lambda$13$lambda$6 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$6((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$6;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfAuth0MfaApi.class), null, function25, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
        module.indexPrimaryType(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        Function2 function26 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfLoginManager NetworkModule$lambda$13$lambda$7;
                NetworkModule$lambda$13$lambda$7 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$7((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$7;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfLoginManager.class), null, function26, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
        module.indexPrimaryType(singleInstanceFactory12);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        new KoinDefinition(module, singleInstanceFactory12);
        Function2 function27 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Retrofit NetworkModule$lambda$13$lambda$8;
                NetworkModule$lambda$13$lambda$8 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$8((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$8;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Retrofit.class), null, function27, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
        module.indexPrimaryType(singleInstanceFactory14);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory13);
        }
        new KoinDefinition(module, singleInstanceFactory14);
        Function2 function28 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfApi NetworkModule$lambda$13$lambda$9;
                NetworkModule$lambda$13$lambda$9 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$9((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$9;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory15 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfApi.class), null, function28, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory16 = singleInstanceFactory15;
        module.indexPrimaryType(singleInstanceFactory16);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory15);
        }
        new KoinDefinition(module, singleInstanceFactory16);
        Function2 function29 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfApiPublic NetworkModule$lambda$13$lambda$10;
                NetworkModule$lambda$13$lambda$10 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$10((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$10;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory17 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfApiPublic.class), null, function29, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory18 = singleInstanceFactory17;
        module.indexPrimaryType(singleInstanceFactory18);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory17);
        }
        new KoinDefinition(module, singleInstanceFactory18);
        Function2 function210 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfClient NetworkModule$lambda$13$lambda$11;
                NetworkModule$lambda$13$lambda$11 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$11((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$11;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory19 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfClient.class), null, function210, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory20 = singleInstanceFactory19;
        module.indexPrimaryType(singleInstanceFactory20);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory19);
        }
        new KoinDefinition(module, singleInstanceFactory20);
        Function2 function211 = new Function2() { // from class: com.moneyfarm.data.network.KoinNetworkModulesKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MfClientApiPublic NetworkModule$lambda$13$lambda$12;
                NetworkModule$lambda$13$lambda$12 = KoinNetworkModulesKt.NetworkModule$lambda$13$lambda$12((Scope) obj, (ParametersHolder) obj2);
                return NetworkModule$lambda$13$lambda$12;
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory21 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(MfClientApiPublic.class), null, function211, Kind.Singleton, CollectionsKt.emptyList()));
        SingleInstanceFactory<?> singleInstanceFactory22 = singleInstanceFactory21;
        module.indexPrimaryType(singleInstanceFactory22);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory21);
        }
        new KoinDefinition(module, singleInstanceFactory22);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X509Certificate NetworkModule$lambda$13$lambda$1(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        InputStream openRawResource = ModuleExtKt.androidContext(single).getResources().openRawResource(R.raw.api_1);
        try {
            Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(openRawResource);
            Intrinsics.checkNotNull(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) generateCertificate;
            CloseableKt.closeFinally(openRawResource, null);
            return x509Certificate;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X509Certificate NetworkModule$lambda$13$lambda$3(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        InputStream openRawResource = ModuleExtKt.androidContext(single).getResources().openRawResource(R.raw.api_2);
        try {
            Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(openRawResource);
            Intrinsics.checkNotNull(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) generateCertificate;
            CloseableKt.closeFinally(openRawResource, null);
            return x509Certificate;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SentryOkHttpInterceptor NetworkModule$lambda$13$lambda$4(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SentryOkHttpInterceptor(null, null, false, null, null, 27, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChuckerInterceptor NetworkModule$lambda$13$lambda$5(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Context androidContext = ModuleExtKt.androidContext(single);
        return new ChuckerInterceptor.Builder(androidContext).collector(new ChuckerCollector(androidContext, true, RetentionManager.Period.ONE_HOUR)).maxContentLength(250000L).redactHeaders("Auth-Token", AuthorizationService.AUTH_HEADER_BEARER_PREFIX).alwaysReadResponseBody(true).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfAuth0MfaApi NetworkModule$lambda$13$lambda$6(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor((Interceptor) single.get(Reflection.getOrCreateKotlinClass(ChuckerInterceptor.class), null, null));
        builder.addInterceptor((Interceptor) single.get(Reflection.getOrCreateKotlinClass(SentryOkHttpInterceptor.class), null, null));
        Object create = new Retrofit.Builder().baseUrl(IConstantsKt.HTTPS_SCHEMA + ModuleExtKt.androidContext(single).getString(R.string.com_auth0_domain)).addConverterFactory(NetworkClientFactory.INSTANCE.serializationConverter()).client(builder.build()).build().create(MfAuth0MfaApi.class);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return (MfAuth0MfaApi) create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfLoginManager NetworkModule$lambda$13$lambda$7(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MfAuth0((Application) single.get(Reflection.getOrCreateKotlinClass(Application.class), null, null), (MfAuth0MfaApi) single.get(Reflection.getOrCreateKotlinClass(MfAuth0MfaApi.class), null, null), (PlatformManager) single.get(Reflection.getOrCreateKotlinClass(PlatformManager.class), null, null), (EnrollmentManager) single.get(Reflection.getOrCreateKotlinClass(EnrollmentManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit NetworkModule$lambda$13$lambda$8(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        NetworkClientFactory networkClientFactory = NetworkClientFactory.INSTANCE;
        ChuckerInterceptor chuckerInterceptor = (ChuckerInterceptor) single.get(Reflection.getOrCreateKotlinClass(ChuckerInterceptor.class), null, null);
        SentryOkHttpInterceptor sentryOkHttpInterceptor = (SentryOkHttpInterceptor) single.get(Reflection.getOrCreateKotlinClass(SentryOkHttpInterceptor.class), null, null);
        MfLoginManager mfLoginManager = (MfLoginManager) single.get(Reflection.getOrCreateKotlinClass(MfLoginManager.class), null, null);
        AppModuleDelegator appModuleDelegator = (AppModuleDelegator) single.get(Reflection.getOrCreateKotlinClass(AppModuleDelegator.class), null, null);
        return networkClientFactory.createAuthenticatedClient(chuckerInterceptor, sentryOkHttpInterceptor, mfLoginManager, (RefreshTokenRepository) single.get(Reflection.getOrCreateKotlinClass(RefreshTokenRepository.class), null, null), appModuleDelegator, (X509Certificate) single.get(Reflection.getOrCreateKotlinClass(X509Certificate.class), QualifierKt.named(TRUST_CERTIFICATE_1), null), (X509Certificate) single.get(Reflection.getOrCreateKotlinClass(X509Certificate.class), QualifierKt.named(TRUST_CERTIFICATE_2), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfClient NetworkModule$lambda$13$lambda$11(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MfClient((MfApi) single.get(Reflection.getOrCreateKotlinClass(MfApi.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfClientApiPublic NetworkModule$lambda$13$lambda$12(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new MfClientApiPublic((MfApiPublic) single.get(Reflection.getOrCreateKotlinClass(MfApiPublic.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfApi NetworkModule$lambda$13$lambda$9(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Object create = ((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), null, null)).create(MfApi.class);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return (MfApi) create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfApiPublic NetworkModule$lambda$13$lambda$10(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        Object create = ((Retrofit) single.get(Reflection.getOrCreateKotlinClass(Retrofit.class), null, null)).create(MfApiPublic.class);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return (MfApiPublic) create;
    }
}
