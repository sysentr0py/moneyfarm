package com.moneyfarm.sections.mfa.fragments.login;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: LoginRecoveryCodeSummaryFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0016\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0016\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/login/LoginRecoveryCodeSummaryFragment;", "Lcom/moneyfarm/sections/mfa/fragments/abs/AbsRecoveryCodeSummaryFragment;", "<init>", "()V", "recoveryCodeTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getRecoveryCodeTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "recoveryCodeCaption", "getRecoveryCodeCaption-JxLJQgU", "recoveryCodeCopiedLabel", "getRecoveryCodeCopiedLabel-JxLJQgU", "recoveryCodeCheckboxLabel", "getRecoveryCodeCheckboxLabel-JxLJQgU", "ctaContinueLabel", "getCtaContinueLabel-JxLJQgU", "ctaContinueCallback", "Lkotlin/Function0;", "", "getCtaContinueCallback", "()Lkotlin/jvm/functions/Function0;", "recoveryCode", "", "getRecoveryCode", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LoginRecoveryCodeSummaryFragment extends AbsRecoveryCodeSummaryFragment {
    public static final int $stable = 8;
    private final String recoveryCodeTitle = MfSSmithersKey.INSTANCE.m14326getLoginMfaRecoveryCodeSummaryTitleJxLJQgU();
    private final String recoveryCodeCaption = MfSSmithersKey.INSTANCE.m14322getLoginMfaRecoveryCodeSummaryCaptionJxLJQgU();
    private final String recoveryCodeCopiedLabel = MfSSmithersKey.INSTANCE.m14325getLoginMfaRecoveryCodeSummaryCopiedJxLJQgU();
    private final String recoveryCodeCheckboxLabel = MfSSmithersKey.INSTANCE.m14323getLoginMfaRecoveryCodeSummaryCheckboxJxLJQgU();
    private final String ctaContinueLabel = MfSSmithersKey.INSTANCE.m14324getLoginMfaRecoveryCodeSummaryConfirmJxLJQgU();
    private final Function0<Unit> ctaContinueCallback = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginRecoveryCodeSummaryFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit ctaContinueCallback$lambda$0;
            ctaContinueCallback$lambda$0 = LoginRecoveryCodeSummaryFragment.ctaContinueCallback$lambda$0(LoginRecoveryCodeSummaryFragment.this);
            return ctaContinueCallback$lambda$0;
        }
    };
    private final Function0<String> recoveryCode = new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.login.LoginRecoveryCodeSummaryFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String recoveryCode$lambda$1;
            recoveryCode$lambda$1 = LoginRecoveryCodeSummaryFragment.recoveryCode$lambda$1(LoginRecoveryCodeSummaryFragment.this);
            return recoveryCode$lambda$1;
        }
    };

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
    public static final Unit ctaContinueCallback$lambda$0(LoginRecoveryCodeSummaryFragment loginRecoveryCodeSummaryFragment) {
        loginRecoveryCodeSummaryFragment.getMVM().onAuthenticationSuccess(loginRecoveryCodeSummaryFragment.getActivity());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    public Function0<Unit> getCtaContinueCallback() {
        return this.ctaContinueCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recoveryCode$lambda$1(LoginRecoveryCodeSummaryFragment loginRecoveryCodeSummaryFragment) {
        String recoveryCode = loginRecoveryCodeSummaryFragment.getMVM().getRecoveryCode();
        return recoveryCode == null ? "" : recoveryCode;
    }

    @Override // com.moneyfarm.sections.mfa.fragments.abs.AbsRecoveryCodeSummaryFragment
    public Function0<String> getRecoveryCode() {
        return this.recoveryCode;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.LoginRecoveryCodeSummary;
    }
}
