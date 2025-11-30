package com.moneyfarm.sections.account.security;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.auth0.android.guardian.sdk.Enrollment;
import com.google.android.material.timepicker.TimeModel;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.mfa.GuardianEnrollUseCase;
import com.moneyfarm.core.mappers.Auth0ErrorMapper;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.data.utils.OTPUtils;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0004jklmBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010O\u001a\u00020P2\n\b\u0002\u0010Q\u001a\u0004\u0018\u000105J\u0006\u0010R\u001a\u00020PJ\u0010\u0010S\u001a\u00020P2\b\b\u0002\u0010T\u001a\u000201J\u0016\u0010U\u001a\u00020P2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u000205J\u0016\u0010Y\u001a\u00020P2\u0006\u0010V\u001a\u00020W2\u0006\u0010Z\u001a\u000205J\u000e\u0010[\u001a\u00020P2\u0006\u0010V\u001a\u00020WJ\u0016\u0010\\\u001a\u00020P2\u0006\u0010Z\u001a\u0002052\u0006\u0010]\u001a\u000205J\u000e\u0010^\u001a\u00020P2\u0006\u0010_\u001a\u000205J$\u0010`\u001a\u00020P2\u0006\u0010Z\u001a\u0002052\n\b\u0002\u0010a\u001a\u0004\u0018\u0001052\b\b\u0002\u0010b\u001a\u000201J\b\u0010c\u001a\u0004\u0018\u000105J\u0006\u0010d\u001a\u00020PJ\u0006\u0010e\u001a\u000201J\u001c\u0010f\u001a\b\u0012\u0004\u0012\u00020h0g2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020h0gH\u0007R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0010\u001a\u00020\u00118G¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u001e0!8F¢\u0006\u0006\u001a\u0004\b(\u0010#R\u001c\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u001e0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u001e0*8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u000201008F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002050*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002050*8F¢\u0006\u0006\u001a\u0004\b7\u0010.R\u001a\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u001e0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u001e0*8F¢\u0006\u0006\u001a\u0004\b:\u0010.R2\u0010;\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0018\u00010<8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR&\u0010C\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010>\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0010\u0010J\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0!8F¢\u0006\u0006\u001a\u0004\bN\u0010#¨\u0006n"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel;", "Lcom/moneyfarm/MfViewModel;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "guardianEnrollUseCase", "Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase;", "auth0ErrorMapper", "Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/data/preferences/EnrollmentManager;Lcom/moneyfarm/data/preferences/PinManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase;Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;)V", "getDataManager", "()Lcom/moneyfarm/core/Datamanager;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "getGuardianEnrollUseCase", "()Lcom/moneyfarm/core/interactors/mfa/GuardianEnrollUseCase;", "getAuth0ErrorMapper", "()Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;", "mResetPasswordLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "resetPasswordLiveData", "Landroidx/lifecycle/LiveData;", "getResetPasswordLiveData", "()Landroidx/lifecycle/LiveData;", "mCurrentMfaEnrollmentStatus", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "mMfaEnrollmentStatusLiveData", "mfaEnrolledLiveData", "getMfaEnrolledLiveData", "mGuardianEnrollmentLiveData", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "guardianEnrollmentLiveEvent", "getGuardianEnrollmentLiveEvent", "()Lcom/hadilq/liveevent/LiveEvent;", "privateModeFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getPrivateModeFlow", "()Lkotlinx/coroutines/flow/Flow;", "mRecoveryLiveEvent", "", "recoveryLiveEvent", "getRecoveryLiveEvent", "mAssociateSMSLiveEvent", "associateSMSLiveEvent", "getAssociateSMSLiveEvent", "mMfaToken", "Lkotlin/Pair;", "getMMfaToken$annotations", "()V", "getMMfaToken", "()Lkotlin/Pair;", "setMMfaToken", "(Lkotlin/Pair;)V", "mAuth0Associate", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "getMAuth0Associate$annotations", "getMAuth0Associate", "()Lcom/moneyfarm/data/network/model/Auth0Associate;", "setMAuth0Associate", "(Lcom/moneyfarm/data/network/model/Auth0Associate;)V", "mRecoveryCode", "mOtpLiveData", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$OTP;", "otpLiveData", "getOtpLiveData", "resetPassword", "", "email", "changePrivateModeStatus", "checkDeviceEnrollment", "notifyCurrentStatus", "enrollWithQRCode", "context", "Landroid/content/Context;", "enrollmentUriFromQr", "enrollDevice", "confirmedPassword", "continueDeviceEnrolling", "enrollSMS", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "confirmSMSEnrollment", "bindingCode", "deleteEnrollment", "enrollmentId", "generateNewToken", "getRecoveryCodes", "refreshOTP", "isPinActive", "setupEnrollments", "", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "enrollments", "InvalidQRCodeException", "UserMismatchException", "OTP", "MfaStatus", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SettingsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final Auth0ErrorMapper auth0ErrorMapper;
    private final Datamanager dataManager;
    private final EnrollmentManager enrollmentManager;
    private final GuardianEnrollUseCase guardianEnrollUseCase;
    private final LiveEvent<LiveDataResult<Boolean>> mAssociateSMSLiveEvent;
    private Auth0Associate mAuth0Associate;
    private MfaStatus mCurrentMfaEnrollmentStatus;
    private final LiveEvent<LiveDataResult<Enrollment>> mGuardianEnrollmentLiveData;
    private final MutableLiveData<LiveDataResult<MfaStatus>> mMfaEnrollmentStatusLiveData;
    private Pair<String, String> mMfaToken;
    private final MutableLiveData<OTP> mOtpLiveData;
    private String mRecoveryCode;
    private final LiveEvent<String> mRecoveryLiveEvent;
    private final MutableLiveData<LiveDataResult<Object>> mResetPasswordLiveData;
    private final PinManager pinManager;
    private final PreferencesManager preferencesManager;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public static /* synthetic */ void getMAuth0Associate$annotations() {
    }

    public static /* synthetic */ void getMMfaToken$annotations() {
    }

    public final Datamanager getDataManager() {
        return this.dataManager;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final GuardianEnrollUseCase getGuardianEnrollUseCase() {
        return this.guardianEnrollUseCase;
    }

    public final Auth0ErrorMapper getAuth0ErrorMapper() {
        return this.auth0ErrorMapper;
    }

    public SettingsViewModel(Datamanager dataManager, UserDataSource userDataSource, PreferencesManager preferencesManager, EnrollmentManager enrollmentManager, PinManager pinManager, Trackers trackers, GuardianEnrollUseCase guardianEnrollUseCase, Auth0ErrorMapper auth0ErrorMapper) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(enrollmentManager, "enrollmentManager");
        Intrinsics.checkNotNullParameter(pinManager, "pinManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(guardianEnrollUseCase, "guardianEnrollUseCase");
        Intrinsics.checkNotNullParameter(auth0ErrorMapper, "auth0ErrorMapper");
        this.dataManager = dataManager;
        this.userDataSource = userDataSource;
        this.preferencesManager = preferencesManager;
        this.enrollmentManager = enrollmentManager;
        this.pinManager = pinManager;
        this.trackers = trackers;
        this.guardianEnrollUseCase = guardianEnrollUseCase;
        this.auth0ErrorMapper = auth0ErrorMapper;
        this.mResetPasswordLiveData = new MutableLiveData<>();
        this.mMfaEnrollmentStatusLiveData = new MutableLiveData<>();
        this.mGuardianEnrollmentLiveData = new LiveEvent<>();
        this.mRecoveryLiveEvent = new LiveEvent<>();
        this.mAssociateSMSLiveEvent = new LiveEvent<>();
        this.mOtpLiveData = new MutableLiveData<>();
    }

    public final LiveData<LiveDataResult<Object>> getResetPasswordLiveData() {
        return this.mResetPasswordLiveData;
    }

    public final LiveData<LiveDataResult<MfaStatus>> getMfaEnrolledLiveData() {
        return this.mMfaEnrollmentStatusLiveData;
    }

    public final LiveEvent<LiveDataResult<Enrollment>> getGuardianEnrollmentLiveEvent() {
        return this.mGuardianEnrollmentLiveData;
    }

    public final Flow<Boolean> getPrivateModeFlow() {
        return this.preferencesManager.getPrivateModeFlow();
    }

    public final LiveEvent<String> getRecoveryLiveEvent() {
        return this.mRecoveryLiveEvent;
    }

    public final LiveEvent<LiveDataResult<Boolean>> getAssociateSMSLiveEvent() {
        return this.mAssociateSMSLiveEvent;
    }

    public final Pair<String, String> getMMfaToken() {
        return this.mMfaToken;
    }

    public final void setMMfaToken(Pair<String, String> pair) {
        this.mMfaToken = pair;
    }

    public final Auth0Associate getMAuth0Associate() {
        return this.mAuth0Associate;
    }

    public final void setMAuth0Associate(Auth0Associate auth0Associate) {
        this.mAuth0Associate = auth0Associate;
    }

    public final LiveData<OTP> getOtpLiveData() {
        return this.mOtpLiveData;
    }

    public static /* synthetic */ void resetPassword$default(SettingsViewModel settingsViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        settingsViewModel.resetPassword(str);
    }

    public final void resetPassword(String email) {
        this.mResetPasswordLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$resetPassword$1(email, this, null), 3, null);
    }

    public final void changePrivateModeStatus() {
        boolean privateModeEnabled = this.preferencesManager.getPrivateModeEnabled();
        this.preferencesManager.setPrivateModeEnabled(!privateModeEnabled);
        this.trackers.trackEvent(new TrackableEvent.SecurityPrivateModeSelected(!privateModeEnabled ? TrackableEvent.SecurityPrivateModeSelected.Mode.ON : TrackableEvent.SecurityPrivateModeSelected.Mode.OFF));
    }

    public static /* synthetic */ void checkDeviceEnrollment$default(SettingsViewModel settingsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        settingsViewModel.checkDeviceEnrollment(z);
    }

    public final void checkDeviceEnrollment(boolean notifyCurrentStatus) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$checkDeviceEnrollment$1(notifyCurrentStatus, this, null), 3, null);
    }

    public final void enrollWithQRCode(Context context, String enrollmentUriFromQr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enrollmentUriFromQr, "enrollmentUriFromQr");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$enrollWithQRCode$1(this, URLDecoder.decode(enrollmentUriFromQr, "UTF-8"), context, enrollmentUriFromQr, null), 3, null);
    }

    public final void enrollDevice(Context context, String confirmedPassword) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmedPassword, "confirmedPassword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$enrollDevice$1(confirmedPassword, this, context, null), 3, null);
    }

    public final void continueDeviceEnrolling(Context context) {
        String barcodeUri;
        Intrinsics.checkNotNullParameter(context, "context");
        Auth0Associate auth0Associate = this.mAuth0Associate;
        if (auth0Associate == null || (barcodeUri = auth0Associate.getBarcodeUri()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$continueDeviceEnrolling$1$1(this, context, barcodeUri, null), 3, null);
    }

    public final void enrollSMS(String confirmedPassword, String phoneNumber) {
        Intrinsics.checkNotNullParameter(confirmedPassword, "confirmedPassword");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$enrollSMS$1(confirmedPassword, this, phoneNumber, null), 3, null);
    }

    public final void confirmSMSEnrollment(String bindingCode) {
        Intrinsics.checkNotNullParameter(bindingCode, "bindingCode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$confirmSMSEnrollment$1(bindingCode, this, null), 3, null);
    }

    public static /* synthetic */ void deleteEnrollment$default(SettingsViewModel settingsViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        settingsViewModel.deleteEnrollment(str, str2, z);
    }

    public final void deleteEnrollment(String confirmedPassword, String enrollmentId, boolean generateNewToken) {
        Intrinsics.checkNotNullParameter(confirmedPassword, "confirmedPassword");
        this.mGuardianEnrollmentLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SettingsViewModel$deleteEnrollment$1(this, confirmedPassword, enrollmentId, generateNewToken, null), 3, null);
    }

    /* renamed from: getRecoveryCodes, reason: from getter */
    public final String getMRecoveryCode() {
        return this.mRecoveryCode;
    }

    public final void refreshOTP() {
        String generate = new OTPUtils(this.enrollmentManager.getEnrollmentData()).generate();
        if (generate != null) {
            double d = 30;
            int rint = (int) (d - (Math.rint(System.currentTimeMillis() / 1000) % d));
            MutableLiveData<OTP> mutableLiveData = this.mOtpLiveData;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(rint)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            mutableLiveData.postValue(new OTP(generate, "0:" + format, (rint * 100) / 30));
            return;
        }
        this.mOtpLiveData.postValue(null);
    }

    public final boolean isPinActive() {
        return this.pinManager.usePin();
    }

    public final List<AuthEnrollment> setupEnrollments(List<AuthEnrollment> enrollments) {
        Intrinsics.checkNotNullParameter(enrollments, "enrollments");
        ArrayList arrayList = new ArrayList();
        for (MFAMethodsViewModel.MFAMethod mFAMethod : MFAMethodsViewModel.MFAMethod.INSTANCE.values()) {
            if (!(mFAMethod instanceof MFAMethodsViewModel.MFAMethod.Push)) {
                if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.SMS) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : enrollments) {
                        if (((AuthEnrollment) obj).getType() == AuthEnrollment.Type.SMS) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.moneyfarm.sections.account.security.SettingsViewModel$setupEnrollments$lambda$7$lambda$6$$inlined$sortedBy$2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((AuthEnrollment) t).getName(), ((AuthEnrollment) t2).getName());
                        }
                    }));
                }
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : enrollments) {
                    if (((AuthEnrollment) obj2).getType() == AuthEnrollment.Type.PUSH) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.addAll(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.moneyfarm.sections.account.security.SettingsViewModel$setupEnrollments$lambda$7$lambda$6$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((AuthEnrollment) t).getName(), ((AuthEnrollment) t2).getName());
                    }
                }));
            }
        }
        return arrayList;
    }

    /* compiled from: SettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$InvalidQRCodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class InvalidQRCodeException extends Exception {
        public static final int $stable = 8;

        public InvalidQRCodeException() {
            super("The QR Code is invalid or malformed");
        }
    }

    /* compiled from: SettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$UserMismatchException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", SentryBaseEvent.JsonKeys.USER, "", "<init>", "(Ljava/lang/String;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class UserMismatchException extends Exception {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserMismatchException(String user) {
            super("The user: " + user + " doesn't match with the QR code");
            Intrinsics.checkNotNullParameter(user, "user");
        }
    }

    /* compiled from: SettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$OTP;", "", "otp", "", "timeLeft", "progress", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getOtp", "()Ljava/lang/String;", "getTimeLeft", "getProgress", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OTP {
        public static final int $stable = 0;
        private final String otp;
        private final int progress;
        private final String timeLeft;

        public static /* synthetic */ OTP copy$default(OTP otp, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = otp.otp;
            }
            if ((i2 & 2) != 0) {
                str2 = otp.timeLeft;
            }
            if ((i2 & 4) != 0) {
                i = otp.progress;
            }
            return otp.copy(str, str2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOtp() {
            return this.otp;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTimeLeft() {
            return this.timeLeft;
        }

        /* renamed from: component3, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        public final OTP copy(String otp, String timeLeft, int progress) {
            Intrinsics.checkNotNullParameter(otp, "otp");
            Intrinsics.checkNotNullParameter(timeLeft, "timeLeft");
            return new OTP(otp, timeLeft, progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OTP)) {
                return false;
            }
            OTP otp = (OTP) other;
            return Intrinsics.areEqual(this.otp, otp.otp) && Intrinsics.areEqual(this.timeLeft, otp.timeLeft) && this.progress == otp.progress;
        }

        public int hashCode() {
            return (((this.otp.hashCode() * 31) + this.timeLeft.hashCode()) * 31) + Integer.hashCode(this.progress);
        }

        public String toString() {
            return "OTP(otp=" + this.otp + ", timeLeft=" + this.timeLeft + ", progress=" + this.progress + ")";
        }

        public OTP(String otp, String timeLeft, int i) {
            Intrinsics.checkNotNullParameter(otp, "otp");
            Intrinsics.checkNotNullParameter(timeLeft, "timeLeft");
            this.otp = otp;
            this.timeLeft = timeLeft;
            this.progress = i;
        }

        public final String getOtp() {
            return this.otp;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final String getTimeLeft() {
            return this.timeLeft;
        }
    }

    /* compiled from: SettingsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "", "UserAndDeviceEnrolled", "UserNotEnrolled", "UserEnrolled", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserAndDeviceEnrolled;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserEnrolled;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserNotEnrolled;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface MfaStatus {

        /* compiled from: SettingsViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserAndDeviceEnrolled;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "deviceId", "", "enrollments", "", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDeviceId", "()Ljava/lang/String;", "getEnrollments", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class UserAndDeviceEnrolled implements MfaStatus {
            public static final int $stable = 8;
            private final String deviceId;
            private final List<AuthEnrollment> enrollments;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UserAndDeviceEnrolled copy$default(UserAndDeviceEnrolled userAndDeviceEnrolled, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = userAndDeviceEnrolled.deviceId;
                }
                if ((i & 2) != 0) {
                    list = userAndDeviceEnrolled.enrollments;
                }
                return userAndDeviceEnrolled.copy(str, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getDeviceId() {
                return this.deviceId;
            }

            public final List<AuthEnrollment> component2() {
                return this.enrollments;
            }

            public final UserAndDeviceEnrolled copy(String deviceId, List<AuthEnrollment> enrollments) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Intrinsics.checkNotNullParameter(enrollments, "enrollments");
                return new UserAndDeviceEnrolled(deviceId, enrollments);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UserAndDeviceEnrolled)) {
                    return false;
                }
                UserAndDeviceEnrolled userAndDeviceEnrolled = (UserAndDeviceEnrolled) other;
                return Intrinsics.areEqual(this.deviceId, userAndDeviceEnrolled.deviceId) && Intrinsics.areEqual(this.enrollments, userAndDeviceEnrolled.enrollments);
            }

            public int hashCode() {
                return (this.deviceId.hashCode() * 31) + this.enrollments.hashCode();
            }

            public String toString() {
                return "UserAndDeviceEnrolled(deviceId=" + this.deviceId + ", enrollments=" + this.enrollments + ")";
            }

            public UserAndDeviceEnrolled(String deviceId, List<AuthEnrollment> enrollments) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Intrinsics.checkNotNullParameter(enrollments, "enrollments");
                this.deviceId = deviceId;
                this.enrollments = enrollments;
            }

            public final String getDeviceId() {
                return this.deviceId;
            }

            public final List<AuthEnrollment> getEnrollments() {
                return this.enrollments;
            }
        }

        /* compiled from: SettingsViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserNotEnrolled;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class UserNotEnrolled implements MfaStatus {
            public static final int $stable = 0;
            public static final UserNotEnrolled INSTANCE = new UserNotEnrolled();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UserNotEnrolled)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 137518426;
            }

            public String toString() {
                return "UserNotEnrolled";
            }

            private UserNotEnrolled() {
            }
        }

        /* compiled from: SettingsViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus$UserEnrolled;", "Lcom/moneyfarm/sections/account/security/SettingsViewModel$MfaStatus;", "enrollments", "", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "<init>", "(Ljava/util/List;)V", "getEnrollments", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class UserEnrolled implements MfaStatus {
            public static final int $stable = 8;
            private final List<AuthEnrollment> enrollments;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UserEnrolled copy$default(UserEnrolled userEnrolled, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = userEnrolled.enrollments;
                }
                return userEnrolled.copy(list);
            }

            public final List<AuthEnrollment> component1() {
                return this.enrollments;
            }

            public final UserEnrolled copy(List<AuthEnrollment> enrollments) {
                Intrinsics.checkNotNullParameter(enrollments, "enrollments");
                return new UserEnrolled(enrollments);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UserEnrolled) && Intrinsics.areEqual(this.enrollments, ((UserEnrolled) other).enrollments);
            }

            public int hashCode() {
                return this.enrollments.hashCode();
            }

            public String toString() {
                return "UserEnrolled(enrollments=" + this.enrollments + ")";
            }

            public UserEnrolled(List<AuthEnrollment> enrollments) {
                Intrinsics.checkNotNullParameter(enrollments, "enrollments");
                this.enrollments = enrollments;
            }

            public final List<AuthEnrollment> getEnrollments() {
                return this.enrollments;
            }
        }
    }
}
