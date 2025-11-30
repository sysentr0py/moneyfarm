package com.moneyfarm.sections.wizard.components;

import android.os.CountDownTimer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InputSecureField;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* compiled from: OTPComponent.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"com/moneyfarm/sections/wizard/components/OTPComponent$setupComponent$btnRequestOtpTimer$1", "Landroid/os/CountDownTimer;", "isRunning", "", "()Z", "setRunning", "(Z)V", "run", "", "onTick", "millisUntilFinished", "", "onFinish", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OTPComponent$setupComponent$btnRequestOtpTimer$1 extends CountDownTimer {
    private boolean isRunning;
    final /* synthetic */ OTPComponent this$0;

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPComponent$setupComponent$btnRequestOtpTimer$1(OTPComponent oTPComponent) {
        super(30000L, 30000L);
        this.this$0 = oTPComponent;
    }

    /* renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    public final void setRunning(boolean z) {
        this.isRunning = z;
    }

    public final synchronized void run() {
        ButtonSimple buttonSimple;
        buttonSimple = this.this$0.mPasswordButton;
        buttonSimple.setEnabled(false);
        this.isRunning = true;
        start();
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ButtonSimple buttonSimple;
        ButtonSimple buttonSimple2;
        InputSecureField inputSecureField;
        this.isRunning = false;
        buttonSimple = this.this$0.mPasswordButton;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17715getWizardComponentOtpResendCodeJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple2 = this.this$0.mPasswordButton;
        inputSecureField = this.this$0.mPasswordInput;
        buttonSimple2.setEnabled(!StringsKt.isBlank(inputSecureField.getText()));
    }
}
