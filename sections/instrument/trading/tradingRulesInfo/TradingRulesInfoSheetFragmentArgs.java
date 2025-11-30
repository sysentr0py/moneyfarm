package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class TradingRulesInfoSheetFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private TradingRulesInfoSheetFragmentArgs() {
        this.arguments = new HashMap();
    }

    private TradingRulesInfoSheetFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static TradingRulesInfoSheetFragmentArgs fromBundle(Bundle bundle) {
        TradingRulesInfoSheetFragmentArgs tradingRulesInfoSheetFragmentArgs = new TradingRulesInfoSheetFragmentArgs();
        bundle.setClassLoader(TradingRulesInfoSheetFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("tradingRulesModel")) {
            if (Parcelable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class) || Serializable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class)) {
                TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) bundle.get("tradingRulesModel");
                if (detailed != null) {
                    tradingRulesInfoSheetFragmentArgs.arguments.put("tradingRulesModel", detailed);
                    return tradingRulesInfoSheetFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(TradingRulesUIModel.Detailed.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"tradingRulesModel\" is missing and does not have an android:defaultValue");
    }

    public static TradingRulesInfoSheetFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        TradingRulesInfoSheetFragmentArgs tradingRulesInfoSheetFragmentArgs = new TradingRulesInfoSheetFragmentArgs();
        if (savedStateHandle.contains("tradingRulesModel")) {
            TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) savedStateHandle.get("tradingRulesModel");
            if (detailed != null) {
                tradingRulesInfoSheetFragmentArgs.arguments.put("tradingRulesModel", detailed);
                return tradingRulesInfoSheetFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"tradingRulesModel\" is missing and does not have an android:defaultValue");
    }

    public TradingRulesUIModel.Detailed getTradingRulesModel() {
        return (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("tradingRulesModel")) {
            TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
            if (Parcelable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class) || detailed == null) {
                bundle.putParcelable("tradingRulesModel", (Parcelable) Parcelable.class.cast(detailed));
            } else {
                if (Serializable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class)) {
                    bundle.putSerializable("tradingRulesModel", (Serializable) Serializable.class.cast(detailed));
                    return bundle;
                }
                throw new UnsupportedOperationException(TradingRulesUIModel.Detailed.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("tradingRulesModel")) {
            TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
            if (Parcelable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class) || detailed == null) {
                savedStateHandle.set("tradingRulesModel", (Parcelable) Parcelable.class.cast(detailed));
            } else {
                if (Serializable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class)) {
                    savedStateHandle.set("tradingRulesModel", (Serializable) Serializable.class.cast(detailed));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(TradingRulesUIModel.Detailed.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        TradingRulesInfoSheetFragmentArgs tradingRulesInfoSheetFragmentArgs = (TradingRulesInfoSheetFragmentArgs) obj;
        if (this.arguments.containsKey("tradingRulesModel") != tradingRulesInfoSheetFragmentArgs.arguments.containsKey("tradingRulesModel")) {
            return false;
        }
        return getTradingRulesModel() == null ? tradingRulesInfoSheetFragmentArgs.getTradingRulesModel() == null : getTradingRulesModel().equals(tradingRulesInfoSheetFragmentArgs.getTradingRulesModel());
    }

    public int hashCode() {
        return 31 + (getTradingRulesModel() != null ? getTradingRulesModel().hashCode() : 0);
    }

    public String toString() {
        return "TradingRulesInfoSheetFragmentArgs{tradingRulesModel=" + getTradingRulesModel() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(TradingRulesInfoSheetFragmentArgs tradingRulesInfoSheetFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(tradingRulesInfoSheetFragmentArgs.arguments);
        }

        public Builder(TradingRulesUIModel.Detailed detailed) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (detailed == null) {
                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("tradingRulesModel", detailed);
        }

        public TradingRulesInfoSheetFragmentArgs build() {
            return new TradingRulesInfoSheetFragmentArgs(this.arguments);
        }

        public Builder setTradingRulesModel(TradingRulesUIModel.Detailed detailed) {
            if (detailed == null) {
                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("tradingRulesModel", detailed);
            return this;
        }

        public TradingRulesUIModel.Detailed getTradingRulesModel() {
            return (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
        }
    }
}
