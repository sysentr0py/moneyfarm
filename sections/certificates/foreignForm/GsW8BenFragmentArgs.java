package com.moneyfarm.sections.certificates.foreignForm;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class GsW8BenFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private GsW8BenFragmentArgs() {
        this.arguments = new HashMap();
    }

    private GsW8BenFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static GsW8BenFragmentArgs fromBundle(Bundle bundle) {
        GsW8BenFragmentArgs gsW8BenFragmentArgs = new GsW8BenFragmentArgs();
        bundle.setClassLoader(GsW8BenFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("source")) {
            if (Parcelable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class) || Serializable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class)) {
                ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = (ForeignTaxFormActivity.ForeignTaxSource) bundle.get("source");
                if (foreignTaxSource != null) {
                    gsW8BenFragmentArgs.arguments.put("source", foreignTaxSource);
                    return gsW8BenFragmentArgs;
                }
                throw new IllegalArgumentException("Argument \"source\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(ForeignTaxFormActivity.ForeignTaxSource.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"source\" is missing and does not have an android:defaultValue");
    }

    public static GsW8BenFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        GsW8BenFragmentArgs gsW8BenFragmentArgs = new GsW8BenFragmentArgs();
        if (savedStateHandle.contains("source")) {
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = (ForeignTaxFormActivity.ForeignTaxSource) savedStateHandle.get("source");
            if (foreignTaxSource != null) {
                gsW8BenFragmentArgs.arguments.put("source", foreignTaxSource);
                return gsW8BenFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"source\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"source\" is missing and does not have an android:defaultValue");
    }

    public ForeignTaxFormActivity.ForeignTaxSource getSource() {
        return (ForeignTaxFormActivity.ForeignTaxSource) this.arguments.get("source");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("source")) {
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = (ForeignTaxFormActivity.ForeignTaxSource) this.arguments.get("source");
            if (Parcelable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class) || foreignTaxSource == null) {
                bundle.putParcelable("source", (Parcelable) Parcelable.class.cast(foreignTaxSource));
            } else {
                if (Serializable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class)) {
                    bundle.putSerializable("source", (Serializable) Serializable.class.cast(foreignTaxSource));
                    return bundle;
                }
                throw new UnsupportedOperationException(ForeignTaxFormActivity.ForeignTaxSource.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("source")) {
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = (ForeignTaxFormActivity.ForeignTaxSource) this.arguments.get("source");
            if (Parcelable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class) || foreignTaxSource == null) {
                savedStateHandle.set("source", (Parcelable) Parcelable.class.cast(foreignTaxSource));
            } else {
                if (Serializable.class.isAssignableFrom(ForeignTaxFormActivity.ForeignTaxSource.class)) {
                    savedStateHandle.set("source", (Serializable) Serializable.class.cast(foreignTaxSource));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(ForeignTaxFormActivity.ForeignTaxSource.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        GsW8BenFragmentArgs gsW8BenFragmentArgs = (GsW8BenFragmentArgs) obj;
        if (this.arguments.containsKey("source") != gsW8BenFragmentArgs.arguments.containsKey("source")) {
            return false;
        }
        return getSource() == null ? gsW8BenFragmentArgs.getSource() == null : getSource().equals(gsW8BenFragmentArgs.getSource());
    }

    public int hashCode() {
        return 31 + (getSource() != null ? getSource().hashCode() : 0);
    }

    public String toString() {
        return "GsW8BenFragmentArgs{source=" + getSource() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(GsW8BenFragmentArgs gsW8BenFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(gsW8BenFragmentArgs.arguments);
        }

        public Builder(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (foreignTaxSource == null) {
                throw new IllegalArgumentException("Argument \"source\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("source", foreignTaxSource);
        }

        public GsW8BenFragmentArgs build() {
            return new GsW8BenFragmentArgs(this.arguments);
        }

        public Builder setSource(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource) {
            if (foreignTaxSource == null) {
                throw new IllegalArgumentException("Argument \"source\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("source", foreignTaxSource);
            return this;
        }

        public ForeignTaxFormActivity.ForeignTaxSource getSource() {
            return (ForeignTaxFormActivity.ForeignTaxSource) this.arguments.get("source");
        }
    }
}
