package com.moneyfarm.sections.instrument.trading.recurring;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentTradingRecurringScheduleFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentTradingRecurringScheduleFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentTradingRecurringScheduleFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentTradingRecurringScheduleFragmentArgs fromBundle(Bundle bundle) {
        InstrumentTradingRecurringScheduleFragmentArgs instrumentTradingRecurringScheduleFragmentArgs = new InstrumentTradingRecurringScheduleFragmentArgs();
        bundle.setClassLoader(InstrumentTradingRecurringScheduleFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("portfolioType")) {
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) bundle.get("portfolioType");
                if (portfolioTypeEntity != null) {
                    instrumentTradingRecurringScheduleFragmentArgs.arguments.put("portfolioType", portfolioTypeEntity);
                    return instrumentTradingRecurringScheduleFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioType\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentTradingRecurringScheduleFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentTradingRecurringScheduleFragmentArgs instrumentTradingRecurringScheduleFragmentArgs = new InstrumentTradingRecurringScheduleFragmentArgs();
        if (savedStateHandle.contains("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) savedStateHandle.get("portfolioType");
            if (portfolioTypeEntity != null) {
                instrumentTradingRecurringScheduleFragmentArgs.arguments.put("portfolioType", portfolioTypeEntity);
                return instrumentTradingRecurringScheduleFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioType\" is missing and does not have an android:defaultValue");
    }

    public PortfolioTypeEntity getPortfolioType() {
        return (PortfolioTypeEntity) this.arguments.get("portfolioType");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) this.arguments.get("portfolioType");
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || portfolioTypeEntity == null) {
                bundle.putParcelable("portfolioType", (Parcelable) Parcelable.class.cast(portfolioTypeEntity));
            } else {
                if (Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                    bundle.putSerializable("portfolioType", (Serializable) Serializable.class.cast(portfolioTypeEntity));
                    return bundle;
                }
                throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("portfolioType")) {
            PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) this.arguments.get("portfolioType");
            if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || portfolioTypeEntity == null) {
                savedStateHandle.set("portfolioType", (Parcelable) Parcelable.class.cast(portfolioTypeEntity));
            } else {
                if (Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                    savedStateHandle.set("portfolioType", (Serializable) Serializable.class.cast(portfolioTypeEntity));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentTradingRecurringScheduleFragmentArgs instrumentTradingRecurringScheduleFragmentArgs = (InstrumentTradingRecurringScheduleFragmentArgs) obj;
        if (this.arguments.containsKey("portfolioType") != instrumentTradingRecurringScheduleFragmentArgs.arguments.containsKey("portfolioType")) {
            return false;
        }
        return getPortfolioType() == null ? instrumentTradingRecurringScheduleFragmentArgs.getPortfolioType() == null : getPortfolioType().equals(instrumentTradingRecurringScheduleFragmentArgs.getPortfolioType());
    }

    public int hashCode() {
        return 31 + (getPortfolioType() != null ? getPortfolioType().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentTradingRecurringScheduleFragmentArgs{portfolioType=" + getPortfolioType() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentTradingRecurringScheduleFragmentArgs instrumentTradingRecurringScheduleFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentTradingRecurringScheduleFragmentArgs.arguments);
        }

        public Builder(PortfolioTypeEntity portfolioTypeEntity) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioType", portfolioTypeEntity);
        }

        public InstrumentTradingRecurringScheduleFragmentArgs build() {
            return new InstrumentTradingRecurringScheduleFragmentArgs(this.arguments);
        }

        public Builder setPortfolioType(PortfolioTypeEntity portfolioTypeEntity) {
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioType", portfolioTypeEntity);
            return this;
        }

        public PortfolioTypeEntity getPortfolioType() {
            return (PortfolioTypeEntity) this.arguments.get("portfolioType");
        }
    }
}
