package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RegisterDevicePhoneNumberSmsOnlyFragment.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberSmsOnlyFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberFragment;", "<init>", "()V", "ctaSecondaryLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getCtaSecondaryLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "ctaSecondaryCallback", "Lkotlin/Function0;", "", "getCtaSecondaryCallback", "()Lkotlin/jvm/functions/Function0;", "skipAlertEnabled", "", "getSkipAlertEnabled", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDevicePhoneNumberSmsOnlyFragment extends RegisterDevicePhoneNumberFragment {
    public static final int $stable = 8;
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m16962getSettingsMfaFactorSmsPhoneNumberCtaCancelJxLJQgU();
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberSmsOnlyFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$0;
            ctaSecondaryCallback$lambda$0 = RegisterDevicePhoneNumberSmsOnlyFragment.ctaSecondaryCallback$lambda$0(RegisterDevicePhoneNumberSmsOnlyFragment.this);
            return ctaSecondaryCallback$lambda$0;
        }
    };
    private final boolean skipAlertEnabled = true;

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$0(RegisterDevicePhoneNumberSmsOnlyFragment registerDevicePhoneNumberSmsOnlyFragment) {
        CommonUtils.INSTANCE.closeKeyboard(registerDevicePhoneNumberSmsOnlyFragment.getBinding().mfaPhoneNumberContainer);
        FragmentActivity activity = registerDevicePhoneNumberSmsOnlyFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    public boolean getSkipAlertEnabled() {
        return this.skipAlertEnabled;
    }
}
