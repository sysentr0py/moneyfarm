package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingOrderTypePickerSheetState.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetState;", "", "flowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "selected", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", RRWebOptionsEvent.EVENT_TAG, "", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Ljava/util/List;)V", "getFlowType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getSelected", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InstrumentTradingOrderTypePickerSheetState {
    public static final int $stable = 8;
    private final InstrumentTradingFlowTypeUI flowType;
    private final List<TradingOrderTypeConfigUIState.Type> options;
    private final TradingOrderTypeConfigUIState.Type selected;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentTradingOrderTypePickerSheetState copy$default(InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            instrumentTradingFlowTypeUI = instrumentTradingOrderTypePickerSheetState.flowType;
        }
        if ((i & 2) != 0) {
            type = instrumentTradingOrderTypePickerSheetState.selected;
        }
        if ((i & 4) != 0) {
            list = instrumentTradingOrderTypePickerSheetState.options;
        }
        return instrumentTradingOrderTypePickerSheetState.copy(instrumentTradingFlowTypeUI, type, list);
    }

    /* renamed from: component1, reason: from getter */
    public final InstrumentTradingFlowTypeUI getFlowType() {
        return this.flowType;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingOrderTypeConfigUIState.Type getSelected() {
        return this.selected;
    }

    public final List<TradingOrderTypeConfigUIState.Type> component3() {
        return this.options;
    }

    public final InstrumentTradingOrderTypePickerSheetState copy(InstrumentTradingFlowTypeUI flowType, TradingOrderTypeConfigUIState.Type selected, List<? extends TradingOrderTypeConfigUIState.Type> options) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(options, "options");
        return new InstrumentTradingOrderTypePickerSheetState(flowType, selected, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingOrderTypePickerSheetState)) {
            return false;
        }
        InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState = (InstrumentTradingOrderTypePickerSheetState) other;
        return this.flowType == instrumentTradingOrderTypePickerSheetState.flowType && Intrinsics.areEqual(this.selected, instrumentTradingOrderTypePickerSheetState.selected) && Intrinsics.areEqual(this.options, instrumentTradingOrderTypePickerSheetState.options);
    }

    public int hashCode() {
        return (((this.flowType.hashCode() * 31) + this.selected.hashCode()) * 31) + this.options.hashCode();
    }

    public String toString() {
        return "InstrumentTradingOrderTypePickerSheetState(flowType=" + this.flowType + ", selected=" + this.selected + ", options=" + this.options + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentTradingOrderTypePickerSheetState(InstrumentTradingFlowTypeUI flowType, TradingOrderTypeConfigUIState.Type selected, List<? extends TradingOrderTypeConfigUIState.Type> options) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(options, "options");
        this.flowType = flowType;
        this.selected = selected;
        this.options = options;
    }

    public final InstrumentTradingFlowTypeUI getFlowType() {
        return this.flowType;
    }

    public final TradingOrderTypeConfigUIState.Type getSelected() {
        return this.selected;
    }

    public final List<TradingOrderTypeConfigUIState.Type> getOptions() {
        return this.options;
    }
}
