package com.moneyfarm.sections.instrument.order.history;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class OrderHistoryFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private OrderHistoryFragmentArgs() {
        this.arguments = new HashMap();
    }

    private OrderHistoryFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static OrderHistoryFragmentArgs fromBundle(Bundle bundle) {
        OrderHistoryFragmentArgs orderHistoryFragmentArgs = new OrderHistoryFragmentArgs();
        bundle.setClassLoader(OrderHistoryFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("id")) {
            String string = bundle.getString("id");
            if (string != null) {
                orderHistoryFragmentArgs.arguments.put("id", string);
                return orderHistoryFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"id\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"id\" is missing and does not have an android:defaultValue");
    }

    public static OrderHistoryFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        OrderHistoryFragmentArgs orderHistoryFragmentArgs = new OrderHistoryFragmentArgs();
        if (savedStateHandle.contains("id")) {
            String str = (String) savedStateHandle.get("id");
            if (str != null) {
                orderHistoryFragmentArgs.arguments.put("id", str);
                return orderHistoryFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"id\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"id\" is missing and does not have an android:defaultValue");
    }

    public String getId() {
        return (String) this.arguments.get("id");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("id")) {
            bundle.putString("id", (String) this.arguments.get("id"));
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("id")) {
            savedStateHandle.set("id", (String) this.arguments.get("id"));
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
        OrderHistoryFragmentArgs orderHistoryFragmentArgs = (OrderHistoryFragmentArgs) obj;
        if (this.arguments.containsKey("id") != orderHistoryFragmentArgs.arguments.containsKey("id")) {
            return false;
        }
        return getId() == null ? orderHistoryFragmentArgs.getId() == null : getId().equals(orderHistoryFragmentArgs.getId());
    }

    public int hashCode() {
        return 31 + (getId() != null ? getId().hashCode() : 0);
    }

    public String toString() {
        return "OrderHistoryFragmentArgs{id=" + getId() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(OrderHistoryFragmentArgs orderHistoryFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(orderHistoryFragmentArgs.arguments);
        }

        public Builder(String str) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"id\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("id", str);
        }

        public OrderHistoryFragmentArgs build() {
            return new OrderHistoryFragmentArgs(this.arguments);
        }

        public Builder setId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"id\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("id", str);
            return this;
        }

        public String getId() {
            return (String) this.arguments.get("id");
        }
    }
}
