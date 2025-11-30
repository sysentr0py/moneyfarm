package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.domain.interactor.trading.RecurringOrderFirstExecutionDateUseCase;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleScreenState;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: InstrumentTradingRecurringScheduleViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleViewModel;", "Landroidx/lifecycle/ViewModel;", "recurringOrderFirstExecutionDateUseCase", "Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;", "<init>", "(Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;)V", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "setSelectedDate", "", StringLookupFactory.KEY_DATE, "Ljava/time/Instant;", "buildScreenState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingRecurringScheduleViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<InstrumentTradingRecurringScheduleScreenState> _uiStateFlow;
    private final RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase;
    private final StateFlow<InstrumentTradingRecurringScheduleScreenState> uiStateFlow;

    public InstrumentTradingRecurringScheduleViewModel(RecurringOrderFirstExecutionDateUseCase recurringOrderFirstExecutionDateUseCase) {
        Intrinsics.checkNotNullParameter(recurringOrderFirstExecutionDateUseCase, "recurringOrderFirstExecutionDateUseCase");
        this.recurringOrderFirstExecutionDateUseCase = recurringOrderFirstExecutionDateUseCase;
        MutableStateFlow<InstrumentTradingRecurringScheduleScreenState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildScreenState());
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
    }

    public final StateFlow<InstrumentTradingRecurringScheduleScreenState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final void setSelectedDate(Instant date) {
        InstrumentTradingRecurringScheduleScreenState value;
        Intrinsics.checkNotNullParameter(date, "date");
        MutableStateFlow<InstrumentTradingRecurringScheduleScreenState> mutableStateFlow = this._uiStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, InstrumentTradingRecurringScheduleScreenState.copy$default(value, null, date, 1, null)));
    }

    private final InstrumentTradingRecurringScheduleScreenState buildScreenState() {
        Instant invoke = this.recurringOrderFirstExecutionDateUseCase.invoke(1);
        return new InstrumentTradingRecurringScheduleScreenState(CollectionsKt.listOf((Object[]) new InstrumentTradingRecurringScheduleScreenState.DateOption[]{new InstrumentTradingRecurringScheduleScreenState.DateOption(MfSSmithersKey.INSTANCE.m15504x9ae5c70a(), MfSSmithersKey.INSTANCE.m15503x855ce32(), invoke, null), new InstrumentTradingRecurringScheduleScreenState.DateOption(MfSSmithersKey.INSTANCE.m15506x10590610(), MfSSmithersKey.INSTANCE.m15505xd6a8e96c(), this.recurringOrderFirstExecutionDateUseCase.invoke(16), null)}), invoke);
    }
}
