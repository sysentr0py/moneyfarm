package com.moneyfarm.sections.mfa.fragments.removeDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RemoveDevicePasswordFragment.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0016\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u0016\u0010\u0011\u001a\u00020\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/removeDevice/RemoveDevicePasswordFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPasswordFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "loginTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLoginTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "loginCaption", "getLoginCaption-JxLJQgU", "passwordLabel", "getPasswordLabel-JxLJQgU", "passwordError", "getPasswordError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "onSuccess", "getOnSuccess", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RemoveDevicePasswordFragment extends AbsPasswordFragment {
    public static final int $stable = 8;
    private final String loginTitle = MfSSmithersKey.INSTANCE.m14407getMfaDisconnectDeviceLoginTitleJxLJQgU();
    private final String loginCaption = MfSSmithersKey.INSTANCE.m14404getMfaDisconnectDeviceLoginCaptionJxLJQgU();
    private final String passwordLabel = MfSSmithersKey.INSTANCE.m14406getMfaDisconnectDeviceLoginPasswordFieldJxLJQgU();
    private final String passwordError = MfSSmithersKey.INSTANCE.m14408getMfaDisconnectDeviceLoginWrongPasswordErrorJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14405getMfaDisconnectDeviceLoginConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDevicePasswordFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$2;
            ctaContinueCallback$lambda$2 = RemoveDevicePasswordFragment.ctaContinueCallback$lambda$2(RemoveDevicePasswordFragment.this);
            return ctaContinueCallback$lambda$2;
        }
    };
    private final Function0<Unit> onSuccess = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDevicePasswordFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit onSuccess$lambda$3;
            onSuccess$lambda$3 = RemoveDevicePasswordFragment.onSuccess$lambda$3(RemoveDevicePasswordFragment.this);
            return onSuccess$lambda$3;
        }
    };

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaDisenrollmentAuthenticate;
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
    public static final Unit ctaContinueCallback$lambda$2(final RemoveDevicePasswordFragment removeDevicePasswordFragment) {
        final String obj = removeDevicePasswordFragment.getBinding().mfaPasswordField.getText().toString();
        removeDevicePasswordFragment.getMVM().setOnAuthenticationSuccessCallback(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.removeDevice.RemoveDevicePasswordFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit ctaContinueCallback$lambda$2$lambda$1$lambda$0;
                ctaContinueCallback$lambda$2$lambda$1$lambda$0 = RemoveDevicePasswordFragment.ctaContinueCallback$lambda$2$lambda$1$lambda$0(RemoveDevicePasswordFragment.this, obj);
                return ctaContinueCallback$lambda$2$lambda$1$lambda$0;
            }
        });
        CommonUtils.INSTANCE.closeKeyboard(removeDevicePasswordFragment.getBinding().mfaPasswordField);
        SettingsViewModel.deleteEnrollment$default(removeDevicePasswordFragment.getMSettingsViewModel(), obj, removeDevicePasswordFragment.getMVM().unEnrollmentId(), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$2$lambda$1$lambda$0(RemoveDevicePasswordFragment removeDevicePasswordFragment, String str) {
        removeDevicePasswordFragment.getMSettingsViewModel().deleteEnrollment(str, removeDevicePasswordFragment.getMVM().unEnrollmentId(), false);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsPasswordFragment
    public Function0<Unit> getOnSuccess() {
        return this.onSuccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSuccess$lambda$3(RemoveDevicePasswordFragment removeDevicePasswordFragment) {
        FragmentActivity activity = removeDevicePasswordFragment.getActivity();
        if (activity != null) {
            activity.setResult(-1);
        }
        removeDevicePasswordFragment.getParent().goNext();
        return Unit.INSTANCE;
    }
}
