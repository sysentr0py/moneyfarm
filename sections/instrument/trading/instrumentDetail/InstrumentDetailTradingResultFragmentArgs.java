package com.moneyfarm.sections.instrument.trading.instrumentDetail;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.StockDetailResultUIModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailTradingResultFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailTradingResultFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailTradingResultFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailTradingResultFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailTradingResultFragmentArgs instrumentDetailTradingResultFragmentArgs = new InstrumentDetailTradingResultFragmentArgs();
        bundle.setClassLoader(InstrumentDetailTradingResultFragmentArgs.class.getClassLoader());
        if (bundle.containsKey(OnfidoLauncher.KEY_RESULT)) {
            if (Parcelable.class.isAssignableFrom(StockDetailResultUIModel.class) || Serializable.class.isAssignableFrom(StockDetailResultUIModel.class)) {
                StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) bundle.get(OnfidoLauncher.KEY_RESULT);
                if (stockDetailResultUIModel != null) {
                    instrumentDetailTradingResultFragmentArgs.arguments.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
                    if (bundle.containsKey("stock_detail")) {
                        if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                            StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) bundle.get("stock_detail");
                            if (stockDetailUIModel != null) {
                                instrumentDetailTradingResultFragmentArgs.arguments.put("stock_detail", stockDetailUIModel);
                                if (bundle.containsKey("type")) {
                                    if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                                        InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) bundle.get("type");
                                        if (instrumentTradingFlowTypeUI != null) {
                                            instrumentDetailTradingResultFragmentArgs.arguments.put("type", instrumentTradingFlowTypeUI);
                                            return instrumentDetailTradingResultFragmentArgs;
                                        }
                                        throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
                                    }
                                    throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                                }
                                throw new IllegalArgumentException("Required argument \"type\" is missing and does not have an android:defaultValue");
                            }
                            throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
                        }
                        throw new UnsupportedOperationException(StockDetailUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    throw new IllegalArgumentException("Required argument \"stock_detail\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(StockDetailResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"result\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailTradingResultFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailTradingResultFragmentArgs instrumentDetailTradingResultFragmentArgs = new InstrumentDetailTradingResultFragmentArgs();
        if (savedStateHandle.contains(OnfidoLauncher.KEY_RESULT)) {
            StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) savedStateHandle.get(OnfidoLauncher.KEY_RESULT);
            if (stockDetailResultUIModel != null) {
                instrumentDetailTradingResultFragmentArgs.arguments.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
                if (savedStateHandle.contains("stock_detail")) {
                    StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) savedStateHandle.get("stock_detail");
                    if (stockDetailUIModel != null) {
                        instrumentDetailTradingResultFragmentArgs.arguments.put("stock_detail", stockDetailUIModel);
                        if (savedStateHandle.contains("type")) {
                            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) savedStateHandle.get("type");
                            if (instrumentTradingFlowTypeUI != null) {
                                instrumentDetailTradingResultFragmentArgs.arguments.put("type", instrumentTradingFlowTypeUI);
                                return instrumentDetailTradingResultFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"type\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"stock_detail\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"result\" is missing and does not have an android:defaultValue");
    }

    public StockDetailResultUIModel getResult() {
        return (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
    }

    public StockDetailUIModel getStockDetail() {
        return (StockDetailUIModel) this.arguments.get("stock_detail");
    }

    public InstrumentTradingFlowTypeUI getType() {
        return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(OnfidoLauncher.KEY_RESULT)) {
            StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
            if (Parcelable.class.isAssignableFrom(StockDetailResultUIModel.class) || stockDetailResultUIModel == null) {
                bundle.putParcelable(OnfidoLauncher.KEY_RESULT, (Parcelable) Parcelable.class.cast(stockDetailResultUIModel));
            } else if (Serializable.class.isAssignableFrom(StockDetailResultUIModel.class)) {
                bundle.putSerializable(OnfidoLauncher.KEY_RESULT, (Serializable) Serializable.class.cast(stockDetailResultUIModel));
            } else {
                throw new UnsupportedOperationException(StockDetailResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("stock_detail")) {
            StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) this.arguments.get("stock_detail");
            if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || stockDetailUIModel == null) {
                bundle.putParcelable("stock_detail", (Parcelable) Parcelable.class.cast(stockDetailUIModel));
            } else if (Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                bundle.putSerializable("stock_detail", (Serializable) Serializable.class.cast(stockDetailUIModel));
            } else {
                throw new UnsupportedOperationException(StockDetailUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("type")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("type");
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                bundle.putParcelable("type", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
            } else {
                if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                    bundle.putSerializable("type", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
                    return bundle;
                }
                throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(OnfidoLauncher.KEY_RESULT)) {
            StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
            if (Parcelable.class.isAssignableFrom(StockDetailResultUIModel.class) || stockDetailResultUIModel == null) {
                savedStateHandle.set(OnfidoLauncher.KEY_RESULT, (Parcelable) Parcelable.class.cast(stockDetailResultUIModel));
            } else if (Serializable.class.isAssignableFrom(StockDetailResultUIModel.class)) {
                savedStateHandle.set(OnfidoLauncher.KEY_RESULT, (Serializable) Serializable.class.cast(stockDetailResultUIModel));
            } else {
                throw new UnsupportedOperationException(StockDetailResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("stock_detail")) {
            StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) this.arguments.get("stock_detail");
            if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || stockDetailUIModel == null) {
                savedStateHandle.set("stock_detail", (Parcelable) Parcelable.class.cast(stockDetailUIModel));
            } else if (Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                savedStateHandle.set("stock_detail", (Serializable) Serializable.class.cast(stockDetailUIModel));
            } else {
                throw new UnsupportedOperationException(StockDetailUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("type")) {
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("type");
            if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                savedStateHandle.set("type", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
            } else {
                if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                    savedStateHandle.set("type", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentDetailTradingResultFragmentArgs instrumentDetailTradingResultFragmentArgs = (InstrumentDetailTradingResultFragmentArgs) obj;
        if (this.arguments.containsKey(OnfidoLauncher.KEY_RESULT) != instrumentDetailTradingResultFragmentArgs.arguments.containsKey(OnfidoLauncher.KEY_RESULT)) {
            return false;
        }
        if (getResult() == null ? instrumentDetailTradingResultFragmentArgs.getResult() != null : !getResult().equals(instrumentDetailTradingResultFragmentArgs.getResult())) {
            return false;
        }
        if (this.arguments.containsKey("stock_detail") != instrumentDetailTradingResultFragmentArgs.arguments.containsKey("stock_detail")) {
            return false;
        }
        if (getStockDetail() == null ? instrumentDetailTradingResultFragmentArgs.getStockDetail() != null : !getStockDetail().equals(instrumentDetailTradingResultFragmentArgs.getStockDetail())) {
            return false;
        }
        if (this.arguments.containsKey("type") != instrumentDetailTradingResultFragmentArgs.arguments.containsKey("type")) {
            return false;
        }
        return getType() == null ? instrumentDetailTradingResultFragmentArgs.getType() == null : getType().equals(instrumentDetailTradingResultFragmentArgs.getType());
    }

    public int hashCode() {
        return (((((getResult() != null ? getResult().hashCode() : 0) + 31) * 31) + (getStockDetail() != null ? getStockDetail().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailTradingResultFragmentArgs{result=" + getResult() + ", stockDetail=" + getStockDetail() + ", type=" + getType() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailTradingResultFragmentArgs instrumentDetailTradingResultFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailTradingResultFragmentArgs.arguments);
        }

        public Builder(StockDetailResultUIModel stockDetailResultUIModel, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (stockDetailResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
            }
            hashMap.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("stock_detail", stockDetailUIModel);
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("type", instrumentTradingFlowTypeUI);
        }

        public InstrumentDetailTradingResultFragmentArgs build() {
            return new InstrumentDetailTradingResultFragmentArgs(this.arguments);
        }

        public Builder setResult(StockDetailResultUIModel stockDetailResultUIModel) {
            if (stockDetailResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
            return this;
        }

        public Builder setStockDetail(StockDetailUIModel stockDetailUIModel) {
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("stock_detail", stockDetailUIModel);
            return this;
        }

        public Builder setType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("type", instrumentTradingFlowTypeUI);
            return this;
        }

        public StockDetailResultUIModel getResult() {
            return (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
        }

        public StockDetailUIModel getStockDetail() {
            return (StockDetailUIModel) this.arguments.get("stock_detail");
        }

        public InstrumentTradingFlowTypeUI getType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
        }
    }
}
