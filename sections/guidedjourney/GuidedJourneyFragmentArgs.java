package com.moneyfarm.sections.guidedjourney;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.PlatformEntity;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class GuidedJourneyFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private GuidedJourneyFragmentArgs() {
        this.arguments = new HashMap();
    }

    private GuidedJourneyFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static GuidedJourneyFragmentArgs fromBundle(Bundle bundle) {
        GuidedJourneyFragmentArgs guidedJourneyFragmentArgs = new GuidedJourneyFragmentArgs();
        bundle.setClassLoader(GuidedJourneyFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("platform")) {
            if (Parcelable.class.isAssignableFrom(PlatformEntity.class) || Serializable.class.isAssignableFrom(PlatformEntity.class)) {
                PlatformEntity platformEntity = (PlatformEntity) bundle.get("platform");
                if (platformEntity != null) {
                    guidedJourneyFragmentArgs.arguments.put("platform", platformEntity);
                    if (bundle.containsKey("entryPoint")) {
                        String string = bundle.getString("entryPoint");
                        if (string != null) {
                            guidedJourneyFragmentArgs.arguments.put("entryPoint", string);
                            if (bundle.containsKey("keysPrefix")) {
                                String string2 = bundle.getString("keysPrefix");
                                if (string2 != null) {
                                    guidedJourneyFragmentArgs.arguments.put("keysPrefix", string2);
                                    if (bundle.containsKey(TypedValues.AttributesType.S_TARGET)) {
                                        String string3 = bundle.getString(TypedValues.AttributesType.S_TARGET);
                                        if (string3 != null) {
                                            guidedJourneyFragmentArgs.arguments.put(TypedValues.AttributesType.S_TARGET, string3);
                                            return guidedJourneyFragmentArgs;
                                        }
                                        throw new IllegalArgumentException("Argument \"target\" is marked as non-null but was passed a null value.");
                                    }
                                    throw new IllegalArgumentException("Required argument \"target\" is missing and does not have an android:defaultValue");
                                }
                                throw new IllegalArgumentException("Argument \"keysPrefix\" is marked as non-null but was passed a null value.");
                            }
                            throw new IllegalArgumentException("Required argument \"keysPrefix\" is missing and does not have an android:defaultValue");
                        }
                        throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(PlatformEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"platform\" is missing and does not have an android:defaultValue");
    }

    public static GuidedJourneyFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        GuidedJourneyFragmentArgs guidedJourneyFragmentArgs = new GuidedJourneyFragmentArgs();
        if (savedStateHandle.contains("platform")) {
            PlatformEntity platformEntity = (PlatformEntity) savedStateHandle.get("platform");
            if (platformEntity != null) {
                guidedJourneyFragmentArgs.arguments.put("platform", platformEntity);
                if (savedStateHandle.contains("entryPoint")) {
                    String str = (String) savedStateHandle.get("entryPoint");
                    if (str != null) {
                        guidedJourneyFragmentArgs.arguments.put("entryPoint", str);
                        if (savedStateHandle.contains("keysPrefix")) {
                            String str2 = (String) savedStateHandle.get("keysPrefix");
                            if (str2 != null) {
                                guidedJourneyFragmentArgs.arguments.put("keysPrefix", str2);
                                if (savedStateHandle.contains(TypedValues.AttributesType.S_TARGET)) {
                                    String str3 = (String) savedStateHandle.get(TypedValues.AttributesType.S_TARGET);
                                    if (str3 != null) {
                                        guidedJourneyFragmentArgs.arguments.put(TypedValues.AttributesType.S_TARGET, str3);
                                        return guidedJourneyFragmentArgs;
                                    }
                                    throw new IllegalArgumentException("Argument \"target\" is marked as non-null but was passed a null value.");
                                }
                                throw new IllegalArgumentException("Required argument \"target\" is missing and does not have an android:defaultValue");
                            }
                            throw new IllegalArgumentException("Argument \"keysPrefix\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"keysPrefix\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"platform\" is missing and does not have an android:defaultValue");
    }

    public PlatformEntity getPlatform() {
        return (PlatformEntity) this.arguments.get("platform");
    }

    public String getEntryPoint() {
        return (String) this.arguments.get("entryPoint");
    }

    public String getKeysPrefix() {
        return (String) this.arguments.get("keysPrefix");
    }

    public String getTarget() {
        return (String) this.arguments.get(TypedValues.AttributesType.S_TARGET);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("platform")) {
            PlatformEntity platformEntity = (PlatformEntity) this.arguments.get("platform");
            if (Parcelable.class.isAssignableFrom(PlatformEntity.class) || platformEntity == null) {
                bundle.putParcelable("platform", (Parcelable) Parcelable.class.cast(platformEntity));
            } else if (Serializable.class.isAssignableFrom(PlatformEntity.class)) {
                bundle.putSerializable("platform", (Serializable) Serializable.class.cast(platformEntity));
            } else {
                throw new UnsupportedOperationException(PlatformEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("entryPoint")) {
            bundle.putString("entryPoint", (String) this.arguments.get("entryPoint"));
        }
        if (this.arguments.containsKey("keysPrefix")) {
            bundle.putString("keysPrefix", (String) this.arguments.get("keysPrefix"));
        }
        if (this.arguments.containsKey(TypedValues.AttributesType.S_TARGET)) {
            bundle.putString(TypedValues.AttributesType.S_TARGET, (String) this.arguments.get(TypedValues.AttributesType.S_TARGET));
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("platform")) {
            PlatformEntity platformEntity = (PlatformEntity) this.arguments.get("platform");
            if (Parcelable.class.isAssignableFrom(PlatformEntity.class) || platformEntity == null) {
                savedStateHandle.set("platform", (Parcelable) Parcelable.class.cast(platformEntity));
            } else if (Serializable.class.isAssignableFrom(PlatformEntity.class)) {
                savedStateHandle.set("platform", (Serializable) Serializable.class.cast(platformEntity));
            } else {
                throw new UnsupportedOperationException(PlatformEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("entryPoint")) {
            savedStateHandle.set("entryPoint", (String) this.arguments.get("entryPoint"));
        }
        if (this.arguments.containsKey("keysPrefix")) {
            savedStateHandle.set("keysPrefix", (String) this.arguments.get("keysPrefix"));
        }
        if (this.arguments.containsKey(TypedValues.AttributesType.S_TARGET)) {
            savedStateHandle.set(TypedValues.AttributesType.S_TARGET, (String) this.arguments.get(TypedValues.AttributesType.S_TARGET));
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
        GuidedJourneyFragmentArgs guidedJourneyFragmentArgs = (GuidedJourneyFragmentArgs) obj;
        if (this.arguments.containsKey("platform") != guidedJourneyFragmentArgs.arguments.containsKey("platform")) {
            return false;
        }
        if (getPlatform() == null ? guidedJourneyFragmentArgs.getPlatform() != null : !getPlatform().equals(guidedJourneyFragmentArgs.getPlatform())) {
            return false;
        }
        if (this.arguments.containsKey("entryPoint") != guidedJourneyFragmentArgs.arguments.containsKey("entryPoint")) {
            return false;
        }
        if (getEntryPoint() == null ? guidedJourneyFragmentArgs.getEntryPoint() != null : !getEntryPoint().equals(guidedJourneyFragmentArgs.getEntryPoint())) {
            return false;
        }
        if (this.arguments.containsKey("keysPrefix") != guidedJourneyFragmentArgs.arguments.containsKey("keysPrefix")) {
            return false;
        }
        if (getKeysPrefix() == null ? guidedJourneyFragmentArgs.getKeysPrefix() != null : !getKeysPrefix().equals(guidedJourneyFragmentArgs.getKeysPrefix())) {
            return false;
        }
        if (this.arguments.containsKey(TypedValues.AttributesType.S_TARGET) != guidedJourneyFragmentArgs.arguments.containsKey(TypedValues.AttributesType.S_TARGET)) {
            return false;
        }
        return getTarget() == null ? guidedJourneyFragmentArgs.getTarget() == null : getTarget().equals(guidedJourneyFragmentArgs.getTarget());
    }

    public int hashCode() {
        return (((((((getPlatform() != null ? getPlatform().hashCode() : 0) + 31) * 31) + (getEntryPoint() != null ? getEntryPoint().hashCode() : 0)) * 31) + (getKeysPrefix() != null ? getKeysPrefix().hashCode() : 0)) * 31) + (getTarget() != null ? getTarget().hashCode() : 0);
    }

    public String toString() {
        return "GuidedJourneyFragmentArgs{platform=" + getPlatform() + ", entryPoint=" + getEntryPoint() + ", keysPrefix=" + getKeysPrefix() + ", target=" + getTarget() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(GuidedJourneyFragmentArgs guidedJourneyFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(guidedJourneyFragmentArgs.arguments);
        }

        public Builder(PlatformEntity platformEntity, String str, String str2, String str3) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (platformEntity == null) {
                throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("platform", platformEntity);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("entryPoint", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"keysPrefix\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("keysPrefix", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"target\" is marked as non-null but was passed a null value.");
            }
            hashMap.put(TypedValues.AttributesType.S_TARGET, str3);
        }

        public GuidedJourneyFragmentArgs build() {
            return new GuidedJourneyFragmentArgs(this.arguments);
        }

        public Builder setPlatform(PlatformEntity platformEntity) {
            if (platformEntity == null) {
                throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("platform", platformEntity);
            return this;
        }

        public Builder setEntryPoint(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("entryPoint", str);
            return this;
        }

        public Builder setKeysPrefix(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"keysPrefix\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("keysPrefix", str);
            return this;
        }

        public Builder setTarget(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"target\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(TypedValues.AttributesType.S_TARGET, str);
            return this;
        }

        public PlatformEntity getPlatform() {
            return (PlatformEntity) this.arguments.get("platform");
        }

        public String getEntryPoint() {
            return (String) this.arguments.get("entryPoint");
        }

        public String getKeysPrefix() {
            return (String) this.arguments.get("keysPrefix");
        }

        public String getTarget() {
            return (String) this.arguments.get(TypedValues.AttributesType.S_TARGET);
        }
    }
}
