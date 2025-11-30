package com.moneyfarm.sections.instrument.trading.recurring;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentTradingRecurringOrderResultFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentTradingRecurringOrderResultFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentTradingRecurringOrderResultFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentTradingRecurringOrderResultFragmentArgs fromBundle(Bundle bundle) {
        InstrumentTradingRecurringOrderResultFragmentArgs instrumentTradingRecurringOrderResultFragmentArgs = new InstrumentTradingRecurringOrderResultFragmentArgs();
        bundle.setClassLoader(InstrumentTradingRecurringOrderResultFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("uiModel")) {
            if (Parcelable.class.isAssignableFrom(RecurringOrderResultUIModel.class) || Serializable.class.isAssignableFrom(RecurringOrderResultUIModel.class)) {
                RecurringOrderResultUIModel recurringOrderResultUIModel = (RecurringOrderResultUIModel) bundle.get("uiModel");
                if (recurringOrderResultUIModel != null) {
                    instrumentTradingRecurringOrderResultFragmentArgs.arguments.put("uiModel", recurringOrderResultUIModel);
                    return instrumentTradingRecurringOrderResultFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"uiModel\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(RecurringOrderResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"uiModel\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentTradingRecurringOrderResultFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentTradingRecurringOrderResultFragmentArgs instrumentTradingRecurringOrderResultFragmentArgs = new InstrumentTradingRecurringOrderResultFragmentArgs();
        if (savedStateHandle.contains("uiModel")) {
            RecurringOrderResultUIModel recurringOrderResultUIModel = (RecurringOrderResultUIModel) savedStateHandle.get("uiModel");
            if (recurringOrderResultUIModel != null) {
                instrumentTradingRecurringOrderResultFragmentArgs.arguments.put("uiModel", recurringOrderResultUIModel);
                return instrumentTradingRecurringOrderResultFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"uiModel\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"uiModel\" is missing and does not have an android:defaultValue");
    }

    public RecurringOrderResultUIModel getUiModel() {
        return (RecurringOrderResultUIModel) this.arguments.get("uiModel");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("uiModel")) {
            RecurringOrderResultUIModel recurringOrderResultUIModel = (RecurringOrderResultUIModel) this.arguments.get("uiModel");
            if (Parcelable.class.isAssignableFrom(RecurringOrderResultUIModel.class) || recurringOrderResultUIModel == null) {
                bundle.putParcelable("uiModel", (Parcelable) Parcelable.class.cast(recurringOrderResultUIModel));
            } else {
                if (Serializable.class.isAssignableFrom(RecurringOrderResultUIModel.class)) {
                    bundle.putSerializable("uiModel", (Serializable) Serializable.class.cast(recurringOrderResultUIModel));
                    return bundle;
                }
                throw new UnsupportedOperationException(RecurringOrderResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("uiModel")) {
            RecurringOrderResultUIModel recurringOrderResultUIModel = (RecurringOrderResultUIModel) this.arguments.get("uiModel");
            if (Parcelable.class.isAssignableFrom(RecurringOrderResultUIModel.class) || recurringOrderResultUIModel == null) {
                savedStateHandle.set("uiModel", (Parcelable) Parcelable.class.cast(recurringOrderResultUIModel));
            } else {
                if (Serializable.class.isAssignableFrom(RecurringOrderResultUIModel.class)) {
                    savedStateHandle.set("uiModel", (Serializable) Serializable.class.cast(recurringOrderResultUIModel));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(RecurringOrderResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentTradingRecurringOrderResultFragmentArgs instrumentTradingRecurringOrderResultFragmentArgs = (InstrumentTradingRecurringOrderResultFragmentArgs) obj;
        if (this.arguments.containsKey("uiModel") != instrumentTradingRecurringOrderResultFragmentArgs.arguments.containsKey("uiModel")) {
            return false;
        }
        return getUiModel() == null ? instrumentTradingRecurringOrderResultFragmentArgs.getUiModel() == null : getUiModel().equals(instrumentTradingRecurringOrderResultFragmentArgs.getUiModel());
    }

    public int hashCode() {
        return 31 + (getUiModel() != null ? getUiModel().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentTradingRecurringOrderResultFragmentArgs{uiModel=" + getUiModel() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentTradingRecurringOrderResultFragmentArgs instrumentTradingRecurringOrderResultFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentTradingRecurringOrderResultFragmentArgs.arguments);
        }

        public Builder(RecurringOrderResultUIModel recurringOrderResultUIModel) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (recurringOrderResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"uiModel\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("uiModel", recurringOrderResultUIModel);
        }

        public InstrumentTradingRecurringOrderResultFragmentArgs build() {
            return new InstrumentTradingRecurringOrderResultFragmentArgs(this.arguments);
        }

        public Builder setUiModel(RecurringOrderResultUIModel recurringOrderResultUIModel) {
            if (recurringOrderResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"uiModel\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("uiModel", recurringOrderResultUIModel);
            return this;
        }

        public RecurringOrderResultUIModel getUiModel() {
            return (RecurringOrderResultUIModel) this.arguments.get("uiModel");
        }
    }
}
