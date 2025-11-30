package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentTradingOrderTypePickerSheetFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentTradingOrderTypePickerSheetFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentTradingOrderTypePickerSheetFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentTradingOrderTypePickerSheetFragmentArgs fromBundle(Bundle bundle) {
        InstrumentTradingOrderTypePickerSheetFragmentArgs instrumentTradingOrderTypePickerSheetFragmentArgs = new InstrumentTradingOrderTypePickerSheetFragmentArgs();
        bundle.setClassLoader(InstrumentTradingOrderTypePickerSheetFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("flowType")) {
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) bundle.get("flowType");
                if (instrumentTradingFlowTypeUI != null) {
                    instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.put("flowType", instrumentTradingFlowTypeUI);
                    if (bundle.containsKey("config")) {
                        if (Parcelable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class) || Serializable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class)) {
                            TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) bundle.get("config");
                            if (tradingOrderTypeConfigUIState != null) {
                                instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.put("config", tradingOrderTypeConfigUIState);
                                return instrumentTradingOrderTypePickerSheetFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
                        }
                        throw new UnsupportedOperationException(TradingOrderTypeConfigUIState.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    throw new IllegalArgumentException("Required argument \"config\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"flowType\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentTradingOrderTypePickerSheetFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentTradingOrderTypePickerSheetFragmentArgs instrumentTradingOrderTypePickerSheetFragmentArgs = new InstrumentTradingOrderTypePickerSheetFragmentArgs();
        if (savedStateHandle.contains("flowType")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) savedStateHandle.get("flowType");
            if (instrumentTradingFlowTypeUI != null) {
                instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.put("flowType", instrumentTradingFlowTypeUI);
                if (savedStateHandle.contains("config")) {
                    TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) savedStateHandle.get("config");
                    if (tradingOrderTypeConfigUIState != null) {
                        instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.put("config", tradingOrderTypeConfigUIState);
                        return instrumentTradingOrderTypePickerSheetFragmentArgs;
                    }
                    throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"config\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"flowType\" is missing and does not have an android:defaultValue");
    }

    public InstrumentTradingFlowTypeUI getFlowType() {
        return (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
    }

    public TradingOrderTypeConfigUIState getConfig() {
        return (TradingOrderTypeConfigUIState) this.arguments.get("config");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("flowType")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                bundle.putParcelable("flowType", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
            } else if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                bundle.putSerializable("flowType", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
            } else {
                throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("config")) {
            TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) this.arguments.get("config");
            if (Parcelable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class) || tradingOrderTypeConfigUIState == null) {
                bundle.putParcelable("config", (Parcelable) Parcelable.class.cast(tradingOrderTypeConfigUIState));
            } else {
                if (Serializable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class)) {
                    bundle.putSerializable("config", (Serializable) Serializable.class.cast(tradingOrderTypeConfigUIState));
                    return bundle;
                }
                throw new UnsupportedOperationException(TradingOrderTypeConfigUIState.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("flowType")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                savedStateHandle.set("flowType", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
            } else if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                savedStateHandle.set("flowType", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
            } else {
                throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("config")) {
            TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) this.arguments.get("config");
            if (Parcelable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class) || tradingOrderTypeConfigUIState == null) {
                savedStateHandle.set("config", (Parcelable) Parcelable.class.cast(tradingOrderTypeConfigUIState));
            } else {
                if (Serializable.class.isAssignableFrom(TradingOrderTypeConfigUIState.class)) {
                    savedStateHandle.set("config", (Serializable) Serializable.class.cast(tradingOrderTypeConfigUIState));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(TradingOrderTypeConfigUIState.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return savedStateHandle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InstrumentTradingOrderTypePickerSheetFragmentArgs instrumentTradingOrderTypePickerSheetFragmentArgs = (InstrumentTradingOrderTypePickerSheetFragmentArgs) obj;
        if (this.arguments.containsKey("flowType") != instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.containsKey("flowType")) {
            return false;
        }
        if (getFlowType() == null ? instrumentTradingOrderTypePickerSheetFragmentArgs.getFlowType() != null : !getFlowType().equals(instrumentTradingOrderTypePickerSheetFragmentArgs.getFlowType())) {
            return false;
        }
        if (this.arguments.containsKey("config") != instrumentTradingOrderTypePickerSheetFragmentArgs.arguments.containsKey("config")) {
            return false;
        }
        return getConfig() == null ? instrumentTradingOrderTypePickerSheetFragmentArgs.getConfig() == null : getConfig().equals(instrumentTradingOrderTypePickerSheetFragmentArgs.getConfig());
    }

    public int hashCode() {
        return (((getFlowType() != null ? getFlowType().hashCode() : 0) + 31) * 31) + (getConfig() != null ? getConfig().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentTradingOrderTypePickerSheetFragmentArgs{flowType=" + getFlowType() + ", config=" + getConfig() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentTradingOrderTypePickerSheetFragmentArgs instrumentTradingOrderTypePickerSheetFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentTradingOrderTypePickerSheetFragmentArgs.arguments);
        }

        public Builder(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("flowType", instrumentTradingFlowTypeUI);
            if (tradingOrderTypeConfigUIState == null) {
                throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("config", tradingOrderTypeConfigUIState);
        }

        public InstrumentTradingOrderTypePickerSheetFragmentArgs build() {
            return new InstrumentTradingOrderTypePickerSheetFragmentArgs(this.arguments);
        }

        public Builder setFlowType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("flowType", instrumentTradingFlowTypeUI);
            return this;
        }

        public Builder setConfig(TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState) {
            if (tradingOrderTypeConfigUIState == null) {
                throw new IllegalArgumentException("Argument \"config\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("config", tradingOrderTypeConfigUIState);
            return this;
        }

        public InstrumentTradingFlowTypeUI getFlowType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
        }

        public TradingOrderTypeConfigUIState getConfig() {
            return (TradingOrderTypeConfigUIState) this.arguments.get("config");
        }
    }
}
