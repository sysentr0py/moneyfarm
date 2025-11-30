package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOPolicy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TOPolicyViewModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicyViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOPolicy$UserIntent;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onIntent", "", "intent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOPolicyViewModel extends MviViewModel<TOPolicy.State, TransferOnlyRoute, TOPolicy.UserIntent> {
    public static final int $stable = 8;
    private final Channel<TransferOnlyRoute> _navigationEvent;
    private final MutableStateFlow<TOPolicy.State> _state;
    private final Flow<TransferOnlyRoute> navigationEvent;
    private final SavedStateHandle savedStateHandle;
    private final StateFlow<TOPolicy.State> state;

    public TOPolicyViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        Channel<TransferOnlyRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<TOPolicy.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new TOPolicy.State(null, false, 3, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<TransferOnlyRoute> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<TOPolicy.State> getState() {
        return this.state;
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(TOPolicy.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof TOPolicy.UserIntent.PolicyUpdated) {
            MutableStateFlow<TOPolicy.State> mutableStateFlow = this._state;
            TOPolicy.UserIntent.PolicyUpdated policyUpdated = (TOPolicy.UserIntent.PolicyUpdated) intent;
            mutableStateFlow.setValue(mutableStateFlow.getValue().copy(policyUpdated.getPolicyNumber(), policyUpdated.getPolicyNumber().length() > 0));
        } else {
            if (!(intent instanceof TOPolicy.UserIntent.Submit)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this._state.getValue().isContinueButtonEnabled()) {
                String str = (String) this.savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_ID);
                if (str == null) {
                    str = "";
                }
                String str2 = (String) this.savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_NAME);
                this._navigationEvent.mo9388trySendJP2dKIU(new TransferOnlyRoute.Value(str, str2 != null ? str2 : "", this._state.getValue().getPolicyNumber()));
            }
        }
    }
}
