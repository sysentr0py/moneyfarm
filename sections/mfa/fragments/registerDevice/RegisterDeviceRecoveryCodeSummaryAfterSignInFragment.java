package com.moneyfarm.sections.mfa.fragments.registerDevice;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: RegisterDeviceRecoveryCodeSummaryAfterSignInFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRecoveryCodeSummaryAfterSignInFragment;", "Lcom/moneyfarm/sections/mfa/fragments/registerDevice/RegisterDeviceRecoveryCodeSummaryFragment;", "<init>", "()V", "ctaContinueLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getCtaContinueLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RegisterDeviceRecoveryCodeSummaryAfterSignInFragment extends RegisterDeviceRecoveryCodeSummaryFragment {
    public static final int $stable = 8;
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryAfterSignInFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = RegisterDeviceRecoveryCodeSummaryAfterSignInFragment.ctaContinueCallback$lambda$0(RegisterDeviceRecoveryCodeSummaryAfterSignInFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    /* renamed from: getCtaContinueLabel-JxLJQgU, reason: from getter */
    public String getCtaContinueLabel() {
        return this.ctaContinueLabel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ctaContinueCallback$lambda$0(RegisterDeviceRecoveryCodeSummaryAfterSignInFragment registerDeviceRecoveryCodeSummaryAfterSignInFragment) {
        registerDeviceRecoveryCodeSummaryAfterSignInFragment.getParent().goNext();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.registerDevice.RegisterDeviceRecoveryCodeSummaryFragment, com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }
}
