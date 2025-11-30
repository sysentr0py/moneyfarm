package com.moneyfarm.sections.certificates.buy.totalEstimate;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ProductPurchaseEstimateSheetFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ProductPurchaseEstimateSheetFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ProductPurchaseEstimateSheetFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ProductPurchaseEstimateSheetFragmentArgs fromBundle(Bundle bundle) {
        ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs = new ProductPurchaseEstimateSheetFragmentArgs();
        bundle.setClassLoader(ProductPurchaseEstimateSheetFragmentArgs.class.getClassLoader());
        if (bundle.containsKey(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)) {
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || Serializable.class.isAssignableFrom(BigDecimal.class)) {
                BigDecimal bigDecimal = (BigDecimal) bundle.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
                if (bigDecimal != null) {
                    productPurchaseEstimateSheetFragmentArgs.arguments.put(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, bigDecimal);
                    if (bundle.containsKey("advisoryFeeAmount")) {
                        if (Parcelable.class.isAssignableFrom(BigDecimal.class) || Serializable.class.isAssignableFrom(BigDecimal.class)) {
                            BigDecimal bigDecimal2 = (BigDecimal) bundle.get("advisoryFeeAmount");
                            if (bigDecimal2 != null) {
                                productPurchaseEstimateSheetFragmentArgs.arguments.put("advisoryFeeAmount", bigDecimal2);
                                if (bundle.containsKey("estimatedTotal")) {
                                    if (Parcelable.class.isAssignableFrom(BigDecimal.class) || Serializable.class.isAssignableFrom(BigDecimal.class)) {
                                        BigDecimal bigDecimal3 = (BigDecimal) bundle.get("estimatedTotal");
                                        if (bigDecimal3 != null) {
                                            productPurchaseEstimateSheetFragmentArgs.arguments.put("estimatedTotal", bigDecimal3);
                                            return productPurchaseEstimateSheetFragmentArgs;
                                        }
                                        throw new IllegalArgumentException("Argument \"estimatedTotal\" is marked as non-null but was passed a null value.");
                                    }
                                    throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                                }
                                throw new IllegalArgumentException("Required argument \"estimatedTotal\" is missing and does not have an android:defaultValue");
                            }
                            throw new IllegalArgumentException("Argument \"advisoryFeeAmount\" is marked as non-null but was passed a null value.");
                        }
                        throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    throw new IllegalArgumentException("Required argument \"advisoryFeeAmount\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"amount\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"amount\" is missing and does not have an android:defaultValue");
    }

    public static ProductPurchaseEstimateSheetFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs = new ProductPurchaseEstimateSheetFragmentArgs();
        if (savedStateHandle.contains(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)) {
            BigDecimal bigDecimal = (BigDecimal) savedStateHandle.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
            if (bigDecimal != null) {
                productPurchaseEstimateSheetFragmentArgs.arguments.put(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, bigDecimal);
                if (savedStateHandle.contains("advisoryFeeAmount")) {
                    BigDecimal bigDecimal2 = (BigDecimal) savedStateHandle.get("advisoryFeeAmount");
                    if (bigDecimal2 != null) {
                        productPurchaseEstimateSheetFragmentArgs.arguments.put("advisoryFeeAmount", bigDecimal2);
                        if (savedStateHandle.contains("estimatedTotal")) {
                            BigDecimal bigDecimal3 = (BigDecimal) savedStateHandle.get("estimatedTotal");
                            if (bigDecimal3 != null) {
                                productPurchaseEstimateSheetFragmentArgs.arguments.put("estimatedTotal", bigDecimal3);
                                return productPurchaseEstimateSheetFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"estimatedTotal\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"estimatedTotal\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"advisoryFeeAmount\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"advisoryFeeAmount\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"amount\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"amount\" is missing and does not have an android:defaultValue");
    }

    public BigDecimal getAmount() {
        return (BigDecimal) this.arguments.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
    }

    public BigDecimal getAdvisoryFeeAmount() {
        return (BigDecimal) this.arguments.get("advisoryFeeAmount");
    }

    public BigDecimal getEstimatedTotal() {
        return (BigDecimal) this.arguments.get("estimatedTotal");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                bundle.putParcelable(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, (Parcelable) Parcelable.class.cast(bigDecimal));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                bundle.putSerializable(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, (Serializable) Serializable.class.cast(bigDecimal));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("advisoryFeeAmount")) {
            BigDecimal bigDecimal2 = (BigDecimal) this.arguments.get("advisoryFeeAmount");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal2 == null) {
                bundle.putParcelable("advisoryFeeAmount", (Parcelable) Parcelable.class.cast(bigDecimal2));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                bundle.putSerializable("advisoryFeeAmount", (Serializable) Serializable.class.cast(bigDecimal2));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("estimatedTotal")) {
            BigDecimal bigDecimal3 = (BigDecimal) this.arguments.get("estimatedTotal");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal3 == null) {
                bundle.putParcelable("estimatedTotal", (Parcelable) Parcelable.class.cast(bigDecimal3));
            } else {
                if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                    bundle.putSerializable("estimatedTotal", (Serializable) Serializable.class.cast(bigDecimal3));
                    return bundle;
                }
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                savedStateHandle.set(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, (Parcelable) Parcelable.class.cast(bigDecimal));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                savedStateHandle.set(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, (Serializable) Serializable.class.cast(bigDecimal));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("advisoryFeeAmount")) {
            BigDecimal bigDecimal2 = (BigDecimal) this.arguments.get("advisoryFeeAmount");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal2 == null) {
                savedStateHandle.set("advisoryFeeAmount", (Parcelable) Parcelable.class.cast(bigDecimal2));
            } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                savedStateHandle.set("advisoryFeeAmount", (Serializable) Serializable.class.cast(bigDecimal2));
            } else {
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("estimatedTotal")) {
            BigDecimal bigDecimal3 = (BigDecimal) this.arguments.get("estimatedTotal");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal3 == null) {
                savedStateHandle.set("estimatedTotal", (Parcelable) Parcelable.class.cast(bigDecimal3));
            } else {
                if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                    savedStateHandle.set("estimatedTotal", (Serializable) Serializable.class.cast(bigDecimal3));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs = (ProductPurchaseEstimateSheetFragmentArgs) obj;
        if (this.arguments.containsKey(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT) != productPurchaseEstimateSheetFragmentArgs.arguments.containsKey(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)) {
            return false;
        }
        if (getAmount() == null ? productPurchaseEstimateSheetFragmentArgs.getAmount() != null : !getAmount().equals(productPurchaseEstimateSheetFragmentArgs.getAmount())) {
            return false;
        }
        if (this.arguments.containsKey("advisoryFeeAmount") != productPurchaseEstimateSheetFragmentArgs.arguments.containsKey("advisoryFeeAmount")) {
            return false;
        }
        if (getAdvisoryFeeAmount() == null ? productPurchaseEstimateSheetFragmentArgs.getAdvisoryFeeAmount() != null : !getAdvisoryFeeAmount().equals(productPurchaseEstimateSheetFragmentArgs.getAdvisoryFeeAmount())) {
            return false;
        }
        if (this.arguments.containsKey("estimatedTotal") != productPurchaseEstimateSheetFragmentArgs.arguments.containsKey("estimatedTotal")) {
            return false;
        }
        return getEstimatedTotal() == null ? productPurchaseEstimateSheetFragmentArgs.getEstimatedTotal() == null : getEstimatedTotal().equals(productPurchaseEstimateSheetFragmentArgs.getEstimatedTotal());
    }

    public int hashCode() {
        return (((((getAmount() != null ? getAmount().hashCode() : 0) + 31) * 31) + (getAdvisoryFeeAmount() != null ? getAdvisoryFeeAmount().hashCode() : 0)) * 31) + (getEstimatedTotal() != null ? getEstimatedTotal().hashCode() : 0);
    }

    public String toString() {
        return "ProductPurchaseEstimateSheetFragmentArgs{amount=" + getAmount() + ", advisoryFeeAmount=" + getAdvisoryFeeAmount() + ", estimatedTotal=" + getEstimatedTotal() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ProductPurchaseEstimateSheetFragmentArgs productPurchaseEstimateSheetFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(productPurchaseEstimateSheetFragmentArgs.arguments);
        }

        public Builder(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"amount\" is marked as non-null but was passed a null value.");
            }
            hashMap.put(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, bigDecimal);
            if (bigDecimal2 == null) {
                throw new IllegalArgumentException("Argument \"advisoryFeeAmount\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("advisoryFeeAmount", bigDecimal2);
            if (bigDecimal3 == null) {
                throw new IllegalArgumentException("Argument \"estimatedTotal\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("estimatedTotal", bigDecimal3);
        }

        public ProductPurchaseEstimateSheetFragmentArgs build() {
            return new ProductPurchaseEstimateSheetFragmentArgs(this.arguments);
        }

        public Builder setAmount(BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"amount\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, bigDecimal);
            return this;
        }

        public Builder setAdvisoryFeeAmount(BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"advisoryFeeAmount\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("advisoryFeeAmount", bigDecimal);
            return this;
        }

        public Builder setEstimatedTotal(BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"estimatedTotal\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("estimatedTotal", bigDecimal);
            return this;
        }

        public BigDecimal getAmount() {
            return (BigDecimal) this.arguments.get(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT);
        }

        public BigDecimal getAdvisoryFeeAmount() {
            return (BigDecimal) this.arguments.get("advisoryFeeAmount");
        }

        public BigDecimal getEstimatedTotal() {
            return (BigDecimal) this.arguments.get("estimatedTotal");
        }
    }
}
