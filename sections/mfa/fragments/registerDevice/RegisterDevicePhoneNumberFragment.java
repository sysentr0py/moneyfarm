package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.auth0.android.guardian.sdk.Enrollment;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDevicePhoneNumberFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001b\u0010\tR\u0016\u0010\u001c\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001d\u0010\tR\u0016\u0010\u001e\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001f\u0010\tR\u0016\u0010 \u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b!\u0010\tR\u0014\u0010\"\u001a\u00020#X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPhoneNumberFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "headerTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getHeaderTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaSecondaryCallback", "getCtaSecondaryCallback", "skipAlertTitle", "getSkipAlertTitle-JxLJQgU", "skipAlertDescription", "getSkipAlertDescription-JxLJQgU", "skipAlertCtaConfirm", "getSkipAlertCtaConfirm-JxLJQgU", "skipAlertCtaCancel", "getSkipAlertCtaCancel-JxLJQgU", "skipAlertEnabled", "", "getSkipAlertEnabled", "()Z", "mGuardianEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "mRecoveryStepObserver", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDevicePhoneNumberFragment extends AbsPhoneNumberFragment {
    public static final int $stable = 8;
    private final boolean skipAlertEnabled;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14367getMfaConnectDevicePhoneNumberTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14359getMfaConnectDevicePhoneNumberCaptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14361getMfaConnectDevicePhoneNumberInfoJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14360getMfaConnectDevicePhoneNumberConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDevicePhoneNumberFragment.ctaContinueCallback$lambda$0(RegisterDevicePhoneNumberFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14362getMfaConnectDevicePhoneNumberSkipJxLJQgU();
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$1;
            ctaSecondaryCallback$lambda$1 = RegisterDevicePhoneNumberFragment.ctaSecondaryCallback$lambda$1(RegisterDevicePhoneNumberFragment.this);
            return ctaSecondaryCallback$lambda$1;
        }
    };
    private final String skipAlertTitle = MfSSmithersKey.INSTANCE.m14366getMfaConnectDevicePhoneNumberSkipAlertTitleJxLJQgU();
    private final String skipAlertDescription = MfSSmithersKey.INSTANCE.m14364getMfaConnectDevicePhoneNumberSkipAlertCaptionJxLJQgU();
    private final String skipAlertCtaConfirm = MfSSmithersKey.INSTANCE.m14365getMfaConnectDevicePhoneNumberSkipAlertConfirmJxLJQgU();
    private final String skipAlertCtaCancel = MfSSmithersKey.INSTANCE.m14363getMfaConnectDevicePhoneNumberSkipAlertCancelJxLJQgU();
    private final Observer<LiveDataResult<Enrollment>> mGuardianEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDevicePhoneNumberFragment.mGuardianEnrollmentObserver$lambda$2(RegisterDevicePhoneNumberFragment.this, (LiveDataResult) obj);
        }
    };
    private final Observer<String> mRecoveryStepObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment$$ExternalSyntheticLambda3
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            RegisterDevicePhoneNumberFragment.mRecoveryStepObserver$lambda$3(RegisterDevicePhoneNumberFragment.this, (String) obj);
        }
    };

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentPhoneNumber;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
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
    public static final Unit ctaContinueCallback$lambda$0(RegisterDevicePhoneNumberFragment registerDevicePhoneNumberFragment) {
        registerDevicePhoneNumberFragment.getParent().goNext();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$1(RegisterDevicePhoneNumberFragment registerDevicePhoneNumberFragment) {
        CommonUtils.INSTANCE.closeKeyboard(registerDevicePhoneNumberFragment.getBinding().mfaPhoneNumberContainer);
        SettingsViewModel mSettingsViewModel = registerDevicePhoneNumberFragment.getMSettingsViewModel();
        Context requireContext = registerDevicePhoneNumberFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        String password = registerDevicePhoneNumberFragment.getMVM().getPassword();
        if (password == null) {
            password = "";
        }
        mSettingsViewModel.enrollDevice(requireContext, password);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getSkipAlertTitle-JxLJQgU, reason: from getter */
    public String getSkipAlertTitle() {
        return this.skipAlertTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getSkipAlertDescription-JxLJQgU, reason: from getter */
    public String getSkipAlertDescription() {
        return this.skipAlertDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getSkipAlertCtaConfirm-JxLJQgU, reason: from getter */
    public String getSkipAlertCtaConfirm() {
        return this.skipAlertCtaConfirm;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getSkipAlertCtaCancel-JxLJQgU, reason: from getter */
    public String getSkipAlertCtaCancel() {
        return this.skipAlertCtaCancel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    public boolean getSkipAlertEnabled() {
        return this.skipAlertEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mGuardianEnrollmentObserver$lambda$2(RegisterDevicePhoneNumberFragment registerDevicePhoneNumberFragment, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Loading) {
            registerDevicePhoneNumberFragment.getParent().setLoading(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            registerDevicePhoneNumberFragment.getParent().setLoading(false);
            registerDevicePhoneNumberFragment.getParent().goTo(registerDevicePhoneNumberFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceConfirm));
        } else {
            if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            registerDevicePhoneNumberFragment.getParent().setLoading(false);
            MfAlertUtils.INSTANCE.showError(registerDevicePhoneNumberFragment.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mRecoveryStepObserver$lambda$3(RegisterDevicePhoneNumberFragment registerDevicePhoneNumberFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        registerDevicePhoneNumberFragment.getParent().setLoading(false);
        registerDevicePhoneNumberFragment.getParent().goTo(registerDevicePhoneNumberFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummary));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, this.mGuardianEnrollmentObserver);
        LiveEvent<String> recoveryLiveEvent = getMSettingsViewModel().getRecoveryLiveEvent();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        recoveryLiveEvent.observe(viewLifecycleOwner2, this.mRecoveryStepObserver);
        super.onViewCreated(view, savedInstanceState);
    }
}
