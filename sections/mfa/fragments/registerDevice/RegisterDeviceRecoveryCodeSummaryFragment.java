package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDeviceRecoveryCodeSummaryFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u0016\u0010\u0011\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRecoveryCodeSummaryFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsRecoveryCodeSummaryFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "recoveryCodeTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getRecoveryCodeTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "recoveryCodeCaption", "getRecoveryCodeCaption-JxLJQgU", "recoveryCodeCopiedLabel", "getRecoveryCodeCopiedLabel-JxLJQgU", "recoveryCodeCheckboxLabel", "getRecoveryCodeCheckboxLabel-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "recoveryCode", "", "getRecoveryCode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceRecoveryCodeSummaryFragment extends AbsRecoveryCodeSummaryFragment {
    public static final int $stable = 8;
    private final String recoveryCodeTitle = MfSSmithersKey.INSTANCE.m14382getMfaConnectDeviceRecoveryCodeTitleJxLJQgU();
    private final String recoveryCodeCaption = MfSSmithersKey.INSTANCE.m14378getMfaConnectDeviceRecoveryCodeCaptionJxLJQgU();
    private final String recoveryCodeCopiedLabel = MfSSmithersKey.INSTANCE.m14381getMfaConnectDeviceRecoveryCodeCopiedJxLJQgU();
    private final String recoveryCodeCheckboxLabel = MfSSmithersKey.INSTANCE.m14379getMfaConnectDeviceRecoveryCodeCheckboxJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14380getMfaConnectDeviceRecoveryCodeConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceRecoveryCodeSummaryFragment.ctaContinueCallback$lambda$0(RegisterDeviceRecoveryCodeSummaryFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final Function0<String> recoveryCode = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String recoveryCode$lambda$1;
            recoveryCode$lambda$1 = RegisterDeviceRecoveryCodeSummaryFragment.recoveryCode$lambda$1(RegisterDeviceRecoveryCodeSummaryFragment.this);
            return recoveryCode$lambda$1;
        }
    };

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentRecoveryCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    /* renamed from: getRecoveryCodeTitle-JxLJQgU, reason: from getter */
    public String getRecoveryCodeTitle() {
        return this.recoveryCodeTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    /* renamed from: getRecoveryCodeCaption-JxLJQgU, reason: from getter */
    public String getRecoveryCodeCaption() {
        return this.recoveryCodeCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    /* renamed from: getRecoveryCodeCopiedLabel-JxLJQgU, reason: from getter */
    public String getRecoveryCodeCopiedLabel() {
        return this.recoveryCodeCopiedLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    /* renamed from: getRecoveryCodeCheckboxLabel-JxLJQgU, reason: from getter */
    public String getRecoveryCodeCheckboxLabel() {
        return this.recoveryCodeCheckboxLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceRecoveryCodeSummaryFragment registerDeviceRecoveryCodeSummaryFragment) {
        SettingsViewModel mSettingsViewModel = registerDeviceRecoveryCodeSummaryFragment.getMSettingsViewModel();
        Context requireContext = registerDeviceRecoveryCodeSummaryFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mSettingsViewModel.continueDeviceEnrolling(requireContext);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recoveryCode$lambda$1(RegisterDeviceRecoveryCodeSummaryFragment registerDeviceRecoveryCodeSummaryFragment) {
        String mRecoveryCode = registerDeviceRecoveryCodeSummaryFragment.getMSettingsViewModel().getMRecoveryCode();
        return mRecoveryCode == null ? "" : mRecoveryCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    public Function0<String> getRecoveryCode() {
        return this.recoveryCode;
    }
}
