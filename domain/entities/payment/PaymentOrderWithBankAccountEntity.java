package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderWithBankAccountEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "Landroid/os/Parcelable;", "order", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "bankAccount", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;)V", "getOrder", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "getBankAccount", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PaymentOrderWithBankAccountEntity implements Parcelable {
    public static final Parcelable.Creator<PaymentOrderWithBankAccountEntity> CREATOR = new Creator();
    private final BankAccountEntity bankAccount;
    private final PaymentOrderEntity order;

    /* compiled from: PaymentOrderWithBankAccountEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<PaymentOrderWithBankAccountEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderWithBankAccountEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentOrderWithBankAccountEntity(PaymentOrderEntity.CREATOR.createFromParcel(parcel), (BankAccountEntity) parcel.readParcelable(PaymentOrderWithBankAccountEntity.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentOrderWithBankAccountEntity[] newArray(int i) {
            return new PaymentOrderWithBankAccountEntity[i];
        }
    }

    public static /* synthetic */ PaymentOrderWithBankAccountEntity copy$default(PaymentOrderWithBankAccountEntity paymentOrderWithBankAccountEntity, PaymentOrderEntity paymentOrderEntity, BankAccountEntity bankAccountEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentOrderEntity = paymentOrderWithBankAccountEntity.order;
        }
        if ((i & 2) != 0) {
            bankAccountEntity = paymentOrderWithBankAccountEntity.bankAccount;
        }
        return paymentOrderWithBankAccountEntity.copy(paymentOrderEntity, bankAccountEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentOrderEntity getOrder() {
        return this.order;
    }

    /* renamed from: component2, reason: from getter */
    public final BankAccountEntity getBankAccount() {
        return this.bankAccount;
    }

    public final PaymentOrderWithBankAccountEntity copy(PaymentOrderEntity order, BankAccountEntity bankAccount) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        return new PaymentOrderWithBankAccountEntity(order, bankAccount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrderWithBankAccountEntity)) {
            return false;
        }
        PaymentOrderWithBankAccountEntity paymentOrderWithBankAccountEntity = (PaymentOrderWithBankAccountEntity) other;
        return Intrinsics.areEqual(this.order, paymentOrderWithBankAccountEntity.order) && Intrinsics.areEqual(this.bankAccount, paymentOrderWithBankAccountEntity.bankAccount);
    }

    public int hashCode() {
        return (this.order.hashCode() * 31) + this.bankAccount.hashCode();
    }

    public String toString() {
        return "PaymentOrderWithBankAccountEntity(order=" + this.order + ", bankAccount=" + this.bankAccount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.order.writeToParcel(dest, flags);
        dest.writeParcelable(this.bankAccount, flags);
    }

    public PaymentOrderWithBankAccountEntity(PaymentOrderEntity order, BankAccountEntity bankAccount) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        this.order = order;
        this.bankAccount = bankAccount;
    }

    public final BankAccountEntity getBankAccount() {
        return this.bankAccount;
    }

    public final PaymentOrderEntity getOrder() {
        return this.order;
    }
}
