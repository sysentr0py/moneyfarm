package com.moneyfarm.data.network.service;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.result.Credentials;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.data.network.AbsMfClient;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.utils.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: MfLoginManager.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JR\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0013J,\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0017J,\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0017J,\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0017JF\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010!J,\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010&J8\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010*J$\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\b2\u0006\u0010+\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010,J6\u0010.\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0/\u0012\u0004\u0012\u0002000/2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0017J>\u00101\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0/\u0012\u0004\u0012\u0002000/2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010&J&\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0017J\n\u00104\u001a\u0004\u0018\u00010\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u00065À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/service/MfLoginManager;", "Lcom/moneyfarm/data/network/AbsMfClient;", "onAuthChanged", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/auth0/android/result/Credentials;", "getOnAuthChanged", "()Lkotlinx/coroutines/flow/SharedFlow;", "signUp", "Lcom/moneyfarm/data/utils/ApiResult;", "", "email", "", "password", "reCaptchaToken", "platformKey", "firstName", IConstantsKt.ACCEPTED_MARKETING, "", "referralCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FirebaseAnalytics.Event.LOGIN, "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginForEnrollment", "loginWithOtp", "mfaToken", "otp", "mfaLogin", "recoveryCode", "otpCode", "oobCode", "bindingCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "challengeType", "authenticatorId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMFAAuthenticators", "enrollmentId", "generateNewToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "getMFAEnrollmentQRCode", "Lkotlin/Pair;", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "getMFAEnrollmentSMS", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "requestTokenForOTPRequest", "getAuthToken", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface MfLoginManager extends AbsMfClient {
    Object challenge(String str, String str2, String str3, Continuation<? super ApiResult<Auth0Challenge>> continuation);

    Object deleteMFAAuthenticators(String str, String str2, String str3, boolean z, Continuation<? super ApiResult<Unit>> continuation);

    Credentials getAuthToken();

    Object getMFAEnrollmentQRCode(String str, String str2, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation);

    Object getMFAEnrollmentSMS(String str, String str2, String str3, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation);

    SharedFlow<Credentials> getOnAuthChanged();

    Object login(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation);

    Object loginForEnrollment(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation);

    Object loginWithOtp(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation);

    Object mfaLogin(String str, String str2, String str3, String str4, String str5, Continuation<? super ApiResult<String>> continuation);

    Object refreshToken(String str, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation);

    Object requestTokenForOTPRequest(String str, String str2, Continuation<? super ApiResult<String>> continuation);

    Object resetPassword(String str, Continuation<? super ApiResult<Unit>> continuation);

    Object signUp(String str, String str2, String str3, String str4, String str5, boolean z, String str6, Continuation<? super ApiResult<Unit>> continuation);

    /* compiled from: MfLoginManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static <T> Object handleApiCall(MfLoginManager mfLoginManager, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
            return MfLoginManager.super.handleApiCall(function1, continuation);
        }
    }

    static /* synthetic */ Object signUp$default(MfLoginManager mfLoginManager, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            return mfLoginManager.signUp(str, str2, str3, str4, str5, z, (i & 64) != 0 ? null : str6, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signUp");
    }
}
