package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import java.io.Serializable;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailExpireOrderFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentDetailExpireOrderFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentDetailExpireOrderFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentDetailExpireOrderFragmentArgs fromBundle(Bundle bundle) {
        InstrumentDetailExpireOrderFragmentArgs instrumentDetailExpireOrderFragmentArgs = new InstrumentDetailExpireOrderFragmentArgs();
        bundle.setClassLoader(InstrumentDetailExpireOrderFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("initialSelection")) {
            if (Parcelable.class.isAssignableFrom(OrderExpiryConfigModel.class) || Serializable.class.isAssignableFrom(OrderExpiryConfigModel.class)) {
                OrderExpiryConfigModel orderExpiryConfigModel = (OrderExpiryConfigModel) bundle.get("initialSelection");
                if (orderExpiryConfigModel != null) {
                    instrumentDetailExpireOrderFragmentArgs.arguments.put("initialSelection", orderExpiryConfigModel);
                    if (bundle.containsKey("assetType")) {
                        if (Parcelable.class.isAssignableFrom(AssetTypeEntity.class) || Serializable.class.isAssignableFrom(AssetTypeEntity.class)) {
                            AssetTypeEntity assetTypeEntity = (AssetTypeEntity) bundle.get("assetType");
                            if (assetTypeEntity != null) {
                                instrumentDetailExpireOrderFragmentArgs.arguments.put("assetType", assetTypeEntity);
                                return instrumentDetailExpireOrderFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
                        }
                        throw new UnsupportedOperationException(AssetTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    throw new IllegalArgumentException("Required argument \"assetType\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(OrderExpiryConfigModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"initialSelection\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentDetailExpireOrderFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentDetailExpireOrderFragmentArgs instrumentDetailExpireOrderFragmentArgs = new InstrumentDetailExpireOrderFragmentArgs();
        if (savedStateHandle.contains("initialSelection")) {
            OrderExpiryConfigModel orderExpiryConfigModel = (OrderExpiryConfigModel) savedStateHandle.get("initialSelection");
            if (orderExpiryConfigModel != null) {
                instrumentDetailExpireOrderFragmentArgs.arguments.put("initialSelection", orderExpiryConfigModel);
                if (savedStateHandle.contains("assetType")) {
                    AssetTypeEntity assetTypeEntity = (AssetTypeEntity) savedStateHandle.get("assetType");
                    if (assetTypeEntity != null) {
                        instrumentDetailExpireOrderFragmentArgs.arguments.put("assetType", assetTypeEntity);
                        return instrumentDetailExpireOrderFragmentArgs;
                    }
                    throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"assetType\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"initialSelection\" is missing and does not have an android:defaultValue");
    }

    public OrderExpiryConfigModel getInitialSelection() {
        return (OrderExpiryConfigModel) this.arguments.get("initialSelection");
    }

    public AssetTypeEntity getAssetType() {
        return (AssetTypeEntity) this.arguments.get("assetType");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("initialSelection")) {
            OrderExpiryConfigModel orderExpiryConfigModel = (OrderExpiryConfigModel) this.arguments.get("initialSelection");
            if (Parcelable.class.isAssignableFrom(OrderExpiryConfigModel.class) || orderExpiryConfigModel == null) {
                bundle.putParcelable("initialSelection", (Parcelable) Parcelable.class.cast(orderExpiryConfigModel));
            } else if (Serializable.class.isAssignableFrom(OrderExpiryConfigModel.class)) {
                bundle.putSerializable("initialSelection", (Serializable) Serializable.class.cast(orderExpiryConfigModel));
            } else {
                throw new UnsupportedOperationException(OrderExpiryConfigModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("assetType")) {
            AssetTypeEntity assetTypeEntity = (AssetTypeEntity) this.arguments.get("assetType");
            if (Parcelable.class.isAssignableFrom(AssetTypeEntity.class) || assetTypeEntity == null) {
                bundle.putParcelable("assetType", (Parcelable) Parcelable.class.cast(assetTypeEntity));
            } else {
                if (Serializable.class.isAssignableFrom(AssetTypeEntity.class)) {
                    bundle.putSerializable("assetType", (Serializable) Serializable.class.cast(assetTypeEntity));
                    return bundle;
                }
                throw new UnsupportedOperationException(AssetTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("initialSelection")) {
            OrderExpiryConfigModel orderExpiryConfigModel = (OrderExpiryConfigModel) this.arguments.get("initialSelection");
            if (Parcelable.class.isAssignableFrom(OrderExpiryConfigModel.class) || orderExpiryConfigModel == null) {
                savedStateHandle.set("initialSelection", (Parcelable) Parcelable.class.cast(orderExpiryConfigModel));
            } else if (Serializable.class.isAssignableFrom(OrderExpiryConfigModel.class)) {
                savedStateHandle.set("initialSelection", (Serializable) Serializable.class.cast(orderExpiryConfigModel));
            } else {
                throw new UnsupportedOperationException(OrderExpiryConfigModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("assetType")) {
            AssetTypeEntity assetTypeEntity = (AssetTypeEntity) this.arguments.get("assetType");
            if (Parcelable.class.isAssignableFrom(AssetTypeEntity.class) || assetTypeEntity == null) {
                savedStateHandle.set("assetType", (Parcelable) Parcelable.class.cast(assetTypeEntity));
            } else {
                if (Serializable.class.isAssignableFrom(AssetTypeEntity.class)) {
                    savedStateHandle.set("assetType", (Serializable) Serializable.class.cast(assetTypeEntity));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(AssetTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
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
        InstrumentDetailExpireOrderFragmentArgs instrumentDetailExpireOrderFragmentArgs = (InstrumentDetailExpireOrderFragmentArgs) obj;
        if (this.arguments.containsKey("initialSelection") != instrumentDetailExpireOrderFragmentArgs.arguments.containsKey("initialSelection")) {
            return false;
        }
        if (getInitialSelection() == null ? instrumentDetailExpireOrderFragmentArgs.getInitialSelection() != null : !getInitialSelection().equals(instrumentDetailExpireOrderFragmentArgs.getInitialSelection())) {
            return false;
        }
        if (this.arguments.containsKey("assetType") != instrumentDetailExpireOrderFragmentArgs.arguments.containsKey("assetType")) {
            return false;
        }
        return getAssetType() == null ? instrumentDetailExpireOrderFragmentArgs.getAssetType() == null : getAssetType().equals(instrumentDetailExpireOrderFragmentArgs.getAssetType());
    }

    public int hashCode() {
        return (((getInitialSelection() != null ? getInitialSelection().hashCode() : 0) + 31) * 31) + (getAssetType() != null ? getAssetType().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentDetailExpireOrderFragmentArgs{initialSelection=" + getInitialSelection() + ", assetType=" + getAssetType() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentDetailExpireOrderFragmentArgs instrumentDetailExpireOrderFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentDetailExpireOrderFragmentArgs.arguments);
        }

        public Builder(OrderExpiryConfigModel orderExpiryConfigModel, AssetTypeEntity assetTypeEntity) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (orderExpiryConfigModel == null) {
                throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("initialSelection", orderExpiryConfigModel);
            if (assetTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("assetType", assetTypeEntity);
        }

        public InstrumentDetailExpireOrderFragmentArgs build() {
            return new InstrumentDetailExpireOrderFragmentArgs(this.arguments);
        }

        public Builder setInitialSelection(OrderExpiryConfigModel orderExpiryConfigModel) {
            if (orderExpiryConfigModel == null) {
                throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("initialSelection", orderExpiryConfigModel);
            return this;
        }

        public Builder setAssetType(AssetTypeEntity assetTypeEntity) {
            if (assetTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("assetType", assetTypeEntity);
            return this;
        }

        public OrderExpiryConfigModel getInitialSelection() {
            return (OrderExpiryConfigModel) this.arguments.get("initialSelection");
        }

        public AssetTypeEntity getAssetType() {
            return (AssetTypeEntity) this.arguments.get("assetType");
        }
    }
}
