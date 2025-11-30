package com.moneyfarm.sections.mfa.fragments.login;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment;
import com.moneyfarm.ui.CellFormItemInputText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginWithOTPFragment.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\"\u0010\u0017\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a0\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/login/LoginWithOTPFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithMFAFragment;", "<init>", "()V", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getHeaderTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "observer", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", FirebaseAnalytics.Event.LOGIN, "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginWithOTPFragment extends AbsLoginWithMFAFragment {
    public static final int $stable = 8;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14305getLoginMfaOtpHeaderTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14304getLoginMfaOtpHeaderDescriptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14306getLoginMfaOtpHelpMarkdownJxLJQgU();
    private final String fieldLabel = MfSSmithersKey.INSTANCE.m14309getLoginMfaOtpOtpFieldLabelJxLJQgU();
    private final String fieldHint = MfSSmithersKey.INSTANCE.m14308getLoginMfaOtpOtpFieldHintJxLJQgU();
    private final String fieldError = MfSSmithersKey.INSTANCE.m14307getLoginMfaOtpOtpFieldErrorWrongOtpJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14303getLoginMfaOtpConfirmJxLJQgU();
    private final Observer<LiveDataResult<List<Auth0Authenticator>>> observer = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithOTPFragment$$ExternalSyntheticLambda0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithOTPFragment.observer$lambda$1(LoginWithOTPFragment.this, (LiveDataResult) obj);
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

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.LoginOtp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$1(LoginWithOTPFragment loginWithOTPFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithOTPFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Success) {
            loginWithOTPFragment.getMVM().onAuthenticationSuccess(loginWithOTPFragment.getActivity());
        } else if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            CellFormItemInputText cellFormItemInputText = loginWithOTPFragment.getBinding().mfaField;
            cellFormItemInputText.setError(true);
            cellFormItemInputText.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(loginWithOTPFragment.getFieldError(), new MfSParam[0]));
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    public void login() {
        getMAuthorizationViewModel().loginWithOtp(requireActivity(), getMVM().getToken(), getBinding().mfaField.getText().toString(), getMVM().getMode() == MFAMode.Login).observe(getViewLifecycleOwner(), this.observer);
    }
}
