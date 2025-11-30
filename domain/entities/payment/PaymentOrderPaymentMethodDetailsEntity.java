package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "Landroid/os/Parcelable;", "bankAccountId", "", "getBankAccountId", "()Ljava/lang/String;", "BankTransfer", "Psd2", "DirectDebit", "ThirdPartyDirectDebit", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$BankTransfer;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$DirectDebit;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$Psd2;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$ThirdPartyDirectDebit;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PaymentOrderPaymentMethodDetailsEntity extends Parcelable {
    String getBankAccountId();

    /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$BankTransfer;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "bankAccountId", "", "paymentReference", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "getPaymentReference", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class BankTransfer implements PaymentOrderPaymentMethodDetailsEntity {
        public static final Parcelable.Creator<BankTransfer> CREATOR = new Creator();
        private final String bankAccountId;
        private final String paymentReference;

        /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<BankTransfer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BankTransfer createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new BankTransfer(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BankTransfer[] newArray(int i) {
                return new BankTransfer[i];
            }
        }

        public static /* synthetic */ BankTransfer copy$default(BankTransfer bankTransfer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bankTransfer.bankAccountId;
            }
            if ((i & 2) != 0) {
                str2 = bankTransfer.paymentReference;
            }
            return bankTransfer.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPaymentReference() {
            return this.paymentReference;
        }

        public final BankTransfer copy(String bankAccountId, String paymentReference) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            return new BankTransfer(bankAccountId, paymentReference);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BankTransfer)) {
                return false;
            }
            BankTransfer bankTransfer = (BankTransfer) other;
            return Intrinsics.areEqual(this.bankAccountId, bankTransfer.bankAccountId) && Intrinsics.areEqual(this.paymentReference, bankTransfer.paymentReference);
        }

        public int hashCode() {
            return (this.bankAccountId.hashCode() * 31) + this.paymentReference.hashCode();
        }

        public String toString() {
            return "BankTransfer(bankAccountId=" + this.bankAccountId + ", paymentReference=" + this.paymentReference + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.bankAccountId);
            dest.writeString(this.paymentReference);
        }

        public BankTransfer(String bankAccountId, String paymentReference) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(paymentReference, "paymentReference");
            this.bankAccountId = bankAccountId;
            this.paymentReference = paymentReference;
        }

        @Override // com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity
        public String getBankAccountId() {
            return this.bankAccountId;
        }

        public final String getPaymentReference() {
            return this.paymentReference;
        }
    }

    /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$Psd2;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "bankAccountId", "", "authorisationUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "getAuthorisationUrl", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Psd2 implements PaymentOrderPaymentMethodDetailsEntity {
        public static final Parcelable.Creator<Psd2> CREATOR = new Creator();
        private final String authorisationUrl;
        private final String bankAccountId;

        /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<Psd2> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Psd2 createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Psd2(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Psd2[] newArray(int i) {
                return new Psd2[i];
            }
        }

        public static /* synthetic */ Psd2 copy$default(Psd2 psd2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = psd2.bankAccountId;
            }
            if ((i & 2) != 0) {
                str2 = psd2.authorisationUrl;
            }
            return psd2.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getAuthorisationUrl() {
            return this.authorisationUrl;
        }

        public final Psd2 copy(String bankAccountId, String authorisationUrl) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(authorisationUrl, "authorisationUrl");
            return new Psd2(bankAccountId, authorisationUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Psd2)) {
                return false;
            }
            Psd2 psd2 = (Psd2) other;
            return Intrinsics.areEqual(this.bankAccountId, psd2.bankAccountId) && Intrinsics.areEqual(this.authorisationUrl, psd2.authorisationUrl);
        }

        public int hashCode() {
            return (this.bankAccountId.hashCode() * 31) + this.authorisationUrl.hashCode();
        }

        public String toString() {
            return "Psd2(bankAccountId=" + this.bankAccountId + ", authorisationUrl=" + this.authorisationUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.bankAccountId);
            dest.writeString(this.authorisationUrl);
        }

        public Psd2(String bankAccountId, String authorisationUrl) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(authorisationUrl, "authorisationUrl");
            this.bankAccountId = bankAccountId;
            this.authorisationUrl = authorisationUrl;
        }

        public final String getAuthorisationUrl() {
            return this.authorisationUrl;
        }

        @Override // com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity
        public String getBankAccountId() {
            return this.bankAccountId;
        }
    }

    /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$DirectDebit;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "bankAccountId", "", "directDebitMandateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "getDirectDebitMandateId", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class DirectDebit implements PaymentOrderPaymentMethodDetailsEntity {
        public static final Parcelable.Creator<DirectDebit> CREATOR = new Creator();
        private final String bankAccountId;
        private final String directDebitMandateId;

        /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<DirectDebit> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DirectDebit createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DirectDebit(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DirectDebit[] newArray(int i) {
                return new DirectDebit[i];
            }
        }

        public static /* synthetic */ DirectDebit copy$default(DirectDebit directDebit, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = directDebit.bankAccountId;
            }
            if ((i & 2) != 0) {
                str2 = directDebit.directDebitMandateId;
            }
            return directDebit.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDirectDebitMandateId() {
            return this.directDebitMandateId;
        }

        public final DirectDebit copy(String bankAccountId, String directDebitMandateId) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(directDebitMandateId, "directDebitMandateId");
            return new DirectDebit(bankAccountId, directDebitMandateId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectDebit)) {
                return false;
            }
            DirectDebit directDebit = (DirectDebit) other;
            return Intrinsics.areEqual(this.bankAccountId, directDebit.bankAccountId) && Intrinsics.areEqual(this.directDebitMandateId, directDebit.directDebitMandateId);
        }

        public int hashCode() {
            return (this.bankAccountId.hashCode() * 31) + this.directDebitMandateId.hashCode();
        }

        public String toString() {
            return "DirectDebit(bankAccountId=" + this.bankAccountId + ", directDebitMandateId=" + this.directDebitMandateId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.bankAccountId);
            dest.writeString(this.directDebitMandateId);
        }

        public DirectDebit(String bankAccountId, String directDebitMandateId) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            Intrinsics.checkNotNullParameter(directDebitMandateId, "directDebitMandateId");
            this.bankAccountId = bankAccountId;
            this.directDebitMandateId = directDebitMandateId;
        }

        @Override // com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity
        public String getBankAccountId() {
            return this.bankAccountId;
        }

        public final String getDirectDebitMandateId() {
            return this.directDebitMandateId;
        }
    }

    /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity$ThirdPartyDirectDebit;", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderPaymentMethodDetailsEntity;", "bankAccountId", "", "<init>", "(Ljava/lang/String;)V", "getBankAccountId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ThirdPartyDirectDebit implements PaymentOrderPaymentMethodDetailsEntity {
        public static final Parcelable.Creator<ThirdPartyDirectDebit> CREATOR = new Creator();
        private final String bankAccountId;

        /* compiled from: PaymentOrderPaymentMethodDetailsEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<ThirdPartyDirectDebit> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThirdPartyDirectDebit createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ThirdPartyDirectDebit(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ThirdPartyDirectDebit[] newArray(int i) {
                return new ThirdPartyDirectDebit[i];
            }
        }

        public static /* synthetic */ ThirdPartyDirectDebit copy$default(ThirdPartyDirectDebit thirdPartyDirectDebit, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thirdPartyDirectDebit.bankAccountId;
            }
            return thirdPartyDirectDebit.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBankAccountId() {
            return this.bankAccountId;
        }

        public final ThirdPartyDirectDebit copy(String bankAccountId) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            return new ThirdPartyDirectDebit(bankAccountId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThirdPartyDirectDebit) && Intrinsics.areEqual(this.bankAccountId, ((ThirdPartyDirectDebit) other).bankAccountId);
        }

        public int hashCode() {
            return this.bankAccountId.hashCode();
        }

        public String toString() {
            return "ThirdPartyDirectDebit(bankAccountId=" + this.bankAccountId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.bankAccountId);
        }

        public ThirdPartyDirectDebit(String bankAccountId) {
            Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
            this.bankAccountId = bankAccountId;
        }

        @Override // com.moneyfarm.domain.entities.payment.PaymentOrderPaymentMethodDetailsEntity
        public String getBankAccountId() {
            return this.bankAccountId;
        }
    }
}
