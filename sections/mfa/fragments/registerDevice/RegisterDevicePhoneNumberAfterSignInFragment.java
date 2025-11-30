package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDevicePhoneNumberAfterSignInFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDevicePhoneNumberAfterSignUpFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "headerTitle", "getHeaderTitle-JxLJQgU", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "skipAlertEnabled", "", "getSkipAlertEnabled", "()Z", "ctaSecondaryCallback", "Lkotlin/Function0;", "", "getCtaSecondaryCallback", "()Lkotlin/jvm/functions/Function0;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDevicePhoneNumberAfterSignInFragment extends RegisterDevicePhoneNumberAfterSignUpFragment {
    public static final int $stable = 8;
    private final String infoBarLabel;
    private final boolean skipAlertEnabled;
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14367getMfaConnectDevicePhoneNumberTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14359getMfaConnectDevicePhoneNumberCaptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14361getMfaConnectDevicePhoneNumberInfoJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14360getMfaConnectDevicePhoneNumberConfirmJxLJQgU();
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14362getMfaConnectDevicePhoneNumberSkipJxLJQgU();
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignInFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$0;
            ctaSecondaryCallback$lambda$0 = RegisterDevicePhoneNumberAfterSignInFragment.ctaSecondaryCallback$lambda$0(RegisterDevicePhoneNumberAfterSignInFragment.this);
            return ctaSecondaryCallback$lambda$0;
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getInfoBarLabel-2ABpdfo, reason: from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPhoneNumberFragment
    public boolean getSkipAlertEnabled() {
        return this.skipAlertEnabled;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$0(RegisterDevicePhoneNumberAfterSignInFragment registerDevicePhoneNumberAfterSignInFragment) {
        registerDevicePhoneNumberAfterSignInFragment.getParent().goTo(registerDevicePhoneNumberAfterSignInFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDeviceRecoveryCodeSummaryAfterSignIn));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDevicePhoneNumberFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ButtonSimple mfaPhoneNumberSkip = getBinding().mfaPhoneNumberSkip;
        Intrinsics.checkNotNullExpressionValue(mfaPhoneNumberSkip, "mfaPhoneNumberSkip");
        mfaPhoneNumberSkip.setVisibility(!getMVM().getSkippedPinSetup() && !getMVM().getSkippedPushSetup() ? 0 : 8);
    }
}
