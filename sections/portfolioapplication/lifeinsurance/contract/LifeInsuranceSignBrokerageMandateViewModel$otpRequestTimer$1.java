package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.os.CountDownTimer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateViewModel;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: LifeInsuranceSignBrokerageMandateViewModel.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"com/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1", "Landroid/os/CountDownTimer;", "isRunning", "", "()Z", "setRunning", "(Z)V", "run", "", "onTick", "millisUntilFinished", "", "onFinish", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1 extends CountDownTimer {
    private boolean isRunning;
    final /* synthetic */ LifeInsuranceSignBrokerageMandateViewModel this$0;

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceSignBrokerageMandateViewModel$otpRequestTimer$1(LifeInsuranceSignBrokerageMandateViewModel lifeInsuranceSignBrokerageMandateViewModel) {
        super(30000L, 30000L);
        this.this$0 = lifeInsuranceSignBrokerageMandateViewModel;
    }

    /* renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    public final void setRunning(boolean z) {
        this.isRunning = z;
    }

    public final synchronized void run() {
        MutableStateFlow mutableStateFlow;
        Object value;
        mutableStateFlow = this.this$0._otpGroupState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState.copy$default((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) value, null, null, false, null, false, 27, null)));
        this.isRunning = true;
        start();
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        MutableStateFlow mutableStateFlow;
        Object value;
        this.isRunning = false;
        mutableStateFlow = this.this$0._otpGroupState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState.copy$default((LifeInsuranceSignBrokerageMandateViewModel.OTPGroupState) value, null, null, !StringsKt.isBlank(r2.getPassword()), null, false, 27, null)));
    }
}
