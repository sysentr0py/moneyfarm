package com.moneyfarm.sections.login;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003J\u000e\u0010&\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0003J\u0006\u0010'\u001a\u00020\u0003J\b\u0010(\u001a\u00020\"H\u0002J\u000e\u0010)\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u0003J\u0006\u0010*\u001a\u00020\u0003J\b\u0010+\u001a\u00020\"H\u0002J\u0006\u0010,\u001a\u00020\u001eJ\u0006\u0010-\u001a\u00020\"J\u0006\u0010.\u001a\u00020\u001eJ\u0006\u0010/\u001a\u00020\u001eJ\u0006\u00100\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0018\u00010\u00100\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/login/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "startEmail", "", "authorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "featureProviders", "Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/signup/AuthorizationViewModel;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders;)V", "getStartEmail", "()Ljava/lang/String;", "_loginFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "loginFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLoginFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_emailValidationFlow", "emailValidationFlow", "getEmailValidationFlow", "_passwordValidationFlow", "passwordValidationFlow", "getPasswordValidationFlow", "showErrors", "", "email", "password", FirebaseAnalytics.Event.LOGIN, "", "activity", "Landroid/app/Activity;", "username", "setEmail", "getEmail", "checkEmail", "setPassword", "getPassword", "checkPassword", "areFieldsValid", "infoBarClicked", "shouldPromptForPasscodeSetup", "shouldPromptForNotificationsPermission", "shouldEnrollMFA", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _emailValidationFlow;
    private final MutableStateFlow<LiveDataResult<List<Auth0Authenticator>>> _loginFlow;
    private final MutableStateFlow<String> _passwordValidationFlow;
    private final AuthorizationViewModel authorizationViewModel;
    private String email;
    private final StateFlow<String> emailValidationFlow;
    private final FeatureProviders featureProviders;
    private final StateFlow<LiveDataResult<List<Auth0Authenticator>>> loginFlow;
    private String password;
    private final StateFlow<String> passwordValidationFlow;
    private boolean showErrors;
    private final String startEmail;
    private final Trackers trackers;

    public LoginViewModel(String startEmail, AuthorizationViewModel authorizationViewModel, Trackers trackers, FeatureProviders featureProviders) {
        Intrinsics.checkNotNullParameter(startEmail, "startEmail");
        Intrinsics.checkNotNullParameter(authorizationViewModel, "authorizationViewModel");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(featureProviders, "featureProviders");
        this.startEmail = startEmail;
        this.authorizationViewModel = authorizationViewModel;
        this.trackers = trackers;
        this.featureProviders = featureProviders;
        MutableStateFlow<LiveDataResult<List<Auth0Authenticator>>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._loginFlow = MutableStateFlow;
        this.loginFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow("");
        this._emailValidationFlow = MutableStateFlow2;
        this.emailValidationFlow = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<String> MutableStateFlow3 = StateFlowKt.MutableStateFlow("");
        this._passwordValidationFlow = MutableStateFlow3;
        this.passwordValidationFlow = FlowKt.asStateFlow(MutableStateFlow3);
        this.email = "";
        this.password = "";
    }

    public final String getStartEmail() {
        return this.startEmail;
    }

    public final StateFlow<LiveDataResult<List<Auth0Authenticator>>> getLoginFlow() {
        return this.loginFlow;
    }

    public final StateFlow<String> getEmailValidationFlow() {
        return this.emailValidationFlow;
    }

    public final StateFlow<String> getPasswordValidationFlow() {
        return this.passwordValidationFlow;
    }

    public final void login(Activity activity, String username, String password) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        this.trackers.reset();
        this.featureProviders.reset();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginViewModel$login$1(this, activity, username, password, null), 3, null);
    }

    public final void setEmail(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.email = email;
        checkEmail();
    }

    public final String getEmail() {
        return this.email;
    }

    private final void checkEmail() {
        String str;
        MutableStateFlow<String> mutableStateFlow = this._emailValidationFlow;
        if (!MfStringUtils.INSTANCE.isValidEmail(this.email) && this.showErrors) {
            str = this.email.length() == 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new MfSParam[0]) : MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14345getLoginValidationEmailNotValidJxLJQgU(), new MfSParam[0]);
        } else {
            str = "";
        }
        mutableStateFlow.tryEmit(str);
    }

    public final void setPassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.password = password;
        checkPassword();
    }

    public final String getPassword() {
        return this.password;
    }

    private final void checkPassword() {
        String str;
        MutableStateFlow<String> mutableStateFlow = this._passwordValidationFlow;
        if (this.password.length() == 0 && this.showErrors) {
            str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new MfSParam[0]);
        } else {
            str = "";
        }
        mutableStateFlow.tryEmit(str);
    }

    public final boolean areFieldsValid() {
        this.showErrors = true;
        checkEmail();
        checkPassword();
        return this._emailValidationFlow.getValue().length() == 0 && this._passwordValidationFlow.getValue().length() == 0;
    }

    public final void infoBarClicked() {
        this.trackers.trackEvent(new TrackableEvent.LoginInfoBarClicked());
    }

    public final boolean shouldPromptForPasscodeSetup() {
        return this.authorizationViewModel.shouldPromptForPasscodeSetup();
    }

    public final boolean shouldPromptForNotificationsPermission() {
        return this.authorizationViewModel.shouldPromptForNotificationsPermission();
    }

    public final boolean shouldEnrollMFA() {
        return this.authorizationViewModel.shouldEnrollMFAOnLogin();
    }
}
