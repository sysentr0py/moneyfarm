package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsSustainabilityEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity;", "", "modelPortfolioId", "", "status", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity$Status;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity$Status;)V", "getModelPortfolioId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity$Status;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsSustainabilityEntity {
    private final String modelPortfolioId;
    private final Status status;

    public static /* synthetic */ PortfolioRecommendationsSustainabilityEntity copy$default(PortfolioRecommendationsSustainabilityEntity portfolioRecommendationsSustainabilityEntity, String str, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioRecommendationsSustainabilityEntity.modelPortfolioId;
        }
        if ((i & 2) != 0) {
            status = portfolioRecommendationsSustainabilityEntity.status;
        }
        return portfolioRecommendationsSustainabilityEntity.copy(str, status);
    }

    /* renamed from: component1, reason: from getter */
    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final PortfolioRecommendationsSustainabilityEntity copy(String modelPortfolioId, Status status) {
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PortfolioRecommendationsSustainabilityEntity(modelPortfolioId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsSustainabilityEntity)) {
            return false;
        }
        PortfolioRecommendationsSustainabilityEntity portfolioRecommendationsSustainabilityEntity = (PortfolioRecommendationsSustainabilityEntity) other;
        return Intrinsics.areEqual(this.modelPortfolioId, portfolioRecommendationsSustainabilityEntity.modelPortfolioId) && this.status == portfolioRecommendationsSustainabilityEntity.status;
    }

    public int hashCode() {
        return (this.modelPortfolioId.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsSustainabilityEntity(modelPortfolioId=" + this.modelPortfolioId + ", status=" + this.status + ")";
    }

    public PortfolioRecommendationsSustainabilityEntity(String modelPortfolioId, Status status) {
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.modelPortfolioId = modelPortfolioId;
        this.status = status;
    }

    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioRecommendationsSustainabilityEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsSustainabilityEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "InLine", "NotInLine", "Undefined", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status InLine = new Status("InLine", 0);
        public static final Status NotInLine = new Status("NotInLine", 1);
        public static final Status Undefined = new Status("Undefined", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{InLine, NotInLine, Undefined};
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
