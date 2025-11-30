package com.moneyfarm.sections.instrument.trading.instrumentDetail.review;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.NavDirections;
import com.moneyfarm.R;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailReviewOrderFragmentDirections {
    private InstrumentDetailReviewOrderFragmentDirections() {
    }

    public static ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, String str) {
        return new ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment(instrumentTradingFlowTypeUI, str);
    }

    /* loaded from: classes10.dex */
    public static class ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment implements NavDirections {
        private final HashMap arguments;

        private ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, String str) {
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

        public ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment setFlowType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"flowType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("flowType", instrumentTradingFlowTypeUI);
            return this;
        }

        public ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment setOrderId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("orderId", str);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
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

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return R.id.action_instrumentReviewOrderFragment_to_instrumentDetailTradingPollingResultFragment;
        }

        public InstrumentTradingFlowTypeUI getFlowType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("flowType");
        }

        public String getOrderId() {
            return (String) this.arguments.get("orderId");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment = (ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment) obj;
            if (this.arguments.containsKey("flowType") != actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.arguments.containsKey("flowType")) {
                return false;
            }
            if (getFlowType() == null ? actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.getFlowType() != null : !getFlowType().equals(actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.getFlowType())) {
                return false;
            }
            if (this.arguments.containsKey("orderId") != actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.arguments.containsKey("orderId")) {
                return false;
            }
            if (getOrderId() == null ? actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.getOrderId() == null : getOrderId().equals(actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.getOrderId())) {
                return getActionId() == actionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment.getActionId();
            }
            return false;
        }

        public int hashCode() {
            return (((((getFlowType() != null ? getFlowType().hashCode() : 0) + 31) * 31) + (getOrderId() != null ? getOrderId().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionInstrumentReviewOrderFragmentToInstrumentDetailTradingPollingResultFragment(actionId=" + getActionId() + "){flowType=" + getFlowType() + ", orderId=" + getOrderId() + StringSubstitutor.DEFAULT_VAR_END;
        }
    }
}
