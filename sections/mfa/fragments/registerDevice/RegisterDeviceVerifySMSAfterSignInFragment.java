package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDeviceVerifySMSAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceVerifySMSAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceVerifySMSAfterSignUpFragment;", "<init>", "()V", "infoBarLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoBarLabel-2ABpdfo", "()Ljava/lang/String;", "Ljava/lang/String;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceVerifySMSAfterSignInFragment extends RegisterDeviceVerifySMSAfterSignUpFragment {
    public static final int $stable = 8;
    private final String infoBarLabel;

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment
    /* renamed from: getInfoBarLabel-2ABpdfo, reason: from getter */
    public String getInfoBarLabel() {
        return this.infoBarLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceVerifySMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithSMSFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsLoginWithMFAFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ButtonSimple mfaLoginWithOtherMethod = getBinding().mfaLoginWithOtherMethod;
        Intrinsics.checkNotNullExpressionValue(mfaLoginWithOtherMethod, "mfaLoginWithOtherMethod");
        mfaLoginWithOtherMethod.setVisibility(0);
    }
}
