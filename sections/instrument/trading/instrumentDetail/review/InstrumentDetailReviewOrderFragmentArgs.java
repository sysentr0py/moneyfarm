package com.moneyfarm.sections.instrument.trading.instrumentDetail.review;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailReviewOrderFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailReviewOrderFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailReviewOrderFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailReviewOrderFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailReviewOrderFragmentArgs instrumentDetailReviewOrderFragmentArgs = new InstrumentDetailReviewOrderFragmentArgs();
        bundle.setClassLoader(InstrumentDetailReviewOrderFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("portfolioType")) {
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) bundle.get("portfolioType");
                if (portfolioTypeEntity != null) {
                    instrumentDetailReviewOrderFragmentArgs.arguments.put("portfolioType", portfolioTypeEntity);
                    if (bundle.containsKey("isRecurring")) {
                        instrumentDetailReviewOrderFragmentArgs.arguments.put("isRecurring", Boolean.valueOf(bundle.getBoolean("isRecurring")));
                        return instrumentDetailReviewOrderFragmentArgs;
                    }
                    throw new IllegalArgumentException("Required argument \"isRecurring\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioType\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailReviewOrderFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailReviewOrderFragmentArgs instrumentDetailReviewOrderFragmentArgs = new InstrumentDetailReviewOrderFragmentArgs();
        if (savedStateHandle.contains("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) savedStateHandle.get("portfolioType");
            if (portfolioTypeEntity != null) {
                instrumentDetailReviewOrderFragmentArgs.arguments.put("portfolioType", portfolioTypeEntity);
                if (savedStateHandle.contains("isRecurring")) {
                    Boolean bool = (Boolean) savedStateHandle.get("isRecurring");
                    bool.booleanValue();
                    instrumentDetailReviewOrderFragmentArgs.arguments.put("isRecurring", bool);
                    return instrumentDetailReviewOrderFragmentArgs;
                }
                throw new IllegalArgumentException("Required argument \"isRecurring\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioType\" is missing and does not have an android:defaultValue");
    }

    public PortfolioTypeEntity getPortfolioType() {
        return (PortfolioTypeEntity) this.arguments.get("portfolioType");
    }

    public boolean getIsRecurring() {
        return ((Boolean) this.arguments.get("isRecurring")).booleanValue();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) this.arguments.get("portfolioType");
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || portfolioTypeEntity == null) {
                bundle.putParcelable("portfolioType", (Parcelable) Parcelable.class.cast(portfolioTypeEntity));
            } else if (Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                bundle.putSerializable("portfolioType", (Serializable) Serializable.class.cast(portfolioTypeEntity));
            } else {
                throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("isRecurring")) {
            bundle.putBoolean("isRecurring", ((Boolean) this.arguments.get("isRecurring")).booleanValue());
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) this.arguments.get("portfolioType");
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || portfolioTypeEntity == null) {
                savedStateHandle.set("portfolioType", (Parcelable) Parcelable.class.cast(portfolioTypeEntity));
            } else if (Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                savedStateHandle.set("portfolioType", (Serializable) Serializable.class.cast(portfolioTypeEntity));
            } else {
                throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("isRecurring")) {
            Boolean bool = (Boolean) this.arguments.get("isRecurring");
            bool.booleanValue();
            savedStateHandle.set("isRecurring", bool);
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
        InstrumentDetailReviewOrderFragmentArgs instrumentDetailReviewOrderFragmentArgs = (InstrumentDetailReviewOrderFragmentArgs) obj;
        if (this.arguments.containsKey("portfolioType") != instrumentDetailReviewOrderFragmentArgs.arguments.containsKey("portfolioType")) {
            return false;
        }
        if (getPortfolioType() == null ? instrumentDetailReviewOrderFragmentArgs.getPortfolioType() == null : getPortfolioType().equals(instrumentDetailReviewOrderFragmentArgs.getPortfolioType())) {
            return this.arguments.containsKey("isRecurring") == instrumentDetailReviewOrderFragmentArgs.arguments.containsKey("isRecurring") && getIsRecurring() == instrumentDetailReviewOrderFragmentArgs.getIsRecurring();
        }
        return false;
    }

    public int hashCode() {
        return (((getPortfolioType() != null ? getPortfolioType().hashCode() : 0) + 31) * 31) + (getIsRecurring() ? 1 : 0);
    }

    public String toString() {
        return "InstrumentDetailReviewOrderFragmentArgs{portfolioType=" + getPortfolioType() + ", isRecurring=" + getIsRecurring() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailReviewOrderFragmentArgs instrumentDetailReviewOrderFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailReviewOrderFragmentArgs.arguments);
        }

        public Builder(PortfolioTypeEntity portfolioTypeEntity, boolean z) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioType", portfolioTypeEntity);
            hashMap.put("isRecurring", Boolean.valueOf(z));
        }

        public InstrumentDetailReviewOrderFragmentArgs build() {
            return new InstrumentDetailReviewOrderFragmentArgs(this.arguments);
        }

        public Builder setPortfolioType(PortfolioTypeEntity portfolioTypeEntity) {
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioType", portfolioTypeEntity);
            return this;
        }

        public Builder setIsRecurring(boolean z) {
            this.arguments.put("isRecurring", Boolean.valueOf(z));
            return this;
        }

        public PortfolioTypeEntity getPortfolioType() {
            return (PortfolioTypeEntity) this.arguments.get("portfolioType");
        }

        public boolean getIsRecurring() {
            return ((Boolean) this.arguments.get("isRecurring")).booleanValue();
        }
    }
}
