package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.DashboardActivity;
import com.moneyfarm.sections.permissionsPrompt.NotificationsPermissionPromptActivity;
import com.moneyfarm.sections.pinPrompt.PinPromptActivity;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.ButtonSimple;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDevicePhoneNumberAfterSignUpFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010 \u001a\u00020\u001bH\u0002J\u001a\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\"\u0010!\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberAfterSignUpFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "phoneNumberLabel", "getPhoneNumberLabel-JxLJQgU", "headerTitle", "getHeaderTitle-JxLJQgU", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "skipAlertEnabled", "", "getSkipAlertEnabled", "()Z", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryCallback", "getCtaSecondaryCallback", "onSuccess", "mLoginForEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDevicePhoneNumberAfterSignUpFragment extends RegisterDevicePhoneNumberFragment {
    public static final int $stable = 8;
    private final boolean skipAlertEnabled;
    private final String infoBarLabel = MfSSmithersKey.INSTANCE.m14462getOnboardingMfaStepPhoneNumberInfobarTextJxLJQgU();
    private final String phoneNumberLabel = MfSSmithersKey.INSTANCE.m14461getOnboardingMfaStepPhoneNumberFieldTitleJxLJQgU();
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14463getOnboardingMfaStepPhoneNumberTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14460getOnboardingMfaStepPhoneNumberDescriptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14459getOnboardingMfaStepPhoneNumberAlertTextJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14457getOnboardingMfaStepPhoneNumberActionPrimaryJxLJQgU();
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14458getOnboardingMfaStepPhoneNumberActionSecondaryJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDevicePhoneNumberAfterSignUpFragment.ctaContinueCallback$lambda$0(RegisterDevicePhoneNumberAfterSignUpFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$1;
            ctaSecondaryCallback$lambda$1 = RegisterDevicePhoneNumberAfterSignUpFragment.ctaSecondaryCallback$lambda$1(RegisterDevicePhoneNumberAfterSignUpFragment.this);
            return ctaSecondaryCallback$lambda$1;
        }
    };
    private final Observer<LiveDataResult<List<Auth0Authenticator>>> mLoginForEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDevicePhoneNumberAfterSignUpFragment.mLoginForEnrollmentObserver$lambda$2(RegisterDevicePhoneNumberAfterSignUpFragment.this, (LiveDataResult) obj);
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getInfoBarLabel-2ABpdfo, reason: from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getPhoneNumberLabel-JxLJQgU, reason: not valid java name and from getter and merged with bridge method [inline-methods] */
    public String getPhoneNumberLabel() {
        return this.phoneNumberLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    public boolean getSkipAlertEnabled() {
        return this.skipAlertEnabled;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDevicePhoneNumberAfterSignUpFragment registerDevicePhoneNumberAfterSignUpFragment) {
        CommonUtils.INSTANCE.closeKeyboard(registerDevicePhoneNumberAfterSignUpFragment.getBinding().mfaPhoneNumberContainer);
        registerDevicePhoneNumberAfterSignUpFragment.getParent().setLoading(true);
        AuthorizationViewModel mAuthorizationViewModel = registerDevicePhoneNumberAfterSignUpFragment.getMAuthorizationViewModel();
        String email = registerDevicePhoneNumberAfterSignUpFragment.getMVM().getEmail();
        if (email == null) {
            email = "";
        }
        String password = registerDevicePhoneNumberAfterSignUpFragment.getMVM().getPassword();
        mAuthorizationViewModel.loginForEnrollment(email, password != null ? password : "").observe(registerDevicePhoneNumberAfterSignUpFragment, registerDevicePhoneNumberAfterSignUpFragment.mLoginForEnrollmentObserver);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$1(RegisterDevicePhoneNumberAfterSignUpFragment registerDevicePhoneNumberAfterSignUpFragment) {
        registerDevicePhoneNumberAfterSignUpFragment.getMVM().onClose();
        if (registerDevicePhoneNumberAfterSignUpFragment.getMAuthorizationViewModel().shouldPromptForPasscodeSetup()) {
            PinPromptActivity.INSTANCE.launch(registerDevicePhoneNumberAfterSignUpFragment.getActivity());
        } else if (registerDevicePhoneNumberAfterSignUpFragment.getMAuthorizationViewModel().shouldPromptForNotificationsPermission()) {
            NotificationsPermissionPromptActivity.INSTANCE.launch(registerDevicePhoneNumberAfterSignUpFragment.getActivity());
        } else {
            DashboardActivity.INSTANCE.launch(registerDevicePhoneNumberAfterSignUpFragment.getActivity());
        }
        return Unit.INSTANCE;
    }

    private final void onSuccess() {
        getParent().goNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLoginForEnrollmentObserver$lambda$2(RegisterDevicePhoneNumberAfterSignUpFragment registerDevicePhoneNumberAfterSignUpFragment, LiveDataResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof LiveDataResult.Loading) {
            registerDevicePhoneNumberAfterSignUpFragment.getParent().setLoading(true);
            return;
        }
        if (result instanceof LiveDataResult.Success) {
            registerDevicePhoneNumberAfterSignUpFragment.getParent().setLoading(false);
            registerDevicePhoneNumberAfterSignUpFragment.onSuccess();
        } else {
            if (!(result instanceof LiveDataResult.ErrorException) && !(result instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            registerDevicePhoneNumberAfterSignUpFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(registerDevicePhoneNumberAfterSignUpFragment.getContext(), MfErrorEntity.EmptyError.INSTANCE);
        }
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ButtonSimple mfaPhoneNumberSkip = getBinding().mfaPhoneNumberSkip;
        Intrinsics.checkNotNullExpressionValue(mfaPhoneNumberSkip, "mfaPhoneNumberSkip");
        mfaPhoneNumberSkip.setVisibility(!getMVM().isMFASignupMandatory() ? 0 : 8);
    }
}
