package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailTradingBondAmountFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailTradingBondAmountFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailTradingBondAmountFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailTradingBondAmountFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailTradingBondAmountFragmentArgs instrumentDetailTradingBondAmountFragmentArgs = new InstrumentDetailTradingBondAmountFragmentArgs();
        bundle.setClassLoader(InstrumentDetailTradingBondAmountFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("bond_estimated_amount")) {
            if (Parcelable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class) || Serializable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class)) {
                TradingEstimateUIModel.Bond bond = (TradingEstimateUIModel.Bond) bundle.get("bond_estimated_amount");
                if (bond != null) {
                    instrumentDetailTradingBondAmountFragmentArgs.arguments.put("bond_estimated_amount", bond);
                    return instrumentDetailTradingBondAmountFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"bond_estimated_amount\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(TradingEstimateUIModel.Bond.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"bond_estimated_amount\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailTradingBondAmountFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailTradingBondAmountFragmentArgs instrumentDetailTradingBondAmountFragmentArgs = new InstrumentDetailTradingBondAmountFragmentArgs();
        if (savedStateHandle.contains("bond_estimated_amount")) {
            TradingEstimateUIModel.Bond bond = (TradingEstimateUIModel.Bond) savedStateHandle.get("bond_estimated_amount");
            if (bond != null) {
                instrumentDetailTradingBondAmountFragmentArgs.arguments.put("bond_estimated_amount", bond);
                return instrumentDetailTradingBondAmountFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"bond_estimated_amount\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"bond_estimated_amount\" is missing and does not have an android:defaultValue");
    }

    public TradingEstimateUIModel.Bond getBondEstimatedAmount() {
        return (TradingEstimateUIModel.Bond) this.arguments.get("bond_estimated_amount");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("bond_estimated_amount")) {
            TradingEstimateUIModel.Bond bond = (TradingEstimateUIModel.Bond) this.arguments.get("bond_estimated_amount");
            if (Parcelable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class) || bond == null) {
                bundle.putParcelable("bond_estimated_amount", (Parcelable) Parcelable.class.cast(bond));
            } else {
                if (Serializable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class)) {
                    bundle.putSerializable("bond_estimated_amount", (Serializable) Serializable.class.cast(bond));
                    return bundle;
                }
                throw new UnsupportedOperationException(TradingEstimateUIModel.Bond.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("bond_estimated_amount")) {
            TradingEstimateUIModel.Bond bond = (TradingEstimateUIModel.Bond) this.arguments.get("bond_estimated_amount");
            if (Parcelable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class) || bond == null) {
                savedStateHandle.set("bond_estimated_amount", (Parcelable) Parcelable.class.cast(bond));
            } else {
                if (Serializable.class.isAssignableFrom(TradingEstimateUIModel.Bond.class)) {
                    savedStateHandle.set("bond_estimated_amount", (Serializable) Serializable.class.cast(bond));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(TradingEstimateUIModel.Bond.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentDetailTradingBondAmountFragmentArgs instrumentDetailTradingBondAmountFragmentArgs = (InstrumentDetailTradingBondAmountFragmentArgs) obj;
        if (this.arguments.containsKey("bond_estimated_amount") != instrumentDetailTradingBondAmountFragmentArgs.arguments.containsKey("bond_estimated_amount")) {
            return false;
        }
        return getBondEstimatedAmount() == null ? instrumentDetailTradingBondAmountFragmentArgs.getBondEstimatedAmount() == null : getBondEstimatedAmount().equals(instrumentDetailTradingBondAmountFragmentArgs.getBondEstimatedAmount());
    }

    public int hashCode() {
        return 31 + (getBondEstimatedAmount() != null ? getBondEstimatedAmount().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailTradingBondAmountFragmentArgs{bondEstimatedAmount=" + getBondEstimatedAmount() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailTradingBondAmountFragmentArgs instrumentDetailTradingBondAmountFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailTradingBondAmountFragmentArgs.arguments);
        }

        public Builder(TradingEstimateUIModel.Bond bond) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (bond == null) {
                throw new IllegalArgumentException("Argument \"bond_estimated_amount\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("bond_estimated_amount", bond);
        }

        public InstrumentDetailTradingBondAmountFragmentArgs build() {
            return new InstrumentDetailTradingBondAmountFragmentArgs(this.arguments);
        }

        public Builder setBondEstimatedAmount(TradingEstimateUIModel.Bond bond) {
            if (bond == null) {
                throw new IllegalArgumentException("Argument \"bond_estimated_amount\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("bond_estimated_amount", bond);
            return this;
        }

        public TradingEstimateUIModel.Bond getBondEstimatedAmount() {
            return (TradingEstimateUIModel.Bond) this.arguments.get("bond_estimated_amount");
        }
    }
}
