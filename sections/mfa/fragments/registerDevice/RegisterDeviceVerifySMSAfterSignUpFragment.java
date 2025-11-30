package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: RegisterDeviceVerifySMSAfterSignUpFragment.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0011\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0016\u0010\u0015\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0016\u0010\u0017\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0016\u0010\u0019\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceVerifySMSAfterSignUpFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceVerifySMSFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "headerTitle", "getHeaderTitle-JxLJQgU", "headerDescription", "getHeaderDescription-JxLJQgU", "helpMarkdown", "getHelpMarkdown-JxLJQgU", "fieldLabel", "getFieldLabel-JxLJQgU", "fieldHint", "getFieldHint-JxLJQgU", "fieldError", "getFieldError-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "sendNewCode", "getSendNewCode-JxLJQgU", "newCodeSent", "getNewCodeSent-JxLJQgU", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceVerifySMSAfterSignUpFragment extends RegisterDeviceVerifySMSFragment {
    public static final int $stable = 8;
    private final String infoBarLabel = MfSSmithersKey.INSTANCE.m14469getOnboardingMfaStepPhoneOtpInfobarTextJxLJQgU();
    private final String headerTitle = MfSSmithersKey.INSTANCE.m14473getOnboardingMfaStepPhoneOtpTitleJxLJQgU();
    private final String headerDescription = MfSSmithersKey.INSTANCE.m14465getOnboardingMfaStepPhoneOtpDescriptionJxLJQgU();
    private final String helpMarkdown = MfSSmithersKey.INSTANCE.m14471getOnboardingMfaStepPhoneOtpNotreceivedJxLJQgU();
    private final String fieldLabel = MfSSmithersKey.INSTANCE.m14468getOnboardingMfaStepPhoneOtpFieldLabelJxLJQgU();
    private final String fieldHint = MfSSmithersKey.INSTANCE.m14467getOnboardingMfaStepPhoneOtpFieldHintJxLJQgU();
    private final String fieldError = MfSSmithersKey.INSTANCE.m14466getOnboardingMfaStepPhoneOtpFieldErrorInvalidCodeJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14464getOnboardingMfaStepPhoneOtpActionPrimaryJxLJQgU();
    private final String sendNewCode = MfSSmithersKey.INSTANCE.m14472getOnboardingMfaStepPhoneOtpResendJxLJQgU();
    private final String newCodeSent = MfSSmithersKey.INSTANCE.m14470getOnboardingMfaStepPhoneOtpNewcodesentJxLJQgU();

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getInfoBarLabel-2ABpdfo, reason: from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderTitle-JxLJQgU, reason: from getter */
    public String getHeaderTitle() {
        return this.headerTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHeaderDescription-JxLJQgU, reason: from getter */
    public String getHeaderDescription() {
        return this.headerDescription;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getHelpMarkdown-JxLJQgU, reason: from getter */
    public String getHelpMarkdown() {
        return this.helpMarkdown;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldLabel-JxLJQgU, reason: from getter */
    public String getFieldLabel() {
        return this.fieldLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldHint-JxLJQgU, reason: from getter */
    public String getFieldHint() {
        return this.fieldHint;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getFieldError-JxLJQgU, reason: from getter */
    public String getFieldError() {
        return this.fieldError;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getSendNewCode-JxLJQgU, reason: from getter */
    public String getSendNewCode() {
        return this.sendNewCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment
    /* renamed from: getNewCodeSent-JxLJQgU, reason: from getter */
    public String getNewCodeSent() {
        return this.newCodeSent;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ButtonSimple mfaLoginWithOtherMethod = getBinding().mfaLoginWithOtherMethod;
        Intrinsics.checkNotNullExpressionValue(mfaLoginWithOtherMethod, "mfaLoginWithOtherMethod");
        mfaLoginWithOtherMethod.setVisibility(8);
        HeaderSimpleMarkdown headerSimpleMarkdown = getBinding().mfaHeader;
        MfS.Companion companion = MfS.INSTANCE;
        String headerDescription = getHeaderDescription();
        MfSParam[] mfSParamArr = new MfSParam[1];
        MfSParam.Key.PhoneNumber phoneNumber = MfSParam.Key.PhoneNumber.INSTANCE;
        String phoneNumber2 = getMVM().getPhoneNumber();
        mfSParamArr[0] = new MfSParam(phoneNumber, phoneNumber2 != null ? StringsKt.replace$default(phoneNumber2, StringUtils.SPACE, "", false, 4, (Object) null) : null);
        HeaderBaseMarkdown.setMarkdown$default(headerSimpleMarkdown, companion.m12700smithersCeaDx_A(headerDescription, mfSParamArr), 0, null, 6, null);
    }
}
