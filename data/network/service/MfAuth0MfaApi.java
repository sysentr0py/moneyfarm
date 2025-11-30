package com.moneyfarm.data.network.service;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.result.Credentials;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import io.sentry.SentryLogEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* compiled from: MfAuth0MfaApi.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H§@¢\u0006\u0002\u0010\bJ6\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\f\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\rJ<\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0002\u0010\u0012J<\u0010\u0013\u001a\u00020\u00142\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0002\u0010\u0012J(\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H§@¢\u0006\u0002\u0010\b¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/service/MfAuth0MfaApi;", "", "getAuthenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "headers", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAuthenticator", "Lretrofit2/Response;", "", "authenticatorId", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAssociate", "Lcom/moneyfarm/data/network/model/Auth0Associate;", SentryLogEvent.JsonKeys.BODY, "", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "mfaLogin", "Lcom/auth0/android/result/Credentials;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface MfAuth0MfaApi {
    @POST("mfa/challenge")
    Object challenge(@HeaderMap Map<String, String> map, @Body Map<String, Object> map2, Continuation<? super Auth0Challenge> continuation);

    @DELETE("mfa/authenticators/{authenticatorId}")
    Object deleteAuthenticator(@HeaderMap Map<String, String> map, @Path("authenticatorId") String str, Continuation<? super Response<Unit>> continuation);

    @POST("mfa/associate")
    Object generateAssociate(@HeaderMap Map<String, String> map, @Body Map<String, Object> map2, Continuation<? super Auth0Associate> continuation);

    @GET("mfa/authenticators")
    Object getAuthenticators(@HeaderMap Map<String, String> map, Continuation<? super List<Auth0Authenticator>> continuation);

    @POST("oauth/token")
    Object mfaLogin(@Body Map<String, Object> map, Continuation<? super Credentials> continuation);
}
