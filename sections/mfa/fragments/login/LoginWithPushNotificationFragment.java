package com.moneyfarm.sections.mfa.fragments.login;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.auth0.android.guardian.sdk.Enrollment;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.databinding.ScreenMfaLoginWithPushBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.MFAMethodsBottomSheet;
import com.moneyfarm.sections.mfa.MFAMode;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.signup.AuthorizationViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.salesforce.android.smi.ui.internal.common.domain.ProgressIndicatorManager;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginWithPushNotificationFragment.kt */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000*\u0001\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010\t\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\u0012\u0010%\u001a\u00020\u00162\b\b\u0002\u0010&\u001a\u00020'H\u0002R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/login/LoginWithPushNotificationFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Ljava/lang/String;", "headerDescription", "sendNewPush", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "timer", "com/moneyfarm/sections/mfa/fragments/login/LoginWithPushNotificationFragment$timer$1", "Lcom/moneyfarm/sections/mfa/fragments/login/LoginWithPushNotificationFragment$timer$1;", "challengeObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "loginObserver", "", "loginDelayedObserver", "", "binding", "Lcom/moneyfarm/databinding/ScreenMfaLoginWithPushBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onPoll", "onSuccess", "onFailure", "isPending", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginWithPushNotificationFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    private ScreenMfaLoginWithPushBinding binding;
    private Auth0Challenge challenge;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14313getLoginMfaPushHeaderTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14312getLoginMfaPushHeaderDescriptionJxLJQgU();
    private final String sendNewPush = MfSSmithersKey.INSTANCE.m14314getLoginMfaPushSendNewNotificationJxLJQgU();
    private final LoginWithPushNotificationFragment$timer$1 timer = new CountDownTimer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$timer$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(ProgressIndicatorManager.TWO_MINUTE_TIMEOUT, 3000L);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            LoginWithPushNotificationFragment.this.onPoll();
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LoginWithPushNotificationFragment.onFailure$default(LoginWithPushNotificationFragment.this, false, 1, null);
        }
    };
    private final Observer<LiveDataResult<Auth0Challenge>> challengeObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda3
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithPushNotificationFragment.challengeObserver$lambda$0(LoginWithPushNotificationFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<LiveDataResult<String>> loginObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda4
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithPushNotificationFragment.loginObserver$lambda$1(LoginWithPushNotificationFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<LiveDataResult<Unit>> loginDelayedObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda5
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            LoginWithPushNotificationFragment.loginDelayedObserver$lambda$2(LoginWithPushNotificationFragment.this, (LiveDataResult) obj);
        }
    };

    /* compiled from: LoginWithPushNotificationFragment.kt */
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
                iArr[MFAMode.RegisterDevicePushOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFAMode.RegisterDeviceSmsOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignIn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MFAMode.RegisterDeviceAfterSignUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MFAMode.RemoveDevice.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MFAMode.Login.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.LoginPushNotification;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void challengeObserver$lambda$0(LoginWithPushNotificationFragment loginWithPushNotificationFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithPushNotificationFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Loading) {
            loginWithPushNotificationFragment.getParent().setLoading(true);
            Unit unit = Unit.INSTANCE;
        } else {
            if (it instanceof LiveDataResult.Success) {
                loginWithPushNotificationFragment.getParent().setLoading(false);
                loginWithPushNotificationFragment.challenge = (Auth0Challenge) ((LiveDataResult.Success) it).getData();
                loginWithPushNotificationFragment.timer.cancel();
                loginWithPushNotificationFragment.timer.start();
                return;
            }
            loginWithPushNotificationFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(loginWithPushNotificationFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loginObserver$lambda$1(LoginWithPushNotificationFragment loginWithPushNotificationFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithPushNotificationFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Success) {
            loginWithPushNotificationFragment.onSuccess();
        } else if (it instanceof LiveDataResult.Failure) {
            loginWithPushNotificationFragment.onFailure(((LiveDataResult.Failure) it).getErr() instanceof MfErrorEntity.MfaAuthorizationPending);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loginDelayedObserver$lambda$2(LoginWithPushNotificationFragment loginWithPushNotificationFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginWithPushNotificationFragment.getParent().setLoading(false);
        if (it instanceof LiveDataResult.Success) {
            loginWithPushNotificationFragment.getMVM().onAuthenticationSuccess(loginWithPushNotificationFragment.getActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaLoginWithPushBinding inflate = ScreenMfaLoginWithPushBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        ButtonSimple buttonSimple = inflate.mfaLoginWithOtherMethod;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14336getLoginMfaTryAnotherMethodJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginWithPushNotificationFragment.onCreateView$lambda$5$lambda$4(LoginWithPushNotificationFragment.this, view);
            }
        });
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding2 = this.binding;
        if (screenMfaLoginWithPushBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding2 = null;
        }
        HeaderIconMarkdown headerIconMarkdown = screenMfaLoginWithPushBinding2.mfaHeader;
        HeaderIconMarkdown.setIcon$default(headerIconMarkdown, R.drawable.illustration_mfa_push_notifications, null, 2, null);
        HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
        HeaderBaseMarkdown.setTitle$default(headerIconMarkdown2, MfS.INSTANCE.m12700smithersCeaDx_A(this.headerTitle, new MfSParam[0]), 0, 2, null);
        HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown2, MfS.INSTANCE.m12700smithersCeaDx_A(this.headerDescription, new MfSParam[0]), 0, null, 6, null);
        HeaderBaseMarkdown.setPaddingRes$default(headerIconMarkdown2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding3 = this.binding;
        if (screenMfaLoginWithPushBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding3 = null;
        }
        NotificationView notificationView = screenMfaLoginWithPushBinding3.mfaNotification;
        NotificationView.setStyle$default(notificationView, NotificationType.Loader.INSTANCE, false, false, 6, null);
        Auth0Authenticator currentAuthenticator = getMVM().getCurrentAuthenticator();
        notificationView.setText(currentAuthenticator != null ? currentAuthenticator.getName() : null);
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding4 = this.binding;
        if (screenMfaLoginWithPushBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding4 = null;
        }
        LinkSimple linkSimple = screenMfaLoginWithPushBinding4.mfaHelp;
        linkSimple.setStyle(LinkStyle.Normal);
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(this.sendNewPush, new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginWithPushNotificationFragment.onCreateView$lambda$9$lambda$8(LoginWithPushNotificationFragment.this, view);
            }
        });
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding5 = this.binding;
        if (screenMfaLoginWithPushBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenMfaLoginWithPushBinding = screenMfaLoginWithPushBinding5;
        }
        LinearLayout root = screenMfaLoginWithPushBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5$lambda$4(final LoginWithPushNotificationFragment loginWithPushNotificationFragment, View view) {
        new MFAMethodsBottomSheet(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginWithPushNotificationFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AbsMFAFragment onCreateView$lambda$5$lambda$4$lambda$3;
                onCreateView$lambda$5$lambda$4$lambda$3 = LoginWithPushNotificationFragment.onCreateView$lambda$5$lambda$4$lambda$3(LoginWithPushNotificationFragment.this);
                return onCreateView$lambda$5$lambda$4$lambda$3;
            }
        }, loginWithPushNotificationFragment.getMVM().getAuthenticators()).show(loginWithPushNotificationFragment.getMVM().getCurrentAuthenticator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbsMFAFragment onCreateView$lambda$5$lambda$4$lambda$3(LoginWithPushNotificationFragment loginWithPushNotificationFragment) {
        return loginWithPushNotificationFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$9$lambda$8(LoginWithPushNotificationFragment loginWithPushNotificationFragment, View view) {
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding = loginWithPushNotificationFragment.binding;
        if (screenMfaLoginWithPushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding = null;
        }
        NotificationView.setStyle$default(screenMfaLoginWithPushBinding.mfaNotification, NotificationType.Loader.INSTANCE, false, false, 6, null);
        loginWithPushNotificationFragment.challenge();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        switch (WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, getMEnrollmentObserver());
                break;
            case 6:
                LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent2 = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                guardianEnrollmentLiveEvent2.observe(viewLifecycleOwner2, getMDeleteEnrollmentObserver());
                break;
        }
        challenge();
        super.onViewCreated(view, savedInstanceState);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPoll() {
        if (isNotAttached.isNotAttached(this)) {
            cancel();
            return;
        }
        Auth0Challenge auth0Challenge = this.challenge;
        if (auth0Challenge != null) {
            AuthorizationViewModel.mfaLogin$default(getMAuthorizationViewModel(), requireActivity(), getMVM().getToken(), null, null, auth0Challenge.getOobCode(), null, false, 44, null).observe(getViewLifecycleOwner(), this.loginObserver);
        }
    }

    private final void onSuccess() {
        cancel();
        if (isNotAttached.isNotAttached(this)) {
            return;
        }
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding = this.binding;
        if (screenMfaLoginWithPushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding = null;
        }
        NotificationView.setStyle$default(screenMfaLoginWithPushBinding.mfaNotification, NotificationType.Success.INSTANCE, false, false, 6, null);
        if (WhenMappings.$EnumSwitchMapping$0[getMVM().getMode().ordinal()] == 7) {
            getParent().setLoading(true);
            getMAuthorizationViewModel().onMfaLoginDelayed(requireActivity()).observe(getViewLifecycleOwner(), this.loginDelayedObserver);
        } else {
            getMVM().onAuthenticationSuccess(getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void onFailure$default(LoginWithPushNotificationFragment loginWithPushNotificationFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        loginWithPushNotificationFragment.onFailure(z);
    }

    private final void onFailure(boolean isPending) {
        if (isPending) {
            return;
        }
        cancel();
        ScreenMfaLoginWithPushBinding screenMfaLoginWithPushBinding = this.binding;
        if (screenMfaLoginWithPushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenMfaLoginWithPushBinding = null;
        }
        NotificationView.setStyle$default(screenMfaLoginWithPushBinding.mfaNotification, NotificationType.Error.INSTANCE, false, false, 6, null);
    }
}
