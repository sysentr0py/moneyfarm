package com.moneyfarm.sections.instrument.trading.instrumentDetail.polling;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.trading.model.InstrumentDetailTradingPollingSideEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InstrumentDetailTradingPollingViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/polling/InstrumentDetailTradingPollingFragmentArgs;", "_sideEffectFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentDetailTradingPollingSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "startPolling", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingPollingViewModel extends ViewModel {
    private static final long POLLING_DELAY = 1000;
    private static final long POLLING_TIMEOUT = 10000;
    private final MutableStateFlow<InstrumentDetailTradingPollingSideEffect> _sideEffectFlow;
    private final InstrumentDetailTradingPollingFragmentArgs args;
    private final StateFlow<InstrumentDetailTradingPollingSideEffect> sideEffectFlow;
    private final TradingRepository tradingRepository;
    public static final int $stable = 8;

    public InstrumentDetailTradingPollingViewModel(SavedStateHandle savedStateHandle, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.tradingRepository = tradingRepository;
        InstrumentDetailTradingPollingFragmentArgs fromSavedStateHandle = InstrumentDetailTradingPollingFragmentArgs.fromSavedStateHandle(savedStateHandle);
        Intrinsics.checkNotNullExpressionValue(fromSavedStateHandle, "fromSavedStateHandle(...)");
        this.args = fromSavedStateHandle;
        MutableStateFlow<InstrumentDetailTradingPollingSideEffect> MutableStateFlow = StateFlowKt.MutableStateFlow(InstrumentDetailTradingPollingSideEffect.Idle.INSTANCE);
        this._sideEffectFlow = MutableStateFlow;
        this.sideEffectFlow = MutableStateFlow;
    }

    public final InstrumentDetailTradingPollingFragmentArgs getArgs() {
        return this.args;
    }

    public final StateFlow<InstrumentDetailTradingPollingSideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    public final void startPolling() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InstrumentDetailTradingPollingViewModel$startPolling$1(this, null), 3, null);
    }
}
