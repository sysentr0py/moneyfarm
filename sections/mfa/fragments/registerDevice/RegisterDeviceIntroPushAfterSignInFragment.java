package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RegisterDeviceIntroPushAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0016\u0010\u0011\u001a\u00020\tX\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceIntroPushAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceIntroFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "infoCaption", "getInfoCaption-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaSecondaryLabel", "getCtaSecondaryLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "ctaSecondaryCallback", "getCtaSecondaryCallback", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceIntroPushAfterSignInFragment extends RegisterDeviceIntroFragment {
    public static final int $stable = 8;
    private final int infoImage = R.drawable.illustration_mfa_pin;
    private final String infoTitle = MfSSmithersKey.INSTANCE.m14377getMfaConnectDevicePushIntroTitleJxLJQgU();
    private final String infoCaption = MfSSmithersKey.INSTANCE.m14374getMfaConnectDevicePushIntroCaptionJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14375getMfaConnectDevicePushIntroConfirmJxLJQgU();
    private final String ctaSecondaryLabel = MfSSmithersKey.INSTANCE.m14376getMfaConnectDevicePushIntroSkipJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroPushAfterSignInFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceIntroPushAfterSignInFragment.ctaContinueCallback$lambda$0(RegisterDeviceIntroPushAfterSignInFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final Function0<Unit> ctaSecondaryCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroPushAfterSignInFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaSecondaryCallback$lambda$1;
            ctaSecondaryCallback$lambda$1 = RegisterDeviceIntroPushAfterSignInFragment.ctaSecondaryCallback$lambda$1(RegisterDeviceIntroPushAfterSignInFragment.this);
            return ctaSecondaryCallback$lambda$1;
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    public int getInfoImage() {
        return this.infoImage;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoTitle-JxLJQgU, reason: from getter */
    public String getInfoTitle() {
        return this.infoTitle;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.abs.AbsInfoFragment
    /* renamed from: getInfoCaption-JxLJQgU, reason: from getter */
    public String getInfoCaption() {
        return this.infoCaption;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaSecondaryLabel-JxLJQgU, reason: from getter */
    public String getCtaSecondaryLabel() {
        return this.ctaSecondaryLabel;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceIntroPushAfterSignInFragment registerDeviceIntroPushAfterSignInFragment) {
        registerDeviceIntroPushAfterSignInFragment.getParent().goNext();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaSecondaryCallback() {
        return this.ctaSecondaryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaSecondaryCallback$lambda$1(RegisterDeviceIntroPushAfterSignInFragment registerDeviceIntroPushAfterSignInFragment) {
        registerDeviceIntroPushAfterSignInFragment.getMVM().setSkippedPushSetup(true);
        registerDeviceIntroPushAfterSignInFragment.getParent().goTo(registerDeviceIntroPushAfterSignInFragment.getParent().getPages().indexOf(AbsMFAFragment.Page.RegisterDevicePhoneNumberAfterSignIn));
        return Unit.INSTANCE;
    }
}
