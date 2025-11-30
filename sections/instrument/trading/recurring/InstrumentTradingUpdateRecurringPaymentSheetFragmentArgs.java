package com.moneyfarm.sections.instrument.trading.recurring;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs implements NavArgs {
    private final HashMap arguments;

    private InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs() {
        this.arguments = new HashMap();
    }

    private InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        this.arguments = hashMap2;
        hashMap2.putAll(hashMap);
    }

    public static InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs fromBundle(Bundle bundle) {
        PaymentOrderWithBankAccountEntity[] paymentOrderWithBankAccountEntityArr;
        InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs instrumentTradingUpdateRecurringPaymentSheetFragmentArgs = new InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs();
        bundle.setClassLoader(InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("investmentOrders")) {
            if (Parcelable.class.isAssignableFrom(InvestmentOrdersEntity.class) || Serializable.class.isAssignableFrom(InvestmentOrdersEntity.class)) {
                InvestmentOrdersEntity investmentOrdersEntity = (InvestmentOrdersEntity) bundle.get("investmentOrders");
                if (investmentOrdersEntity != null) {
                    instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("investmentOrders", investmentOrdersEntity);
                    if (bundle.containsKey("paymentOrdersWithBankInfo")) {
                        Parcelable[] parcelableArray = bundle.getParcelableArray("paymentOrdersWithBankInfo");
                        if (parcelableArray != null) {
                            paymentOrderWithBankAccountEntityArr = new PaymentOrderWithBankAccountEntity[parcelableArray.length];
                            System.arraycopy(parcelableArray, 0, paymentOrderWithBankAccountEntityArr, 0, parcelableArray.length);
                        } else {
                            paymentOrderWithBankAccountEntityArr = null;
                        }
                        if (paymentOrderWithBankAccountEntityArr != null) {
                            instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("paymentOrdersWithBankInfo", paymentOrderWithBankAccountEntityArr);
                            if (bundle.containsKey("recurringPlanTotalCost")) {
                                if (Parcelable.class.isAssignableFrom(BigDecimal.class) || Serializable.class.isAssignableFrom(BigDecimal.class)) {
                                    BigDecimal bigDecimal = (BigDecimal) bundle.get("recurringPlanTotalCost");
                                    if (bigDecimal != null) {
                                        instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("recurringPlanTotalCost", bigDecimal);
                                        return instrumentTradingUpdateRecurringPaymentSheetFragmentArgs;
                                    }
                                    throw new IllegalArgumentException("Argument \"recurringPlanTotalCost\" is marked as non-null but was passed a null value.");
                                }
                                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                            }
                            throw new IllegalArgumentException("Required argument \"recurringPlanTotalCost\" is missing and does not have an android:defaultValue");
                        }
                        throw new IllegalArgumentException("Argument \"paymentOrdersWithBankInfo\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Required argument \"paymentOrdersWithBankInfo\" is missing and does not have an android:defaultValue");
                }
                throw new IllegalArgumentException("Argument \"investmentOrders\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(InvestmentOrdersEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        throw new IllegalArgumentException("Required argument \"investmentOrders\" is missing and does not have an android:defaultValue");
    }

    public static InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs instrumentTradingUpdateRecurringPaymentSheetFragmentArgs = new InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs();
        if (savedStateHandle.contains("investmentOrders")) {
            InvestmentOrdersEntity investmentOrdersEntity = (InvestmentOrdersEntity) savedStateHandle.get("investmentOrders");
            if (investmentOrdersEntity != null) {
                instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("investmentOrders", investmentOrdersEntity);
                if (savedStateHandle.contains("paymentOrdersWithBankInfo")) {
                    PaymentOrderWithBankAccountEntity[] paymentOrderWithBankAccountEntityArr = (PaymentOrderWithBankAccountEntity[]) savedStateHandle.get("paymentOrdersWithBankInfo");
                    if (paymentOrderWithBankAccountEntityArr != null) {
                        instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("paymentOrdersWithBankInfo", paymentOrderWithBankAccountEntityArr);
                        if (savedStateHandle.contains("recurringPlanTotalCost")) {
                            BigDecimal bigDecimal = (BigDecimal) savedStateHandle.get("recurringPlanTotalCost");
                            if (bigDecimal != null) {
                                instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.put("recurringPlanTotalCost", bigDecimal);
                                return instrumentTradingUpdateRecurringPaymentSheetFragmentArgs;
                            }
                            throw new IllegalArgumentException("Argument \"recurringPlanTotalCost\" is marked as non-null but was passed a null value.");
                        }
                        throw new IllegalArgumentException("Required argument \"recurringPlanTotalCost\" is missing and does not have an android:defaultValue");
                    }
                    throw new IllegalArgumentException("Argument \"paymentOrdersWithBankInfo\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Required argument \"paymentOrdersWithBankInfo\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Argument \"investmentOrders\" is marked as non-null but was passed a null value.");
        }
        throw new IllegalArgumentException("Required argument \"investmentOrders\" is missing and does not have an android:defaultValue");
    }

    public InvestmentOrdersEntity getInvestmentOrders() {
        return (InvestmentOrdersEntity) this.arguments.get("investmentOrders");
    }

    public PaymentOrderWithBankAccountEntity[] getPaymentOrdersWithBankInfo() {
        return (PaymentOrderWithBankAccountEntity[]) this.arguments.get("paymentOrdersWithBankInfo");
    }

    public BigDecimal getRecurringPlanTotalCost() {
        return (BigDecimal) this.arguments.get("recurringPlanTotalCost");
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("investmentOrders")) {
            InvestmentOrdersEntity investmentOrdersEntity = (InvestmentOrdersEntity) this.arguments.get("investmentOrders");
            if (Parcelable.class.isAssignableFrom(InvestmentOrdersEntity.class) || investmentOrdersEntity == null) {
                bundle.putParcelable("investmentOrders", (Parcelable) Parcelable.class.cast(investmentOrdersEntity));
            } else if (Serializable.class.isAssignableFrom(InvestmentOrdersEntity.class)) {
                bundle.putSerializable("investmentOrders", (Serializable) Serializable.class.cast(investmentOrdersEntity));
            } else {
                throw new UnsupportedOperationException(InvestmentOrdersEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("paymentOrdersWithBankInfo")) {
            bundle.putParcelableArray("paymentOrdersWithBankInfo", (PaymentOrderWithBankAccountEntity[]) this.arguments.get("paymentOrdersWithBankInfo"));
        }
        if (this.arguments.containsKey("recurringPlanTotalCost")) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get("recurringPlanTotalCost");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                bundle.putParcelable("recurringPlanTotalCost", (Parcelable) Parcelable.class.cast(bigDecimal));
            } else {
                if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                    bundle.putSerializable("recurringPlanTotalCost", (Serializable) Serializable.class.cast(bigDecimal));
                    return bundle;
                }
                throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        return bundle;
    }

    public SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.arguments.containsKey("investmentOrders")) {
            InvestmentOrdersEntity investmentOrdersEntity = (InvestmentOrdersEntity) this.arguments.get("investmentOrders");
            if (Parcelable.class.isAssignableFrom(InvestmentOrdersEntity.class) || investmentOrdersEntity == null) {
                savedStateHandle.set("investmentOrders", (Parcelable) Parcelable.class.cast(investmentOrdersEntity));
            } else if (Serializable.class.isAssignableFrom(InvestmentOrdersEntity.class)) {
                savedStateHandle.set("investmentOrders", (Serializable) Serializable.class.cast(investmentOrdersEntity));
            } else {
                throw new UnsupportedOperationException(InvestmentOrdersEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
        }
        if (this.arguments.containsKey("paymentOrdersWithBankInfo")) {
            savedStateHandle.set("paymentOrdersWithBankInfo", (PaymentOrderWithBankAccountEntity[]) this.arguments.get("paymentOrdersWithBankInfo"));
        }
        if (this.arguments.containsKey("recurringPlanTotalCost")) {
            BigDecimal bigDecimal = (BigDecimal) this.arguments.get("recurringPlanTotalCost");
            if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                savedStateHandle.set("recurringPlanTotalCost", (Parcelable) Parcelable.class.cast(bigDecimal));
            } else {
                if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                    savedStateHandle.set("recurringPlanTotalCost", (Serializable) Serializable.class.cast(bigDecimal));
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
        InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs instrumentTradingUpdateRecurringPaymentSheetFragmentArgs = (InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs) obj;
        if (this.arguments.containsKey("investmentOrders") != instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.containsKey("investmentOrders")) {
            return false;
        }
        if (getInvestmentOrders() == null ? instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getInvestmentOrders() != null : !getInvestmentOrders().equals(instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getInvestmentOrders())) {
            return false;
        }
        if (this.arguments.containsKey("paymentOrdersWithBankInfo") != instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.containsKey("paymentOrdersWithBankInfo")) {
            return false;
        }
        if (getPaymentOrdersWithBankInfo() == null ? instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getPaymentOrdersWithBankInfo() != null : !getPaymentOrdersWithBankInfo().equals(instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getPaymentOrdersWithBankInfo())) {
            return false;
        }
        if (this.arguments.containsKey("recurringPlanTotalCost") != instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments.containsKey("recurringPlanTotalCost")) {
            return false;
        }
        return getRecurringPlanTotalCost() == null ? instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getRecurringPlanTotalCost() == null : getRecurringPlanTotalCost().equals(instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.getRecurringPlanTotalCost());
    }

    public int hashCode() {
        return (((((getInvestmentOrders() != null ? getInvestmentOrders().hashCode() : 0) + 31) * 31) + Arrays.hashCode(getPaymentOrdersWithBankInfo())) * 31) + (getRecurringPlanTotalCost() != null ? getRecurringPlanTotalCost().hashCode() : 0);
    }

    public String toString() {
        return "InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs{investmentOrders=" + getInvestmentOrders() + ", paymentOrdersWithBankInfo=" + getPaymentOrdersWithBankInfo() + ", recurringPlanTotalCost=" + getRecurringPlanTotalCost() + StringSubstitutor.DEFAULT_VAR_END;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private final HashMap arguments;

        public Builder(InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs instrumentTradingUpdateRecurringPaymentSheetFragmentArgs) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.putAll(instrumentTradingUpdateRecurringPaymentSheetFragmentArgs.arguments);
        }

        public Builder(InvestmentOrdersEntity investmentOrdersEntity, PaymentOrderWithBankAccountEntity[] paymentOrderWithBankAccountEntityArr, BigDecimal bigDecimal) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (investmentOrdersEntity == null) {
                throw new IllegalArgumentException("Argument \"investmentOrders\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("investmentOrders", investmentOrdersEntity);
            if (paymentOrderWithBankAccountEntityArr == null) {
                throw new IllegalArgumentException("Argument \"paymentOrdersWithBankInfo\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("paymentOrdersWithBankInfo", paymentOrderWithBankAccountEntityArr);
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"recurringPlanTotalCost\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("recurringPlanTotalCost", bigDecimal);
        }

        public InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs build() {
            return new InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs(this.arguments);
        }

        public Builder setInvestmentOrders(InvestmentOrdersEntity investmentOrdersEntity) {
            if (investmentOrdersEntity == null) {
                throw new IllegalArgumentException("Argument \"investmentOrders\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("investmentOrders", investmentOrdersEntity);
            return this;
        }

        public Builder setPaymentOrdersWithBankInfo(PaymentOrderWithBankAccountEntity[] paymentOrderWithBankAccountEntityArr) {
            if (paymentOrderWithBankAccountEntityArr == null) {
                throw new IllegalArgumentException("Argument \"paymentOrdersWithBankInfo\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("paymentOrdersWithBankInfo", paymentOrderWithBankAccountEntityArr);
            return this;
        }

        public Builder setRecurringPlanTotalCost(BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                throw new IllegalArgumentException("Argument \"recurringPlanTotalCost\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("recurringPlanTotalCost", bigDecimal);
            return this;
        }

        public InvestmentOrdersEntity getInvestmentOrders() {
            return (InvestmentOrdersEntity) this.arguments.get("investmentOrders");
        }

        public PaymentOrderWithBankAccountEntity[] getPaymentOrdersWithBankInfo() {
            return (PaymentOrderWithBankAccountEntity[]) this.arguments.get("paymentOrdersWithBankInfo");
        }

        public BigDecimal getRecurringPlanTotalCost() {
            return (BigDecimal) this.arguments.get("recurringPlanTotalCost");
        }
    }
}
