package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InstrumentTradingOrderTypePickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingOrderTypePickerSheetViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<InstrumentTradingOrderTypePickerSheetState> _uiStateFlow;
    private final StateFlow<InstrumentTradingOrderTypePickerSheetState> uiStateFlow;

    public InstrumentTradingOrderTypePickerSheetViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        InstrumentTradingOrderTypePickerSheetFragmentArgs fromSavedStateHandle = InstrumentTradingOrderTypePickerSheetFragmentArgs.fromSavedStateHandle(savedStateHandle);
        InstrumentTradingFlowTypeUI flowType = fromSavedStateHandle.getFlowType();
        Intrinsics.checkNotNullExpressionValue(flowType, "getFlowType(...)");
        MutableStateFlow<InstrumentTradingOrderTypePickerSheetState> MutableStateFlow = StateFlowKt.MutableStateFlow(new InstrumentTradingOrderTypePickerSheetState(flowType, fromSavedStateHandle.getConfig().getSelectedType(), fromSavedStateHandle.getConfig().getSupportedTypes()));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = MutableStateFlow;
    }

    public final StateFlow<InstrumentTradingOrderTypePickerSheetState> getUiStateFlow() {
        return this.uiStateFlow;
    }
}
