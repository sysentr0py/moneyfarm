package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsExAnteSuitabilityReportEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "", "documentId", "", "status", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity$Status;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity$Status;)V", "getDocumentId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity$Status;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsExAnteSuitabilityReportEntity {
    private final String documentId;
    private final Status status;

    public static /* synthetic */ PortfolioRecommendationsExAnteSuitabilityReportEntity copy$default(PortfolioRecommendationsExAnteSuitabilityReportEntity portfolioRecommendationsExAnteSuitabilityReportEntity, String str, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioRecommendationsExAnteSuitabilityReportEntity.documentId;
        }
        if ((i & 2) != 0) {
            status = portfolioRecommendationsExAnteSuitabilityReportEntity.status;
        }
        return portfolioRecommendationsExAnteSuitabilityReportEntity.copy(str, status);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final PortfolioRecommendationsExAnteSuitabilityReportEntity copy(String documentId, Status status) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PortfolioRecommendationsExAnteSuitabilityReportEntity(documentId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsExAnteSuitabilityReportEntity)) {
            return false;
        }
        PortfolioRecommendationsExAnteSuitabilityReportEntity portfolioRecommendationsExAnteSuitabilityReportEntity = (PortfolioRecommendationsExAnteSuitabilityReportEntity) other;
        return Intrinsics.areEqual(this.documentId, portfolioRecommendationsExAnteSuitabilityReportEntity.documentId) && this.status == portfolioRecommendationsExAnteSuitabilityReportEntity.status;
    }

    public int hashCode() {
        return (this.documentId.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsExAnteSuitabilityReportEntity(documentId=" + this.documentId + ", status=" + this.status + ")";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioRecommendationsExAnteSuitabilityReportEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Accepted", "Generated", "Unknown", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Accepted = new Status("Accepted", 0);
        public static final Status Generated = new Status("Generated", 1);
        public static final Status Unknown = new Status("Unknown", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Accepted, Generated, Unknown};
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

    public PortfolioRecommendationsExAnteSuitabilityReportEntity(String documentId, Status status) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.documentId = documentId;
        this.status = status;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final Status getStatus() {
        return this.status;
    }
}
