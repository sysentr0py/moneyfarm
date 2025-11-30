package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailLimitOrderFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailLimitOrderFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailLimitOrderFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailLimitOrderFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailLimitOrderFragmentArgs instrumentDetailLimitOrderFragmentArgs = new InstrumentDetailLimitOrderFragmentArgs();
        bundle.setClassLoader(InstrumentDetailLimitOrderFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("initial_limit_price")) {
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || Serializable.class.isAssignableFrom(BigDecimal.class)) {
                instrumentDetailLimitOrderFragmentArgs.arguments.put("initial_limit_price", (BigDecimal) bundle.get("initial_limit_price"));
                if (bundle.containsKey("stock_detail")) {
                    if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                        StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) bundle.get("stock_detail");
                        if (stockDetailUIModel != null) {
                            instrumentDetailLimitOrderFragmentArgs.arguments.put("stock_detail", stockDetailUIModel);
                            if (bundle.containsKey("type")) {
                                if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                                    InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) bundle.get("type");
                                    if (instrumentTradingFlowTypeUI != null) {
                                        instrumentDetailLimitOrderFragmentArgs.arguments.put("type", instrumentTradingFlowTypeUI);
                                        return instrumentDetailLimitOrderFragmentArgs;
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
            throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"initial_limit_price\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailLimitOrderFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailLimitOrderFragmentArgs instrumentDetailLimitOrderFragmentArgs = new InstrumentDetailLimitOrderFragmentArgs();
        if (savedStateHandle.contains("initial_limit_price")) {
            instrumentDetailLimitOrderFragmentArgs.arguments.put("initial_limit_price", (BigDecimal) savedStateHandle.get("initial_limit_price"));
            if (savedStateHandle.contains("stock_detail")) {
                StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) savedStateHandle.get("stock_detail");
                if (stockDetailUIModel != null) {
                    instrumentDetailLimitOrderFragmentArgs.arguments.put("stock_detail", stockDetailUIModel);
                    if (savedStateHandle.contains("type")) {
                        InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) savedStateHandle.get("type");
                        if (instrumentTradingFlowTypeUI != null) {
                            instrumentDetailLimitOrderFragmentArgs.arguments.put("type", instrumentTradingFlowTypeUI);
                            return instrumentDetailLimitOrderFragmentArgs;
                        }
                        throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Required argument \"type\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Required argument \"stock_detail\" is missing and does not have an android:defaultValue");
        }
        throw new IllegalArgumentException("Required argument \"initial_limit_price\" is missing and does not have an android:defaultValue");
    }

    public BigDecimal getInitialLimitPrice() {
        return (BigDecimal) this.arguments.get("initial_limit_price");
    }

    public StockDetailUIModel getStockDetail() {
        return (StockDetailUIModel) this.arguments.get("stock_detail");
    }

    public InstrumentTradingFlowTypeUI getType() {
        return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("initial_limit_price")) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get("initial_limit_price");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                bundle.putParcelable("initial_limit_price", (Parcelable) Parcelable.class.cast(bigDecimal));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                bundle.putSerializable("initial_limit_price", (Serializable) Serializable.class.cast(bigDecimal));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        if (this.arguments.containsKey("initial_limit_price")) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get("initial_limit_price");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                savedStateHandle.set("initial_limit_price", (Parcelable) Parcelable.class.cast(bigDecimal));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                savedStateHandle.set("initial_limit_price", (Serializable) Serializable.class.cast(bigDecimal));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentDetailLimitOrderFragmentArgs instrumentDetailLimitOrderFragmentArgs = (InstrumentDetailLimitOrderFragmentArgs) obj;
        if (this.arguments.containsKey("initial_limit_price") != instrumentDetailLimitOrderFragmentArgs.arguments.containsKey("initial_limit_price")) {
            return false;
        }
        if (getInitialLimitPrice() == null ? instrumentDetailLimitOrderFragmentArgs.getInitialLimitPrice() != null : !getInitialLimitPrice().equals(instrumentDetailLimitOrderFragmentArgs.getInitialLimitPrice())) {
            return false;
        }
        if (this.arguments.containsKey("stock_detail") != instrumentDetailLimitOrderFragmentArgs.arguments.containsKey("stock_detail")) {
            return false;
        }
        if (getStockDetail() == null ? instrumentDetailLimitOrderFragmentArgs.getStockDetail() != null : !getStockDetail().equals(instrumentDetailLimitOrderFragmentArgs.getStockDetail())) {
            return false;
        }
        if (this.arguments.containsKey("type") != instrumentDetailLimitOrderFragmentArgs.arguments.containsKey("type")) {
            return false;
        }
        return getType() == null ? instrumentDetailLimitOrderFragmentArgs.getType() == null : getType().equals(instrumentDetailLimitOrderFragmentArgs.getType());
    }

    public int hashCode() {
        return (((((getInitialLimitPrice() != null ? getInitialLimitPrice().hashCode() : 0) + 31) * 31) + (getStockDetail() != null ? getStockDetail().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailLimitOrderFragmentArgs{initialLimitPrice=" + getInitialLimitPrice() + ", stockDetail=" + getStockDetail() + ", type=" + getType() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailLimitOrderFragmentArgs instrumentDetailLimitOrderFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailLimitOrderFragmentArgs.arguments);
        }

        public Builder(BigDecimal bigDecimal, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.put("initial_limit_price", bigDecimal);
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("stock_detail", stockDetailUIModel);
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("type", instrumentTradingFlowTypeUI);
        }

        public InstrumentDetailLimitOrderFragmentArgs build() {
            return new InstrumentDetailLimitOrderFragmentArgs(this.arguments);
        }

        public Builder setInitialLimitPrice(BigDecimal bigDecimal) {
            this.arguments.put("initial_limit_price", bigDecimal);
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

        public BigDecimal getInitialLimitPrice() {
            return (BigDecimal) this.arguments.get("initial_limit_price");
        }

        public StockDetailUIModel getStockDetail() {
            return (StockDetailUIModel) this.arguments.get("stock_detail");
        }

        public InstrumentTradingFlowTypeUI getType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
        }
    }
}
