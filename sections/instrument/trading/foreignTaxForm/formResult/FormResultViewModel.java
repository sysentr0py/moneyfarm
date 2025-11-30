package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: FormResultViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadData", "", OnfidoLauncher.KEY_RESULT, "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FormResultViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<FormResultState> _state = StateFlowKt.MutableStateFlow(FormResultState.Loading.INSTANCE);

    public final StateFlow<FormResultState> getState() {
        return this._state;
    }

    public final void loadData(boolean result) {
        FormResultState value;
        FormResultState.Failed failed;
        MutableStateFlow<FormResultState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            if (result) {
                failed = FormResultState.Success.INSTANCE;
            } else {
                failed = FormResultState.Failed.INSTANCE;
            }
        } while (!mutableStateFlow.compareAndSet(value, failed));
    }
}
