package com.moneyfarm.sections.instrument.trading.instrumentDetail.polling;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailTradingPollingFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailTradingPollingFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailTradingPollingFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailTradingPollingFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailTradingPollingFragmentArgs instrumentDetailTradingPollingFragmentArgs = new InstrumentDetailTradingPollingFragmentArgs();
        bundle.setClassLoader(InstrumentDetailTradingPollingFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("flowType")) {
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) bundle.get("flowType");
                if (instrumentTradingFlowTypeUI != null) {
                    instrumentDetailTradingPollingFragmentArgs.arguments.put("flowType", instrumentTradingFlowTypeUI);
                    if (bundle.containsKey("orderId")) {
                        String string = bundle.getString("orderId");
                        if (string != null) {
                            instrumentDetailTradingPollingFragmentArgs.arguments.put("orderId", string);
                            return instrumentDetailTradingPollingFragmentArgs;
                        }
                        throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Required argument \"orderId\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"flowType\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailTradingPollingFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailTradingPollingFragmentArgs instrumentDetailTradingPollingFragmentArgs = new InstrumentDetailTradingPollingFragmentArgs();
        if (savedStateHandle.contains("flowType")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) savedStateHandle.get("flowType");
            if (instrumentTradingFlowTypeUI != null) {
                instrumentDetailTradingPollingFragmentArgs.arguments.put("flowType", instrumentTradingFlowTypeUI);
                if (savedStateHandle.contains("orderId")) {
                    String str = (String) savedStateHandle.get("orderId");
                    if (str != null) {
                        instrumentDetailTradingPollingFragmentArgs.arguments.put("orderId", str);
                        return instrumentDetailTradingPollingFragmentArgs;
                    }
                    throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"orderId\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"flowType\" is missing and does not have an android:defaultValue");
    }

    public InstrumentTradingFlowTypeUI getFlowType() {
        return (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
    }

    public String getOrderId() {
        return (String) this.arguments.get("orderId");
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
        if (this.arguments.containsKey("orderId")) {
            bundle.putString("orderId", (String) this.arguments.get("orderId"));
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
        if (this.arguments.containsKey("orderId")) {
            savedStateHandle.set("orderId", (String) this.arguments.get("orderId"));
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
        InstrumentDetailTradingPollingFragmentArgs instrumentDetailTradingPollingFragmentArgs = (InstrumentDetailTradingPollingFragmentArgs) obj;
        if (this.arguments.containsKey("flowType") != instrumentDetailTradingPollingFragmentArgs.arguments.containsKey("flowType")) {
            return false;
        }
        if (getFlowType() == null ? instrumentDetailTradingPollingFragmentArgs.getFlowType() != null : !getFlowType().equals(instrumentDetailTradingPollingFragmentArgs.getFlowType())) {
            return false;
        }
        if (this.arguments.containsKey("orderId") != instrumentDetailTradingPollingFragmentArgs.arguments.containsKey("orderId")) {
            return false;
        }
        return getOrderId() == null ? instrumentDetailTradingPollingFragmentArgs.getOrderId() == null : getOrderId().equals(instrumentDetailTradingPollingFragmentArgs.getOrderId());
    }

    public int hashCode() {
        return (((getFlowType() != null ? getFlowType().hashCode() : 0) + 31) * 31) + (getOrderId() != null ? getOrderId().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailTradingPollingFragmentArgs{flowType=" + getFlowType() + ", orderId=" + getOrderId() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailTradingPollingFragmentArgs instrumentDetailTradingPollingFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailTradingPollingFragmentArgs.arguments);
        }

        public Builder(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, String str) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("flowType", instrumentTradingFlowTypeUI);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("orderId", str);
        }

        public InstrumentDetailTradingPollingFragmentArgs build() {
            return new InstrumentDetailTradingPollingFragmentArgs(this.arguments);
        }

        public Builder setFlowType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("flowType", instrumentTradingFlowTypeUI);
            return this;
        }

        public Builder setOrderId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("orderId", str);
            return this;
        }

        public InstrumentTradingFlowTypeUI getFlowType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
        }

        public String getOrderId() {
            return (String) this.arguments.get("orderId");
        }
    }
}
