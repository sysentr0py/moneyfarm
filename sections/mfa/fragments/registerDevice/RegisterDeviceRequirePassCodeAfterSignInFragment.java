package com.moneyfarm.sections.mfa.fragments.registerDevice;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegisterDeviceRequirePassCodeAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRequirePassCodeAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRequirePassCodeAfterSignUpFragment;", "<init>", "()V", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceRequirePassCodeAfterSignInFragment extends RegisterDeviceRequirePassCodeAfterSignUpFragment {
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignUpFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().mfaPromptCTASkip.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRequirePassCodeAfterSignInFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegisterDeviceRequirePassCodeAfterSignInFragment.onViewCreated$lambda$1(RegisterDeviceRequirePassCodeAfterSignInFragment.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(RegisterDeviceRequirePassCodeAfterSignInFragment registerDeviceRequirePassCodeAfterSignInFragment, View view) {
        registerDeviceRequirePassCodeAfterSignInFragment.getMPinPromptViewModel().onPinCreationSkipped();
        registerDeviceRequirePassCodeAfterSignInFragment.getMVM().setSkippedPinSetup(true);
        AbsPagerWrapperFragment parent = registerDeviceRequirePassCodeAfterSignInFragment.getParent();
        parent.goTo(parent.getPages().indexOf(AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignIn));
    }
}
