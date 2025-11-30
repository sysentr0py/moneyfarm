package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.CellFormItemInputSecure;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDevicePasswordFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u001a\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u0016\u0010\u0011\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\"\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePasswordFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPasswordFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "loginTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLoginTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "loginCaption", "getLoginCaption-JxLJQgU", "passwordLabel", "getPasswordLabel-JxLJQgU", "passwordError", "getPasswordError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "onSuccess", "getOnSuccess", "onLoginSuccess", "mLoginForEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "mRecoveryStepObserver", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDevicePasswordFragment extends AbsPasswordFragment {
    public static final int $stable = 8;
    private final String loginTitle = MfSSmithersKey.INSTANCE.m14357getMfaConnectDeviceLoginTitleJxLJQgU();
    private final String loginCaption = MfSSmithersKey.INSTANCE.m14354getMfaConnectDeviceLoginCaptionJxLJQgU();
    private final String passwordLabel = MfSSmithersKey.INSTANCE.m14356getMfaConnectDeviceLoginPasswordFieldJxLJQgU();
    private final String passwordError = MfSSmithersKey.INSTANCE.m14358getMfaConnectDeviceLoginWrongPasswordErrorJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14355getMfaConnectDeviceLoginConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$2;
            ctaContinueCallback$lambda$2 = RegisterDevicePasswordFragment.ctaContinueCallback$lambda$2(RegisterDevicePasswordFragment.this);
            return ctaContinueCallback$lambda$2;
        }
    };
    private final Function0<Unit> onSuccess = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit onSuccess$lambda$3;
            onSuccess$lambda$3 = RegisterDevicePasswordFragment.onSuccess$lambda$3(RegisterDevicePasswordFragment.this);
            return onSuccess$lambda$3;
        }
    };
    private final Observer<LiveDataResult<List<Auth0Authenticator>>> mLoginForEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda5
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDevicePasswordFragment.mLoginForEnrollmentObserver$lambda$7(RegisterDevicePasswordFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<String> mRecoveryStepObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDevicePasswordFragment.mRecoveryStepObserver$lambda$8(RegisterDevicePasswordFragment.this, (String) obj);
        }
    };

    /* compiled from: RegisterDevicePasswordFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MFAMode.values().length];
            try {
                iArr[MFAMode.RegisterDevice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentAuthenticate;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    /* renamed from: getLoginTitle-JxLJQgU, reason: from getter */
    public String getLoginTitle() {
        return this.loginTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    /* renamed from: getLoginCaption-JxLJQgU, reason: from getter */
    public String getLoginCaption() {
        return this.loginCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    /* renamed from: getPasswordLabel-JxLJQgU, reason: from getter */
    public String getPasswordLabel() {
        return this.passwordLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    /* renamed from: getPasswordError-JxLJQgU, reason: from getter */
    public String getPasswordError() {
        return this.passwordError;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$2(final RegisterDevicePasswordFragment registerDevicePasswordFragment) {
        String obj = registerDevicePasswordFragment.getBinding().mfaPasswordField.getText().toString();
        registerDevicePasswordFragment.getMVM().setOnAuthenticationSuccessCallback(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit ctaContinueCallback$lambda$2$lambda$1$lambda$0;
                ctaContinueCallback$lambda$2$lambda$1$lambda$0 = RegisterDevicePasswordFragment.ctaContinueCallback$lambda$2$lambda$1$lambda$0(RegisterDevicePasswordFragment.this);
                return ctaContinueCallback$lambda$2$lambda$1$lambda$0;
            }
        });
        CommonUtils.INSTANCE.closeKeyboard(registerDevicePasswordFragment.getBinding().mfaPasswordField);
        registerDevicePasswordFragment.getParent().setLoading(true);
        registerDevicePasswordFragment.getMVM().setPassword(obj);
        AuthorizationViewModel mAuthorizationViewModel = registerDevicePasswordFragment.getMAuthorizationViewModel();
        String email = registerDevicePasswordFragment.getMVM().getEmail();
        if (email == null) {
            email = "";
        }
        String password = registerDevicePasswordFragment.getMVM().getPassword();
        mAuthorizationViewModel.loginForEnrollment(email, password != null ? password : "").observe(registerDevicePasswordFragment, registerDevicePasswordFragment.mLoginForEnrollmentObserver);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$2$lambda$1$lambda$0(RegisterDevicePasswordFragment registerDevicePasswordFragment) {
        registerDevicePasswordFragment.onLoginSuccess();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    public Function0<Unit> getOnSuccess() {
        return this.onSuccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSuccess$lambda$3(RegisterDevicePasswordFragment registerDevicePasswordFragment) {
        int i = WhenMappings.$EnumSwitchMapping$0[registerDevicePasswordFragment.getMVM().getMode().ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            registerDevicePasswordFragment.getParent().goNext();
        } else if (i == 5) {
            registerDevicePasswordFragment.getParent().goTo(registerDevicePasswordFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceConfirmPushOnly));
        } else {
            throw new IllegalStateException("Shouldn't be here with the mode '" + registerDevicePasswordFragment.getMVM().getMode() + ". Check your code!");
        }
        return Unit.INSTANCE;
    }

    private final void onLoginSuccess() {
        int i = WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            getOnSuccess().invoke();
            return;
        }
        if (i == 5) {
            SettingsViewModel mSettingsViewModel = getMSettingsViewModel();
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String password = getMVM().getPassword();
            if (password == null) {
                password = "";
            }
            mSettingsViewModel.enrollDevice(context, password);
            return;
        }
        throw new IllegalStateException("Shouldn't be here with the mode '" + getMVM().getMode() + ". Check your code!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLoginForEnrollmentObserver$lambda$7(final RegisterDevicePasswordFragment registerDevicePasswordFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        registerDevicePasswordFragment.onResult(it, new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mLoginForEnrollmentObserver$lambda$7$lambda$4;
                mLoginForEnrollmentObserver$lambda$7$lambda$4 = RegisterDevicePasswordFragment.mLoginForEnrollmentObserver$lambda$7$lambda$4(RegisterDevicePasswordFragment.this);
                return mLoginForEnrollmentObserver$lambda$7$lambda$4;
            }
        }, new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePasswordFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit mLoginForEnrollmentObserver$lambda$7$lambda$6;
                mLoginForEnrollmentObserver$lambda$7$lambda$6 = RegisterDevicePasswordFragment.mLoginForEnrollmentObserver$lambda$7$lambda$6(RegisterDevicePasswordFragment.this);
                return mLoginForEnrollmentObserver$lambda$7$lambda$6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mLoginForEnrollmentObserver$lambda$7$lambda$4(RegisterDevicePasswordFragment registerDevicePasswordFragment) {
        registerDevicePasswordFragment.onLoginSuccess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mLoginForEnrollmentObserver$lambda$7$lambda$6(RegisterDevicePasswordFragment registerDevicePasswordFragment) {
        CellFormItemInputSecure cellFormItemInputSecure = registerDevicePasswordFragment.getBinding().mfaPasswordField;
        cellFormItemInputSecure.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(registerDevicePasswordFragment.getPasswordError(), new MfSParam[0]));
        cellFormItemInputSecure.setError(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mRecoveryStepObserver$lambda$8(RegisterDevicePasswordFragment registerDevicePasswordFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = registerDevicePasswordFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.moneyfarm.MfAbsPinActivity");
        ((MfAbsPinActivity) activity).setLoading(false);
        registerDevicePasswordFragment.getParent().goTo(registerDevicePasswordFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummary));
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveEvent<String> recoveryLiveEvent = getMSettingsViewModel().getRecoveryLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        recoveryLiveEvent.observe(viewLifecycleOwner, this.mRecoveryStepObserver);
    }
}
