package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WithdrawalEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "Ljava/io/Serializable;", "id", "", "requestDate", "Ljava/util/Date;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "status", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity$Status;", TypedValues.Custom.S_REFERENCE, "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity$Status;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRequestDate", "()Ljava/util/Date;", "getAmount", "()Ljava/math/BigDecimal;", "getStatus", "()Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity$Status;", "getReference", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class WithdrawalEntity implements Serializable {
    private final BigDecimal amount;
    private final String id;
    private final String reference;
    private final Date requestDate;
    private final Status status;

    public static /* synthetic */ WithdrawalEntity copy$default(WithdrawalEntity withdrawalEntity, String str, Date date, BigDecimal bigDecimal, Status status, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = withdrawalEntity.id;
        }
        if ((i & 2) != 0) {
            date = withdrawalEntity.requestDate;
        }
        if ((i & 4) != 0) {
            bigDecimal = withdrawalEntity.amount;
        }
        if ((i & 8) != 0) {
            status = withdrawalEntity.status;
        }
        if ((i & 16) != 0) {
            str2 = withdrawalEntity.reference;
        }
        String str3 = str2;
        BigDecimal bigDecimal2 = bigDecimal;
        return withdrawalEntity.copy(str, date, bigDecimal2, status, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Date getRequestDate() {
        return this.requestDate;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReference() {
        return this.reference;
    }

    public final WithdrawalEntity copy(String id, Date requestDate, BigDecimal amount, Status status, String reference) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestDate, "requestDate");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(reference, "reference");
        return new WithdrawalEntity(id, requestDate, amount, status, reference);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WithdrawalEntity)) {
            return false;
        }
        WithdrawalEntity withdrawalEntity = (WithdrawalEntity) other;
        return Intrinsics.areEqual(this.id, withdrawalEntity.id) && Intrinsics.areEqual(this.requestDate, withdrawalEntity.requestDate) && Intrinsics.areEqual(this.amount, withdrawalEntity.amount) && this.status == withdrawalEntity.status && Intrinsics.areEqual(this.reference, withdrawalEntity.reference);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.requestDate.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.status.hashCode()) * 31) + this.reference.hashCode();
    }

    public String toString() {
        return "WithdrawalEntity(id=" + this.id + ", requestDate=" + this.requestDate + ", amount=" + this.amount + ", status=" + this.status + ", reference=" + this.reference + ")";
    }

    public WithdrawalEntity(String id, Date requestDate, BigDecimal amount, Status status, String reference) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestDate, "requestDate");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(reference, "reference");
        this.id = id;
        this.requestDate = requestDate;
        this.amount = amount;
        this.status = status;
        this.reference = reference;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final String getId() {
        return this.id;
    }

    public final String getReference() {
        return this.reference;
    }

    public final Date getRequestDate() {
        return this.requestDate;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WithdrawalEntity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity$Status;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Pending", "Executing", "Executed", "Completed", "Canceled", "Failed", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements Serializable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Pending = new Status("Pending", 0);
        public static final Status Executing = new Status("Executing", 1);
        public static final Status Executed = new Status("Executed", 2);
        public static final Status Completed = new Status("Completed", 3);
        public static final Status Canceled = new Status("Canceled", 4);
        public static final Status Failed = new Status("Failed", 5);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Pending, Executing, Executed, Completed, Canceled, Failed};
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
}
