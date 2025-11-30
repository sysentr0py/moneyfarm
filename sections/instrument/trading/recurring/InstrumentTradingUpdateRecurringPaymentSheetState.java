package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.BankEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingUpdateRecurringPaymentSheetState.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState;", "", "recurringPlanTotalCost", "Ljava/math/BigDecimal;", "existingPayments", "", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "existingPaymentsTotalAmount", "updatePaymentSpecs", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;", "<init>", "(Ljava/math/BigDecimal;Ljava/util/List;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;)V", "getRecurringPlanTotalCost", "()Ljava/math/BigDecimal;", "getExistingPayments", "()Ljava/util/List;", "getExistingPaymentsTotalAmount", "getUpdatePaymentSpecs", "()Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "ExistingPayment", "UpdatePaymentSpecs", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class InstrumentTradingUpdateRecurringPaymentSheetState {
    public static final int $stable = 0;
    private final List<ExistingPayment> existingPayments;
    private final BigDecimal existingPaymentsTotalAmount;
    private final BigDecimal recurringPlanTotalCost;
    private final UpdatePaymentSpecs updatePaymentSpecs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstrumentTradingUpdateRecurringPaymentSheetState copy$default(InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState, BigDecimal bigDecimal, List list, BigDecimal bigDecimal2, UpdatePaymentSpecs updatePaymentSpecs, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = instrumentTradingUpdateRecurringPaymentSheetState.recurringPlanTotalCost;
        }
        if ((i & 2) != 0) {
            list = instrumentTradingUpdateRecurringPaymentSheetState.existingPayments;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = instrumentTradingUpdateRecurringPaymentSheetState.existingPaymentsTotalAmount;
        }
        if ((i & 8) != 0) {
            updatePaymentSpecs = instrumentTradingUpdateRecurringPaymentSheetState.updatePaymentSpecs;
        }
        return instrumentTradingUpdateRecurringPaymentSheetState.copy(bigDecimal, list, bigDecimal2, updatePaymentSpecs);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getRecurringPlanTotalCost() {
        return this.recurringPlanTotalCost;
    }

    public final List<ExistingPayment> component2() {
        return this.existingPayments;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getExistingPaymentsTotalAmount() {
        return this.existingPaymentsTotalAmount;
    }

    /* renamed from: component4, reason: from getter */
    public final UpdatePaymentSpecs getUpdatePaymentSpecs() {
        return this.updatePaymentSpecs;
    }

    public final InstrumentTradingUpdateRecurringPaymentSheetState copy(BigDecimal recurringPlanTotalCost, List<? extends ExistingPayment> existingPayments, BigDecimal existingPaymentsTotalAmount, UpdatePaymentSpecs updatePaymentSpecs) {
        Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
        Intrinsics.checkNotNullParameter(existingPaymentsTotalAmount, "existingPaymentsTotalAmount");
        return new InstrumentTradingUpdateRecurringPaymentSheetState(recurringPlanTotalCost, existingPayments, existingPaymentsTotalAmount, updatePaymentSpecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingUpdateRecurringPaymentSheetState)) {
            return false;
        }
        InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState = (InstrumentTradingUpdateRecurringPaymentSheetState) other;
        return Intrinsics.areEqual(this.recurringPlanTotalCost, instrumentTradingUpdateRecurringPaymentSheetState.recurringPlanTotalCost) && Intrinsics.areEqual(this.existingPayments, instrumentTradingUpdateRecurringPaymentSheetState.existingPayments) && Intrinsics.areEqual(this.existingPaymentsTotalAmount, instrumentTradingUpdateRecurringPaymentSheetState.existingPaymentsTotalAmount) && Intrinsics.areEqual(this.updatePaymentSpecs, instrumentTradingUpdateRecurringPaymentSheetState.updatePaymentSpecs);
    }

    public int hashCode() {
        int hashCode = this.recurringPlanTotalCost.hashCode() * 31;
        List<ExistingPayment> list = this.existingPayments;
        int hashCode2 = (((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.existingPaymentsTotalAmount.hashCode()) * 31;
        UpdatePaymentSpecs updatePaymentSpecs = this.updatePaymentSpecs;
        return hashCode2 + (updatePaymentSpecs != null ? updatePaymentSpecs.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentTradingUpdateRecurringPaymentSheetState(recurringPlanTotalCost=" + this.recurringPlanTotalCost + ", existingPayments=" + this.existingPayments + ", existingPaymentsTotalAmount=" + this.existingPaymentsTotalAmount + ", updatePaymentSpecs=" + this.updatePaymentSpecs + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentTradingUpdateRecurringPaymentSheetState(BigDecimal recurringPlanTotalCost, List<? extends ExistingPayment> list, BigDecimal existingPaymentsTotalAmount, UpdatePaymentSpecs updatePaymentSpecs) {
        Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
        Intrinsics.checkNotNullParameter(existingPaymentsTotalAmount, "existingPaymentsTotalAmount");
        this.recurringPlanTotalCost = recurringPlanTotalCost;
        this.existingPayments = list;
        this.existingPaymentsTotalAmount = existingPaymentsTotalAmount;
        this.updatePaymentSpecs = updatePaymentSpecs;
    }

    public final BigDecimal getRecurringPlanTotalCost() {
        return this.recurringPlanTotalCost;
    }

    public final List<ExistingPayment> getExistingPayments() {
        return this.existingPayments;
    }

    public final BigDecimal getExistingPaymentsTotalAmount() {
        return this.existingPaymentsTotalAmount;
    }

    public final UpdatePaymentSpecs getUpdatePaymentSpecs() {
        return this.updatePaymentSpecs;
    }

    /* compiled from: InstrumentTradingUpdateRecurringPaymentSheetState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "getAmount", "()Ljava/math/BigDecimal;", "dayOfMonth", "", "getDayOfMonth", "()Ljava/lang/Integer;", "DirectDebit", "Cash", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$Cash;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$DirectDebit;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class ExistingPayment {
        public static final int $stable = 0;

        public /* synthetic */ ExistingPayment(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract BigDecimal getAmount();

        public abstract Integer getDayOfMonth();

        public abstract String getId();

        private ExistingPayment() {
        }

        /* compiled from: InstrumentTradingUpdateRecurringPaymentSheetState.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$DirectDebit;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "id", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "dayOfMonth", "", "mandateId", "bankAccount", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;)V", "getId", "()Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "getDayOfMonth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMandateId", "getBankAccount", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "name", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;)Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$DirectDebit;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class DirectDebit extends ExistingPayment {
            public static final int $stable = 0;
            private final BigDecimal amount;
            private final BankAccountEntity bankAccount;
            private final Integer dayOfMonth;
            private final String id;
            private final String mandateId;
            private final String name;

            public static /* synthetic */ DirectDebit copy$default(DirectDebit directDebit, String str, BigDecimal bigDecimal, Integer num, String str2, BankAccountEntity bankAccountEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = directDebit.id;
                }
                if ((i & 2) != 0) {
                    bigDecimal = directDebit.amount;
                }
                if ((i & 4) != 0) {
                    num = directDebit.dayOfMonth;
                }
                if ((i & 8) != 0) {
                    str2 = directDebit.mandateId;
                }
                if ((i & 16) != 0) {
                    bankAccountEntity = directDebit.bankAccount;
                }
                BankAccountEntity bankAccountEntity2 = bankAccountEntity;
                Integer num2 = num;
                return directDebit.copy(str, bigDecimal, num2, str2, bankAccountEntity2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getAmount() {
                return this.amount;
            }

            /* renamed from: component3, reason: from getter */
            public final Integer getDayOfMonth() {
                return this.dayOfMonth;
            }

            /* renamed from: component4, reason: from getter */
            public final String getMandateId() {
                return this.mandateId;
            }

            /* renamed from: component5, reason: from getter */
            public final BankAccountEntity getBankAccount() {
                return this.bankAccount;
            }

            public final DirectDebit copy(String id, BigDecimal amount, Integer dayOfMonth, String mandateId, BankAccountEntity bankAccount) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(mandateId, "mandateId");
                Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
                return new DirectDebit(id, amount, dayOfMonth, mandateId, bankAccount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DirectDebit)) {
                    return false;
                }
                DirectDebit directDebit = (DirectDebit) other;
                return Intrinsics.areEqual(this.id, directDebit.id) && Intrinsics.areEqual(this.amount, directDebit.amount) && Intrinsics.areEqual(this.dayOfMonth, directDebit.dayOfMonth) && Intrinsics.areEqual(this.mandateId, directDebit.mandateId) && Intrinsics.areEqual(this.bankAccount, directDebit.bankAccount);
            }

            public int hashCode() {
                int hashCode = ((this.id.hashCode() * 31) + this.amount.hashCode()) * 31;
                Integer num = this.dayOfMonth;
                return ((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.mandateId.hashCode()) * 31) + this.bankAccount.hashCode();
            }

            public String toString() {
                return "DirectDebit(id=" + this.id + ", amount=" + this.amount + ", dayOfMonth=" + this.dayOfMonth + ", mandateId=" + this.mandateId + ", bankAccount=" + this.bankAccount + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public DirectDebit(String id, BigDecimal amount, Integer num, String mandateId, BankAccountEntity bankAccount) {
                super(0 == true ? 1 : 0);
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(mandateId, "mandateId");
                Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
                this.id = id;
                this.amount = amount;
                this.dayOfMonth = num;
                this.mandateId = mandateId;
                this.bankAccount = bankAccount;
                StringBuilder sb = new StringBuilder();
                String mo11207getBankKn_wCyo = bankAccount.mo11207getBankKn_wCyo();
                if (mo11207getBankKn_wCyo != null) {
                    sb.append((mo11207getBankKn_wCyo != null ? BankEntity.m11214boximpl(mo11207getBankKn_wCyo) : null).m11222unboximpl());
                    sb.append(" - ");
                }
                sb.append(bankAccount.getName());
                this.name = sb.toString();
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public BigDecimal getAmount() {
                return this.amount;
            }

            public final BankAccountEntity getBankAccount() {
                return this.bankAccount;
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public Integer getDayOfMonth() {
                return this.dayOfMonth;
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public String getId() {
                return this.id;
            }

            public final String getMandateId() {
                return this.mandateId;
            }

            public final String getName() {
                return this.name;
            }
        }

        /* compiled from: InstrumentTradingUpdateRecurringPaymentSheetState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$Cash;", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "id", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "dayOfMonth", "", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "getDayOfMonth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;)Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment$Cash;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Cash extends ExistingPayment {
            public static final int $stable = 0;
            private final BigDecimal amount;
            private final Integer dayOfMonth;
            private final String id;

            public static /* synthetic */ Cash copy$default(Cash cash, String str, BigDecimal bigDecimal, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cash.id;
                }
                if ((i & 2) != 0) {
                    bigDecimal = cash.amount;
                }
                if ((i & 4) != 0) {
                    num = cash.dayOfMonth;
                }
                return cash.copy(str, bigDecimal, num);
            }

            /* renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getAmount() {
                return this.amount;
            }

            /* renamed from: component3, reason: from getter */
            public final Integer getDayOfMonth() {
                return this.dayOfMonth;
            }

            public final Cash copy(String id, BigDecimal amount, Integer dayOfMonth) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(amount, "amount");
                return new Cash(id, amount, dayOfMonth);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cash)) {
                    return false;
                }
                Cash cash = (Cash) other;
                return Intrinsics.areEqual(this.id, cash.id) && Intrinsics.areEqual(this.amount, cash.amount) && Intrinsics.areEqual(this.dayOfMonth, cash.dayOfMonth);
            }

            public int hashCode() {
                int hashCode = ((this.id.hashCode() * 31) + this.amount.hashCode()) * 31;
                Integer num = this.dayOfMonth;
                return hashCode + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "Cash(id=" + this.id + ", amount=" + this.amount + ", dayOfMonth=" + this.dayOfMonth + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Cash(String id, BigDecimal amount, Integer num) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(amount, "amount");
                this.id = id;
                this.amount = amount;
                this.dayOfMonth = num;
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public BigDecimal getAmount() {
                return this.amount;
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public Integer getDayOfMonth() {
                return this.dayOfMonth;
            }

            @Override // com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment
            public String getId() {
                return this.id;
            }
        }
    }

    /* compiled from: InstrumentTradingUpdateRecurringPaymentSheetState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;", "", "paymentToUpdate", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "newAmount", "Ljava/math/BigDecimal;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;Ljava/math/BigDecimal;)V", "getPaymentToUpdate", "()Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "getNewAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UpdatePaymentSpecs {
        public static final int $stable = 0;
        private final BigDecimal newAmount;
        private final ExistingPayment paymentToUpdate;

        public static /* synthetic */ UpdatePaymentSpecs copy$default(UpdatePaymentSpecs updatePaymentSpecs, ExistingPayment existingPayment, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                existingPayment = updatePaymentSpecs.paymentToUpdate;
            }
            if ((i & 2) != 0) {
                bigDecimal = updatePaymentSpecs.newAmount;
            }
            return updatePaymentSpecs.copy(existingPayment, bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final ExistingPayment getPaymentToUpdate() {
            return this.paymentToUpdate;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getNewAmount() {
            return this.newAmount;
        }

        public final UpdatePaymentSpecs copy(ExistingPayment paymentToUpdate, BigDecimal newAmount) {
            Intrinsics.checkNotNullParameter(paymentToUpdate, "paymentToUpdate");
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            return new UpdatePaymentSpecs(paymentToUpdate, newAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatePaymentSpecs)) {
                return false;
            }
            UpdatePaymentSpecs updatePaymentSpecs = (UpdatePaymentSpecs) other;
            return Intrinsics.areEqual(this.paymentToUpdate, updatePaymentSpecs.paymentToUpdate) && Intrinsics.areEqual(this.newAmount, updatePaymentSpecs.newAmount);
        }

        public int hashCode() {
            return (this.paymentToUpdate.hashCode() * 31) + this.newAmount.hashCode();
        }

        public String toString() {
            return "UpdatePaymentSpecs(paymentToUpdate=" + this.paymentToUpdate + ", newAmount=" + this.newAmount + ")";
        }

        public UpdatePaymentSpecs(ExistingPayment paymentToUpdate, BigDecimal newAmount) {
            Intrinsics.checkNotNullParameter(paymentToUpdate, "paymentToUpdate");
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            this.paymentToUpdate = paymentToUpdate;
            this.newAmount = newAmount;
        }

        public final BigDecimal getNewAmount() {
            return this.newAmount;
        }

        public final ExistingPayment getPaymentToUpdate() {
            return this.paymentToUpdate;
        }
    }
}
