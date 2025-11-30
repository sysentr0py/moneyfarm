package com.moneyfarm.sections.transferout;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes11.dex */
public class TransferOutMoneyFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private TransferOutMoneyFragmentArgs() {
        this.arguments = new HashMap();
    }

    private TransferOutMoneyFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static TransferOutMoneyFragmentArgs fromBundle(Bundle bundle) {
        TransferOutMoneyFragmentArgs transferOutMoneyFragmentArgs = new TransferOutMoneyFragmentArgs();
        bundle.setClassLoader(TransferOutMoneyFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("portfolioId")) {
            String string = bundle.getString("portfolioId");
            if (string != null) {
                transferOutMoneyFragmentArgs.arguments.put("portfolioId", string);
                return transferOutMoneyFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
    }

    public static TransferOutMoneyFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        TransferOutMoneyFragmentArgs transferOutMoneyFragmentArgs = new TransferOutMoneyFragmentArgs();
        if (savedStateHandle.contains("portfolioId")) {
            String str = (String) savedStateHandle.get("portfolioId");
            if (str != null) {
                transferOutMoneyFragmentArgs.arguments.put("portfolioId", str);
                return transferOutMoneyFragmentArgs;
            }
            throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"portfolioId\" is missing and does not have an android:defaultValue");
    }

    public String getPortfolioId() {
        return (String) this.arguments.get("portfolioId");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("portfolioId")) {
            bundle.putString("portfolioId", (String) this.arguments.get("portfolioId"));
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("portfolioId")) {
            savedStateHandle.set("portfolioId", (String) this.arguments.get("portfolioId"));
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
        TransferOutMoneyFragmentArgs transferOutMoneyFragmentArgs = (TransferOutMoneyFragmentArgs) obj;
        if (this.arguments.containsKey("portfolioId") != transferOutMoneyFragmentArgs.arguments.containsKey("portfolioId")) {
            return false;
        }
        return getPortfolioId() == null ? transferOutMoneyFragmentArgs.getPortfolioId() == null : getPortfolioId().equals(transferOutMoneyFragmentArgs.getPortfolioId());
    }

    public int hashCode() {
        return 31 + (getPortfolioId() != null ? getPortfolioId().hashCode() : 0);
    }

    public String toString() {
        return "TransferOutMoneyFragmentArgs{portfolioId=" + getPortfolioId() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes11.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(TransferOutMoneyFragmentArgs transferOutMoneyFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(transferOutMoneyFragmentArgs.arguments);
        }

        public Builder(String str) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioId", str);
        }

        public TransferOutMoneyFragmentArgs build() {
            return new TransferOutMoneyFragmentArgs(this.arguments);
        }

        public Builder setPortfolioId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"portfolioId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioId", str);
            return this;
        }

        public String getPortfolioId() {
            return (String) this.arguments.get("portfolioId");
        }
    }
}
