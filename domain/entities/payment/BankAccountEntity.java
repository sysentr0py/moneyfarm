package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: BankAccountEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "Landroid/os/Parcelable;", "<init>", "()V", "bank", "Lcom/moneyfarm/domain/entities/payment/BankEntity;", "getBank-Kn_wCyo", "()Ljava/lang/String;", "id", "", "getId", "name", "getName", "status", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "Status", "ITBankAccountEntity", "GBBankAccountEntity", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$GBBankAccountEntity;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$ITBankAccountEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class BankAccountEntity implements Parcelable {
    public /* synthetic */ BankAccountEntity(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: getBank-Kn_wCyo, reason: not valid java name */
    public abstract String mo11207getBankKn_wCyo();

    public abstract String getId();

    public abstract String getName();

    public abstract Status getStatus();

    private BankAccountEntity() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BankAccountEntity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Valid", "WaitingValidation", "ActionRequired", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements Serializable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Valid = new Status("Valid", 0);
        public static final Status WaitingValidation = new Status("WaitingValidation", 1);
        public static final Status ActionRequired = new Status("ActionRequired", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Valid, WaitingValidation, ActionRequired};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Status(String str, int i) {
        }
    }

    /* compiled from: BankAccountEntity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003JF\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006+"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$ITBankAccountEntity;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "Ljava/io/Serializable;", "bank", "Lcom/moneyfarm/domain/entities/payment/BankEntity;", "name", "", "id", "status", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "iban", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBank-Kn_wCyo", "()Ljava/lang/String;", "Ljava/lang/String;", "getName", "getId", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "getIban", "component1", "component1-Kn_wCyo", "component2", "component3", "component4", "component5", "copy", "copy-BdOLmuQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$ITBankAccountEntity;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class ITBankAccountEntity extends BankAccountEntity implements Serializable {
        public static final Parcelable.Creator<ITBankAccountEntity> CREATOR = new Creator();
        private final String bank;
        private final String iban;
        private final String id;
        private final String name;
        private final Status status;

        /* compiled from: BankAccountEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<ITBankAccountEntity> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ITBankAccountEntity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                BankEntity createFromParcel = parcel.readInt() == 0 ? null : BankEntity.CREATOR.createFromParcel(parcel);
                return new ITBankAccountEntity(createFromParcel != null ? createFromParcel.m11222unboximpl() : null, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Status.valueOf(parcel.readString()) : null, parcel.readString(), null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ITBankAccountEntity[] newArray(int i) {
                return new ITBankAccountEntity[i];
            }
        }

        public /* synthetic */ ITBankAccountEntity(String str, String str2, String str3, Status status, String str4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, status, str4);
        }

        /* renamed from: copy-BdOLmuQ$default, reason: not valid java name */
        public static /* synthetic */ ITBankAccountEntity m11211copyBdOLmuQ$default(ITBankAccountEntity iTBankAccountEntity, String str, String str2, String str3, Status status, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = iTBankAccountEntity.bank;
            }
            if ((i & 2) != 0) {
                str2 = iTBankAccountEntity.name;
            }
            if ((i & 4) != 0) {
                str3 = iTBankAccountEntity.id;
            }
            if ((i & 8) != 0) {
                status = iTBankAccountEntity.status;
            }
            if ((i & 16) != 0) {
                str4 = iTBankAccountEntity.iban;
            }
            String str5 = str4;
            String str6 = str3;
            return iTBankAccountEntity.m11213copyBdOLmuQ(str, str2, str6, status, str5);
        }

        /* renamed from: component1-Kn_wCyo, reason: not valid java name and from getter */
        public final String getBank() {
            return this.bank;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component4, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* renamed from: component5, reason: from getter */
        public final String getIban() {
            return this.iban;
        }

        /* renamed from: copy-BdOLmuQ, reason: not valid java name */
        public final ITBankAccountEntity m11213copyBdOLmuQ(String bank, String name, String id, Status status, String iban) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(iban, "iban");
            return new ITBankAccountEntity(bank, name, id, status, iban, null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            boolean m11218equalsimpl0;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ITBankAccountEntity)) {
                return false;
            }
            ITBankAccountEntity iTBankAccountEntity = (ITBankAccountEntity) other;
            String str = this.bank;
            String str2 = iTBankAccountEntity.bank;
            if (str == null) {
                if (str2 == null) {
                    m11218equalsimpl0 = true;
                }
                m11218equalsimpl0 = false;
            } else {
                if (str2 != null) {
                    m11218equalsimpl0 = BankEntity.m11218equalsimpl0(str, str2);
                }
                m11218equalsimpl0 = false;
            }
            return m11218equalsimpl0 && Intrinsics.areEqual(this.name, iTBankAccountEntity.name) && Intrinsics.areEqual(this.id, iTBankAccountEntity.id) && this.status == iTBankAccountEntity.status && Intrinsics.areEqual(this.iban, iTBankAccountEntity.iban);
        }

        public int hashCode() {
            String str = this.bank;
            int m11219hashCodeimpl = (((((str == null ? 0 : BankEntity.m11219hashCodeimpl(str)) * 31) + this.name.hashCode()) * 31) + this.id.hashCode()) * 31;
            Status status = this.status;
            return ((m11219hashCodeimpl + (status != null ? status.hashCode() : 0)) * 31) + this.iban.hashCode();
        }

        public String toString() {
            String str = this.bank;
            return "ITBankAccountEntity(bank=" + (str == null ? AbstractJsonLexerKt.NULL : BankEntity.m11220toStringimpl(str)) + ", name=" + this.name + ", id=" + this.id + ", status=" + this.status + ", iban=" + this.iban + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            String str = this.bank;
            if (str == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                BankEntity.m11221writeToParcelimpl(str, dest, flags);
            }
            dest.writeString(this.name);
            dest.writeString(this.id);
            Status status = this.status;
            if (status == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(status.name());
            }
            dest.writeString(this.iban);
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        /* renamed from: getBank-Kn_wCyo */
        public String mo11207getBankKn_wCyo() {
            return this.bank;
        }

        public final String getIban() {
            return this.iban;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public String getId() {
            return this.id;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public String getName() {
            return this.name;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public Status getStatus() {
            return this.status;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ITBankAccountEntity(String str, String name, String id, Status status, String iban) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(iban, "iban");
            this.bank = str;
            this.name = name;
            this.id = id;
            this.status = status;
            this.iban = iban;
        }
    }

    /* compiled from: BankAccountEntity.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003JP\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006."}, d2 = {"Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$GBBankAccountEntity;", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "Ljava/io/Serializable;", "bank", "Lcom/moneyfarm/domain/entities/payment/BankEntity;", "id", "", "name", "status", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "sortCode", "accountNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBank-Kn_wCyo", "()Ljava/lang/String;", "Ljava/lang/String;", "getId", "getName", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;", "getSortCode", "getAccountNumber", "component1", "component1-Kn_wCyo", "component2", "component3", "component4", "component5", "component6", "copy", "copy-yS-D2eQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$Status;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/payment/BankAccountEntity$GBBankAccountEntity;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class GBBankAccountEntity extends BankAccountEntity implements Serializable {
        public static final Parcelable.Creator<GBBankAccountEntity> CREATOR = new Creator();
        private final String accountNumber;
        private final String bank;
        private final String id;
        private final String name;
        private final String sortCode;
        private final Status status;

        /* compiled from: BankAccountEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<GBBankAccountEntity> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GBBankAccountEntity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                BankEntity createFromParcel = parcel.readInt() == 0 ? null : BankEntity.CREATOR.createFromParcel(parcel);
                return new GBBankAccountEntity(createFromParcel != null ? createFromParcel.m11222unboximpl() : null, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Status.valueOf(parcel.readString()) : null, parcel.readString(), parcel.readString(), null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GBBankAccountEntity[] newArray(int i) {
                return new GBBankAccountEntity[i];
            }
        }

        public /* synthetic */ GBBankAccountEntity(String str, String str2, String str3, Status status, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, status, str4, str5);
        }

        /* renamed from: copy-yS-D2eQ$default, reason: not valid java name */
        public static /* synthetic */ GBBankAccountEntity m11208copyySD2eQ$default(GBBankAccountEntity gBBankAccountEntity, String str, String str2, String str3, Status status, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gBBankAccountEntity.bank;
            }
            if ((i & 2) != 0) {
                str2 = gBBankAccountEntity.id;
            }
            if ((i & 4) != 0) {
                str3 = gBBankAccountEntity.name;
            }
            if ((i & 8) != 0) {
                status = gBBankAccountEntity.status;
            }
            if ((i & 16) != 0) {
                str4 = gBBankAccountEntity.sortCode;
            }
            if ((i & 32) != 0) {
                str5 = gBBankAccountEntity.accountNumber;
            }
            String str6 = str4;
            String str7 = str5;
            return gBBankAccountEntity.m11210copyySD2eQ(str, str2, str3, status, str6, str7);
        }

        /* renamed from: component1-Kn_wCyo, reason: not valid java name and from getter */
        public final String getBank() {
            return this.bank;
        }

        /* renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component4, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* renamed from: component5, reason: from getter */
        public final String getSortCode() {
            return this.sortCode;
        }

        /* renamed from: component6, reason: from getter */
        public final String getAccountNumber() {
            return this.accountNumber;
        }

        /* renamed from: copy-yS-D2eQ, reason: not valid java name */
        public final GBBankAccountEntity m11210copyySD2eQ(String bank, String id, String name, Status status, String sortCode, String accountNumber) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sortCode, "sortCode");
            Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
            return new GBBankAccountEntity(bank, id, name, status, sortCode, accountNumber, null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            boolean m11218equalsimpl0;
            if (this == other) {
                return true;
            }
            if (!(other instanceof GBBankAccountEntity)) {
                return false;
            }
            GBBankAccountEntity gBBankAccountEntity = (GBBankAccountEntity) other;
            String str = this.bank;
            String str2 = gBBankAccountEntity.bank;
            if (str == null) {
                if (str2 == null) {
                    m11218equalsimpl0 = true;
                }
                m11218equalsimpl0 = false;
            } else {
                if (str2 != null) {
                    m11218equalsimpl0 = BankEntity.m11218equalsimpl0(str, str2);
                }
                m11218equalsimpl0 = false;
            }
            return m11218equalsimpl0 && Intrinsics.areEqual(this.id, gBBankAccountEntity.id) && Intrinsics.areEqual(this.name, gBBankAccountEntity.name) && this.status == gBBankAccountEntity.status && Intrinsics.areEqual(this.sortCode, gBBankAccountEntity.sortCode) && Intrinsics.areEqual(this.accountNumber, gBBankAccountEntity.accountNumber);
        }

        public int hashCode() {
            String str = this.bank;
            int m11219hashCodeimpl = (((((str == null ? 0 : BankEntity.m11219hashCodeimpl(str)) * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31;
            Status status = this.status;
            return ((((m11219hashCodeimpl + (status != null ? status.hashCode() : 0)) * 31) + this.sortCode.hashCode()) * 31) + this.accountNumber.hashCode();
        }

        public String toString() {
            String str = this.bank;
            return "GBBankAccountEntity(bank=" + (str == null ? AbstractJsonLexerKt.NULL : BankEntity.m11220toStringimpl(str)) + ", id=" + this.id + ", name=" + this.name + ", status=" + this.status + ", sortCode=" + this.sortCode + ", accountNumber=" + this.accountNumber + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            String str = this.bank;
            if (str == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                BankEntity.m11221writeToParcelimpl(str, dest, flags);
            }
            dest.writeString(this.id);
            dest.writeString(this.name);
            Status status = this.status;
            if (status == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(status.name());
            }
            dest.writeString(this.sortCode);
            dest.writeString(this.accountNumber);
        }

        public final String getAccountNumber() {
            return this.accountNumber;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        /* renamed from: getBank-Kn_wCyo */
        public String mo11207getBankKn_wCyo() {
            return this.bank;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public String getId() {
            return this.id;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public String getName() {
            return this.name;
        }

        public final String getSortCode() {
            return this.sortCode;
        }

        @Override // com.moneyfarm.domain.entities.payment.BankAccountEntity
        public Status getStatus() {
            return this.status;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private GBBankAccountEntity(String str, String id, String name, Status status, String sortCode, String accountNumber) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sortCode, "sortCode");
            Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
            this.bank = str;
            this.id = id;
            this.name = name;
            this.status = status;
            this.sortCode = sortCode;
            this.accountNumber = accountNumber;
        }
    }
}
