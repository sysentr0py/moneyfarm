package com.moneyfarm.sections.mfa.fragments.login;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.CellFormItemInputText;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginWithRecoveryCodeFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/login/LoginWithRecoveryCodeFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsLoginWithMFAFragment;", "<init>", "()V", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getHeaderTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "observer", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", FirebaseAnalytics.Event.LOGIN, "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginWithRecoveryCodeFragment extends AbsLoginWithMFAFragment {
    public static final int $stable = 8;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14317getLoginMfaRecoveryCodeHeaderTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14316getLoginMfaRecoveryCodeHeaderDescriptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14318getLoginMfaRecoveryCodeHelpMarkdownJxLJQgU();
    private final String fieldLabel = MfSSmithersKey.INSTANCE.m14321getLoginMfaRecoveryCodeRecoveryCodeFieldLabelJxLJQgU();
    private final String fieldHint = MfSSmithersKey.INSTANCE.m14320getLoginMfaRecoveryCodeRecoveryCodeFieldHintJxLJQgU();
    private final String fieldError = MfSSmithersKey.INSTANCE.m14319getLoginMfaRecoveryCodeRecoveryCodeFieldErrorWrongCodeJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14315getLoginMfaRecoveryCodeConfirmJxLJQgU();
    private final Observer<LiveDataResult<String>> observer = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithRecoveryCodeFragment$$ExternalSyntheticLambda0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithRecoveryCodeFragment.observer$lambda$1(LoginWithRecoveryCodeFragment.this, (LiveDataResult) obj);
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
        return TrackableScreen.LoginRecoveryCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$1(LoginWithRecoveryCodeFragment loginWithRecoveryCodeFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithRecoveryCodeFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Success) {
            loginWithRecoveryCodeFragment.getMVM().setRecoveryCode((String) ((LiveDataResult.Success) it).getData());
            loginWithRecoveryCodeFragment.getParent().replaceCurrentPage(AbsMFAFragment.Page.LoginRecoveryCodeSummary, true);
        } else if ((it instanceof LiveDataResult.ErrorException) || (it instanceof LiveDataResult.Failure)) {
            CellFormItemInputText cellFormItemInputText = loginWithRecoveryCodeFragment.getBinding().mfaField;
            cellFormItemInputText.setError(true);
            cellFormItemInputText.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(loginWithRecoveryCodeFragment.getFieldError(), new MfSParam[0]));
        } else if (!(it instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    public void login() {
        AuthorizationViewModel.mfaLogin$default(getMAuthorizationViewModel(), requireActivity(), getMVM().getToken(), getBinding().mfaField.getText().toString(), null, null, null, getMVM().getMode() == MFAMode.Login, 56, null).observe(getViewLifecycleOwner(), this.observer);
    }
}
