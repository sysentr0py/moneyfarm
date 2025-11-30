package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDisinvestmentRequestEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B;\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "", "id", "", "createdAt", "", "Lcom/moneyfarm/domain/entities/DateTime;", "updatedAt", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "reason", "<init>", "(Ljava/lang/String;JJLcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCreatedAt", "()J", "getUpdatedAt", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "getReason", "Partial", "Liquidation", "Status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Liquidation;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Partial;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class PortfolioDisinvestmentRequestEntity {
    private final long createdAt;
    private final String id;
    private final String reason;
    private final Status status;
    private final long updatedAt;

    public /* synthetic */ PortfolioDisinvestmentRequestEntity(String str, long j, long j2, Status status, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, status, str2);
    }

    private PortfolioDisinvestmentRequestEntity(String str, long j, long j2, Status status, String str2) {
        this.id = str;
        this.createdAt = j;
        this.updatedAt = j2;
        this.status = status;
        this.reason = str2;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* compiled from: PortfolioDisinvestmentRequestEntity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0005\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Partial;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "id", "", "createdAt", "", "Lcom/moneyfarm/domain/entities/DateTime;", "updatedAt", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "reason", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Ljava/lang/String;JJLcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Ljava/lang/String;Ljava/lang/Number;)V", "getAmount", "()Ljava/lang/Number;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Partial extends PortfolioDisinvestmentRequestEntity {
        private final Number amount;

        public final Number getAmount() {
            return this.amount;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Partial(String id, long j, long j2, Status status, String str, Number amount) {
            super(id, j, j2, status, str, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.amount = amount;
        }
    }

    /* compiled from: PortfolioDisinvestmentRequestEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Liquidation;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "id", "", "createdAt", "", "Lcom/moneyfarm/domain/entities/DateTime;", "updatedAt", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "reason", "<init>", "(Ljava/lang/String;JJLcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Ljava/lang/String;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Liquidation extends PortfolioDisinvestmentRequestEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Liquidation(String id, long j, long j2, Status status, String str) {
            super(id, j, j2, status, str, null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(status, "status");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioDisinvestmentRequestEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Pending", "Cancelled", "Completed", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Pending = new Status("Pending", 0);
        public static final Status Cancelled = new Status("Cancelled", 1);
        public static final Status Completed = new Status("Completed", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Pending, Cancelled, Completed};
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
