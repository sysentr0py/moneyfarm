package com.moneyfarm.sections.certificates.buy.review;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class ProductReviewFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private ProductReviewFragmentArgs() {
        this.arguments = new HashMap();
    }

    private ProductReviewFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static ProductReviewFragmentArgs fromBundle(Bundle bundle) {
        ProductReviewFragmentArgs productReviewFragmentArgs = new ProductReviewFragmentArgs();
        bundle.setClassLoader(ProductReviewFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("certificate")) {
            if (Parcelable.class.isAssignableFrom(DetailedInstrumentEntity.class) || Serializable.class.isAssignableFrom(DetailedInstrumentEntity.class)) {
                DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) bundle.get("certificate");
                if (detailedInstrumentEntity != null) {
                    productReviewFragmentArgs.arguments.put("certificate", detailedInstrumentEntity);
                    if (bundle.containsKey("portfolioId")) {
                        String string = bundle.getString("portfolioId");
                        if (string != null) {
                            productReviewFragmentArgs.arguments.put("portfolioId", string);
                            if (bundle.containsKey("quantity")) {
                                productReviewFragmentArgs.arguments.put("quantity", Integer.valueOf(bundle.getInt("quantity")));
                                if (bundle.containsKey("advisoryFees")) {
                                    if (Parcelable.class.isAssignableFrom(AdvisoryFeesEntity.class) || Serializable.class.isAssignableFrom(AdvisoryFeesEntity.class)) {
                                        productReviewFragmentArgs.arguments.put("advisoryFees", (AdvisoryFeesEntity) bundle.get("advisoryFees"));
                                        return productReviewFragmentArgs;
                                    }
                                    throw new UnsupportedOperationException(AdvisoryFeesEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                                }
                                throw new IllegalArgumentException("Required argument \"advisoryFees\" is missing and does not have an android:defaultValue");
                            }
                            throw new IllegalArgumentException("Required argument \"quantity\" is missing and does not have an android:defaultValue");
                        }
                        throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"certificate\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(DetailedInstrumentEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"certificate\" is missing and does not have an android:defaultValue");
    }

    public static ProductReviewFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        ProductReviewFragmentArgs productReviewFragmentArgs = new ProductReviewFragmentArgs();
        if (savedStateHandle.contains("certificate")) {
            DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) savedStateHandle.get("certificate");
            if (detailedInstrumentEntity != null) {
                productReviewFragmentArgs.arguments.put("certificate", detailedInstrumentEntity);
                if (savedStateHandle.contains("portfolioId")) {
                    String str = (String) savedStateHandle.get("portfolioId");
                    if (str != null) {
                        productReviewFragmentArgs.arguments.put("portfolioId", str);
                        if (savedStateHandle.contains("quantity")) {
                            Integer num = (Integer) savedStateHandle.get("quantity");
                            num.intValue();
                            productReviewFragmentArgs.arguments.put("quantity", num);
                            if (savedStateHandle.contains("advisoryFees")) {
                                productReviewFragmentArgs.arguments.put("advisoryFees", (AdvisoryFeesEntity) savedStateHandle.get("advisoryFees"));
                                return productReviewFragmentArgs;
                            }
                            throw new IllegalArgumentException("Required argument \"advisoryFees\" is missing and does not have an android:defaultValue");
                        }
                        throw new IllegalArgumentException("Required argument \"quantity\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"certificate\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"certificate\" is missing and does not have an android:defaultValue");
    }

    public DetailedInstrumentEntity getCertificate() {
        return (DetailedInstrumentEntity) this.arguments.get("certificate");
    }

    public String getPortfolioId() {
        return (String) this.arguments.get("portfolioId");
    }

    public int getQuantity() {
        return ((Integer) this.arguments.get("quantity")).intValue();
    }

    public AdvisoryFeesEntity getAdvisoryFees() {
        return (AdvisoryFeesEntity) this.arguments.get("advisoryFees");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("certificate")) {
            DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) this.arguments.get("certificate");
            if (Parcelable.class.isAssignableFrom(DetailedInstrumentEntity.class) || detailedInstrumentEntity == null) {
                bundle.putParcelable("certificate", (Parcelable) Parcelable.class.cast(detailedInstrumentEntity));
            } else if (Serializable.class.isAssignableFrom(DetailedInstrumentEntity.class)) {
                bundle.putSerializable("certificate", (Serializable) Serializable.class.cast(detailedInstrumentEntity));
            } else {
                throw new UnsupportedOperationException(DetailedInstrumentEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("portfolioId")) {
            bundle.putString("portfolioId", (String) this.arguments.get("portfolioId"));
        }
        if (this.arguments.containsKey("quantity")) {
            bundle.putInt("quantity", ((Integer) this.arguments.get("quantity")).intValue());
        }
        if (this.arguments.containsKey("advisoryFees")) {
            AdvisoryFeesEntity advisoryFeesEntity = (AdvisoryFeesEntity) this.arguments.get("advisoryFees");
            if (Parcelable.class.isAssignableFrom(AdvisoryFeesEntity.class) || advisoryFeesEntity == null) {
                bundle.putParcelable("advisoryFees", (Parcelable) Parcelable.class.cast(advisoryFeesEntity));
            } else {
                if (Serializable.class.isAssignableFrom(AdvisoryFeesEntity.class)) {
                    bundle.putSerializable("advisoryFees", (Serializable) Serializable.class.cast(advisoryFeesEntity));
                    return bundle;
                }
                throw new UnsupportedOperationException(AdvisoryFeesEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("certificate")) {
            DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) this.arguments.get("certificate");
            if (Parcelable.class.isAssignableFrom(DetailedInstrumentEntity.class) || detailedInstrumentEntity == null) {
                savedStateHandle.set("certificate", (Parcelable) Parcelable.class.cast(detailedInstrumentEntity));
            } else if (Serializable.class.isAssignableFrom(DetailedInstrumentEntity.class)) {
                savedStateHandle.set("certificate", (Serializable) Serializable.class.cast(detailedInstrumentEntity));
            } else {
                throw new UnsupportedOperationException(DetailedInstrumentEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("portfolioId")) {
            savedStateHandle.set("portfolioId", (String) this.arguments.get("portfolioId"));
        }
        if (this.arguments.containsKey("quantity")) {
            Integer num = (Integer) this.arguments.get("quantity");
            num.intValue();
            savedStateHandle.set("quantity", num);
        }
        if (this.arguments.containsKey("advisoryFees")) {
            AdvisoryFeesEntity advisoryFeesEntity = (AdvisoryFeesEntity) this.arguments.get("advisoryFees");
            if (Parcelable.class.isAssignableFrom(AdvisoryFeesEntity.class) || advisoryFeesEntity == null) {
                savedStateHandle.set("advisoryFees", (Parcelable) Parcelable.class.cast(advisoryFeesEntity));
            } else {
                if (Serializable.class.isAssignableFrom(AdvisoryFeesEntity.class)) {
                    savedStateHandle.set("advisoryFees", (Serializable) Serializable.class.cast(advisoryFeesEntity));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(AdvisoryFeesEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        ProductReviewFragmentArgs productReviewFragmentArgs = (ProductReviewFragmentArgs) obj;
        if (this.arguments.containsKey("certificate") != productReviewFragmentArgs.arguments.containsKey("certificate")) {
            return false;
        }
        if (getCertificate() == null ? productReviewFragmentArgs.getCertificate() != null : !getCertificate().equals(productReviewFragmentArgs.getCertificate())) {
            return false;
        }
        if (this.arguments.containsKey("portfolioId") != productReviewFragmentArgs.arguments.containsKey("portfolioId")) {
            return false;
        }
        if (getPortfolioId() == null ? productReviewFragmentArgs.getPortfolioId() != null : !getPortfolioId().equals(productReviewFragmentArgs.getPortfolioId())) {
            return false;
        }
        if (this.arguments.containsKey("quantity") == productReviewFragmentArgs.arguments.containsKey("quantity") && getQuantity() == productReviewFragmentArgs.getQuantity() && this.arguments.containsKey("advisoryFees") == productReviewFragmentArgs.arguments.containsKey("advisoryFees")) {
            return getAdvisoryFees() == null ? productReviewFragmentArgs.getAdvisoryFees() == null : getAdvisoryFees().equals(productReviewFragmentArgs.getAdvisoryFees());
        }
        return false;
    }

    public int hashCode() {
        return (((((((getCertificate() != null ? getCertificate().hashCode() : 0) + 31) * 31) + (getPortfolioId() != null ? getPortfolioId().hashCode() : 0)) * 31) + getQuantity()) * 31) + (getAdvisoryFees() != null ? getAdvisoryFees().hashCode() : 0);
    }

    public String toString() {
        return "ProductReviewFragmentArgs{certificate=" + getCertificate() + ", portfolioId=" + getPortfolioId() + ", quantity=" + getQuantity() + ", advisoryFees=" + getAdvisoryFees() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(ProductReviewFragmentArgs productReviewFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(productReviewFragmentArgs.arguments);
        }

        public Builder(DetailedInstrumentEntity detailedInstrumentEntity, String str, int i, AdvisoryFeesEntity advisoryFeesEntity) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (detailedInstrumentEntity == null) {
                throw new IllegalArgumentException("Argument \"certificate\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("certificate", detailedInstrumentEntity);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioId", str);
            hashMap.put("quantity", Integer.valueOf(i));
            hashMap.put("advisoryFees", advisoryFeesEntity);
        }

        public ProductReviewFragmentArgs build() {
            return new ProductReviewFragmentArgs(this.arguments);
        }

        public Builder setCertificate(DetailedInstrumentEntity detailedInstrumentEntity) {
            if (detailedInstrumentEntity == null) {
                throw new IllegalArgumentException("Argument \"certificate\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("certificate", detailedInstrumentEntity);
            return this;
        }

        public Builder setPortfolioId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioId", str);
            return this;
        }

        public Builder setQuantity(int i) {
            this.arguments.put("quantity", Integer.valueOf(i));
            return this;
        }

        public Builder setAdvisoryFees(AdvisoryFeesEntity advisoryFeesEntity) {
            this.arguments.put("advisoryFees", advisoryFeesEntity);
            return this;
        }

        public DetailedInstrumentEntity getCertificate() {
            return (DetailedInstrumentEntity) this.arguments.get("certificate");
        }

        public String getPortfolioId() {
            return (String) this.arguments.get("portfolioId");
        }

        public int getQuantity() {
            return ((Integer) this.arguments.get("quantity")).intValue();
        }

        public AdvisoryFeesEntity getAdvisoryFees() {
            return (AdvisoryFeesEntity) this.arguments.get("advisoryFees");
        }
    }
}
