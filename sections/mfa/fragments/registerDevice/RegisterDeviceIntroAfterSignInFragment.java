package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RegisterDeviceIntroAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceIntroAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceIntroFragment;", "<init>", "()V", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public class RegisterDeviceIntroAfterSignInFragment extends RegisterDeviceIntroFragment {
    public static final int $stable = 8;
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroAfterSignInFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceIntroAfterSignInFragment.ctaContinueCallback$lambda$0(RegisterDeviceIntroAfterSignInFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceIntroFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceIntroAfterSignInFragment registerDeviceIntroAfterSignInFragment) {
        registerDeviceIntroAfterSignInFragment.getParent().goNext();
        return Unit.INSTANCE;
    }
}
