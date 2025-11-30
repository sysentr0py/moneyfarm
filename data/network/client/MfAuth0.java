package com.moneyfarm.data.network.client;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.Auth0;
import com.auth0.android.authentication.AuthenticationAPIClient;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.authentication.ParameterBuilder;
import com.auth0.android.callback.Callback;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.request.DefaultClient;
import com.auth0.android.result.Credentials;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.data.BuildConfig;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.network.service.MfAuth0MfaApi;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.data.utils.OTPUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.salesforce.android.smi.remote.internal.api.authorization.AuthorizationService;
import com.salesforce.marketingcloud.push.g;
import io.sentry.ProfileChunk;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: MfAuth0.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 _2\u00020\u0001:\u0002_`B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002JP\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u00010.H\u0096@¢\u0006\u0002\u00105J,\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00109J,\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00109J,\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020.H\u0096@¢\u0006\u0002\u00109JF\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0,2\u0006\u0010<\u001a\u00020.2\b\u0010?\u001a\u0004\u0018\u00010.2\b\u0010@\u001a\u0004\u0018\u00010.2\b\u0010A\u001a\u0004\u0018\u00010.2\b\u0010B\u001a\u0004\u0018\u00010.H\u0096@¢\u0006\u0002\u0010CJ,\u0010D\u001a\b\u0012\u0004\u0012\u00020E0,2\u0006\u0010<\u001a\u00020.2\u0006\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020.H\u0096@¢\u0006\u0002\u0010HJ8\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\b\u0010J\u001a\u0004\u0018\u00010.2\u0006\u0010K\u001a\u00020(H\u0096@¢\u0006\u0002\u0010LJ$\u0010M\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010M\u001a\u00020.H\u0096@¢\u0006\u0002\u0010NJ\u001e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0,2\u0006\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010NJ6\u0010P\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0Q\u0012\u0004\u0012\u00020R0Q2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00109J>\u0010S\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0Q\u0012\u0004\u0012\u00020R0Q2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010T\u001a\u00020.H\u0096@¢\u0006\u0002\u0010HJ&\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00109J:\u0010V\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0Q2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010W\u001a\u00020.2\u0006\u0010X\u001a\u00020.H\u0082@¢\u0006\u0002\u0010YJ.\u00106\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010W\u001a\u00020.2\u0006\u0010X\u001a\u00020.H\u0082@¢\u0006\u0002\u0010YJ4\u0010Z\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010[\u001a\u00020#H\u0082@¢\u0006\u0002\u0010\\J,\u0010]\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000208\u0018\u0001070,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0002\u00109J\n\u0010^\u001a\u0004\u0018\u00010\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/moneyfarm/data/network/client/MfAuth0;", "Lcom/moneyfarm/data/network/service/MfLoginManager;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "auth0Api", "Lcom/moneyfarm/data/network/service/MfAuth0MfaApi;", "platformManager", "Lcom/moneyfarm/data/preferences/PlatformManager;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/data/network/service/MfAuth0MfaApi;Lcom/moneyfarm/data/preferences/PlatformManager;Lcom/moneyfarm/data/preferences/EnrollmentManager;)V", "getApplication", "()Landroid/app/Application;", "getAuth0Api", "()Lcom/moneyfarm/data/network/service/MfAuth0MfaApi;", "getPlatformManager", "()Lcom/moneyfarm/data/preferences/PlatformManager;", "getEnrollmentManager", "()Lcom/moneyfarm/data/preferences/EnrollmentManager;", "_onAuthChanged", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/auth0/android/result/Credentials;", "onAuthChanged", "Lkotlinx/coroutines/flow/SharedFlow;", "getOnAuthChanged", "()Lkotlinx/coroutines/flow/SharedFlow;", "netClient", "Lcom/auth0/android/request/DefaultClient;", "auth0", "Lcom/auth0/android/Auth0;", "credentials", "onAuth0Success", "", "onAuth0Error", "Lcom/moneyfarm/data/network/model/MfError;", "exception", "Lcom/auth0/android/authentication/AuthenticationException;", "connectionError", "isConnected", "", "context", "Landroid/content/Context;", "signUp", "Lcom/moneyfarm/data/utils/ApiResult;", "email", "", "password", "reCaptchaToken", "platformKey", MfAuth0.FIRST_NAME, IConstantsKt.ACCEPTED_MARKETING, "referralCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FirebaseAnalytics.Event.LOGIN, "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginForEnrollment", "loginWithOtp", "mfaToken", MfAuth0.OTP_CODE_KEY, "mfaLogin", "recoveryCode", "otpCode", "oobCode", "bindingCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "challengeType", "authenticatorId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMFAAuthenticators", "enrollmentId", "generateNewToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "getMFAEnrollmentQRCode", "Lkotlin/Pair;", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "getMFAEnrollmentSMS", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "requestTokenForOTPRequest", "getMFAToken", "scope", ParameterBuilder.AUDIENCE_KEY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMfaRequired", "error", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/network/model/MfError;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMFAAuthenticators", "getAuthToken", "Companion", "SignUpParams", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfAuth0 implements MfLoginManager {
    private static final String AUTHENTICATOR_ID_KEY = "authenticator_id";
    private static final String BINDING_CODE_KEY = "binding_code";
    private static final String CHALLENGE_TYPE_KEY = "challenge_type";
    private static final String CLIENT_ID_KEY = "client_id";
    private static final String FIRST_NAME = "firstName";
    private static final String GRANT_TYPE_KEY = "grant_type";
    private static final String MFA_TOKEN_KEY = "mfa_token";
    private static final String OOB_CODE_KEY = "oob_code";
    private static final String OTP_CODE_KEY = "otp";
    private static final String RECAPTCHA = "recaptcha";
    private static final String RECOVERY_CODE_KEY = "recovery_code";
    private static final String REFERENCE_CODE = "referenceCode";
    private static final String SIGNUP_DATA = "signupData";
    private final MutableSharedFlow<Credentials> _onAuthChanged;
    private final Application application;
    private final Auth0 auth0;
    private final MfAuth0MfaApi auth0Api;
    private final MfError connectionError;
    private Credentials credentials;
    private final EnrollmentManager enrollmentManager;
    private final DefaultClient netClient;
    private final PlatformManager platformManager;

    /* compiled from: MfAuth0.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MfError.TYPE.values().length];
            try {
                iArr[MfError.TYPE.MfaRequired.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Platform.values().length];
            try {
                iArr2[Platform.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public MfAuth0(Application application, MfAuth0MfaApi auth0Api, PlatformManager platformManager, EnrollmentManager enrollmentManager) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(auth0Api, "auth0Api");
        Intrinsics.checkNotNullParameter(platformManager, "platformManager");
        Intrinsics.checkNotNullParameter(enrollmentManager, "enrollmentManager");
        this.application = application;
        this.auth0Api = auth0Api;
        this.platformManager = platformManager;
        this.enrollmentManager = enrollmentManager;
        this._onAuthChanged = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_LATEST, 1, null);
        DefaultClient defaultClient = new DefaultClient(0, 0, null, false, 15, null);
        this.netClient = defaultClient;
        Auth0 companion = Auth0.INSTANCE.getInstance(application);
        companion.setNetworkingClient(defaultClient);
        this.auth0 = companion;
        this.connectionError = MfError.INSTANCE.offline("Unable to find a network connection");
    }

    public final Application getApplication() {
        return this.application;
    }

    public final MfAuth0MfaApi getAuth0Api() {
        return this.auth0Api;
    }

    public final EnrollmentManager getEnrollmentManager() {
        return this.enrollmentManager;
    }

    public final PlatformManager getPlatformManager() {
        return this.platformManager;
    }

    @Override // com.moneyfarm.data.network.AbsMfClient
    public <T> Object handleApiCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
        return super.handleApiCall(function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MfAuth0.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u000bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/network/client/MfAuth0$SignUpParams;", "", "platform", "", IConstantsKt.ACCEPTED_MARKETING, "", "source", "appPlatform", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlatform$annotations", "()V", "getPlatform", "()Ljava/lang/String;", "getAcceptedMarketing$annotations", "getAcceptedMarketing", "()Z", "getSource$annotations", "getSource", "getAppPlatform$annotations", "getAppPlatform", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class SignUpParams {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName(IConstantsKt.ACCEPTED_MARKETING)
        private final boolean acceptedMarketing;

        @SerializedName("appPlatform")
        private final String appPlatform;

        @SerializedName("platform")
        private final String platform;

        @SerializedName("source")
        private final String source;

        public static /* synthetic */ SignUpParams copy$default(SignUpParams signUpParams, String str, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = signUpParams.platform;
            }
            if ((i & 2) != 0) {
                z = signUpParams.acceptedMarketing;
            }
            if ((i & 4) != 0) {
                str2 = signUpParams.source;
            }
            if ((i & 8) != 0) {
                str3 = signUpParams.appPlatform;
            }
            return signUpParams.copy(str, z, str2, str3);
        }

        @SerialName(IConstantsKt.ACCEPTED_MARKETING)
        public static /* synthetic */ void getAcceptedMarketing$annotations() {
        }

        @SerialName("appPlatform")
        public static /* synthetic */ void getAppPlatform$annotations() {
        }

        @SerialName("platform")
        public static /* synthetic */ void getPlatform$annotations() {
        }

        @SerialName("source")
        public static /* synthetic */ void getSource$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getPlatform() {
            return this.platform;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getAcceptedMarketing() {
            return this.acceptedMarketing;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* renamed from: component4, reason: from getter */
        public final String getAppPlatform() {
            return this.appPlatform;
        }

        public final SignUpParams copy(String platform, boolean acceptedMarketing, String source, String appPlatform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(appPlatform, "appPlatform");
            return new SignUpParams(platform, acceptedMarketing, source, appPlatform);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignUpParams)) {
                return false;
            }
            SignUpParams signUpParams = (SignUpParams) other;
            return Intrinsics.areEqual(this.platform, signUpParams.platform) && this.acceptedMarketing == signUpParams.acceptedMarketing && Intrinsics.areEqual(this.source, signUpParams.source) && Intrinsics.areEqual(this.appPlatform, signUpParams.appPlatform);
        }

        public int hashCode() {
            return (((((this.platform.hashCode() * 31) + Boolean.hashCode(this.acceptedMarketing)) * 31) + this.source.hashCode()) * 31) + this.appPlatform.hashCode();
        }

        public String toString() {
            return "SignUpParams(platform=" + this.platform + ", acceptedMarketing=" + this.acceptedMarketing + ", source=" + this.source + ", appPlatform=" + this.appPlatform + ")";
        }

        /* compiled from: MfAuth0.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/network/client/MfAuth0$SignUpParams$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/network/client/MfAuth0$SignUpParams;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SignUpParams> serializer() {
                return MfAuth0$SignUpParams$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ SignUpParams(int i, String str, boolean z, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, MfAuth0$SignUpParams$$serializer.INSTANCE.getDescriptor());
            }
            this.platform = str;
            this.acceptedMarketing = z;
            if ((i & 4) == 0) {
                this.source = "MOBILE";
            } else {
                this.source = str2;
            }
            if ((i & 8) == 0) {
                this.appPlatform = ProfileChunk.PLATFORM_ANDROID;
            } else {
                this.appPlatform = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(SignUpParams self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.platform);
            output.encodeBooleanElement(serialDesc, 1, self.acceptedMarketing);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.source, "MOBILE")) {
                output.encodeStringElement(serialDesc, 2, self.source);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.appPlatform, ProfileChunk.PLATFORM_ANDROID)) {
                return;
            }
            output.encodeStringElement(serialDesc, 3, self.appPlatform);
        }

        public SignUpParams(String platform, boolean z, String source, String appPlatform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(appPlatform, "appPlatform");
            this.platform = platform;
            this.acceptedMarketing = z;
            this.source = source;
            this.appPlatform = appPlatform;
        }

        public final String getPlatform() {
            return this.platform;
        }

        public final boolean getAcceptedMarketing() {
            return this.acceptedMarketing;
        }

        public /* synthetic */ SignUpParams(String str, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? "MOBILE" : str2, (i & 8) != 0 ? ProfileChunk.PLATFORM_ANDROID : str3);
        }

        public final String getSource() {
            return this.source;
        }

        public final String getAppPlatform() {
            return this.appPlatform;
        }
    }

    @Override // com.moneyfarm.data.network.service.MfLoginManager
    public SharedFlow<Credentials> getOnAuthChanged() {
        return this._onAuthChanged;
    }

    private final void onAuth0Success(Credentials credentials) {
        this.credentials = credentials;
        this._onAuthChanged.tryEmit(credentials);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MfError onAuth0Error(AuthenticationException exception) {
        int i;
        MfError.TYPE type;
        MfError mfError = MfError.INSTANCE.get();
        try {
            Object value = exception.getValue("statusCode");
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
            i = (int) ((Double) value).doubleValue();
        } catch (Exception unused) {
            i = 0;
        }
        mfError.setStatusCode(i);
        mfError.setError(exception.getCode());
        mfError.setErrorsDescriptions(new String[]{exception.getDescription()});
        if (onAuth0Error$isEmailValidationFailed(exception)) {
            type = MfError.TYPE.EmailValidationFailed;
        } else if (onAuth0Error$isPasswordResetNeededNoRecentLogin(exception)) {
            type = MfError.TYPE.PasswordResetRequiredNoRecentLogin;
        } else if (onAuth0Error$isPasswordResetNeededDataBreach(exception)) {
            type = MfError.TYPE.PasswordResetRequiredDataBreach;
        } else if (onAuth0Error$isPasswordResetNeeded(exception)) {
            type = MfError.TYPE.PasswordResetRequired;
        } else if (onAuth0Error$isSuspiciousSignup(exception)) {
            type = MfError.TYPE.SuspiciousSignup;
        } else if (onAuth0Error$tooManyAttempts(exception)) {
            type = MfError.TYPE.TooManyAttempts;
        } else if (onAuth0Error$invalidGrant(exception) || exception.getStatusCode() == 401 || onAuth0Error$isLegacyRefreshTokenExpired(exception)) {
            type = MfError.TYPE.AuthenticationFailed;
        } else if (exception.isPasswordNotStrongEnough()) {
            type = MfError.TYPE.BadRequest;
        } else if (Intrinsics.areEqual(exception.getCode(), "user_exists")) {
            type = MfError.TYPE.AlreadyRegistered;
        } else if (Intrinsics.areEqual(exception.getCode(), "mfa_required")) {
            mfError.setMfaToken(onAuth0Error$getMfaToken(exception));
            type = MfError.TYPE.MfaRequired;
        } else {
            type = onAuth0Error$maintenanceMode(exception) ? MfError.TYPE.ServerMaintenance : MfError.TYPE.UnexpectedAuthenticationError;
        }
        mfError.setType(type);
        return mfError;
    }

    private static final boolean onAuth0Error$tooManyAttempts(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getCode(), "too_many_attempts");
    }

    private static final boolean onAuth0Error$invalidGrant(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getCode(), "invalid_grant");
    }

    private static final boolean onAuth0Error$maintenanceMode(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "maintenance_mode") || Intrinsics.areEqual(authenticationException.getValue("message"), "maintenance_mode");
    }

    private static final String onAuth0Error$getMfaToken(AuthenticationException authenticationException) {
        Object value = authenticationException.getValue(MFA_TOKEN_KEY);
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    private static final boolean onAuth0Error$isEmailValidationFailed(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "email_validation_failed");
    }

    private static final boolean onAuth0Error$isLegacyRefreshTokenExpired(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "invalid_legacy_refresh_token") || Intrinsics.areEqual(authenticationException.getValue("message"), "invalid_legacy_refresh_token");
    }

    private static final boolean onAuth0Error$isPasswordResetNeededNoRecentLogin(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "password_reset_needed_no_recent_login") || Intrinsics.areEqual(authenticationException.getValue("message"), "password_reset_needed_no_recent_login");
    }

    private static final boolean onAuth0Error$isPasswordResetNeededDataBreach(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getCode(), "password_leaked") || Intrinsics.areEqual(authenticationException.getDescription(), "password_leaked");
    }

    private static final boolean onAuth0Error$isPasswordResetNeeded(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "password_reset_needed") || Intrinsics.areEqual(authenticationException.getValue("message"), "password_reset_needed");
    }

    private static final boolean onAuth0Error$isSuspiciousSignup(AuthenticationException authenticationException) {
        return Intrinsics.areEqual(authenticationException.getDescription(), "suspicious_signup");
    }

    private final boolean isConnected(Context context) {
        NetworkCapabilities networkCapabilities;
        Object systemService = context != null ? context.getSystemService("connectivity") : null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(1);
    }

    @Override // com.moneyfarm.data.network.service.MfLoginManager
    public Object signUp(String str, String str2, String str3, String str4, String str5, boolean z, String str6, Continuation<? super ApiResult<Unit>> continuation) {
        Object m22924constructorimpl;
        if (!isConnected(this.application)) {
            return new ApiResult.Error(this.connectionError);
        }
        Map createMapBuilder = MapsKt.createMapBuilder();
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        SignUpParams signUpParams = new SignUpParams(str4, z, (String) null, (String) null, 12, (DefaultConstructorMarker) null);
        String simpleName = Reflection.getOrCreateKotlinClass(signUpParams.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = AbstractJsonLexerKt.NULL;
        }
        String str7 = simpleName;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            kotlinxJson.getSerializersModule();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SignUpParams.INSTANCE.serializer()), signUpParams));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(signUpParams);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str7, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        createMapBuilder.put(SIGNUP_DATA, (String) m22924constructorimpl);
        createMapBuilder.put(FIRST_NAME, str5);
        if (str6 != null) {
        }
        int i = 0;
        for (Object obj : StringsKt.chunked(str3, 500)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            createMapBuilder.put(RECAPTCHA + i, (String) obj);
            i = i2;
        }
        Map build = MapsKt.build(createMapBuilder);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        AuthenticationAPIClient.signUp$default(new AuthenticationAPIClient(this.auth0), str, str2, null, BuildConfig.Auth0Connection, build, 4, null).setGrantType("http://auth0.com/oauth/grant-type/password-realm").setScope("openid offline_access").start(new Callback<Credentials, AuthenticationException>() { // from class: com.moneyfarm.data.network.client.MfAuth0$signUp$2$1
            @Override // com.auth0.android.callback.Callback
            public void onSuccess(Credentials result) {
                Intrinsics.checkNotNullParameter(result, "result");
                CancellableContinuation<ApiResult<Unit>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion3 = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Success(null)));
            }

            @Override // com.auth0.android.callback.Callback
            public void onFailure(AuthenticationException error) {
                MfError onAuth0Error;
                Intrinsics.checkNotNullParameter(error, "error");
                CancellableContinuation<ApiResult<Unit>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion3 = Result.INSTANCE;
                onAuth0Error = this.onAuth0Error(error);
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Error(onAuth0Error)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|(1:(1:(3:10|11|12)(2:14|15))(4:16|17|18|19))(2:36|(2:38|39)(7:40|41|42|43|44|(1:46)|30))|20|21|22))|53|6|(0)(0)|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d8, code lost:
    
        if (r13 == r7) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object login(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$login$1 mfAuth0$login$1;
        int i;
        String str3;
        AuthenticationException authenticationException;
        MfAuth0 mfAuth0;
        MfError onAuth0Error;
        if (continuation instanceof MfAuth0$login$1) {
            mfAuth0$login$1 = (MfAuth0$login$1) continuation;
            if ((mfAuth0$login$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$login$1.label -= Integer.MIN_VALUE;
                MfAuth0$login$1 mfAuth0$login$12 = mfAuth0$login$1;
                Object obj = mfAuth0$login$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$login$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    try {
                        mfAuth0$login$12.L$0 = str;
                        mfAuth0$login$12.L$1 = str2;
                        mfAuth0$login$12.L$2 = this;
                        mfAuth0$login$12.label = 1;
                        str3 = str;
                    } catch (AuthenticationException e) {
                        e = e;
                        str3 = str;
                        authenticationException = e;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                            mfAuth0$login$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            mfAuth0$login$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            mfAuth0$login$12.L$2 = SpillingKt.nullOutSpilledVariable(authenticationException);
                            mfAuth0$login$12.L$3 = SpillingKt.nullOutSpilledVariable(onAuth0Error);
                            mfAuth0$login$12.label = 2;
                            obj = onMfaRequired(str3, str2, onAuth0Error, mfAuth0$login$12);
                        } else {
                            return new ApiResult.Error(onAuth0Error);
                        }
                    }
                    try {
                        obj = login(str3, str2, "openid offline_access", "https://api.moneyfarm.com/", mfAuth0$login$12);
                        if (obj != coroutine_suspended) {
                            mfAuth0 = this;
                            str2 = str2;
                        }
                    } catch (AuthenticationException e2) {
                        authenticationException = e2;
                        str2 = str2;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (ApiResult) obj;
                }
                mfAuth0 = (MfAuth0) mfAuth0$login$12.L$2;
                str2 = (String) mfAuth0$login$12.L$1;
                String str4 = (String) mfAuth0$login$12.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str3 = str4;
                } catch (AuthenticationException e3) {
                    authenticationException = e3;
                    str3 = str4;
                    onAuth0Error = onAuth0Error(authenticationException);
                    if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                    }
                }
                mfAuth0.onAuth0Success((Credentials) obj);
                return new ApiResult.Success(null);
            }
        }
        mfAuth0$login$1 = new MfAuth0$login$1(this, continuation);
        MfAuth0$login$1 mfAuth0$login$122 = mfAuth0$login$1;
        Object obj2 = mfAuth0$login$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$login$122.label;
        if (i != 0) {
        }
        mfAuth0.onAuth0Success((Credentials) obj2);
        return new ApiResult.Success(null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|(1:(1:(3:10|11|12)(2:14|15))(4:16|17|18|19))(2:36|(2:38|39)(7:40|41|42|43|44|(1:46)|30))|20|21|22))|53|6|(0)(0)|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d7, code lost:
    
        if (r13 == r7) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object loginForEnrollment(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$loginForEnrollment$1 mfAuth0$loginForEnrollment$1;
        int i;
        String str3;
        AuthenticationException authenticationException;
        MfAuth0 mfAuth0;
        MfError onAuth0Error;
        if (continuation instanceof MfAuth0$loginForEnrollment$1) {
            mfAuth0$loginForEnrollment$1 = (MfAuth0$loginForEnrollment$1) continuation;
            if ((mfAuth0$loginForEnrollment$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$loginForEnrollment$1.label -= Integer.MIN_VALUE;
                MfAuth0$loginForEnrollment$1 mfAuth0$loginForEnrollment$12 = mfAuth0$loginForEnrollment$1;
                Object obj = mfAuth0$loginForEnrollment$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$loginForEnrollment$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    try {
                        mfAuth0$loginForEnrollment$12.L$0 = str;
                        mfAuth0$loginForEnrollment$12.L$1 = str2;
                        mfAuth0$loginForEnrollment$12.L$2 = this;
                        mfAuth0$loginForEnrollment$12.label = 1;
                        str3 = str;
                    } catch (AuthenticationException e) {
                        e = e;
                        str3 = str;
                        authenticationException = e;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                            mfAuth0$loginForEnrollment$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            mfAuth0$loginForEnrollment$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            mfAuth0$loginForEnrollment$12.L$2 = SpillingKt.nullOutSpilledVariable(authenticationException);
                            mfAuth0$loginForEnrollment$12.L$3 = SpillingKt.nullOutSpilledVariable(onAuth0Error);
                            mfAuth0$loginForEnrollment$12.label = 2;
                            obj = onMfaRequired(str3, str2, onAuth0Error, mfAuth0$loginForEnrollment$12);
                        } else {
                            return new ApiResult.Error(onAuth0Error);
                        }
                    }
                    try {
                        obj = login(str3, str2, "enroll", BuildConfig.Auth0MfaAudience, mfAuth0$loginForEnrollment$12);
                        if (obj != coroutine_suspended) {
                            mfAuth0 = this;
                            str2 = str2;
                        }
                    } catch (AuthenticationException e2) {
                        authenticationException = e2;
                        str2 = str2;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (ApiResult) obj;
                }
                mfAuth0 = (MfAuth0) mfAuth0$loginForEnrollment$12.L$2;
                str2 = (String) mfAuth0$loginForEnrollment$12.L$1;
                String str4 = (String) mfAuth0$loginForEnrollment$12.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str3 = str4;
                } catch (AuthenticationException e3) {
                    authenticationException = e3;
                    str3 = str4;
                    onAuth0Error = onAuth0Error(authenticationException);
                    if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] != 1) {
                    }
                }
                mfAuth0.onAuth0Success((Credentials) obj);
                return new ApiResult.Success(null);
            }
        }
        mfAuth0$loginForEnrollment$1 = new MfAuth0$loginForEnrollment$1(this, continuation);
        MfAuth0$loginForEnrollment$1 mfAuth0$loginForEnrollment$122 = mfAuth0$loginForEnrollment$1;
        Object obj2 = mfAuth0$loginForEnrollment$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$loginForEnrollment$122.label;
        if (i != 0) {
        }
        mfAuth0.onAuth0Success((Credentials) obj2);
        return new ApiResult.Success(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object loginWithOtp(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$loginWithOtp$1 mfAuth0$loginWithOtp$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof MfAuth0$loginWithOtp$1) {
            mfAuth0$loginWithOtp$1 = (MfAuth0$loginWithOtp$1) continuation;
            if ((mfAuth0$loginWithOtp$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$loginWithOtp$1.label -= Integer.MIN_VALUE;
                Object obj = mfAuth0$loginWithOtp$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$loginWithOtp$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    mfAuth0$loginWithOtp$1.L$0 = str;
                    mfAuth0$loginWithOtp$1.L$1 = str2;
                    mfAuth0$loginWithOtp$1.I$0 = 0;
                    mfAuth0$loginWithOtp$1.label = 1;
                    MfAuth0$loginWithOtp$1 mfAuth0$loginWithOtp$12 = mfAuth0$loginWithOtp$1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(mfAuth0$loginWithOtp$12), 1);
                    cancellableContinuationImpl.initCancellability();
                    final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    new AuthenticationAPIClient(this.auth0).loginWithOTP(str, str2).start(new Callback<Credentials, AuthenticationException>() { // from class: com.moneyfarm.data.network.client.MfAuth0$loginWithOtp$result$1$1
                        @Override // com.auth0.android.callback.Callback
                        public void onSuccess(Credentials result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            CancellableContinuation<ApiResult<Credentials>> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Success(result)));
                        }

                        @Override // com.auth0.android.callback.Callback
                        public void onFailure(AuthenticationException error) {
                            MfError onAuth0Error;
                            Intrinsics.checkNotNullParameter(error, "error");
                            CancellableContinuation<ApiResult<Credentials>> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            onAuth0Error = this.onAuth0Error(error);
                            cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Error(onAuth0Error)));
                        }
                    });
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(mfAuth0$loginWithOtp$12);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = mfAuth0$loginWithOtp$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    onAuth0Success((Credentials) ((ApiResult.Success) apiResult).getValue());
                    return new ApiResult.Success(null);
                }
                if (apiResult instanceof ApiResult.Error) {
                    return new ApiResult.Error(((ApiResult.Error) apiResult).getMfError());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        mfAuth0$loginWithOtp$1 = new MfAuth0$loginWithOtp$1(this, continuation);
        Object obj2 = mfAuth0$loginWithOtp$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$loginWithOtp$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mfaLogin(String str, String str2, String str3, String str4, String str5, Continuation<? super ApiResult<String>> continuation) {
        MfAuth0$mfaLogin$1 mfAuth0$mfaLogin$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof MfAuth0$mfaLogin$1) {
            mfAuth0$mfaLogin$1 = (MfAuth0$mfaLogin$1) continuation;
            if ((mfAuth0$mfaLogin$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$mfaLogin$1.label -= Integer.MIN_VALUE;
                MfAuth0$mfaLogin$1 mfAuth0$mfaLogin$12 = mfAuth0$mfaLogin$1;
                Object obj = mfAuth0$mfaLogin$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$mfaLogin$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    MfAuth0$mfaLogin$result$1 mfAuth0$mfaLogin$result$1 = new MfAuth0$mfaLogin$result$1(this, str, str2, str3, str4, str5, null);
                    mfAuth0$mfaLogin$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfAuth0$mfaLogin$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    mfAuth0$mfaLogin$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    mfAuth0$mfaLogin$12.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    mfAuth0$mfaLogin$12.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    mfAuth0$mfaLogin$12.label = 1;
                    obj = handleApiCall(mfAuth0$mfaLogin$result$1, mfAuth0$mfaLogin$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    ApiResult.Success success = (ApiResult.Success) apiResult;
                    if (success.getValue() != null) {
                        onAuth0Success((Credentials) success.getValue());
                        return new ApiResult.Success(((Credentials) success.getValue()).getRecoveryCode());
                    }
                    return new ApiResult.Error(onAuth0Error(new AuthenticationException("Body is empty", (Exception) null, 2, (DefaultConstructorMarker) null)));
                }
                if (apiResult instanceof ApiResult.Error) {
                    return apiResult;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        mfAuth0$mfaLogin$1 = new MfAuth0$mfaLogin$1(this, continuation);
        MfAuth0$mfaLogin$1 mfAuth0$mfaLogin$122 = mfAuth0$mfaLogin$1;
        Object obj2 = mfAuth0$mfaLogin$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$mfaLogin$122.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    @Override // com.moneyfarm.data.network.service.MfLoginManager
    public Object challenge(String str, String str2, String str3, Continuation<? super ApiResult<Auth0Challenge>> continuation) {
        return !isConnected(this.application) ? new ApiResult.Error(this.connectionError) : handleApiCall(new MfAuth0$challenge$2(this, str, str2, str3, null), continuation);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0392 -> B:145:0x039e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x069d -> B:21:0x06be). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    public java.lang.Object deleteMFAAuthenticators(java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, kotlin.coroutines.Continuation<? super com.moneyfarm.data.utils.ApiResult<kotlin.Unit>> r32) {
        /*
            Method dump skipped, instructions count: 2078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.data.network.client.MfAuth0.deleteMFAAuthenticators(java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object refreshToken(String str, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$refreshToken$1 mfAuth0$refreshToken$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof MfAuth0$refreshToken$1) {
            mfAuth0$refreshToken$1 = (MfAuth0$refreshToken$1) continuation;
            if ((mfAuth0$refreshToken$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$refreshToken$1.label -= Integer.MIN_VALUE;
                Object obj = mfAuth0$refreshToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$refreshToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    mfAuth0$refreshToken$1.L$0 = str;
                    mfAuth0$refreshToken$1.I$0 = 0;
                    mfAuth0$refreshToken$1.label = 1;
                    MfAuth0$refreshToken$1 mfAuth0$refreshToken$12 = mfAuth0$refreshToken$1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(mfAuth0$refreshToken$12), 1);
                    cancellableContinuationImpl.initCancellability();
                    final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    AuthenticationAPIClient.renewAuth$default(new AuthenticationAPIClient(this.auth0), str, null, null, 6, null).start(new Callback<Credentials, AuthenticationException>() { // from class: com.moneyfarm.data.network.client.MfAuth0$refreshToken$result$1$1
                        @Override // com.auth0.android.callback.Callback
                        public void onSuccess(Credentials result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            CancellableContinuation<ApiResult<Credentials>> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Success(result)));
                        }

                        @Override // com.auth0.android.callback.Callback
                        public void onFailure(AuthenticationException error) {
                            MfError onAuth0Error;
                            Intrinsics.checkNotNullParameter(error, "error");
                            CancellableContinuation<ApiResult<Credentials>> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            onAuth0Error = this.onAuth0Error(error);
                            cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Error(onAuth0Error)));
                        }
                    });
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(mfAuth0$refreshToken$12);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = mfAuth0$refreshToken$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    onAuth0Success((Credentials) ((ApiResult.Success) apiResult).getValue());
                    return new ApiResult.Success(null);
                }
                if (apiResult instanceof ApiResult.Error) {
                    return new ApiResult.Error(((ApiResult.Error) apiResult).getMfError());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        mfAuth0$refreshToken$1 = new MfAuth0$refreshToken$1(this, continuation);
        Object obj2 = mfAuth0$refreshToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$refreshToken$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    @Override // com.moneyfarm.data.network.service.MfLoginManager
    public Object resetPassword(String str, Continuation<? super ApiResult<Unit>> continuation) {
        if (!isConnected(this.application)) {
            return new ApiResult.Error(this.connectionError);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        new AuthenticationAPIClient(this.auth0).resetPassword(str, BuildConfig.Auth0Connection).start(new Callback<Void, AuthenticationException>() { // from class: com.moneyfarm.data.network.client.MfAuth0$resetPassword$2$1
            @Override // com.auth0.android.callback.Callback
            public void onSuccess(Void result) {
                CancellableContinuation<ApiResult<Unit>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Success(null)));
            }

            @Override // com.auth0.android.callback.Callback
            public void onFailure(AuthenticationException error) {
                MfError onAuth0Error;
                Intrinsics.checkNotNullParameter(error, "error");
                CancellableContinuation<ApiResult<Unit>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                onAuth0Error = this.onAuth0Error(error);
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new ApiResult.Error(onAuth0Error)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x01ae, code lost:
    
        if (r3 == r6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0080, code lost:
    
        if (r3 == r6) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getMFAEnrollmentQRCode(String str, String str2, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        MfAuth0$getMFAEnrollmentQRCode$1 mfAuth0$getMFAEnrollmentQRCode$1;
        int i;
        ApiResult.Success success;
        List list;
        Pair pair;
        String str3;
        List list2;
        Pair pair2;
        int i2;
        int length;
        Platform platform;
        Platform platform2;
        String str4;
        String str5 = str;
        String str6 = str2;
        if (continuation instanceof MfAuth0$getMFAEnrollmentQRCode$1) {
            mfAuth0$getMFAEnrollmentQRCode$1 = (MfAuth0$getMFAEnrollmentQRCode$1) continuation;
            if ((mfAuth0$getMFAEnrollmentQRCode$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$getMFAEnrollmentQRCode$1.label -= Integer.MIN_VALUE;
                MfAuth0$getMFAEnrollmentQRCode$1 mfAuth0$getMFAEnrollmentQRCode$12 = mfAuth0$getMFAEnrollmentQRCode$1;
                Object obj = mfAuth0$getMFAEnrollmentQRCode$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$getMFAEnrollmentQRCode$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$0 = str5;
                    mfAuth0$getMFAEnrollmentQRCode$12.L$1 = str6;
                    mfAuth0$getMFAEnrollmentQRCode$12.label = 1;
                    obj = getMFAAuthenticators(str5, str6, mfAuth0$getMFAEnrollmentQRCode$12);
                } else if (i == 1) {
                    String str7 = (String) mfAuth0$getMFAEnrollmentQRCode$12.L$1;
                    String str8 = (String) mfAuth0$getMFAEnrollmentQRCode$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    str6 = str7;
                    str5 = str8;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pair2 = (Pair) mfAuth0$getMFAEnrollmentQRCode$12.L$3;
                        ResultKt.throwOnFailure(obj);
                        Auth0Associate auth0Associate = (Auth0Associate) obj;
                        if (auth0Associate.getBarcodeUri() == null) {
                            throw new IllegalStateException("barcode_uri is missing");
                        }
                        return new Pair(TuplesKt.to(pair2.getFirst(), pair2.getSecond()), auth0Associate);
                    }
                    list2 = (List) mfAuth0$getMFAEnrollmentQRCode$12.L$2;
                    str6 = (String) mfAuth0$getMFAEnrollmentQRCode$12.L$1;
                    str3 = (String) mfAuth0$getMFAEnrollmentQRCode$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    pair = (Pair) obj;
                    list = list2;
                    pair2 = pair;
                    MfAuth0MfaApi mfAuth0MfaApi = this.auth0Api;
                    Pair[] pairArr = new Pair[3];
                    i2 = 0;
                    pairArr[0] = TuplesKt.to("content-type", "application/json");
                    String platformKey = this.platformManager.getPlatformKey();
                    Platform[] values = Platform.values();
                    length = values.length;
                    while (true) {
                        if (i2 >= length) {
                            platform = null;
                            break;
                        }
                        Platform platform3 = values[i2];
                        Platform platform4 = platform3;
                        if (platformKey != null && StringsKt.equals(platformKey, platform4.getKey(), true)) {
                            platform = platform3;
                            break;
                        }
                        i2++;
                    }
                    platform2 = platform;
                    if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                        str4 = g.h;
                    } else {
                        str4 = "en";
                    }
                    pairArr[1] = TuplesKt.to("x-request-language", str4);
                    pairArr[2] = TuplesKt.to("authorization", pair2.getFirst() + StringUtils.SPACE + pair2.getSecond());
                    Map<String, String> mutableMapOf = MapsKt.mutableMapOf(pairArr);
                    Map<String, Object> mutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"auth0"}));
                    mfAuth0$getMFAEnrollmentQRCode$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$3 = pair2;
                    mfAuth0$getMFAEnrollmentQRCode$12.label = 3;
                    obj = mfAuth0MfaApi.generateAssociate(mutableMapOf, mutableMapOf2, mfAuth0$getMFAEnrollmentQRCode$12);
                }
                success = !(obj instanceof ApiResult.Success) ? (ApiResult.Success) obj : null;
                if (success != null || (r3 = (List) success.getValue()) == null) {
                    List emptyList = CollectionsKt.emptyList();
                }
                list = emptyList;
                if (!list.isEmpty()) {
                    mfAuth0$getMFAEnrollmentQRCode$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    mfAuth0$getMFAEnrollmentQRCode$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    mfAuth0$getMFAEnrollmentQRCode$12.label = 2;
                    obj = getMFAToken(str5, str6, "enroll", BuildConfig.Auth0MfaAudience, mfAuth0$getMFAEnrollmentQRCode$12);
                    if (obj != coroutine_suspended) {
                        str3 = str5;
                        list2 = list;
                        pair = (Pair) obj;
                        list = list2;
                        pair2 = pair;
                        MfAuth0MfaApi mfAuth0MfaApi2 = this.auth0Api;
                        Pair[] pairArr2 = new Pair[3];
                        i2 = 0;
                        pairArr2[0] = TuplesKt.to("content-type", "application/json");
                        String platformKey2 = this.platformManager.getPlatformKey();
                        Platform[] values2 = Platform.values();
                        length = values2.length;
                        while (true) {
                            if (i2 >= length) {
                            }
                            i2++;
                        }
                        platform2 = platform;
                        if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                        }
                        pairArr2[1] = TuplesKt.to("x-request-language", str4);
                        pairArr2[2] = TuplesKt.to("authorization", pair2.getFirst() + StringUtils.SPACE + pair2.getSecond());
                        Map<String, String> mutableMapOf3 = MapsKt.mutableMapOf(pairArr2);
                        Map<String, Object> mutableMapOf22 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"auth0"}));
                        mfAuth0$getMFAEnrollmentQRCode$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                        mfAuth0$getMFAEnrollmentQRCode$12.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                        mfAuth0$getMFAEnrollmentQRCode$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        mfAuth0$getMFAEnrollmentQRCode$12.L$3 = pair2;
                        mfAuth0$getMFAEnrollmentQRCode$12.label = 3;
                        obj = mfAuth0MfaApi2.generateAssociate(mutableMapOf3, mutableMapOf22, mfAuth0$getMFAEnrollmentQRCode$12);
                    }
                    return coroutine_suspended;
                }
                Credentials credentials = this.credentials;
                String valueOf = String.valueOf(credentials != null ? credentials.getType() : null);
                Credentials credentials2 = this.credentials;
                pair = new Pair(valueOf, String.valueOf(credentials2 != null ? credentials2.getAccessToken() : null));
                str3 = str5;
                pair2 = pair;
                MfAuth0MfaApi mfAuth0MfaApi22 = this.auth0Api;
                Pair[] pairArr22 = new Pair[3];
                i2 = 0;
                pairArr22[0] = TuplesKt.to("content-type", "application/json");
                String platformKey22 = this.platformManager.getPlatformKey();
                Platform[] values22 = Platform.values();
                length = values22.length;
                while (true) {
                    if (i2 >= length) {
                    }
                    i2++;
                }
                platform2 = platform;
                if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                }
                pairArr22[1] = TuplesKt.to("x-request-language", str4);
                pairArr22[2] = TuplesKt.to("authorization", pair2.getFirst() + StringUtils.SPACE + pair2.getSecond());
                Map<String, String> mutableMapOf32 = MapsKt.mutableMapOf(pairArr22);
                Map<String, Object> mutableMapOf222 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"auth0"}));
                mfAuth0$getMFAEnrollmentQRCode$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                mfAuth0$getMFAEnrollmentQRCode$12.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                mfAuth0$getMFAEnrollmentQRCode$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
                mfAuth0$getMFAEnrollmentQRCode$12.L$3 = pair2;
                mfAuth0$getMFAEnrollmentQRCode$12.label = 3;
                obj = mfAuth0MfaApi22.generateAssociate(mutableMapOf32, mutableMapOf222, mfAuth0$getMFAEnrollmentQRCode$12);
            }
        }
        mfAuth0$getMFAEnrollmentQRCode$1 = new MfAuth0$getMFAEnrollmentQRCode$1(this, continuation);
        MfAuth0$getMFAEnrollmentQRCode$1 mfAuth0$getMFAEnrollmentQRCode$122 = mfAuth0$getMFAEnrollmentQRCode$1;
        Object obj2 = mfAuth0$getMFAEnrollmentQRCode$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$getMFAEnrollmentQRCode$122.label;
        if (i != 0) {
        }
        if (!(obj2 instanceof ApiResult.Success)) {
        }
        if (success != null) {
        }
        List emptyList2 = CollectionsKt.emptyList();
        list = emptyList2;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x01dc, code lost:
    
        if (r3 == r6) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getMFAEnrollmentSMS(String str, String str2, String str3, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        MfAuth0$getMFAEnrollmentSMS$1 mfAuth0$getMFAEnrollmentSMS$1;
        int i;
        String str4;
        ApiResult.Success success;
        List list;
        String str5;
        Pair pair;
        String str6;
        String str7;
        String str8;
        List list2;
        int i2;
        int length;
        Platform platform;
        Platform platform2;
        String str9;
        String str10 = str;
        String str11 = str2;
        if (continuation instanceof MfAuth0$getMFAEnrollmentSMS$1) {
            mfAuth0$getMFAEnrollmentSMS$1 = (MfAuth0$getMFAEnrollmentSMS$1) continuation;
            if ((mfAuth0$getMFAEnrollmentSMS$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$getMFAEnrollmentSMS$1.label -= Integer.MIN_VALUE;
                MfAuth0$getMFAEnrollmentSMS$1 mfAuth0$getMFAEnrollmentSMS$12 = mfAuth0$getMFAEnrollmentSMS$1;
                Object obj = mfAuth0$getMFAEnrollmentSMS$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$getMFAEnrollmentSMS$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    mfAuth0$getMFAEnrollmentSMS$12.L$0 = str10;
                    mfAuth0$getMFAEnrollmentSMS$12.L$1 = str11;
                    mfAuth0$getMFAEnrollmentSMS$12.L$2 = str3;
                    mfAuth0$getMFAEnrollmentSMS$12.label = 1;
                    Object mFAAuthenticators = getMFAAuthenticators(str10, str11, mfAuth0$getMFAEnrollmentSMS$12);
                    if (mFAAuthenticators != coroutine_suspended) {
                        str4 = str3;
                        obj = mFAAuthenticators;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    String str12 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$2;
                    str11 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$1;
                    String str13 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    str4 = str12;
                    str10 = str13;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pair = (Pair) mfAuth0$getMFAEnrollmentSMS$12.L$4;
                        ResultKt.throwOnFailure(obj);
                        return new Pair(TuplesKt.to(pair.getFirst(), pair.getSecond()), (Auth0Associate) obj);
                    }
                    list2 = (List) mfAuth0$getMFAEnrollmentSMS$12.L$3;
                    str8 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$2;
                    str7 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$1;
                    str5 = (String) mfAuth0$getMFAEnrollmentSMS$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = list2;
                    pair = (Pair) obj;
                    str6 = str8;
                    str11 = str7;
                    MfAuth0MfaApi mfAuth0MfaApi = this.auth0Api;
                    Pair[] pairArr = new Pair[3];
                    i2 = 0;
                    pairArr[0] = TuplesKt.to("content-type", "application/json");
                    String platformKey = this.platformManager.getPlatformKey();
                    Platform[] values = Platform.values();
                    length = values.length;
                    while (true) {
                        if (i2 >= length) {
                            platform = null;
                            break;
                        }
                        Platform platform3 = values[i2];
                        Platform platform4 = platform3;
                        if (platformKey != null && StringsKt.equals(platformKey, platform4.getKey(), true)) {
                            platform = platform3;
                            break;
                        }
                        i2++;
                    }
                    platform2 = platform;
                    if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                        str9 = g.h;
                    } else {
                        str9 = "en";
                    }
                    pairArr[1] = TuplesKt.to("x-request-language", str9);
                    pairArr[2] = TuplesKt.to("authorization", pair.getFirst() + StringUtils.SPACE + pair.getSecond());
                    Map<String, String> mutableMapOf = MapsKt.mutableMapOf(pairArr);
                    Map<String, Object> mutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"sms"}), TuplesKt.to("phone_number", str6));
                    mfAuth0$getMFAEnrollmentSMS$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    mfAuth0$getMFAEnrollmentSMS$12.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                    mfAuth0$getMFAEnrollmentSMS$12.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                    mfAuth0$getMFAEnrollmentSMS$12.L$3 = SpillingKt.nullOutSpilledVariable(list);
                    mfAuth0$getMFAEnrollmentSMS$12.L$4 = pair;
                    mfAuth0$getMFAEnrollmentSMS$12.label = 3;
                    obj = mfAuth0MfaApi.generateAssociate(mutableMapOf, mutableMapOf2, mfAuth0$getMFAEnrollmentSMS$12);
                }
                success = !(obj instanceof ApiResult.Success) ? (ApiResult.Success) obj : null;
                if (success != null || (r3 = (List) success.getValue()) == null) {
                    List emptyList = CollectionsKt.emptyList();
                }
                list = emptyList;
                if (!list.isEmpty()) {
                    mfAuth0$getMFAEnrollmentSMS$12.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                    mfAuth0$getMFAEnrollmentSMS$12.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                    mfAuth0$getMFAEnrollmentSMS$12.L$2 = str4;
                    mfAuth0$getMFAEnrollmentSMS$12.L$3 = SpillingKt.nullOutSpilledVariable(list);
                    mfAuth0$getMFAEnrollmentSMS$12.label = 2;
                    obj = getMFAToken(str10, str11, "enroll", BuildConfig.Auth0MfaAudience, mfAuth0$getMFAEnrollmentSMS$12);
                    if (obj != coroutine_suspended) {
                        str7 = str11;
                        str8 = str4;
                        str5 = str10;
                        list2 = list;
                        list = list2;
                        pair = (Pair) obj;
                        str6 = str8;
                        str11 = str7;
                        MfAuth0MfaApi mfAuth0MfaApi2 = this.auth0Api;
                        Pair[] pairArr2 = new Pair[3];
                        i2 = 0;
                        pairArr2[0] = TuplesKt.to("content-type", "application/json");
                        String platformKey2 = this.platformManager.getPlatformKey();
                        Platform[] values2 = Platform.values();
                        length = values2.length;
                        while (true) {
                            if (i2 >= length) {
                            }
                            i2++;
                        }
                        platform2 = platform;
                        if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                        }
                        pairArr2[1] = TuplesKt.to("x-request-language", str9);
                        pairArr2[2] = TuplesKt.to("authorization", pair.getFirst() + StringUtils.SPACE + pair.getSecond());
                        Map<String, String> mutableMapOf3 = MapsKt.mutableMapOf(pairArr2);
                        Map<String, Object> mutableMapOf22 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"sms"}), TuplesKt.to("phone_number", str6));
                        mfAuth0$getMFAEnrollmentSMS$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                        mfAuth0$getMFAEnrollmentSMS$12.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                        mfAuth0$getMFAEnrollmentSMS$12.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                        mfAuth0$getMFAEnrollmentSMS$12.L$3 = SpillingKt.nullOutSpilledVariable(list);
                        mfAuth0$getMFAEnrollmentSMS$12.L$4 = pair;
                        mfAuth0$getMFAEnrollmentSMS$12.label = 3;
                        obj = mfAuth0MfaApi2.generateAssociate(mutableMapOf3, mutableMapOf22, mfAuth0$getMFAEnrollmentSMS$12);
                    }
                    return coroutine_suspended;
                }
                Credentials credentials = this.credentials;
                String valueOf = String.valueOf(credentials != null ? credentials.getType() : null);
                Credentials credentials2 = this.credentials;
                String str14 = str4;
                str5 = str10;
                pair = new Pair(valueOf, String.valueOf(credentials2 != null ? credentials2.getAccessToken() : null));
                str6 = str14;
                MfAuth0MfaApi mfAuth0MfaApi22 = this.auth0Api;
                Pair[] pairArr22 = new Pair[3];
                i2 = 0;
                pairArr22[0] = TuplesKt.to("content-type", "application/json");
                String platformKey22 = this.platformManager.getPlatformKey();
                Platform[] values22 = Platform.values();
                length = values22.length;
                while (true) {
                    if (i2 >= length) {
                    }
                    i2++;
                }
                platform2 = platform;
                if ((platform2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform2.ordinal()]) == 1) {
                }
                pairArr22[1] = TuplesKt.to("x-request-language", str9);
                pairArr22[2] = TuplesKt.to("authorization", pair.getFirst() + StringUtils.SPACE + pair.getSecond());
                Map<String, String> mutableMapOf32 = MapsKt.mutableMapOf(pairArr22);
                Map<String, Object> mutableMapOf222 = MapsKt.mutableMapOf(TuplesKt.to("authenticator_types", new String[]{"oob"}), TuplesKt.to("oob_channels", new String[]{"sms"}), TuplesKt.to("phone_number", str6));
                mfAuth0$getMFAEnrollmentSMS$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                mfAuth0$getMFAEnrollmentSMS$12.L$1 = SpillingKt.nullOutSpilledVariable(str11);
                mfAuth0$getMFAEnrollmentSMS$12.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                mfAuth0$getMFAEnrollmentSMS$12.L$3 = SpillingKt.nullOutSpilledVariable(list);
                mfAuth0$getMFAEnrollmentSMS$12.L$4 = pair;
                mfAuth0$getMFAEnrollmentSMS$12.label = 3;
                obj = mfAuth0MfaApi22.generateAssociate(mutableMapOf32, mutableMapOf222, mfAuth0$getMFAEnrollmentSMS$12);
            }
        }
        mfAuth0$getMFAEnrollmentSMS$1 = new MfAuth0$getMFAEnrollmentSMS$1(this, continuation);
        MfAuth0$getMFAEnrollmentSMS$1 mfAuth0$getMFAEnrollmentSMS$122 = mfAuth0$getMFAEnrollmentSMS$1;
        Object obj2 = mfAuth0$getMFAEnrollmentSMS$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$getMFAEnrollmentSMS$122.label;
        if (i != 0) {
        }
        if (!(obj2 instanceof ApiResult.Success)) {
        }
        if (success != null) {
        }
        List emptyList2 = CollectionsKt.emptyList();
        list = emptyList2;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object requestTokenForOTPRequest(String str, String str2, Continuation<? super ApiResult<String>> continuation) {
        MfAuth0$requestTokenForOTPRequest$1 mfAuth0$requestTokenForOTPRequest$1;
        int i;
        AuthenticationException authenticationException;
        if (continuation instanceof MfAuth0$requestTokenForOTPRequest$1) {
            mfAuth0$requestTokenForOTPRequest$1 = (MfAuth0$requestTokenForOTPRequest$1) continuation;
            if ((mfAuth0$requestTokenForOTPRequest$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$requestTokenForOTPRequest$1.label -= Integer.MIN_VALUE;
                MfAuth0$requestTokenForOTPRequest$1 mfAuth0$requestTokenForOTPRequest$12 = mfAuth0$requestTokenForOTPRequest$1;
                Object obj = mfAuth0$requestTokenForOTPRequest$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$requestTokenForOTPRequest$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!isConnected(this.application)) {
                        return new ApiResult.Error(this.connectionError);
                    }
                    try {
                        mfAuth0$requestTokenForOTPRequest$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        mfAuth0$requestTokenForOTPRequest$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        mfAuth0$requestTokenForOTPRequest$12.label = 1;
                        try {
                            obj = login(str, str2, "send:otp", "https://api.moneyfarm.com/", mfAuth0$requestTokenForOTPRequest$12);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (AuthenticationException e) {
                            e = e;
                            authenticationException = e;
                            return new ApiResult.Error(onAuth0Error(authenticationException));
                        }
                    } catch (AuthenticationException e2) {
                        e = e2;
                        authenticationException = e;
                        return new ApiResult.Error(onAuth0Error(authenticationException));
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (AuthenticationException e3) {
                        authenticationException = e3;
                        return new ApiResult.Error(onAuth0Error(authenticationException));
                    }
                }
                return new ApiResult.Success(((Credentials) obj).getAccessToken());
            }
        }
        mfAuth0$requestTokenForOTPRequest$1 = new MfAuth0$requestTokenForOTPRequest$1(this, continuation);
        MfAuth0$requestTokenForOTPRequest$1 mfAuth0$requestTokenForOTPRequest$122 = mfAuth0$requestTokenForOTPRequest$1;
        Object obj2 = mfAuth0$requestTokenForOTPRequest$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$requestTokenForOTPRequest$122.label;
        if (i != 0) {
        }
        return new ApiResult.Success(((Credentials) obj2).getAccessToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getMFAToken(String str, String str2, String str3, String str4, Continuation<? super Pair<String, String>> continuation) throws Exception {
        MfAuth0$getMFAToken$1 mfAuth0$getMFAToken$1;
        int i;
        AuthenticationException authenticationException;
        MfError onAuth0Error;
        if (continuation instanceof MfAuth0$getMFAToken$1) {
            mfAuth0$getMFAToken$1 = (MfAuth0$getMFAToken$1) continuation;
            if ((mfAuth0$getMFAToken$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$getMFAToken$1.label -= Integer.MIN_VALUE;
                MfAuth0$getMFAToken$1 mfAuth0$getMFAToken$12 = mfAuth0$getMFAToken$1;
                Object obj = mfAuth0$getMFAToken$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$getMFAToken$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        mfAuth0$getMFAToken$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        mfAuth0$getMFAToken$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        mfAuth0$getMFAToken$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                        mfAuth0$getMFAToken$12.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        mfAuth0$getMFAToken$12.label = 1;
                    } catch (AuthenticationException e) {
                        e = e;
                        authenticationException = e;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] == 1) {
                            String mfaToken = onAuth0Error.getMfaToken();
                            if (mfaToken == null) {
                                mfaToken = "";
                            }
                            return TuplesKt.to(AuthorizationService.AUTH_HEADER_BEARER_PREFIX, mfaToken);
                        }
                        throw authenticationException;
                    }
                    try {
                        obj = login(str, str2, str3, str4, mfAuth0$getMFAToken$12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (AuthenticationException e2) {
                        e = e2;
                        authenticationException = e;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] == 1) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (AuthenticationException e3) {
                        authenticationException = e3;
                        onAuth0Error = onAuth0Error(authenticationException);
                        if (WhenMappings.$EnumSwitchMapping$0[onAuth0Error.getType().ordinal()] == 1) {
                        }
                    }
                }
                Credentials credentials = (Credentials) obj;
                onAuth0Success(credentials);
                return TuplesKt.to(credentials.getType(), credentials.getAccessToken());
            }
        }
        mfAuth0$getMFAToken$1 = new MfAuth0$getMFAToken$1(this, continuation);
        MfAuth0$getMFAToken$1 mfAuth0$getMFAToken$122 = mfAuth0$getMFAToken$1;
        Object obj2 = mfAuth0$getMFAToken$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$getMFAToken$122.label;
        if (i != 0) {
        }
        Credentials credentials2 = (Credentials) obj2;
        onAuth0Success(credentials2);
        return TuplesKt.to(credentials2.getType(), credentials2.getAccessToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onMfaRequired(String str, String str2, MfError mfError, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$onMfaRequired$1 mfAuth0$onMfaRequired$1;
        int i;
        String str3;
        List<Auth0Authenticator> list;
        if (continuation instanceof MfAuth0$onMfaRequired$1) {
            mfAuth0$onMfaRequired$1 = (MfAuth0$onMfaRequired$1) continuation;
            if ((mfAuth0$onMfaRequired$1.label & Integer.MIN_VALUE) != 0) {
                mfAuth0$onMfaRequired$1.label -= Integer.MIN_VALUE;
                Object obj = mfAuth0$onMfaRequired$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfAuth0$onMfaRequired$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Enrollment enrollmentData = this.enrollmentManager.getEnrollmentData();
                    String mfaToken = mfError.getMfaToken();
                    if (mfaToken != null && enrollmentData != null) {
                        String generate = new OTPUtils(enrollmentData).generate();
                        if (generate != null) {
                            mfAuth0$onMfaRequired$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            mfAuth0$onMfaRequired$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            mfAuth0$onMfaRequired$1.L$2 = mfError;
                            mfAuth0$onMfaRequired$1.L$3 = SpillingKt.nullOutSpilledVariable(enrollmentData);
                            mfAuth0$onMfaRequired$1.L$4 = SpillingKt.nullOutSpilledVariable(mfaToken);
                            mfAuth0$onMfaRequired$1.L$5 = SpillingKt.nullOutSpilledVariable(generate);
                            mfAuth0$onMfaRequired$1.I$0 = 0;
                            mfAuth0$onMfaRequired$1.label = 1;
                            obj = loginWithOtp(mfaToken, generate, mfAuth0$onMfaRequired$1);
                        }
                    } else {
                        mfAuth0$onMfaRequired$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        mfAuth0$onMfaRequired$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        mfAuth0$onMfaRequired$1.L$2 = SpillingKt.nullOutSpilledVariable(mfError);
                        mfAuth0$onMfaRequired$1.L$3 = SpillingKt.nullOutSpilledVariable(enrollmentData);
                        mfAuth0$onMfaRequired$1.L$4 = mfaToken;
                        mfAuth0$onMfaRequired$1.label = 2;
                        obj = getMFAAuthenticators(str, str2, mfAuth0$onMfaRequired$1);
                        if (obj != coroutine_suspended) {
                            str3 = mfaToken;
                            ApiResult apiResult = (ApiResult) obj;
                            if (!(apiResult instanceof ApiResult.Success)) {
                            }
                            if (r7 != null) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) mfAuth0$onMfaRequired$1.L$4;
                    ResultKt.throwOnFailure(obj);
                    ApiResult apiResult2 = (ApiResult) obj;
                    ApiResult.Success success = !(apiResult2 instanceof ApiResult.Success) ? (ApiResult.Success) apiResult2 : null;
                    return (success != null || (list = (List) success.getValue()) == null || str3 == null || list.isEmpty()) ? apiResult2 : new ApiResult.Error(MfError.INSTANCE.mfaRequiredError(str3, list));
                }
                int i2 = mfAuth0$onMfaRequired$1.I$0;
                MfError mfError2 = (MfError) mfAuth0$onMfaRequired$1.L$2;
                ResultKt.throwOnFailure(obj);
                mfError = mfError2;
                ApiResult apiResult3 = (ApiResult) obj;
                if (apiResult3 != null) {
                    return apiResult3;
                }
                return new ApiResult.Error(mfError);
            }
        }
        mfAuth0$onMfaRequired$1 = new MfAuth0$onMfaRequired$1(this, continuation);
        Object obj2 = mfAuth0$onMfaRequired$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$onMfaRequired$1.label;
        if (i != 0) {
        }
        return new ApiResult.Error(mfError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        if (r14 != r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getMFAAuthenticators(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfAuth0$getMFAAuthenticators$1 mfAuth0$getMFAAuthenticators$1;
        int i;
        MfAuth0 mfAuth0;
        String str3;
        String str4;
        Exception exc;
        try {
            if (continuation instanceof MfAuth0$getMFAAuthenticators$1) {
                mfAuth0$getMFAAuthenticators$1 = (MfAuth0$getMFAAuthenticators$1) continuation;
                if ((mfAuth0$getMFAAuthenticators$1.label & Integer.MIN_VALUE) != 0) {
                    mfAuth0$getMFAAuthenticators$1.label -= Integer.MIN_VALUE;
                    MfAuth0$getMFAAuthenticators$1 mfAuth0$getMFAAuthenticators$12 = mfAuth0$getMFAAuthenticators$1;
                    Object obj = mfAuth0$getMFAAuthenticators$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = mfAuth0$getMFAAuthenticators$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        mfAuth0$getMFAAuthenticators$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        mfAuth0$getMFAAuthenticators$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        mfAuth0$getMFAAuthenticators$12.label = 1;
                        mfAuth0 = this;
                        obj = mfAuth0.getMFAToken(str, str2, "read:authenticators", BuildConfig.Auth0MfaAudience, mfAuth0$getMFAAuthenticators$12);
                        if (obj != coroutine_suspended) {
                            str3 = str;
                            str4 = str2;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        try {
                            ResultKt.throwOnFailure(obj);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : (Iterable) obj) {
                                if (((Auth0Authenticator) obj2).getActive()) {
                                    arrayList.add(obj2);
                                }
                            }
                            return new ApiResult.Success(arrayList);
                        } catch (Exception e) {
                            exc = e;
                            exc.printStackTrace();
                            return new ApiResult.Error(MfError.INSTANCE.parse(exc));
                        }
                    }
                    str4 = (String) mfAuth0$getMFAAuthenticators$12.L$1;
                    str3 = (String) mfAuth0$getMFAAuthenticators$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    mfAuth0 = this;
                    Pair pair = (Pair) obj;
                    MfAuth0MfaApi mfAuth0MfaApi = mfAuth0.auth0Api;
                    Map<String, String> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("content-type", "application/json"), TuplesKt.to("authorization", pair.getFirst() + StringUtils.SPACE + pair.getSecond()));
                    mfAuth0$getMFAAuthenticators$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                    mfAuth0$getMFAAuthenticators$12.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    mfAuth0$getMFAAuthenticators$12.L$2 = SpillingKt.nullOutSpilledVariable(pair);
                    mfAuth0$getMFAAuthenticators$12.label = 2;
                    obj = mfAuth0MfaApi.getAuthenticators(mutableMapOf, mfAuth0$getMFAAuthenticators$12);
                }
            }
            MfAuth0MfaApi mfAuth0MfaApi2 = mfAuth0.auth0Api;
            Map<String, String> mutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to("content-type", "application/json"), TuplesKt.to("authorization", pair.getFirst() + StringUtils.SPACE + pair.getSecond()));
            mfAuth0$getMFAAuthenticators$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            mfAuth0$getMFAAuthenticators$12.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            mfAuth0$getMFAAuthenticators$12.L$2 = SpillingKt.nullOutSpilledVariable(pair);
            mfAuth0$getMFAAuthenticators$12.label = 2;
            obj = mfAuth0MfaApi2.getAuthenticators(mutableMapOf2, mfAuth0$getMFAAuthenticators$12);
        } catch (Exception e2) {
            exc = e2;
            exc.printStackTrace();
            return new ApiResult.Error(MfError.INSTANCE.parse(exc));
        }
        mfAuth0$getMFAAuthenticators$1 = new MfAuth0$getMFAAuthenticators$1(this, continuation);
        MfAuth0$getMFAAuthenticators$1 mfAuth0$getMFAAuthenticators$122 = mfAuth0$getMFAAuthenticators$1;
        Object obj3 = mfAuth0$getMFAAuthenticators$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfAuth0$getMFAAuthenticators$122.label;
        if (i != 0) {
        }
        Pair pair2 = (Pair) obj3;
    }

    @Override // com.moneyfarm.data.network.service.MfLoginManager
    /* renamed from: getAuthToken, reason: from getter */
    public Credentials getCredentials() {
        return this.credentials;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object login(String str, String str2, String str3, String str4, Continuation<? super Credentials> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        new AuthenticationAPIClient(this.auth0).login(str, str2, BuildConfig.Auth0Connection).setGrantType("http://auth0.com/oauth/grant-type/password-realm").setScope(str3).setAudience(str4).start(new Callback<Credentials, AuthenticationException>() { // from class: com.moneyfarm.data.network.client.MfAuth0$login$3$1
            @Override // com.auth0.android.callback.Callback
            public void onSuccess(Credentials result) {
                Intrinsics.checkNotNullParameter(result, "result");
                CancellableContinuation<Credentials> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(result));
            }

            @Override // com.auth0.android.callback.Callback
            public void onFailure(AuthenticationException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                CancellableContinuation<Credentials> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(error)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
