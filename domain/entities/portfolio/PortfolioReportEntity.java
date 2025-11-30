package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioReportEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Status;", "details", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Details;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Status;Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Details;)V", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Status;", "getDetails", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Details;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Status", "Details", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioReportEntity {
    private final Details details;
    private final Status status;

    public static /* synthetic */ PortfolioReportEntity copy$default(PortfolioReportEntity portfolioReportEntity, Status status, Details details, int i, Object obj) {
        if ((i & 1) != 0) {
            status = portfolioReportEntity.status;
        }
        if ((i & 2) != 0) {
            details = portfolioReportEntity.details;
        }
        return portfolioReportEntity.copy(status, details);
    }

    /* renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    public final PortfolioReportEntity copy(Status status, Details details) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new PortfolioReportEntity(status, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioReportEntity)) {
            return false;
        }
        PortfolioReportEntity portfolioReportEntity = (PortfolioReportEntity) other;
        return this.status == portfolioReportEntity.status && Intrinsics.areEqual(this.details, portfolioReportEntity.details);
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        Details details = this.details;
        return hashCode + (details == null ? 0 : details.hashCode());
    }

    public String toString() {
        return "PortfolioReportEntity(status=" + this.status + ", details=" + this.details + ")";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioReportEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "PROCESSING", "READY", "ERROR", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status PROCESSING = new Status("PROCESSING", 0);
        public static final Status READY = new Status("READY", 1);
        public static final Status ERROR = new Status("ERROR", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{PROCESSING, READY, ERROR};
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

    public PortfolioReportEntity(Status status, Details details) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.details = details;
    }

    public /* synthetic */ PortfolioReportEntity(Status status, Details details, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, (i & 2) != 0 ? null : details);
    }

    public final Details getDetails() {
        return this.details;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* compiled from: PortfolioReportEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity$Details;", "", "markdown", "", "createdAt", "Ljava/util/Date;", "externalId", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "getMarkdown", "()Ljava/lang/String;", "getCreatedAt", "()Ljava/util/Date;", "getExternalId", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Details {
        private final Date createdAt;
        private final String externalId;
        private final String markdown;

        public static /* synthetic */ Details copy$default(Details details, String str, Date date, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = details.markdown;
            }
            if ((i & 2) != 0) {
                date = details.createdAt;
            }
            if ((i & 4) != 0) {
                str2 = details.externalId;
            }
            return details.copy(str, date, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* renamed from: component2, reason: from getter */
        public final Date getCreatedAt() {
            return this.createdAt;
        }

        /* renamed from: component3, reason: from getter */
        public final String getExternalId() {
            return this.externalId;
        }

        public final Details copy(String markdown, Date createdAt, String externalId) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            return new Details(markdown, createdAt, externalId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.areEqual(this.markdown, details.markdown) && Intrinsics.areEqual(this.createdAt, details.createdAt) && Intrinsics.areEqual(this.externalId, details.externalId);
        }

        public int hashCode() {
            return (((this.markdown.hashCode() * 31) + this.createdAt.hashCode()) * 31) + this.externalId.hashCode();
        }

        public String toString() {
            return "Details(markdown=" + this.markdown + ", createdAt=" + this.createdAt + ", externalId=" + this.externalId + ")";
        }

        public Details(String markdown, Date createdAt, String externalId) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(createdAt, "createdAt");
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            this.markdown = markdown;
            this.createdAt = createdAt;
            this.externalId = externalId;
        }

        public final Date getCreatedAt() {
            return this.createdAt;
        }

        public final String getExternalId() {
            return this.externalId;
        }

        public final String getMarkdown() {
            return this.markdown;
        }
    }
}
