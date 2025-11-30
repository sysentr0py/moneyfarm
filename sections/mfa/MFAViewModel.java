package com.moneyfarm.sections.mfa;

import android.content.Context;
import android.os.CountDownTimer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.fragments.AbsPage;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import com.moneyfarm.sections.mfa.MFAViewModel;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: MFAViewModel.kt */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f*\u0001J\b\u0007\u0018\u00002\u00020\u0001:\u0001\u007fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\\\u001a\u00020\u00112\u0006\u0010]\u001a\u00020GH\u0002J\u0006\u0010^\u001a\u00020AJ\u0006\u0010_\u001a\u00020AJ\u0006\u0010`\u001a\u00020,J\u0006\u0010a\u001a\u00020,J\b\u0010b\u001a\u00020AH\u0007J\u0006\u0010c\u001a\u00020AJ\u0006\u0010d\u001a\u00020AJ\u0010\u0010e\u001a\u00020A2\b\u0010f\u001a\u0004\u0018\u00010gJ\u0014\u0010h\u001a\u00020A2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020g0\u001eJ\u0006\u0010j\u001a\u00020kJ\u0006\u0010l\u001a\u00020AJ\u0010\u0010m\u001a\u00020A2\b\u0010n\u001a\u0004\u0018\u00010oJ\u0006\u0010p\u001a\u00020,J\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0016\u0010r\u001a\u00020A2\u000e\u0010s\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010tJ\b\u0010u\u001a\u0004\u0018\u00010\u0011J\u0010\u0010v\u001a\u00020A2\b\u0010w\u001a\u0004\u0018\u00010\u0011J\b\u0010x\u001a\u0004\u0018\u00010\u0011J\u000e\u0010y\u001a\u00020A2\u0006\u0010z\u001a\u00020\u0011J\u0006\u0010{\u001a\u00020AJ\b\u0010|\u001a\u0004\u0018\u00010\u0011J\u0006\u0010}\u001a\u00020,J\b\u0010~\u001a\u00020AH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001a\u00104\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001a\u00107\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R&\u0010:\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b;\u0010<\u001a\u0004\b=\u0010\u0013\"\u0004\b>\u0010\u0015R\"\u0010?\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0004\n\u0002\u0010KR\u001c\u0010L\u001a\u0010\u0012\f\u0012\n O*\u0004\u0018\u00010N0N0MX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020N0Q¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR \u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020W0U0MX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020W0U0Q¢\u0006\b\n\u0000\u001a\u0004\bY\u0010SR\u0011\u0010Z\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b[\u0010\u0013¨\u0006\u0080\u0001"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/data/preferences/PinManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "mode", "Lcom/moneyfarm/sections/mfa/MFAMode;", "getMode", "()Lcom/moneyfarm/sections/mfa/MFAMode;", "setMode", "(Lcom/moneyfarm/sections/mfa/MFAMode;)V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "recoveryCode", "getRecoveryCode", "setRecoveryCode", "mEmail", "password", "getPassword", "setPassword", "authenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "currentAuthenticator", "getCurrentAuthenticator", "()Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "setCurrentAuthenticator", "(Lcom/moneyfarm/data/network/model/Auth0Authenticator;)V", "enrollment", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "getEnrollment", "()Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "setEnrollment", "(Lcom/moneyfarm/data/publicApi/AuthEnrollment;)V", "fullUnEnrollment", "", "getFullUnEnrollment", "()Z", "setFullUnEnrollment", "(Z)V", "notifyCodeSent", "getNotifyCodeSent", "setNotifyCodeSent", "skippedPinSetup", "getSkippedPinSetup", "setSkippedPinSetup", "skippedPushSetup", "getSkippedPushSetup", "setSkippedPushSetup", "mPhoneNumber", "getMPhoneNumber$annotations", "()V", "getMPhoneNumber", "setMPhoneNumber", "onAuthenticationSuccessCallback", "Lkotlin/Function0;", "", "getOnAuthenticationSuccessCallback", "()Lkotlin/jvm/functions/Function0;", "setOnAuthenticationSuccessCallback", "(Lkotlin/jvm/functions/Function0;)V", "timerMax", "", "timerRunning", "timer", "com/moneyfarm/sections/mfa/MFAViewModel$timer$1", "Lcom/moneyfarm/sections/mfa/MFAViewModel$timer$1;", "mTimerLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/mfa/MFAViewModel$TimerData;", "kotlin.jvm.PlatformType", "timerLiveData", "Landroidx/lifecycle/LiveData;", "getTimerLiveData", "()Landroidx/lifecycle/LiveData;", "mPersistPhoneNumberLiveData", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/Success;", "persistPhoneNumberLiveData", "getPersistPhoneNumberLiveData", "title", "getTitle", "getTime", "sec", "startTimer", "stopTimer", "isTimerRunning", "isTimerFinished", "onStart", "onEnd", "onClose", "onNextPage", MessageType.PAGE, "Lcom/moneyfarm/fragments/AbsPage;", "onSetupPages", "pages", "getLoginPage", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment$Page;", "onShowRemovePrompt", "onAuthenticationSuccess", "context", "Landroid/content/Context;", "usePin", "getAuthenticators", "setAuthenticators", "items", "", "getEmail", "setEmail", "email", "getPhoneNumber", "setPhoneNumber", "number", "persistPhoneNumber", "unEnrollmentId", "isMFASignupMandatory", "onCleared", "TimerData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final List<Auth0Authenticator> authenticators;
    private Auth0Authenticator currentAuthenticator;
    private AuthEnrollment enrollment;
    private boolean fullUnEnrollment;
    private String mEmail;
    private final MutableLiveData<Either<MfErrorEntity, Success>> mPersistPhoneNumberLiveData;
    private String mPhoneNumber;
    private final MutableLiveData<TimerData> mTimerLiveData;
    public MFAMode mode;
    private boolean notifyCodeSent;
    private Function0<Unit> onAuthenticationSuccessCallback;
    private String password;
    private final LiveData<Either<MfErrorEntity, Success>> persistPhoneNumberLiveData;
    private final PinManager pinManager;
    private String recoveryCode;
    private boolean skippedPinSetup;
    private boolean skippedPushSetup;
    private final MFAViewModel$timer$1 timer;
    private final LiveData<TimerData> timerLiveData;
    private final long timerMax;
    private boolean timerRunning;
    private String token;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    /* compiled from: MFAViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.BindDevice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDevice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MFAMode.RemoveDevice.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MFAMode.Login.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Auth0Authenticator.OOBChannel.values().length];
            try {
                iArr2[Auth0Authenticator.OOBChannel.Push.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Auth0Authenticator.OOBChannel.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Auth0Authenticator.OOBChannel.Undefined.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Auth0Authenticator.Type.values().length];
            try {
                iArr3[Auth0Authenticator.Type.OOB.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Auth0Authenticator.Type.OTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Auth0Authenticator.Type.RecoveryCode.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Auth0Authenticator.Type.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ void getMPhoneNumber$annotations() {
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.moneyfarm.sections.mfa.MFAViewModel$timer$1] */
    public MFAViewModel(UserDataSource userDataSource, PinManager pinManager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(pinManager, "pinManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userDataSource = userDataSource;
        this.pinManager = pinManager;
        this.trackers = trackers;
        this.authenticators = new ArrayList();
        this.timerMax = 60L;
        final long j = 1000 * 60;
        this.timer = new CountDownTimer(j) { // from class: com.moneyfarm.sections.mfa.MFAViewModel$timer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                MutableLiveData mutableLiveData;
                String time;
                mutableLiveData = MFAViewModel.this.mTimerLiveData;
                time = MFAViewModel.this.getTime(millisUntilFinished / 1000);
                mutableLiveData.postValue(new MFAViewModel.TimerData(time, false, 2, null));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                MutableLiveData mutableLiveData;
                String time;
                MFAViewModel.this.timerRunning = false;
                mutableLiveData = MFAViewModel.this.mTimerLiveData;
                time = MFAViewModel.this.getTime(0L);
                mutableLiveData.postValue(new MFAViewModel.TimerData(time, true));
            }
        };
        MutableLiveData<TimerData> mutableLiveData = new MutableLiveData<>(new TimerData(getTime(60L), false, 2, null));
        this.mTimerLiveData = mutableLiveData;
        this.timerLiveData = mutableLiveData;
        MutableLiveData<Either<MfErrorEntity, Success>> mutableLiveData2 = new MutableLiveData<>();
        this.mPersistPhoneNumberLiveData = mutableLiveData2;
        this.persistPhoneNumberLiveData = mutableLiveData2;
    }

    /* compiled from: MFAViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAViewModel$TimerData;", "", "time", "", "finished", "", "<init>", "(Ljava/lang/String;Z)V", "getTime", "()Ljava/lang/String;", "getFinished", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TimerData {
        public static final int $stable = 0;
        private final boolean finished;
        private final String time;

        public static /* synthetic */ TimerData copy$default(TimerData timerData, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timerData.time;
            }
            if ((i & 2) != 0) {
                z = timerData.finished;
            }
            return timerData.copy(str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTime() {
            return this.time;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        public final TimerData copy(String time, boolean finished) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new TimerData(time, finished);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimerData)) {
                return false;
            }
            TimerData timerData = (TimerData) other;
            return Intrinsics.areEqual(this.time, timerData.time) && this.finished == timerData.finished;
        }

        public int hashCode() {
            return (this.time.hashCode() * 31) + Boolean.hashCode(this.finished);
        }

        public String toString() {
            return "TimerData(time=" + this.time + ", finished=" + this.finished + ")";
        }

        public TimerData(String time, boolean z) {
            Intrinsics.checkNotNullParameter(time, "time");
            this.time = time;
            this.finished = z;
        }

        public /* synthetic */ TimerData(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z);
        }

        public final boolean getFinished() {
            return this.finished;
        }

        public final String getTime() {
            return this.time;
        }
    }

    public final MFAMode getMode() {
        MFAMode mFAMode = this.mode;
        if (mFAMode != null) {
            return mFAMode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mode");
        return null;
    }

    public final void setMode(MFAMode mFAMode) {
        Intrinsics.checkNotNullParameter(mFAMode, "<set-?>");
        this.mode = mFAMode;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final String getRecoveryCode() {
        return this.recoveryCode;
    }

    public final void setRecoveryCode(String str) {
        this.recoveryCode = str;
    }

    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final Auth0Authenticator getCurrentAuthenticator() {
        return this.currentAuthenticator;
    }

    public final void setCurrentAuthenticator(Auth0Authenticator auth0Authenticator) {
        this.currentAuthenticator = auth0Authenticator;
    }

    public final AuthEnrollment getEnrollment() {
        return this.enrollment;
    }

    public final void setEnrollment(AuthEnrollment authEnrollment) {
        this.enrollment = authEnrollment;
    }

    public final boolean getFullUnEnrollment() {
        return this.fullUnEnrollment;
    }

    public final void setFullUnEnrollment(boolean z) {
        this.fullUnEnrollment = z;
    }

    public final boolean getNotifyCodeSent() {
        return this.notifyCodeSent;
    }

    public final void setNotifyCodeSent(boolean z) {
        this.notifyCodeSent = z;
    }

    public final boolean getSkippedPinSetup() {
        return this.skippedPinSetup;
    }

    public final void setSkippedPinSetup(boolean z) {
        this.skippedPinSetup = z;
    }

    public final boolean getSkippedPushSetup() {
        return this.skippedPushSetup;
    }

    public final void setSkippedPushSetup(boolean z) {
        this.skippedPushSetup = z;
    }

    public final String getMPhoneNumber() {
        return this.mPhoneNumber;
    }

    public final void setMPhoneNumber(String str) {
        this.mPhoneNumber = str;
    }

    public final Function0<Unit> getOnAuthenticationSuccessCallback() {
        return this.onAuthenticationSuccessCallback;
    }

    public final void setOnAuthenticationSuccessCallback(Function0<Unit> function0) {
        this.onAuthenticationSuccessCallback = function0;
    }

    public final LiveData<TimerData> getTimerLiveData() {
        return this.timerLiveData;
    }

    public final LiveData<Either<MfErrorEntity, Success>> getPersistPhoneNumberLiveData() {
        return this.persistPhoneNumberLiveData;
    }

    public final String getTitle() {
        switch (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()]) {
            case 1:
                return MfS.INSTANCE.smithers(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14436getMfaScannerTitleJxLJQgU(), new MfSParam[0]), new MfSParam[0]);
            case 2:
            case 3:
            case 4:
            case 5:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14400getMfaConnectDeviceTitleJxLJQgU(), new MfSParam[0]);
            case 6:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17021getSignUpCredentialsTitleJxLJQgU(), new MfSParam[0]);
            case 7:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14412getMfaDisconnectDeviceTitleJxLJQgU(), new MfSParam[0]);
            case 8:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14344getLoginTitleJxLJQgU(), new MfSParam[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTime(long sec) {
        long j = 60;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(sec / j), Long.valueOf(sec % j)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final void startTimer() {
        synchronized (this.timer) {
            if (this.timerRunning) {
                return;
            }
            this.timerRunning = true;
            start();
        }
    }

    public final void stopTimer() {
        synchronized (this.timer) {
            this.timerRunning = false;
            cancel();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: isTimerRunning, reason: from getter */
    public final boolean getTimerRunning() {
        return this.timerRunning;
    }

    public final boolean isTimerFinished() {
        TimerData value = this.timerLiveData.getValue();
        return value != null && value.getFinished();
    }

    public final void onStart() {
        if (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()] == 6) {
            this.trackers.trackEvent(new TrackableEvent.MfaSmsPromptStarted());
        }
    }

    public final void onEnd() {
        if (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()] == 6) {
            this.trackers.trackEvent(new TrackableEvent.MfaSmsPromptConfirmed());
        }
    }

    public final void onClose() {
        switch (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentClosed());
                return;
            case 5:
            case 8:
                return;
            case 6:
                this.trackers.trackEvent(new TrackableEvent.MfaSmsPromptSkipped());
                return;
            case 7:
                this.trackers.trackEvent(new TrackableEvent.MfaDisenrollmentClosed());
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void onNextPage(AbsPage page) {
        switch (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()]) {
            case 1:
                if (page == AbsMFAFragment.Page.BindDeviceRequirePassCode) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.Passcode));
                    return;
                } else {
                    if (page == AbsMFAFragment.Page.BindDeviceQrCodeScan) {
                        this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentQRCode());
                        return;
                    }
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                if (page == AbsMFAFragment.Page.RegisterDeviceIntro || page == AbsMFAFragment.Page.RegisterDeviceIntroAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceIntroPushOnly || page == AbsMFAFragment.Page.RegisterDeviceIntroSmsOnly) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.Intro));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDeviceRequirePassCode || page == AbsMFAFragment.Page.RegisterDeviceRequirePassCodeAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceRequirePassCodeAfterSignUp) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.Passcode));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDeviceRequireNotificationPermissionAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceRequireNotificationPermissionAfterSignUp) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.NotificationsPermission));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDevicePassword) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.Authenticate));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDevicePhoneNumber || page == AbsMFAFragment.Page.RegisterDevicePhoneNumberSmsOnly || page == AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignIn || page == AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignUp) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.PhoneNumber));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDeviceVerifySMS || page == AbsMFAFragment.Page.RegisterDeviceVerifySMSAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceVerifySMSAfterSignUp) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.VerifySMS));
                    return;
                }
                if (page == AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummaryAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummary) {
                    this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.RecoveryCode));
                    return;
                } else {
                    if (page == AbsMFAFragment.Page.RegisterDeviceConfirm || page == AbsMFAFragment.Page.RegisterDeviceConfirmAfterSignIn || page == AbsMFAFragment.Page.RegisterDeviceConfirmPushOnly || page == AbsMFAFragment.Page.RegisterDeviceConfirmSmsOnly) {
                        this.trackers.trackEvent(new TrackableEvent.MfaEnrollmentStep(TrackableEvent.MfaEnrollmentStep.Step.Completed));
                        return;
                    }
                    return;
                }
            case 7:
                if (page == AbsMFAFragment.Page.RemoveDevicePassword) {
                    this.trackers.trackEvent(new TrackableEvent.MfaDisenrollmentStep(TrackableEvent.MfaDisenrollmentStep.Step.Authenticate));
                    return;
                } else {
                    if (page == AbsMFAFragment.Page.RemoveDeviceConfirm) {
                        this.trackers.trackEvent(new TrackableEvent.MfaDisenrollmentStep(TrackableEvent.MfaDisenrollmentStep.Step.Completed));
                        return;
                    }
                    return;
                }
            case 8:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void onSetupPages(List<AbsPage> pages) {
        AbsMFAFragment.Page page;
        AbsMFAFragment.Page page2;
        AbsMFAFragment.Page page3;
        Intrinsics.checkNotNullParameter(pages, "pages");
        pages.clear();
        switch (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()]) {
            case 1:
                if (!usePin()) {
                    pages.add(AbsMFAFragment.Page.BindDeviceRequirePassCode);
                }
                pages.add(AbsMFAFragment.Page.BindDeviceQrCodeScan);
                break;
            case 2:
            case 3:
            case 4:
                int i = WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()];
                if (i == 3) {
                    page = AbsMFAFragment.Page.RegisterDeviceIntroPushOnly;
                } else if (i == 4) {
                    page = AbsMFAFragment.Page.RegisterDeviceIntroSmsOnly;
                } else {
                    page = AbsMFAFragment.Page.RegisterDeviceIntro;
                }
                pages.add(page);
                if (!usePin()) {
                    pages.add(AbsMFAFragment.Page.RegisterDeviceRequirePassCode);
                }
                pages.add(AbsMFAFragment.Page.RegisterDevicePassword);
                if (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()] == 4) {
                    page2 = AbsMFAFragment.Page.RegisterDevicePhoneNumberSmsOnly;
                } else {
                    page2 = AbsMFAFragment.Page.RegisterDevicePhoneNumber;
                }
                pages.add(page2);
                pages.add(AbsMFAFragment.Page.RegisterDeviceVerifySMS);
                pages.add(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummary);
                int i2 = WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()];
                if (i2 == 3) {
                    page3 = AbsMFAFragment.Page.RegisterDeviceConfirmPushOnly;
                } else if (i2 == 4) {
                    page3 = AbsMFAFragment.Page.RegisterDeviceConfirmSmsOnly;
                } else {
                    page3 = AbsMFAFragment.Page.RegisterDeviceConfirm;
                }
                pages.add(page3);
                break;
            case 5:
                pages.add(AbsMFAFragment.Page.RegisterDeviceIntroAfterSignIn);
                String str = this.password;
                if (str == null || str.length() == 0) {
                    pages.add(AbsMFAFragment.Page.RegisterDevicePassword);
                }
                pages.add(AbsMFAFragment.Page.RegisterDeviceIntroPushAfterSignIn);
                if (!usePin()) {
                    pages.add(AbsMFAFragment.Page.RegisterDeviceRequirePassCodeAfterSignIn);
                }
                pages.add(AbsMFAFragment.Page.RegisterDeviceRequireNotificationPermissionAfterSignIn);
                pages.add(AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignIn);
                pages.add(AbsMFAFragment.Page.RegisterDeviceVerifySMSAfterSignIn);
                pages.add(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummaryAfterSignIn);
                pages.add(AbsMFAFragment.Page.RegisterDeviceConfirmAfterSignIn);
                break;
            case 6:
                pages.add(AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignUp);
                pages.add(AbsMFAFragment.Page.RegisterDeviceVerifySMSAfterSignUp);
                pages.add(AbsMFAFragment.Page.RegisterDeviceRequirePassCodeAfterSignUp);
                pages.add(AbsMFAFragment.Page.RegisterDeviceRequireNotificationPermissionAfterSignUp);
                break;
            case 7:
                pages.add(AbsMFAFragment.Page.RemoveDevicePassword);
                pages.add(AbsMFAFragment.Page.RemoveDeviceConfirm);
                break;
            case 8:
                pages.add(getLoginPage());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        onStart();
    }

    public final AbsMFAFragment.Page getLoginPage() {
        Auth0Authenticator auth0Authenticator = this.currentAuthenticator;
        Auth0Authenticator.Type type = auth0Authenticator != null ? auth0Authenticator.getType() : null;
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
        if (i != -1) {
            if (i == 1) {
                Auth0Authenticator auth0Authenticator2 = this.currentAuthenticator;
                Auth0Authenticator.OOBChannel oobChannel = auth0Authenticator2 != null ? auth0Authenticator2.getOobChannel() : null;
                int i2 = oobChannel == null ? -1 : WhenMappings.$EnumSwitchMapping$1[oobChannel.ordinal()];
                if (i2 != -1) {
                    if (i2 == 1) {
                        return AbsMFAFragment.Page.LoginWithPushNotification;
                    }
                    if (i2 == 2) {
                        return AbsMFAFragment.Page.LoginWithSMS;
                    }
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return AbsMFAFragment.Page.LoginWithRecoveryCode;
            }
            if (i == 2) {
                return AbsMFAFragment.Page.LoginWithOTP;
            }
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return AbsMFAFragment.Page.LoginWithRecoveryCode;
    }

    public final void onShowRemovePrompt() {
        this.trackers.trackEvent(new TrackableEvent.MfaDisenrollmentStep(TrackableEvent.MfaDisenrollmentStep.Step.Intro));
    }

    public final void onAuthenticationSuccess(Context context) {
        switch (WhenMappings.$EnumSwitchMapping$0[getMode().ordinal()]) {
            case 1:
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                Function0<Unit> function0 = this.onAuthenticationSuccessCallback;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 7:
                Function0<Unit> function02 = this.onAuthenticationSuccessCallback;
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            case 8:
                DashboardActivity.INSTANCE.launch(context);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean usePin() {
        return this.pinManager.usePin();
    }

    public final List<Auth0Authenticator> getAuthenticators() {
        return this.authenticators;
    }

    public final void setAuthenticators(List<Auth0Authenticator> items) {
        Auth0Authenticator.Type type;
        Auth0Authenticator.OOBChannel oOBChannel;
        this.authenticators.clear();
        if (items != null) {
            this.authenticators.addAll(items);
        }
        for (MFAMethodsViewModel.MFAMethod mFAMethod : MFAMethodsViewModel.MFAMethod.INSTANCE.values()) {
            if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.OTP) {
                type = Auth0Authenticator.Type.OTP;
                oOBChannel = Auth0Authenticator.OOBChannel.Undefined;
            } else if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.Push) {
                type = Auth0Authenticator.Type.OOB;
                oOBChannel = Auth0Authenticator.OOBChannel.Push;
            } else if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.RecoveryCode) {
                type = Auth0Authenticator.Type.RecoveryCode;
                oOBChannel = Auth0Authenticator.OOBChannel.Undefined;
            } else {
                if (!(mFAMethod instanceof MFAMethodsViewModel.MFAMethod.SMS)) {
                    throw new NoWhenBranchMatchedException();
                }
                type = Auth0Authenticator.Type.OOB;
                oOBChannel = Auth0Authenticator.OOBChannel.SMS;
            }
            if (setAuthenticators$setCurrent(this, type, oOBChannel)) {
                return;
            }
        }
    }

    private static final boolean setAuthenticators$setCurrent(MFAViewModel mFAViewModel, Auth0Authenticator.Type type, Auth0Authenticator.OOBChannel oOBChannel) {
        Object obj;
        Iterator<T> it = mFAViewModel.authenticators.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Auth0Authenticator auth0Authenticator = (Auth0Authenticator) obj;
            if (auth0Authenticator.getActive() && auth0Authenticator.getType() == type && auth0Authenticator.getOobChannel() == oOBChannel) {
                break;
            }
        }
        Auth0Authenticator auth0Authenticator2 = (Auth0Authenticator) obj;
        if (auth0Authenticator2 == null) {
            return false;
        }
        mFAViewModel.currentAuthenticator = auth0Authenticator2;
        return true;
    }

    public final String getEmail() {
        UserEntity.Contacts contacts;
        String str = this.mEmail;
        if (str != null) {
            return str;
        }
        UserEntity cachedUser = this.userDataSource.cachedUser();
        if (cachedUser == null || (contacts = cachedUser.getContacts()) == null) {
            return null;
        }
        return contacts.getEmail();
    }

    public final void setEmail(String email) {
        this.mEmail = email;
    }

    public final String getPhoneNumber() {
        UserEntity.Contacts contacts;
        String str = this.mPhoneNumber;
        if (str != null) {
            return str;
        }
        UserEntity cachedUser = this.userDataSource.cachedUser();
        if (cachedUser == null || (contacts = cachedUser.getContacts()) == null) {
            return null;
        }
        return contacts.getPhoneNumber();
    }

    public final void setPhoneNumber(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.mPhoneNumber = number;
    }

    public final void persistPhoneNumber() {
        String replace$default;
        String str = this.mPhoneNumber;
        if (str == null || (replace$default = StringsKt.replace$default(str, StringUtils.SPACE, "", false, 4, (Object) null)) == null) {
            this.mPersistPhoneNumberLiveData.postValue(new Either.Right(Success.INSTANCE));
        } else {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MFAViewModel$persistPhoneNumber$1(this, replace$default, null), 3, null);
        }
    }

    public final String unEnrollmentId() {
        AuthEnrollment authEnrollment;
        if (this.fullUnEnrollment || (authEnrollment = this.enrollment) == null) {
            return null;
        }
        return authEnrollment.getId();
    }

    public final boolean isMFASignupMandatory() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.MFASignupSmsEnrollmentMandatory());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        stopTimer();
        super.onCleared();
    }
}
