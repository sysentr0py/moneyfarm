package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActiveRecurringPayment.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "Landroid/os/Parcelable;", "Investment", "Direct", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment$Direct;", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment$Investment;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ActiveRecurringPayment extends Parcelable {

    /* compiled from: ActiveRecurringPayment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment$Investment;", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "order", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;)V", "getOrder", "()Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Investment implements ActiveRecurringPayment {
        public static final Parcelable.Creator<Investment> CREATOR = new Creator();
        private final InvestmentOrdersEntity.InvestmentOrder order;

        /* compiled from: ActiveRecurringPayment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<Investment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Investment createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Investment(InvestmentOrdersEntity.InvestmentOrder.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Investment[] newArray(int i) {
                return new Investment[i];
            }
        }

        public static /* synthetic */ Investment copy$default(Investment investment, InvestmentOrdersEntity.InvestmentOrder investmentOrder, int i, Object obj) {
            if ((i & 1) != 0) {
                investmentOrder = investment.order;
            }
            return investment.copy(investmentOrder);
        }

        /* renamed from: component1, reason: from getter */
        public final InvestmentOrdersEntity.InvestmentOrder getOrder() {
            return this.order;
        }

        public final Investment copy(InvestmentOrdersEntity.InvestmentOrder order) {
            Intrinsics.checkNotNullParameter(order, "order");
            return new Investment(order);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Investment) && Intrinsics.areEqual(this.order, ((Investment) other).order);
        }

        public int hashCode() {
            return this.order.hashCode();
        }

        public String toString() {
            return "Investment(order=" + this.order + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.order.writeToParcel(dest, flags);
        }

        public Investment(InvestmentOrdersEntity.InvestmentOrder order) {
            Intrinsics.checkNotNullParameter(order, "order");
            this.order = order;
        }

        public final InvestmentOrdersEntity.InvestmentOrder getOrder() {
            return this.order;
        }
    }

    /* compiled from: ActiveRecurringPayment.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment$Direct;", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "order", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "account", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;)V", "getOrder", "()Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "getAccount", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Direct implements ActiveRecurringPayment {
        public static final Parcelable.Creator<Direct> CREATOR = new Creator();
        private final BankAccountEntity account;
        private final PaymentOrderEntity order;

        /* compiled from: ActiveRecurringPayment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<Direct> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Direct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Direct(PaymentOrderEntity.CREATOR.createFromParcel(parcel), (BankAccountEntity) parcel.readParcelable(Direct.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Direct[] newArray(int i) {
                return new Direct[i];
            }
        }

        public static /* synthetic */ Direct copy$default(Direct direct, PaymentOrderEntity paymentOrderEntity, BankAccountEntity bankAccountEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                paymentOrderEntity = direct.order;
            }
            if ((i & 2) != 0) {
                bankAccountEntity = direct.account;
            }
            return direct.copy(paymentOrderEntity, bankAccountEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final PaymentOrderEntity getOrder() {
            return this.order;
        }

        /* renamed from: component2, reason: from getter */
        public final BankAccountEntity getAccount() {
            return this.account;
        }

        public final Direct copy(PaymentOrderEntity order, BankAccountEntity account) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(account, "account");
            return new Direct(order, account);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Direct)) {
                return false;
            }
            Direct direct = (Direct) other;
            return Intrinsics.areEqual(this.order, direct.order) && Intrinsics.areEqual(this.account, direct.account);
        }

        public int hashCode() {
            return (this.order.hashCode() * 31) + this.account.hashCode();
        }

        public String toString() {
            return "Direct(order=" + this.order + ", account=" + this.account + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.order.writeToParcel(dest, flags);
            dest.writeParcelable(this.account, flags);
        }

        public Direct(PaymentOrderEntity order, BankAccountEntity account) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(account, "account");
            this.order = order;
            this.account = account;
        }

        public final BankAccountEntity getAccount() {
            return this.account;
        }

        public final PaymentOrderEntity getOrder() {
            return this.order;
        }
    }
}
