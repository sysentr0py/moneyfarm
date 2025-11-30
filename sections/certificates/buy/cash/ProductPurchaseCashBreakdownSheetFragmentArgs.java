package com.moneyfarm.sections.certificates.buy.cash;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ProductPurchaseCashBreakdownSheetFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ProductPurchaseCashBreakdownSheetFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ProductPurchaseCashBreakdownSheetFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ProductPurchaseCashBreakdownSheetFragmentArgs fromBundle(Bundle bundle) {
        ProductPurchaseCashBreakdownSheetFragmentArgs productPurchaseCashBreakdownSheetFragmentArgs = new ProductPurchaseCashBreakdownSheetFragmentArgs();
        bundle.setClassLoader(ProductPurchaseCashBreakdownSheetFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("instrumentName")) {
            String string = bundle.getString("instrumentName");
            if (string != null) {
                productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("instrumentName", string);
                if (bundle.containsKey("portfolioId")) {
                    String string2 = bundle.getString("portfolioId");
                    if (string2 != null) {
                        productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("portfolioId", string2);
                        if (bundle.containsKey("tradingRulesModel")) {
                            if (Parcelable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class) || Serializable.class.isAssignableFrom(TradingRulesUIModel.Detailed.class)) {
                                TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) bundle.get("tradingRulesModel");
                                if (detailed != null) {
                                    productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("tradingRulesModel", detailed);
                                    return productPurchaseCashBreakdownSheetFragmentArgs;
                                }
                                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
                            }
                            throw new UnsupportedOperationException(TradingRulesUIModel.Detailed.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                        }
                        throw new IllegalArgumentException("Required argument \"tradingRulesModel\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"instrumentName\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"instrumentName\" is missing and does not have an android:defaultValue");
    }

    public static ProductPurchaseCashBreakdownSheetFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ProductPurchaseCashBreakdownSheetFragmentArgs productPurchaseCashBreakdownSheetFragmentArgs = new ProductPurchaseCashBreakdownSheetFragmentArgs();
        if (savedStateHandle.contains("instrumentName")) {
            String str = (String) savedStateHandle.get("instrumentName");
            if (str != null) {
                productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("instrumentName", str);
                if (savedStateHandle.contains("portfolioId")) {
                    String str2 = (String) savedStateHandle.get("portfolioId");
                    if (str2 != null) {
                        productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("portfolioId", str2);
                        if (savedStateHandle.contains("tradingRulesModel")) {
                            TradingRulesUIModel.Detailed detailed = (TradingRulesUIModel.Detailed) savedStateHandle.get("tradingRulesModel");
                            if (detailed != null) {
                                productPurchaseCashBreakdownSheetFragmentArgs.arguments.put("tradingRulesModel", detailed);
                                return productPurchaseCashBreakdownSheetFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"tradingRulesModel\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"instrumentName\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"instrumentName\" is missing and does not have an android:defaultValue");
    }

    public String getInstrumentName() {
        return (String) this.arguments.get("instrumentName");
    }

    public String getPortfolioId() {
        return (String) this.arguments.get("portfolioId");
    }

    public TradingRulesUIModel.Detailed getTradingRulesModel() {
        return (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("instrumentName")) {
            bundle.putString("instrumentName", (String) this.arguments.get("instrumentName"));
        }
        if (this.arguments.containsKey("portfolioId")) {
            bundle.putString("portfolioId", (String) this.arguments.get("portfolioId"));
        }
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
        if (this.arguments.containsKey("instrumentName")) {
            savedStateHandle.set("instrumentName", (String) this.arguments.get("instrumentName"));
        }
        if (this.arguments.containsKey("portfolioId")) {
            savedStateHandle.set("portfolioId", (String) this.arguments.get("portfolioId"));
        }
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
        ProductPurchaseCashBreakdownSheetFragmentArgs productPurchaseCashBreakdownSheetFragmentArgs = (ProductPurchaseCashBreakdownSheetFragmentArgs) obj;
        if (this.arguments.containsKey("instrumentName") != productPurchaseCashBreakdownSheetFragmentArgs.arguments.containsKey("instrumentName")) {
            return false;
        }
        if (getInstrumentName() == null ? productPurchaseCashBreakdownSheetFragmentArgs.getInstrumentName() != null : !getInstrumentName().equals(productPurchaseCashBreakdownSheetFragmentArgs.getInstrumentName())) {
            return false;
        }
        if (this.arguments.containsKey("portfolioId") != productPurchaseCashBreakdownSheetFragmentArgs.arguments.containsKey("portfolioId")) {
            return false;
        }
        if (getPortfolioId() == null ? productPurchaseCashBreakdownSheetFragmentArgs.getPortfolioId() != null : !getPortfolioId().equals(productPurchaseCashBreakdownSheetFragmentArgs.getPortfolioId())) {
            return false;
        }
        if (this.arguments.containsKey("tradingRulesModel") != productPurchaseCashBreakdownSheetFragmentArgs.arguments.containsKey("tradingRulesModel")) {
            return false;
        }
        return getTradingRulesModel() == null ? productPurchaseCashBreakdownSheetFragmentArgs.getTradingRulesModel() == null : getTradingRulesModel().equals(productPurchaseCashBreakdownSheetFragmentArgs.getTradingRulesModel());
    }

    public int hashCode() {
        return (((((getInstrumentName() != null ? getInstrumentName().hashCode() : 0) + 31) * 31) + (getPortfolioId() != null ? getPortfolioId().hashCode() : 0)) * 31) + (getTradingRulesModel() != null ? getTradingRulesModel().hashCode() : 0);
    }

    public String toString() {
        return "ProductPurchaseCashBreakdownSheetFragmentArgs{instrumentName=" + getInstrumentName() + ", portfolioId=" + getPortfolioId() + ", tradingRulesModel=" + getTradingRulesModel() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ProductPurchaseCashBreakdownSheetFragmentArgs productPurchaseCashBreakdownSheetFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(productPurchaseCashBreakdownSheetFragmentArgs.arguments);
        }

        public Builder(String str, String str2, TradingRulesUIModel.Detailed detailed) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"instrumentName\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("instrumentName", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioId", str2);
            if (detailed == null) {
                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("tradingRulesModel", detailed);
        }

        public ProductPurchaseCashBreakdownSheetFragmentArgs build() {
            return new ProductPurchaseCashBreakdownSheetFragmentArgs(this.arguments);
        }

        public Builder setInstrumentName(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"instrumentName\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("instrumentName", str);
            return this;
        }

        public Builder setPortfolioId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioId", str);
            return this;
        }

        public Builder setTradingRulesModel(TradingRulesUIModel.Detailed detailed) {
            if (detailed == null) {
                throw new IllegalArgumentException("Argument \"tradingRulesModel\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("tradingRulesModel", detailed);
            return this;
        }

        public String getInstrumentName() {
            return (String) this.arguments.get("instrumentName");
        }

        public String getPortfolioId() {
            return (String) this.arguments.get("portfolioId");
        }

        public TradingRulesUIModel.Detailed getTradingRulesModel() {
            return (TradingRulesUIModel.Detailed) this.arguments.get("tradingRulesModel");
        }
    }
}
