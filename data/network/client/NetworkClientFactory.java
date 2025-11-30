package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.chuckerteam.chucker.api.ChuckerInterceptor;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.moneyfarm.tools.Flavor;
import io.sentry.okhttp.SentryOkHttpInterceptor;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CertificatePinner;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: NetworkClientFactory.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011JJ\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0016\u001a\u00020\u0017JJ\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/network/client/NetworkClientFactory;", "", "<init>", "()V", "createAuthenticatedClient", "Lretrofit2/Retrofit;", "chuckerInterceptor", "Lcom/chuckerteam/chucker/api/ChuckerInterceptor;", "sentryOkHttpInterceptor", "Lio/sentry/okhttp/SentryOkHttpInterceptor;", "authManager", "Lcom/moneyfarm/data/network/service/MfLoginManager;", "refreshTokenRepository", "Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "appModuleDelegator", "Lcom/moneyfarm/data/network/AppModuleDelegator;", "certificatePinApi1", "Ljava/security/cert/X509Certificate;", "certificatePinApi2", "createRetrofitClient", MfClientManager.NEEDS_AUTH, "", "serializationConverter", "Lcom/moneyfarm/data/network/client/NullOnEmptyConverterFactory;", "createOkHttpClient", "Lokhttp3/OkHttpClient;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NetworkClientFactory {
    public static final NetworkClientFactory INSTANCE = new NetworkClientFactory();

    private NetworkClientFactory() {
    }

    public final Retrofit createAuthenticatedClient(ChuckerInterceptor chuckerInterceptor, SentryOkHttpInterceptor sentryOkHttpInterceptor, MfLoginManager authManager, RefreshTokenRepository refreshTokenRepository, AppModuleDelegator appModuleDelegator, X509Certificate certificatePinApi1, X509Certificate certificatePinApi2) {
        Intrinsics.checkNotNullParameter(chuckerInterceptor, "chuckerInterceptor");
        Intrinsics.checkNotNullParameter(sentryOkHttpInterceptor, "sentryOkHttpInterceptor");
        Intrinsics.checkNotNullParameter(authManager, "authManager");
        Intrinsics.checkNotNullParameter(refreshTokenRepository, "refreshTokenRepository");
        Intrinsics.checkNotNullParameter(appModuleDelegator, "appModuleDelegator");
        Intrinsics.checkNotNullParameter(certificatePinApi1, "certificatePinApi1");
        Intrinsics.checkNotNullParameter(certificatePinApi2, "certificatePinApi2");
        return createRetrofitClient(true, certificatePinApi1, certificatePinApi2, chuckerInterceptor, sentryOkHttpInterceptor, authManager, refreshTokenRepository, appModuleDelegator);
    }

    private final Retrofit createRetrofitClient(boolean needsAuth, X509Certificate certificatePinApi1, X509Certificate certificatePinApi2, ChuckerInterceptor chuckerInterceptor, SentryOkHttpInterceptor sentryOkHttpInterceptor, MfLoginManager authManager, RefreshTokenRepository refreshTokenRepository, AppModuleDelegator appModuleDelegator) {
        Retrofit build = new Retrofit.Builder().baseUrl("https://api.moneyfarm.com/").addConverterFactory(serializationConverter()).client(createOkHttpClient(needsAuth, certificatePinApi1, certificatePinApi2, chuckerInterceptor, sentryOkHttpInterceptor, refreshTokenRepository, authManager, appModuleDelegator)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final NullOnEmptyConverterFactory serializationConverter() {
        GsonConverterFactory create = GsonConverterFactory.create(SerializationUtils.INSTANCE.getGson());
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return new NullOnEmptyConverterFactory(create);
    }

    private final OkHttpClient createOkHttpClient(boolean needsAuth, X509Certificate certificatePinApi1, X509Certificate certificatePinApi2, ChuckerInterceptor chuckerInterceptor, SentryOkHttpInterceptor sentryOkHttpInterceptor, RefreshTokenRepository refreshTokenRepository, MfLoginManager authManager, AppModuleDelegator appModuleDelegator) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (DevelopmentToolsKt.notIsFlavor(Flavor.QaDev, Flavor.QaStaging)) {
            builder.certificatePinner(new CertificatePinner.Builder().add("*.moneyfarm.com", CertificatePinner.INSTANCE.pin(certificatePinApi1), CertificatePinner.INSTANCE.pin(certificatePinApi2)).build());
        }
        builder.addInterceptor(chuckerInterceptor);
        builder.addInterceptor(sentryOkHttpInterceptor);
        builder.addInterceptor(NetworkInterceptors.INSTANCE.createHeadersInterceptor(appModuleDelegator));
        if (needsAuth && authManager != null) {
            builder.addInterceptor(NetworkInterceptors.INSTANCE.createAuthInterceptor(authManager, refreshTokenRepository, appModuleDelegator));
        }
        builder.addInterceptor(NetworkInterceptors.INSTANCE.createTimeoutInterceptor());
        return builder.build();
    }
}
