package com.moneyfarm.sections.mfa.fragments.login;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.CellFormItemInputText;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginWithSMSFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u0019\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0016J\u001a\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\"H\u0014R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0016\u0010\u0015\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0016\u0010\u0017\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/login/LoginWithSMSFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithSMSFragment;", "<init>", "()V", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getHeaderTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "sendNewCode", "getSendNewCode-JxLJQgU", "newCodeSent", "getNewCodeSent-JxLJQgU", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "challengeObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "loginObserver", "", "", FirebaseAnalytics.Event.LOGIN, "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onSendNewCode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginWithSMSFragment extends AbsLoginWithSMSFragment {
    public static final int $stable = 8;
    private Auth0Challenge challenge;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14329getLoginMfaSmsHeaderTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14328getLoginMfaSmsHeaderDescriptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14330getLoginMfaSmsOtpCodeNotReceivedJxLJQgU();
    private final String fieldLabel = MfSSmithersKey.INSTANCE.m14333getLoginMfaSmsOtpFieldLabelJxLJQgU();
    private final String fieldHint = MfSSmithersKey.INSTANCE.m14332getLoginMfaSmsOtpFieldHintJxLJQgU();
    private final String fieldError = MfSSmithersKey.INSTANCE.m14331getLoginMfaSmsOtpFieldErrorWrongOtpJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14327getLoginMfaSmsConfirmJxLJQgU();
    private final String sendNewCode = MfSSmithersKey.INSTANCE.m14335getLoginMfaSmsOtpSendNewCodeJxLJQgU();
    private final String newCodeSent = MfSSmithersKey.INSTANCE.m14334getLoginMfaSmsOtpNewCodeSentJxLJQgU();
    private final Observer<LiveDataResult<Auth0Challenge>> challengeObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithSMSFragment$$ExternalSyntheticLambda0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithSMSFragment.challengeObserver$lambda$0(LoginWithSMSFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<LiveDataResult<String>> loginObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithSMSFragment$$ExternalSyntheticLambda1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithSMSFragment.loginObserver$lambda$2(LoginWithSMSFragment.this, (LiveDataResult) obj);
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldLabel-JxLJQgU, reason: from getter */
    public String getFieldLabel() {
        return this.fieldLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldHint-JxLJQgU, reason: from getter */
    public String getFieldHint() {
        return this.fieldHint;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldError-JxLJQgU, reason: from getter */
    public String getFieldError() {
        return this.fieldError;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getSendNewCode-JxLJQgU, reason: from getter */
    public String getSendNewCode() {
        return this.sendNewCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getNewCodeSent-JxLJQgU, reason: from getter */
    public String getNewCodeSent() {
        return this.newCodeSent;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.LoginSMS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void challengeObserver$lambda$0(LoginWithSMSFragment loginWithSMSFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithSMSFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Loading) {
            loginWithSMSFragment.getParent().setLoading(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            loginWithSMSFragment.getParent().setLoading(false);
            loginWithSMSFragment.challenge = (Auth0Challenge) ((LiveDataResult.Success) it).getData();
            TextView mfaFeedback = loginWithSMSFragment.getBinding().mfaFeedback;
            Intrinsics.checkNotNullExpressionValue(mfaFeedback, "mfaFeedback");
            mfaFeedback.setVisibility(loginWithSMSFragment.getMVM().getNotifyCodeSent() ? 0 : 8);
            loginWithSMSFragment.getMVM().startTimer();
            return;
        }
        if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        loginWithSMSFragment.getParent().setLoading(false);
        MfAlertUtils.INSTANCE.showError(loginWithSMSFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loginObserver$lambda$2(LoginWithSMSFragment loginWithSMSFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithSMSFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Success) {
            loginWithSMSFragment.getMVM().stopTimer();
            loginWithSMSFragment.getMVM().onAuthenticationSuccess(loginWithSMSFragment.getActivity());
        } else if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            CellFormItemInputText cellFormItemInputText = loginWithSMSFragment.getBinding().mfaField;
            cellFormItemInputText.setError(true);
            cellFormItemInputText.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(loginWithSMSFragment.getFieldError(), new MfSParam[0]));
        } else if (!(it instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void challenge() {
        Auth0Authenticator.Type type;
        AuthorizationViewModel mAuthorizationViewModel = getMAuthorizationViewModel();
        String token = getMVM().getToken();
        Auth0Authenticator currentAuthenticator = getMVM().getCurrentAuthenticator();
        String key = (currentAuthenticator == null || (type = currentAuthenticator.getType()) == null) ? null : type.getKey();
        Auth0Authenticator currentAuthenticator2 = getMVM().getCurrentAuthenticator();
        mAuthorizationViewModel.challenge(token, key, currentAuthenticator2 != null ? currentAuthenticator2.getId() : null).observe(getViewLifecycleOwner(), this.challengeObserver);
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    public void login() {
        Auth0Challenge auth0Challenge = this.challenge;
        if (auth0Challenge != null) {
            AuthorizationViewModel.mfaLogin$default(getMAuthorizationViewModel(), requireActivity(), getMVM().getToken(), null, null, auth0Challenge.getOobCode(), getBinding().mfaField.getText().toString(), getMVM().getMode() == MFAMode.Login, 12, null).observe(getViewLifecycleOwner(), this.loginObserver);
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        challenge();
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    protected void onSendNewCode() {
        challenge();
    }
}
