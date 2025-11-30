package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import io.sentry.protocol.Request;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioRecommendationsEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "", "recommendationId", "", "availablePortfolios", "", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity$AvailablePortfolio;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRecommendationId", "()Ljava/lang/String;", "getAvailablePortfolios", "()Ljava/util/List;", "getPortfolioByStatus", "", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;)Ljava/lang/Integer;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "AvailablePortfolio", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsEntity {
    private final List<AvailablePortfolio> availablePortfolios;
    private final String recommendationId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioRecommendationsEntity copy$default(PortfolioRecommendationsEntity portfolioRecommendationsEntity, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioRecommendationsEntity.recommendationId;
        }
        if ((i & 2) != 0) {
            list = portfolioRecommendationsEntity.availablePortfolios;
        }
        return portfolioRecommendationsEntity.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final List<AvailablePortfolio> component2() {
        return this.availablePortfolios;
    }

    public final PortfolioRecommendationsEntity copy(String recommendationId, List<AvailablePortfolio> availablePortfolios) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        return new PortfolioRecommendationsEntity(recommendationId, availablePortfolios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsEntity)) {
            return false;
        }
        PortfolioRecommendationsEntity portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) other;
        return Intrinsics.areEqual(this.recommendationId, portfolioRecommendationsEntity.recommendationId) && Intrinsics.areEqual(this.availablePortfolios, portfolioRecommendationsEntity.availablePortfolios);
    }

    public int hashCode() {
        return (this.recommendationId.hashCode() * 31) + this.availablePortfolios.hashCode();
    }

    public String toString() {
        return "PortfolioRecommendationsEntity(recommendationId=" + this.recommendationId + ", availablePortfolios=" + this.availablePortfolios + ")";
    }

    /* compiled from: PortfolioRecommendationsEntity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity$AvailablePortfolio;", "", "riskLevel", "", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "modelPortfolioId", "", "<init>", "(ILcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Ljava/lang/String;)V", "getRiskLevel", "()I", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "getModelPortfolioId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AvailablePortfolio {
        private final String modelPortfolioId;
        private final int riskLevel;
        private final PortfolioSuitabilityTypeEntity status;

        public static /* synthetic */ AvailablePortfolio copy$default(AvailablePortfolio availablePortfolio, int i, PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = availablePortfolio.riskLevel;
            }
            if ((i2 & 2) != 0) {
                portfolioSuitabilityTypeEntity = availablePortfolio.status;
            }
            if ((i2 & 4) != 0) {
                str = availablePortfolio.modelPortfolioId;
            }
            return availablePortfolio.copy(i, portfolioSuitabilityTypeEntity, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component2, reason: from getter */
        public final PortfolioSuitabilityTypeEntity getStatus() {
            return this.status;
        }

        /* renamed from: component3, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final AvailablePortfolio copy(int riskLevel, PortfolioSuitabilityTypeEntity status, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            return new AvailablePortfolio(riskLevel, status, modelPortfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvailablePortfolio)) {
                return false;
            }
            AvailablePortfolio availablePortfolio = (AvailablePortfolio) other;
            return this.riskLevel == availablePortfolio.riskLevel && this.status == availablePortfolio.status && Intrinsics.areEqual(this.modelPortfolioId, availablePortfolio.modelPortfolioId);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.riskLevel) * 31) + this.status.hashCode()) * 31) + this.modelPortfolioId.hashCode();
        }

        public String toString() {
            return "AvailablePortfolio(riskLevel=" + this.riskLevel + ", status=" + this.status + ", modelPortfolioId=" + this.modelPortfolioId + ")";
        }

        public AvailablePortfolio(int i, PortfolioSuitabilityTypeEntity status, String modelPortfolioId) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            this.riskLevel = i;
            this.status = status;
            this.modelPortfolioId = modelPortfolioId;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final int getRiskLevel() {
            return this.riskLevel;
        }

        public final PortfolioSuitabilityTypeEntity getStatus() {
            return this.status;
        }
    }

    public PortfolioRecommendationsEntity(String recommendationId, List<AvailablePortfolio> availablePortfolios) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        this.recommendationId = recommendationId;
        this.availablePortfolios = availablePortfolios;
    }

    public final List<AvailablePortfolio> getAvailablePortfolios() {
        return this.availablePortfolios;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final Integer getPortfolioByStatus(PortfolioSuitabilityTypeEntity status) {
        Object obj;
        Intrinsics.checkNotNullParameter(status, "status");
        Iterator<T> it = this.availablePortfolios.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AvailablePortfolio) obj).getStatus() == status) {
                break;
            }
        }
        AvailablePortfolio availablePortfolio = (AvailablePortfolio) obj;
        if (availablePortfolio != null) {
            return Integer.valueOf(availablePortfolio.getRiskLevel());
        }
        return null;
    }
}
