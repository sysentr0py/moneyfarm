package com.moneyfarm.data.network.client;

import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.auth0.android.result.Credentials;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.service.MfLoginManager;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: NetworkInterceptors.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u0014*\u0004\u0018\u00010\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u000bJ\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/data/network/client/NetworkInterceptors;", "", "<init>", "()V", "DEFAULT_CLIENT_TIMEOUT", "", "HEADER_CUSTOM_TIMEOUT_SECONDS", "", "COMPENSATION", "", "createHeadersInterceptor", "Lokhttp3/Interceptor;", "appModuleDelegator", "Lcom/moneyfarm/data/network/AppModuleDelegator;", "createAuthInterceptor", "authManager", "Lcom/moneyfarm/data/network/service/MfLoginManager;", "refreshTokenRepository", "Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "isExpired", "", "Lcom/auth0/android/result/Credentials;", "createTimeoutInterceptor", "createUserAgent", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NetworkInterceptors {
    private static final int COMPENSATION = 300000;
    private static final long DEFAULT_CLIENT_TIMEOUT = 60;
    private static final String HEADER_CUSTOM_TIMEOUT_SECONDS = "Custom-Client-Timeout-Sec";
    public static final NetworkInterceptors INSTANCE = new NetworkInterceptors();

    private NetworkInterceptors() {
    }

    public final Interceptor createHeadersInterceptor(final AppModuleDelegator appModuleDelegator) {
        Intrinsics.checkNotNullParameter(appModuleDelegator, "appModuleDelegator");
        return new Interceptor() { // from class: com.moneyfarm.data.network.client.NetworkInterceptors$$ExternalSyntheticLambda2
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Response createHeadersInterceptor$lambda$0;
                createHeadersInterceptor$lambda$0 = NetworkInterceptors.createHeadersInterceptor$lambda$0(AppModuleDelegator.this, chain);
                return createHeadersInterceptor$lambda$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response createHeadersInterceptor$lambda$0(AppModuleDelegator appModuleDelegator, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header(HttpHeaders.USER_AGENT, INSTANCE.createUserAgent(appModuleDelegator)).header("x-api-version", appModuleDelegator.getApiVersion()).header("x-client-platform", appModuleDelegator.getClientPlatform()).header("origin", "https://www.moneyfarm.com").build());
    }

    public final Interceptor createAuthInterceptor(final MfLoginManager authManager, final RefreshTokenRepository refreshTokenRepository, final AppModuleDelegator appModuleDelegator) {
        Intrinsics.checkNotNullParameter(authManager, "authManager");
        Intrinsics.checkNotNullParameter(refreshTokenRepository, "refreshTokenRepository");
        Intrinsics.checkNotNullParameter(appModuleDelegator, "appModuleDelegator");
        return new Interceptor() { // from class: com.moneyfarm.data.network.client.NetworkInterceptors$$ExternalSyntheticLambda0
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Response createAuthInterceptor$lambda$2;
                createAuthInterceptor$lambda$2 = NetworkInterceptors.createAuthInterceptor$lambda$2(MfLoginManager.this, appModuleDelegator, refreshTokenRepository, chain);
                return createAuthInterceptor$lambda$2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response createAuthInterceptor$lambda$2(MfLoginManager mfLoginManager, AppModuleDelegator appModuleDelegator, RefreshTokenRepository refreshTokenRepository, Interceptor.Chain chain) {
        Request.Builder newBuilder;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Credentials credentials = mfLoginManager.getCredentials();
        String accessToken = credentials != null ? credentials.getAccessToken() : null;
        if (accessToken != null && request.header("Authorization") == null) {
            newBuilder = request.newBuilder().header("Authorization", "Bearer " + accessToken);
        } else {
            newBuilder = request.newBuilder();
        }
        NetworkInterceptors networkInterceptors = INSTANCE;
        newBuilder.header(HttpHeaders.USER_AGENT, networkInterceptors.createUserAgent(appModuleDelegator));
        newBuilder.header("x-api-version", appModuleDelegator.getApiVersion());
        newBuilder.header("x-client-platform", appModuleDelegator.getClientPlatform());
        newBuilder.header("origin", "https://www.moneyfarm.com");
        Request build = newBuilder.build();
        Response proceed = chain.proceed(build);
        if (proceed.code() != 401 && (!networkInterceptors.isExpired(mfLoginManager.getCredentials()) || proceed.getIsSuccessful())) {
            return proceed;
        }
        proceed.close();
        BuildersKt__BuildersKt.runBlocking$default(null, new NetworkInterceptors$createAuthInterceptor$1$1(mfLoginManager, refreshTokenRepository, null), 1, null);
        Credentials credentials2 = mfLoginManager.getCredentials();
        String accessToken2 = credentials2 != null ? credentials2.getAccessToken() : null;
        if (accessToken2 != null) {
            build = build.newBuilder().header("Authorization", "Bearer " + accessToken2).build();
        }
        Response proceed2 = chain.proceed(build);
        if (proceed2.code() == 401) {
            appModuleDelegator.restart();
        }
        return proceed2;
    }

    private final boolean isExpired(Credentials credentials) {
        Date expiresAt;
        return ((credentials == null || (expiresAt = credentials.getExpiresAt()) == null) ? 0L : expiresAt.getTime()) - ((long) COMPENSATION) < System.currentTimeMillis();
    }

    public final Interceptor createTimeoutInterceptor() {
        return new Interceptor() { // from class: com.moneyfarm.data.network.client.NetworkInterceptors$$ExternalSyntheticLambda1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Response createTimeoutInterceptor$lambda$3;
                createTimeoutInterceptor$lambda$3 = NetworkInterceptors.createTimeoutInterceptor$lambda$3(chain);
                return createTimeoutInterceptor$lambda$3;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response createTimeoutInterceptor$lambda$3(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String str = request.headers().get("Custom-Client-Timeout-Sec");
        String str2 = str;
        int parseInt = (str2 == null || str2.length() == 0) ? 60 : Integer.parseInt(str);
        return chain.withConnectTimeout(parseInt, TimeUnit.SECONDS).withReadTimeout(parseInt, TimeUnit.SECONDS).withWriteTimeout(parseInt, TimeUnit.SECONDS).proceed(request.newBuilder().removeHeader("Custom-Client-Timeout-Sec").build());
    }

    private final String createUserAgent(AppModuleDelegator appModuleDelegator) {
        String str = appModuleDelegator.appName() + " - " + appModuleDelegator.getVersionName() + " (" + appModuleDelegator.getVersionCode() + ") - Android (" + Build.VERSION.RELEASE + DomExceptionUtils.SEPARATOR + Build.BRAND + DomExceptionUtils.SEPARATOR + Build.MODEL + DomExceptionUtils.SEPARATOR + Build.MANUFACTURER + DomExceptionUtils.SEPARATOR + Build.DEVICE + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
