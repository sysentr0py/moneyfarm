package com.moneyfarm.sections.signup;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.ParcelableNotification;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.BuildConfig;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.apppreferences.GetAppPreferencesUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianAllowAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDeleteUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianDenyAuthorizationUseCase;
import com.moneyfarm.core.interactors.mfa.GuardianUpdateEnrollUseCase;
import com.moneyfarm.core.interactors.push.DeletePushDeviceUseCase;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.promotions.VerifyCodeResponseEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAManager;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.signup.PromoState;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Deferred;

/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J6\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020@2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0082@¢\u0006\u0002\u0010IJ<\u0010J\u001a\u00020B\"\u0004\b\u0000\u0010K2\b\u0010L\u001a\u0004\u0018\u00010M2\f\u0010N\u001a\b\u0012\u0004\u0012\u0002HK0O2\u0014\u0010P\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001HK0R0QH\u0002J\\\u0010S\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001HK0R0T\"\u0004\b\u0000\u0010K2\b\u0010L\u001a\u0004\u0018\u00010M2\f\u0010N\u001a\b\u0012\u0004\u0012\u0002HK0O2\u0006\u0010E\u001a\u00020@2\u0006\u0010U\u001a\u00020@2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0002J6\u0010V\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0R2\b\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010Y\u001a\u00020G2\u0006\u0010Z\u001a\u00020GH\u0086@¢\u0006\u0002\u0010[J*\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0R0Q2\u0006\u0010Y\u001a\u00020G2\u0006\u0010Z\u001a\u00020GJ\u0016\u0010]\u001a\b\u0012\u0004\u0012\u00020G0^H\u0082@¢\u0006\u0004\b_\u0010`Jh\u0010a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0R2\u0006\u0010Y\u001a\u00020G2\u0006\u0010Z\u001a\u00020G2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020G2\u0006\u0010e\u001a\u00020@2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0086@¢\u0006\u0002\u0010gJ\u001c\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0R0Q2\b\u0010L\u001a\u0004\u0018\u00010MJ\u001e\u0010i\u001a\b\u0012\u0004\u0012\u00020@0R2\b\u0010L\u001a\u0004\u0018\u00010MH\u0082@¢\u0006\u0002\u0010jJ\u0006\u0010k\u001a\u00020BJ\u0006\u0010l\u001a\u00020BJ\b\u0010m\u001a\u0004\u0018\u00010GJ\u0010\u0010n\u001a\u00020@2\u0006\u0010o\u001a\u00020GH\u0007J\u001c\u0010p\u001a\b\u0012\u0004\u0012\u00020q0R2\u0006\u0010o\u001a\u00020GH\u0086@¢\u0006\u0002\u0010rJ\u0010\u0010s\u001a\u00020B2\b\u0010t\u001a\u0004\u0018\u00010<J\u0010\u0010u\u001a\u00020B2\b\u0010t\u001a\u0004\u0018\u00010<J@\u0010v\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0R0Q2\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010w\u001a\u0004\u0018\u00010G2\u0006\u0010x\u001a\u00020G2\b\b\u0002\u0010y\u001a\u00020@Jb\u0010z\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010G0R0Q2\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010w\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010G2\b\b\u0002\u0010y\u001a\u00020@J\u001e\u0010\u007f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010B0R0Q2\b\u0010L\u001a\u0004\u0018\u00010MJ4\u0010\u0080\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0081\u00010R0Q2\b\u0010w\u001a\u0004\u0018\u00010G2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010G2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010GJ\u0007\u0010\u0084\u0001\u001a\u00020@J\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020@0QJ\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020@0QJ\u0018\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020@0Q2\u0007\u0010\u0088\u0001\u001a\u00020@H\u0002J\u001c\u0010\u0089\u0001\u001a\u00020B2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0082@¢\u0006\u0003\u0010\u008c\u0001J\u0007\u0010\u008d\u0001\u001a\u00020@J\u0007\u0010\u008e\u0001\u001a\u00020BJ\u0007\u0010\u008f\u0001\u001a\u00020@J\u0007\u0010\u0090\u0001\u001a\u00020BJ\u0007\u0010\u0091\u0001\u001a\u00020@J\t\u0010\u0092\u0001\u001a\u00020@H\u0002J\u000f\u0010\u0093\u0001\u001a\u00020BH\u0082@¢\u0006\u0002\u0010`R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0006\u001a\u00020\u00078G¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\b\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\n\u001a\u00020\u000b8G¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\f\u001a\u00020\r8G¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u000e\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0014\u001a\u00020\u00158G¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0016\u001a\u00020\u00178G¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0018\u001a\u00020\u00198G¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001a\u001a\u00020\u001b8G¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001c\u001a\u00020\u001d8G¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0;8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0094\u0001"}, d2 = {"Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "Lcom/moneyfarm/MfViewModel;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "promotionsRepository", "Lcom/moneyfarm/domain/repository/PromotionsRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getAppPreferencesUseCase", "Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;", "mfaManager", "Lcom/moneyfarm/sections/mfa/MFAManager;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", "guardianAllowAuthorizationUseCase", "Lcom/moneyfarm/core/interactors/mfa/GuardianAllowAuthorizationUseCase;", "guardianDenyAuthorizationUseCase", "Lcom/moneyfarm/core/interactors/mfa/GuardianDenyAuthorizationUseCase;", "guardianDeleteUseCase", "Lcom/moneyfarm/core/interactors/mfa/GuardianDeleteUseCase;", "guardianUpdateEnrollUseCase", "Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase;", "deletePushDeviceUseCase", "Lcom/moneyfarm/core/interactors/push/DeletePushDeviceUseCase;", "auth0ErrorMapper", "Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/PromotionsRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;Lcom/moneyfarm/sections/mfa/MFAManager;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/data/preferences/EnrollmentManager;Lcom/moneyfarm/data/preferences/PinManager;Lcom/moneyfarm/core/interactors/mfa/GuardianAllowAuthorizationUseCase;Lcom/moneyfarm/core/interactors/mfa/GuardianDenyAuthorizationUseCase;Lcom/moneyfarm/core/interactors/mfa/GuardianDeleteUseCase;Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase;Lcom/moneyfarm/core/interactors/push/DeletePushDeviceUseCase;Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;)V", "getApplication", "()Landroid/app/Application;", "getDataManager", "()Lcom/moneyfarm/core/Datamanager;", "getPromotionsRepository", "()Lcom/moneyfarm/domain/repository/PromotionsRepository;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getGetAppPreferencesUseCase", "()Lcom/moneyfarm/core/interactors/apppreferences/GetAppPreferencesUseCase;", "getMfaManager", "()Lcom/moneyfarm/sections/mfa/MFAManager;", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "getGuardianAllowAuthorizationUseCase", "()Lcom/moneyfarm/core/interactors/mfa/GuardianAllowAuthorizationUseCase;", "getGuardianDenyAuthorizationUseCase", "()Lcom/moneyfarm/core/interactors/mfa/GuardianDenyAuthorizationUseCase;", "getGuardianDeleteUseCase", "()Lcom/moneyfarm/core/interactors/mfa/GuardianDeleteUseCase;", "getGuardianUpdateEnrollUseCase", "()Lcom/moneyfarm/core/interactors/mfa/GuardianUpdateEnrollUseCase;", "getDeletePushDeviceUseCase", "()Lcom/moneyfarm/core/interactors/push/DeletePushDeviceUseCase;", "guardianNotificationLiveData", "Landroidx/lifecycle/LiveData;", "Lcom/auth0/android/guardian/sdk/ParcelableNotification;", "getGuardianNotificationLiveData", "()Landroidx/lifecycle/LiveData;", "hasEnrollments", "", "updateFeatureProviders", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "journey", "", "intent", "(Lcom/moneyfarm/domain/entities/user/UserEntity;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onApiResult", ExifInterface.GPS_DIRECTION_TRUE, "activity", "Landroid/app/Activity;", "apiResult", "Lcom/moneyfarm/data/utils/ApiResult;", "liveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "onApiResultAsync", "Lkotlinx/coroutines/Deferred;", "updateGuardianEnroll", FirebaseAnalytics.Event.LOGIN, "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "username", "password", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginForEnrollment", "fetchReCaptchaToken", "Lkotlin/Result;", "fetchReCaptchaToken-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signUp", "platform", "Lcom/moneyfarm/data/enum/Platform;", "firstName", IConstantsKt.ACCEPTED_MARKETING, "referralCode", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/enum/Platform;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pinLogin", "loginWithPin", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAppNotification", "cleanNotificationLiveData", "getReferralCode", "isMgmReferral", "code", "checkPromoCode", "Lcom/moneyfarm/sections/signup/PromoState;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allowAuthorization", "parcelableNotification", "denyAuthorization", "loginWithOtp", "mfaToken", "otp", "updateUser", "mfaLogin", "recoveryCode", "otpCode", "oobCode", "bindingCode", "onMfaLoginDelayed", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "challengeType", "authenticatorId", "isDeviceEnrolled", "logout", "logoutByKeeping2FA", "internalLogout", "explicit", "updateMfaEnrollment", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPromptForPasscodeSetup", "disablePromptForPasscodeSetup", "shouldPromptForNotificationsPermission", "disablePromptForNotificationsPermission", "shouldEnrollMFAOnLogin", "isMFALoginEnabled", "checkEnrollments", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AuthorizationViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final Application application;
    private final Auth0ErrorMapper auth0ErrorMapper;
    private final Datamanager dataManager;
    private final DeletePushDeviceUseCase deletePushDeviceUseCase;
    private final EnrollmentManager enrollmentManager;
    private final GetAppPreferencesUseCase getAppPreferencesUseCase;
    private final GuardianAllowAuthorizationUseCase guardianAllowAuthorizationUseCase;
    private final GuardianDeleteUseCase guardianDeleteUseCase;
    private final GuardianDenyAuthorizationUseCase guardianDenyAuthorizationUseCase;
    private final GuardianUpdateEnrollUseCase guardianUpdateEnrollUseCase;
    private boolean hasEnrollments;
    private final MFAManager mfaManager;
    private final PinManager pinManager;
    private final PreferencesManager preferencesManager;
    private final PromotionsRepository promotionsRepository;
    private final UserDataSource userDataSource;

    public final Application getApplication() {
        return this.application;
    }

    public final Datamanager getDataManager() {
        return this.dataManager;
    }

    public final PromotionsRepository getPromotionsRepository() {
        return this.promotionsRepository;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final GetAppPreferencesUseCase getGetAppPreferencesUseCase() {
        return this.getAppPreferencesUseCase;
    }

    public final MFAManager getMfaManager() {
        return this.mfaManager;
    }

    public final PreferencesManager getPreferencesManager() {
        return this.preferencesManager;
    }

    public final GuardianAllowAuthorizationUseCase getGuardianAllowAuthorizationUseCase() {
        return this.guardianAllowAuthorizationUseCase;
    }

    public final GuardianDenyAuthorizationUseCase getGuardianDenyAuthorizationUseCase() {
        return this.guardianDenyAuthorizationUseCase;
    }

    public final GuardianDeleteUseCase getGuardianDeleteUseCase() {
        return this.guardianDeleteUseCase;
    }

    public final GuardianUpdateEnrollUseCase getGuardianUpdateEnrollUseCase() {
        return this.guardianUpdateEnrollUseCase;
    }

    public final DeletePushDeviceUseCase getDeletePushDeviceUseCase() {
        return this.deletePushDeviceUseCase;
    }

    public AuthorizationViewModel(Application application, Datamanager dataManager, PromotionsRepository promotionsRepository, UserDataSource userDataSource, GetAppPreferencesUseCase getAppPreferencesUseCase, MFAManager mfaManager, PreferencesManager preferencesManager, EnrollmentManager enrollmentManager, PinManager pinManager, GuardianAllowAuthorizationUseCase guardianAllowAuthorizationUseCase, GuardianDenyAuthorizationUseCase guardianDenyAuthorizationUseCase, GuardianDeleteUseCase guardianDeleteUseCase, GuardianUpdateEnrollUseCase guardianUpdateEnrollUseCase, DeletePushDeviceUseCase deletePushDeviceUseCase, Auth0ErrorMapper auth0ErrorMapper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(promotionsRepository, "promotionsRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getAppPreferencesUseCase, "getAppPreferencesUseCase");
        Intrinsics.checkNotNullParameter(mfaManager, "mfaManager");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(enrollmentManager, "enrollmentManager");
        Intrinsics.checkNotNullParameter(pinManager, "pinManager");
        Intrinsics.checkNotNullParameter(guardianAllowAuthorizationUseCase, "guardianAllowAuthorizationUseCase");
        Intrinsics.checkNotNullParameter(guardianDenyAuthorizationUseCase, "guardianDenyAuthorizationUseCase");
        Intrinsics.checkNotNullParameter(guardianDeleteUseCase, "guardianDeleteUseCase");
        Intrinsics.checkNotNullParameter(guardianUpdateEnrollUseCase, "guardianUpdateEnrollUseCase");
        Intrinsics.checkNotNullParameter(deletePushDeviceUseCase, "deletePushDeviceUseCase");
        Intrinsics.checkNotNullParameter(auth0ErrorMapper, "auth0ErrorMapper");
        this.application = application;
        this.dataManager = dataManager;
        this.promotionsRepository = promotionsRepository;
        this.userDataSource = userDataSource;
        this.getAppPreferencesUseCase = getAppPreferencesUseCase;
        this.mfaManager = mfaManager;
        this.preferencesManager = preferencesManager;
        this.enrollmentManager = enrollmentManager;
        this.pinManager = pinManager;
        this.guardianAllowAuthorizationUseCase = guardianAllowAuthorizationUseCase;
        this.guardianDenyAuthorizationUseCase = guardianDenyAuthorizationUseCase;
        this.guardianDeleteUseCase = guardianDeleteUseCase;
        this.guardianUpdateEnrollUseCase = guardianUpdateEnrollUseCase;
        this.deletePushDeviceUseCase = deletePushDeviceUseCase;
        this.auth0ErrorMapper = auth0ErrorMapper;
    }

    public final LiveData<ParcelableNotification> getGuardianNotificationLiveData() {
        return this.mfaManager.getGuardianNotificationLiveData();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object updateFeatureProviders$default(AuthorizationViewModel authorizationViewModel, UserEntity userEntity, boolean z, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        return authorizationViewModel.updateFeatureProviders(userEntity, z, str, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void onApiResult(Activity activity, ApiResult<? extends T> apiResult, MutableLiveData<LiveDataResult<T>> liveData) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$onApiResult$1(liveData, this, activity, apiResult, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Deferred onApiResultAsync$default(AuthorizationViewModel authorizationViewModel, Activity activity, ApiResult apiResult, boolean z, boolean z2, String str, String str2, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        return authorizationViewModel.onApiResultAsync(activity, apiResult, z, z2, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Deferred<LiveDataResult<T>> onApiResultAsync(Activity activity, ApiResult<? extends T> apiResult, boolean isNew, boolean updateGuardianEnroll, String journey, String intent) {
        Deferred<LiveDataResult<T>> async$default;
        async$default = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$onApiResultAsync$1(apiResult, updateGuardianEnroll, this, activity, isNew, journey, intent, null), 3, null);
        return async$default;
    }

    public final Object login(Activity activity, String str, String str2, Continuation<? super LiveDataResult<List<Auth0Authenticator>>> continuation) {
        return BuildersKt.withContext(ViewModelKt.getViewModelScope(this).getCoroutineContext(), new AuthorizationViewModel$login$2(this, str, str2, activity, null), continuation);
    }

    public final MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> loginForEnrollment(String username, String password) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$loginForEnrollment$1$1(this, username, password, mutableLiveData, null), 3, null);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r6 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: fetchReCaptchaToken-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m20847fetchReCaptchaTokenIoAF18A(Continuation<? super Result<String>> continuation) {
        AuthorizationViewModel$fetchReCaptchaToken$1 authorizationViewModel$fetchReCaptchaToken$1;
        int i;
        if (continuation instanceof AuthorizationViewModel$fetchReCaptchaToken$1) {
            authorizationViewModel$fetchReCaptchaToken$1 = (AuthorizationViewModel$fetchReCaptchaToken$1) continuation;
            if ((authorizationViewModel$fetchReCaptchaToken$1.label & Integer.MIN_VALUE) != 0) {
                authorizationViewModel$fetchReCaptchaToken$1.label -= Integer.MIN_VALUE;
                Object obj = authorizationViewModel$fetchReCaptchaToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = authorizationViewModel$fetchReCaptchaToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Recaptcha recaptcha = Recaptcha.INSTANCE;
                    Application application = this.application;
                    authorizationViewModel$fetchReCaptchaToken$1.label = 1;
                    obj = recaptcha.fetchClient(application, BuildConfig.ReCaptcha_SiteKey, authorizationViewModel$fetchReCaptchaToken$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return ((Result) obj).getValue();
                    }
                    ResultKt.throwOnFailure(obj);
                }
                RecaptchaAction recaptchaAction = RecaptchaAction.SIGNUP;
                authorizationViewModel$fetchReCaptchaToken$1.label = 2;
                Object mo10396executegIAlus = ((RecaptchaClient) obj).mo10396executegIAlus(recaptchaAction, authorizationViewModel$fetchReCaptchaToken$1);
                return mo10396executegIAlus != coroutine_suspended ? coroutine_suspended : mo10396executegIAlus;
            }
        }
        authorizationViewModel$fetchReCaptchaToken$1 = new AuthorizationViewModel$fetchReCaptchaToken$1(this, continuation);
        Object obj2 = authorizationViewModel$fetchReCaptchaToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = authorizationViewModel$fetchReCaptchaToken$1.label;
        if (i != 0) {
        }
        RecaptchaAction recaptchaAction2 = RecaptchaAction.SIGNUP;
        authorizationViewModel$fetchReCaptchaToken$1.label = 2;
        Object mo10396executegIAlus2 = ((RecaptchaClient) obj2).mo10396executegIAlus(recaptchaAction2, authorizationViewModel$fetchReCaptchaToken$1);
        if (mo10396executegIAlus2 != coroutine_suspended2) {
        }
    }

    public static /* synthetic */ Object signUp$default(AuthorizationViewModel authorizationViewModel, String str, String str2, Platform platform, String str3, boolean z, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            str6 = null;
        }
        return authorizationViewModel.signUp(str, str2, platform, str3, z, str4, str5, str6, continuation);
    }

    public final Object signUp(String str, String str2, Platform platform, String str3, boolean z, String str4, String str5, String str6, Continuation<? super LiveDataResult<List<Auth0Authenticator>>> continuation) {
        return BuildersKt.withContext(ViewModelKt.getViewModelScope(this).getCoroutineContext(), new AuthorizationViewModel$signUp$2(this, str5, str6, str, str2, platform, str3, z, str4, null), continuation);
    }

    public final MutableLiveData<LiveDataResult<Boolean>> pinLogin(Activity activity) {
        MutableLiveData<LiveDataResult<Boolean>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$pinLogin$1$1(mutableLiveData, this, activity, null), 3, null);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loginWithPin(Activity activity, Continuation<? super LiveDataResult<Boolean>> continuation) {
        return BuildersKt.withContext(ViewModelKt.getViewModelScope(this).getCoroutineContext(), new AuthorizationViewModel$loginWithPin$2(this, activity, null), continuation);
    }

    public final void clearAppNotification() {
        this.mfaManager.removeAppNotification();
    }

    public final void cleanNotificationLiveData() {
        this.mfaManager.removeNotificationData();
    }

    public final String getReferralCode() {
        return Datamanager.INSTANCE.getReferralCode();
    }

    public final boolean isMgmReferral(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new Regex("^MF[0-9]{6,}$").matches(code);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: Exception -> 0x0096, TryCatch #0 {Exception -> 0x0096, blocks: (B:11:0x002a, B:12:0x004c, B:14:0x0052, B:16:0x0060, B:19:0x0068, B:20:0x0088, B:23:0x006f, B:24:0x0076, B:26:0x007a, B:27:0x0090, B:28:0x0095, B:32:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076 A[Catch: Exception -> 0x0096, TryCatch #0 {Exception -> 0x0096, blocks: (B:11:0x002a, B:12:0x004c, B:14:0x0052, B:16:0x0060, B:19:0x0068, B:20:0x0088, B:23:0x006f, B:24:0x0076, B:26:0x007a, B:27:0x0090, B:28:0x0095, B:32:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkPromoCode(String str, Continuation<? super LiveDataResult<PromoState>> continuation) {
        AuthorizationViewModel$checkPromoCode$1 authorizationViewModel$checkPromoCode$1;
        int i;
        Either either;
        PromoState.NotValid checkPromoCode$onLeft;
        try {
            if (continuation instanceof AuthorizationViewModel$checkPromoCode$1) {
                authorizationViewModel$checkPromoCode$1 = (AuthorizationViewModel$checkPromoCode$1) continuation;
                if ((authorizationViewModel$checkPromoCode$1.label & Integer.MIN_VALUE) != 0) {
                    authorizationViewModel$checkPromoCode$1.label -= Integer.MIN_VALUE;
                    Object obj = authorizationViewModel$checkPromoCode$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = authorizationViewModel$checkPromoCode$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        PromotionsRepository promotionsRepository = this.promotionsRepository;
                        PlatformEntity platformEntity = this.dataManager.getPlatformEntity();
                        authorizationViewModel$checkPromoCode$1.L$0 = str;
                        authorizationViewModel$checkPromoCode$1.label = 1;
                        obj = promotionsRepository.postPromotionsVerifyCode(str, platformEntity, authorizationViewModel$checkPromoCode$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) authorizationViewModel$checkPromoCode$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        VerifyCodeResponseEntity verifyCodeResponseEntity = (VerifyCodeResponseEntity) ((Either.Right) either).getValue();
                        if (verifyCodeResponseEntity.isValid()) {
                            String description = verifyCodeResponseEntity.getDescription();
                            if (description == null) {
                                description = "";
                            }
                            checkPromoCode$onLeft = checkPromoCode$onRight(this, str, description);
                        } else {
                            checkPromoCode$onLeft = checkPromoCode$onLeft(str);
                        }
                    } else if (either instanceof Either.Left) {
                        checkPromoCode$onLeft = checkPromoCode$onLeft(str);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new LiveDataResult.Success(checkPromoCode$onLeft);
                }
            }
            if (i != 0) {
            }
            either = (Either) obj;
            if (!(either instanceof Either.Right)) {
            }
            return new LiveDataResult.Success(checkPromoCode$onLeft);
        } catch (Exception e) {
            return new LiveDataResult.ErrorException(e);
        }
        authorizationViewModel$checkPromoCode$1 = new AuthorizationViewModel$checkPromoCode$1(this, continuation);
        Object obj2 = authorizationViewModel$checkPromoCode$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = authorizationViewModel$checkPromoCode$1.label;
    }

    private static final PromoState.Valid checkPromoCode$onRight(AuthorizationViewModel authorizationViewModel, String str, String str2) {
        PromoState.Type type;
        if (authorizationViewModel.isMgmReferral(str)) {
            type = PromoState.Type.MGM;
        } else {
            type = PromoState.Type.OTHER;
        }
        return new PromoState.Valid(str, type, str2);
    }

    private static final PromoState.NotValid checkPromoCode$onLeft(String str) {
        PromoState.NotValid notValid = new PromoState.NotValid(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17032getSignUpReferralNotificationInvalidTitleJxLJQgU(), new MfSParam(MfSParam.Key.Code.INSTANCE, str)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17031getSignUpReferralNotificationInvalidMarkdownJxLJQgU(), new MfSParam(MfSParam.Key.Code.INSTANCE, str)));
        Trackers.Companion companion = Trackers.INSTANCE;
        MfError mfError = new MfError();
        mfError.setType(MfError.TYPE.InvalidPromoCode);
        companion.trackError(mfError);
        return notValid;
    }

    public final void allowAuthorization(ParcelableNotification parcelableNotification) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$allowAuthorization$1(this, parcelableNotification, null), 3, null);
    }

    public final void denyAuthorization(ParcelableNotification parcelableNotification) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$denyAuthorization$1(this, parcelableNotification, null), 3, null);
    }

    public static /* synthetic */ MutableLiveData loginWithOtp$default(AuthorizationViewModel authorizationViewModel, Activity activity, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return authorizationViewModel.loginWithOtp(activity, str, str2, z);
    }

    public final MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> loginWithOtp(Activity activity, String mfaToken, String otp, boolean updateUser) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$loginWithOtp$1$1(mfaToken, this, otp, updateUser, activity, mutableLiveData, null), 3, null);
        return mutableLiveData;
    }

    public static /* synthetic */ MutableLiveData mfaLogin$default(AuthorizationViewModel authorizationViewModel, Activity activity, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            z = true;
        }
        return authorizationViewModel.mfaLogin(activity, str, str2, str3, str4, str5, z);
    }

    public final MutableLiveData<LiveDataResult<String>> mfaLogin(Activity activity, String mfaToken, String recoveryCode, String otpCode, String oobCode, String bindingCode, boolean updateUser) {
        MutableLiveData<LiveDataResult<String>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$mfaLogin$1$1(mfaToken, this, recoveryCode, otpCode, oobCode, bindingCode, updateUser, activity, mutableLiveData, null), 3, null);
        return mutableLiveData;
    }

    public final MutableLiveData<LiveDataResult<Unit>> onMfaLoginDelayed(Activity activity) {
        MutableLiveData<LiveDataResult<Unit>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$onMfaLoginDelayed$1$1(this, mutableLiveData, activity, null), 3, null);
        return mutableLiveData;
    }

    public final MutableLiveData<LiveDataResult<Auth0Challenge>> challenge(String mfaToken, String challengeType, String authenticatorId) {
        MutableLiveData<LiveDataResult<Auth0Challenge>> mutableLiveData = new MutableLiveData<>();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AuthorizationViewModel$challenge$1$1(mutableLiveData, mfaToken, challengeType, authenticatorId, this, null), 3, null);
        return mutableLiveData;
    }

    public final boolean isDeviceEnrolled() {
        return this.enrollmentManager.getEnrollmentData() != null;
    }

    public final MutableLiveData<Boolean> logout() {
        return internalLogout(true);
    }

    public final MutableLiveData<Boolean> logoutByKeeping2FA() {
        return internalLogout(false);
    }

    private final MutableLiveData<Boolean> internalLogout(boolean explicit) {
        Enrollment enrollmentData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Trackers.INSTANCE.trackEvent(new TrackableEvent.Signout());
        AuthorizationViewModel authorizationViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(authorizationViewModel), null, null, new AuthorizationViewModel$internalLogout$1$1(this, null), 3, null);
        if (explicit && (enrollmentData = this.enrollmentManager.getEnrollmentData()) != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(authorizationViewModel), null, null, new AuthorizationViewModel$internalLogout$1$2$1(this, enrollmentData, null), 3, null);
        }
        Trackers.INSTANCE.reset();
        FeatureProviders.INSTANCE.reset();
        if (explicit) {
            this.dataManager.explicitLogout();
        } else {
            this.dataManager.softLogout();
        }
        mutableLiveData.postValue(true);
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(4:19|(2:22|(1:24))|13|14)|12|13|14))|26|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateMfaEnrollment(Context context, Continuation<? super Unit> continuation) {
        AuthorizationViewModel$updateMfaEnrollment$1 authorizationViewModel$updateMfaEnrollment$1;
        int i;
        if (continuation instanceof AuthorizationViewModel$updateMfaEnrollment$1) {
            authorizationViewModel$updateMfaEnrollment$1 = (AuthorizationViewModel$updateMfaEnrollment$1) continuation;
            if ((authorizationViewModel$updateMfaEnrollment$1.label & Integer.MIN_VALUE) != 0) {
                authorizationViewModel$updateMfaEnrollment$1.label -= Integer.MIN_VALUE;
                Object obj = authorizationViewModel$updateMfaEnrollment$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = authorizationViewModel$updateMfaEnrollment$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Enrollment enrollmentData = this.enrollmentManager.getEnrollmentData();
                    if (context != null && enrollmentData != null) {
                        GuardianUpdateEnrollUseCase guardianUpdateEnrollUseCase = this.guardianUpdateEnrollUseCase;
                        GuardianUpdateEnrollUseCase.Input input = new GuardianUpdateEnrollUseCase.Input(enrollmentData, context);
                        authorizationViewModel$updateMfaEnrollment$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                        authorizationViewModel$updateMfaEnrollment$1.L$1 = SpillingKt.nullOutSpilledVariable(enrollmentData);
                        authorizationViewModel$updateMfaEnrollment$1.label = 1;
                        if (guardianUpdateEnrollUseCase.execute(input, (Continuation<? super Enrollment>) authorizationViewModel$updateMfaEnrollment$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }
        authorizationViewModel$updateMfaEnrollment$1 = new AuthorizationViewModel$updateMfaEnrollment$1(this, continuation);
        Object obj2 = authorizationViewModel$updateMfaEnrollment$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = authorizationViewModel$updateMfaEnrollment$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    public final boolean shouldPromptForPasscodeSetup() {
        return this.pinManager.isPinPromptEnabled();
    }

    public final void disablePromptForPasscodeSetup() {
        this.pinManager.setPinPromptDisabled();
    }

    public final boolean shouldPromptForNotificationsPermission() {
        return this.preferencesManager.shouldAskForNotificationsPermission();
    }

    public final void disablePromptForNotificationsPermission() {
        this.preferencesManager.disableAskNotificationsPermission();
    }

    public final boolean shouldEnrollMFAOnLogin() {
        return isMFALoginEnabled() && !this.hasEnrollments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMFALoginEnabled() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.MFALoginEnrollment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkEnrollments(Continuation<? super Unit> continuation) {
        AuthorizationViewModel$checkEnrollments$1 authorizationViewModel$checkEnrollments$1;
        int i;
        AuthorizationViewModel authorizationViewModel;
        List list;
        if (continuation instanceof AuthorizationViewModel$checkEnrollments$1) {
            authorizationViewModel$checkEnrollments$1 = (AuthorizationViewModel$checkEnrollments$1) continuation;
            if ((authorizationViewModel$checkEnrollments$1.label & Integer.MIN_VALUE) != 0) {
                authorizationViewModel$checkEnrollments$1.label -= Integer.MIN_VALUE;
                Object obj = authorizationViewModel$checkEnrollments$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = authorizationViewModel$checkEnrollments$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Datamanager datamanager = this.dataManager;
                    authorizationViewModel$checkEnrollments$1.L$0 = this;
                    authorizationViewModel$checkEnrollments$1.label = 1;
                    obj = datamanager.getMFAEnrollments(authorizationViewModel$checkEnrollments$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    authorizationViewModel = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    authorizationViewModel = (AuthorizationViewModel) authorizationViewModel$checkEnrollments$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ApiResult.Success success = !(obj instanceof ApiResult.Success) ? (ApiResult.Success) obj : null;
                authorizationViewModel.hasEnrollments = (success != null || (list = (List) success.getValue()) == null) ? false : !list.isEmpty();
                return Unit.INSTANCE;
            }
        }
        authorizationViewModel$checkEnrollments$1 = new AuthorizationViewModel$checkEnrollments$1(this, continuation);
        Object obj2 = authorizationViewModel$checkEnrollments$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = authorizationViewModel$checkEnrollments$1.label;
        if (i != 0) {
        }
        if (!(obj2 instanceof ApiResult.Success)) {
        }
        authorizationViewModel.hasEnrollments = (success != null || (list = (List) success.getValue()) == null) ? false : !list.isEmpty();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateFeatureProviders(final UserEntity userEntity, final boolean z, final String str, final String str2, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        FeatureProviders.INSTANCE.setUser(userEntity, new Function0<Unit>() { // from class: com.moneyfarm.sections.signup.AuthorizationViewModel$updateFeatureProviders$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Trackers.INSTANCE.trackUser(UserEntity.this, z);
                Trackers.INSTANCE.trackEvent(z ? new TrackableEvent.Signup(UserEntity.this, str, str2) : new TrackableEvent.Login(UserEntity.this));
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(Unit.INSTANCE));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
