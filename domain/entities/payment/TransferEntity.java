package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import io.sentry.SentryLockReason;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferEntity.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\u0018\u00002\u00020\u0001:\u0003:;<B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\b\u001a\u00060\tj\u0002`\n\u0012\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0015\u0010\b\u001a\u00060\tj\u0002`\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001b\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00104R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001fR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001fR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108¨\u0006="}, d2 = {"Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "Ljava/io/Serializable;", "id", "", "pensionReference", "transferredValue", "Ljava/math/BigDecimal;", TransferOnlyRoute.ARG_TOTAL_VALUE, "requestDate", "", "Lcom/moneyfarm/domain/entities/DateTime;", "expirationDate", TransferOnlyRoute.ARG_PROVIDER_NAME, "sippDocumentLink", "portfolioDestination", "status", "Lcom/moneyfarm/domain/entities/payment/TransferEntity$Status;", "transferInSource", "Lcom/moneyfarm/domain/entities/payment/TransferEntity$TransferInSource;", "type", "Lcom/moneyfarm/domain/entities/payment/TransferInType;", SentryLockReason.JsonKeys.ADDRESS, "Lcom/moneyfarm/domain/entities/payment/TransferEntity$Address;", "isCrystallised", "", TransferOnlyRoute.ARG_VALUATION_DATE, TransferOnlyRoute.ARG_PROVIDER_ID, "hasBankruptcyOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/TransferEntity$Status;Lcom/moneyfarm/domain/entities/payment/TransferEntity$TransferInSource;Lcom/moneyfarm/domain/entities/payment/TransferInType;Lcom/moneyfarm/domain/entities/payment/TransferEntity$Address;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getPensionReference", "getTransferredValue", "()Ljava/math/BigDecimal;", "getTotalValue", "getRequestDate", "()J", "getExpirationDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProviderName", "getSippDocumentLink", "getPortfolioDestination", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/TransferEntity$Status;", "getTransferInSource", "()Lcom/moneyfarm/domain/entities/payment/TransferEntity$TransferInSource;", "getType", "()Lcom/moneyfarm/domain/entities/payment/TransferInType;", "getAddress", "()Lcom/moneyfarm/domain/entities/payment/TransferEntity$Address;", "()Z", "getValuationDate", "getProviderId", "getHasBankruptcyOrder", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "Status", "TransferInSource", "Address", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferEntity implements Serializable {
    private final Address address;
    private final Long expirationDate;
    private final Boolean hasBankruptcyOrder;
    private final String id;
    private final boolean isCrystallised;
    private final String pensionReference;
    private final String portfolioDestination;
    private final String providerId;
    private final String providerName;
    private final long requestDate;
    private final String sippDocumentLink;
    private final Status status;
    private final BigDecimal totalValue;
    private final TransferInSource transferInSource;
    private final BigDecimal transferredValue;
    private final TransferInType type;
    private final String valuationDate;

    public TransferEntity(String id, String pensionReference, BigDecimal transferredValue, BigDecimal totalValue, long j, Long l, String providerName, String str, String str2, Status status, TransferInSource transferInSource, TransferInType type, Address address, boolean z, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pensionReference, "pensionReference");
        Intrinsics.checkNotNullParameter(transferredValue, "transferredValue");
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(address, "address");
        this.id = id;
        this.pensionReference = pensionReference;
        this.transferredValue = transferredValue;
        this.totalValue = totalValue;
        this.requestDate = j;
        this.expirationDate = l;
        this.providerName = providerName;
        this.sippDocumentLink = str;
        this.portfolioDestination = str2;
        this.status = status;
        this.transferInSource = transferInSource;
        this.type = type;
        this.address = address;
        this.isCrystallised = z;
        this.valuationDate = str3;
        this.providerId = str4;
        this.hasBankruptcyOrder = bool;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TransferEntity(java.lang.String r22, java.lang.String r23, java.math.BigDecimal r24, java.math.BigDecimal r25, long r26, java.lang.Long r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, com.moneyfarm.domain.entities.payment.TransferEntity.Status r32, com.moneyfarm.domain.entities.payment.TransferEntity.TransferInSource r33, com.moneyfarm.domain.entities.payment.TransferInType r34, com.moneyfarm.domain.entities.payment.TransferEntity.Address r35, boolean r36, java.lang.String r37, java.lang.String r38, java.lang.Boolean r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            r21 = this;
            r0 = r40
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto La
            r1 = 0
            r17 = r1
            goto Lc
        La:
            r17 = r36
        Lc:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            r2 = 0
            if (r1 == 0) goto L14
            r18 = r2
            goto L16
        L14:
            r18 = r37
        L16:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L1f
            r19 = r2
            goto L21
        L1f:
            r19 = r38
        L21:
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L45
            r20 = r2
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r16 = r35
            r2 = r21
            goto L63
        L45:
            r20 = r39
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r16 = r35
        L63:
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.domain.entities.payment.TransferEntity.<init>(java.lang.String, java.lang.String, java.math.BigDecimal, java.math.BigDecimal, long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, com.moneyfarm.domain.entities.payment.TransferEntity$Status, com.moneyfarm.domain.entities.payment.TransferEntity$TransferInSource, com.moneyfarm.domain.entities.payment.TransferInType, com.moneyfarm.domain.entities.payment.TransferEntity$Address, boolean, java.lang.String, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getId() {
        return this.id;
    }

    public final String getPensionReference() {
        return this.pensionReference;
    }

    public final BigDecimal getTransferredValue() {
        return this.transferredValue;
    }

    public final BigDecimal getTotalValue() {
        return this.totalValue;
    }

    public final long getRequestDate() {
        return this.requestDate;
    }

    public final Long getExpirationDate() {
        return this.expirationDate;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final String getSippDocumentLink() {
        return this.sippDocumentLink;
    }

    public final String getPortfolioDestination() {
        return this.portfolioDestination;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final TransferInSource getTransferInSource() {
        return this.transferInSource;
    }

    public final TransferInType getType() {
        return this.type;
    }

    public final Address getAddress() {
        return this.address;
    }

    /* renamed from: isCrystallised, reason: from getter */
    public final boolean getIsCrystallised() {
        return this.isCrystallised;
    }

    public final String getValuationDate() {
        return this.valuationDate;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final Boolean getHasBankruptcyOrder() {
        return this.hasBankruptcyOrder;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/TransferEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NotManaged", "AwaitingForm", "Progress", "Completed", "Rejected", "Failed", "Cancelled", "OnHold", "Expired", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status NotManaged = new Status("NotManaged", 0);
        public static final Status AwaitingForm = new Status("AwaitingForm", 1);
        public static final Status Progress = new Status("Progress", 2);
        public static final Status Completed = new Status("Completed", 3);
        public static final Status Rejected = new Status("Rejected", 4);
        public static final Status Failed = new Status("Failed", 5);
        public static final Status Cancelled = new Status("Cancelled", 6);
        public static final Status OnHold = new Status("OnHold", 7);
        public static final Status Expired = new Status("Expired", 8);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{NotManaged, AwaitingForm, Progress, Completed, Rejected, Failed, Cancelled, OnHold, Expired};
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

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/TransferEntity$TransferInSource;", "", "<init>", "(Ljava/lang/String;I)V", "FindCheckTransfer", "Customer", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TransferInSource {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransferInSource[] $VALUES;
        public static final TransferInSource FindCheckTransfer = new TransferInSource("FindCheckTransfer", 0);
        public static final TransferInSource Customer = new TransferInSource("Customer", 1);

        private static final /* synthetic */ TransferInSource[] $values() {
            return new TransferInSource[]{FindCheckTransfer, Customer};
        }

        public static EnumEntries<TransferInSource> getEntries() {
            return $ENTRIES;
        }

        public static TransferInSource valueOf(String str) {
            return (TransferInSource) Enum.valueOf(TransferInSource.class, str);
        }

        public static TransferInSource[] values() {
            return (TransferInSource[]) $VALUES.clone();
        }

        private TransferInSource(String str, int i) {
        }

        static {
            TransferInSource[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: TransferEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/TransferEntity$Address;", "", "line1", "", "line2", "line3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLine1", "()Ljava/lang/String;", "getLine2", "getLine3", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Address {
        private final String line1;
        private final String line2;
        private final String line3;

        public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = address.line1;
            }
            if ((i & 2) != 0) {
                str2 = address.line2;
            }
            if ((i & 4) != 0) {
                str3 = address.line3;
            }
            return address.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLine1() {
            return this.line1;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLine2() {
            return this.line2;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLine3() {
            return this.line3;
        }

        public final Address copy(String line1, String line2, String line3) {
            return new Address(line1, line2, line3);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Address)) {
                return false;
            }
            Address address = (Address) other;
            return Intrinsics.areEqual(this.line1, address.line1) && Intrinsics.areEqual(this.line2, address.line2) && Intrinsics.areEqual(this.line3, address.line3);
        }

        public int hashCode() {
            String str = this.line1;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.line2;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.line3;
            return hashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Address(line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ")";
        }

        public Address(String str, String str2, String str3) {
            this.line1 = str;
            this.line2 = str2;
            this.line3 = str3;
        }

        public final String getLine1() {
            return this.line1;
        }

        public final String getLine2() {
            return this.line2;
        }

        public final String getLine3() {
            return this.line3;
        }
    }
}
