package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDefinition.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u00012BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010%\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "id", "", "name", "account", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;", "canBeClosed", "", "marketValue", "", InvestmentStyleKt.CASH_KEY, "Ljava/math/BigDecimal;", "tradableCash", "reservedCash", "unsettledCash", "withdrawableCash", "netContribution", "assetClasses", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$AssetClass;", "holdings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "firstInvestmentOn", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;", "timeHorizonYears", "", "suitabilityStatus", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "modelPortfolioId", "maxPortfolioLevels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;ZLjava/lang/Number;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;ILcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Ljava/lang/String;Ljava/lang/Number;)V", "getRecommendation", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;", "getTimeHorizonYears", "()I", "getSuitabilityStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "getModelPortfolioId", "()Ljava/lang/String;", "getMaxPortfolioLevels", "()Ljava/lang/Number;", "Recommendation", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioEntity extends PortfolioDefinition {
    private final Number maxPortfolioLevels;
    private final String modelPortfolioId;
    private final Recommendation recommendation;
    private final PortfolioSuitabilityTypeEntity suitabilityStatus;
    private final int timeHorizonYears;

    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    public final int getTimeHorizonYears() {
        return this.timeHorizonYears;
    }

    public final PortfolioSuitabilityTypeEntity getSuitabilityStatus() {
        return this.suitabilityStatus;
    }

    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    public final Number getMaxPortfolioLevels() {
        return this.maxPortfolioLevels;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioEntity(String id, String name, PortfolioDefinition.Account account, boolean z, Number marketValue, BigDecimal cash, BigDecimal tradableCash, BigDecimal reservedCash, BigDecimal unsettledCash, BigDecimal withdrawableCash, Number netContribution, List<PortfolioDefinition.AssetClass> assetClasses, List<PortfolioDefinition.Holding> holdings, PortfolioDefinition.Status status, PortfolioTypeEntity portfolioType, String str, InvestmentStrategyEntity investmentStrategy, Recommendation recommendation, int i, PortfolioSuitabilityTypeEntity suitabilityStatus, String modelPortfolioId, Number maxPortfolioLevels) {
        super(id, name, account, z, marketValue, cash, tradableCash, reservedCash, unsettledCash, withdrawableCash, netContribution, assetClasses, holdings, status, portfolioType, str, investmentStrategy, null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(reservedCash, "reservedCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(withdrawableCash, "withdrawableCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(holdings, "holdings");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        Intrinsics.checkNotNullParameter(suitabilityStatus, "suitabilityStatus");
        Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
        Intrinsics.checkNotNullParameter(maxPortfolioLevels, "maxPortfolioLevels");
        this.recommendation = recommendation;
        this.timeHorizonYears = i;
        this.suitabilityStatus = suitabilityStatus;
        this.modelPortfolioId = modelPortfolioId;
        this.maxPortfolioLevels = maxPortfolioLevels;
    }

    /* compiled from: PortfolioDefinition.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity$Recommendation;", "", "id", "", "timeHorizonYears", "", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "riskLevel", "modelPortfolioId", "suitabilityStatus", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "<init>", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;ILjava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTimeHorizonYears", "()I", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getRiskLevel", "getModelPortfolioId", "getSuitabilityStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "getSatellites", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Recommendation {
        private final String id;
        private final InvestmentAllocationEntity investmentAllocation;
        private final InvestmentStyleEntity investmentStyle;
        private final String modelPortfolioId;
        private final int riskLevel;
        private final List<String> satellites;
        private final PortfolioSuitabilityTypeEntity suitabilityStatus;
        private final int timeHorizonYears;

        public static /* synthetic */ Recommendation copy$default(Recommendation recommendation, String str, int i, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, int i2, String str2, PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = recommendation.id;
            }
            if ((i3 & 2) != 0) {
                i = recommendation.timeHorizonYears;
            }
            if ((i3 & 4) != 0) {
                investmentStyleEntity = recommendation.investmentStyle;
            }
            if ((i3 & 8) != 0) {
                investmentAllocationEntity = recommendation.investmentAllocation;
            }
            if ((i3 & 16) != 0) {
                i2 = recommendation.riskLevel;
            }
            if ((i3 & 32) != 0) {
                str2 = recommendation.modelPortfolioId;
            }
            if ((i3 & 64) != 0) {
                portfolioSuitabilityTypeEntity = recommendation.suitabilityStatus;
            }
            if ((i3 & 128) != 0) {
                list = recommendation.satellites;
            }
            PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity2 = portfolioSuitabilityTypeEntity;
            List list2 = list;
            int i4 = i2;
            String str3 = str2;
            return recommendation.copy(str, i, investmentStyleEntity, investmentAllocationEntity, i4, str3, portfolioSuitabilityTypeEntity2, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        /* renamed from: component5, reason: from getter */
        public final int getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component6, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component7, reason: from getter */
        public final PortfolioSuitabilityTypeEntity getSuitabilityStatus() {
            return this.suitabilityStatus;
        }

        public final List<String> component8() {
            return this.satellites;
        }

        public final Recommendation copy(String id, int timeHorizonYears, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, int riskLevel, String modelPortfolioId, PortfolioSuitabilityTypeEntity suitabilityStatus, List<String> satellites) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(suitabilityStatus, "suitabilityStatus");
            Intrinsics.checkNotNullParameter(satellites, "satellites");
            return new Recommendation(id, timeHorizonYears, investmentStyle, investmentAllocation, riskLevel, modelPortfolioId, suitabilityStatus, satellites);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recommendation)) {
                return false;
            }
            Recommendation recommendation = (Recommendation) other;
            return Intrinsics.areEqual(this.id, recommendation.id) && this.timeHorizonYears == recommendation.timeHorizonYears && this.investmentStyle == recommendation.investmentStyle && this.investmentAllocation == recommendation.investmentAllocation && this.riskLevel == recommendation.riskLevel && Intrinsics.areEqual(this.modelPortfolioId, recommendation.modelPortfolioId) && this.suitabilityStatus == recommendation.suitabilityStatus && Intrinsics.areEqual(this.satellites, recommendation.satellites);
        }

        public int hashCode() {
            return (((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.timeHorizonYears)) * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + Integer.hashCode(this.riskLevel)) * 31) + this.modelPortfolioId.hashCode()) * 31) + this.suitabilityStatus.hashCode()) * 31) + this.satellites.hashCode();
        }

        public String toString() {
            return "Recommendation(id=" + this.id + ", timeHorizonYears=" + this.timeHorizonYears + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", riskLevel=" + this.riskLevel + ", modelPortfolioId=" + this.modelPortfolioId + ", suitabilityStatus=" + this.suitabilityStatus + ", satellites=" + this.satellites + ")";
        }

        public Recommendation(String id, int i, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, int i2, String modelPortfolioId, PortfolioSuitabilityTypeEntity suitabilityStatus, List<String> satellites) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(suitabilityStatus, "suitabilityStatus");
            Intrinsics.checkNotNullParameter(satellites, "satellites");
            this.id = id;
            this.timeHorizonYears = i;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.riskLevel = i2;
            this.modelPortfolioId = modelPortfolioId;
            this.suitabilityStatus = suitabilityStatus;
            this.satellites = satellites;
        }

        public final String getId() {
            return this.id;
        }

        public final int getTimeHorizonYears() {
            return this.timeHorizonYears;
        }

        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final int getRiskLevel() {
            return this.riskLevel;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final PortfolioSuitabilityTypeEntity getSuitabilityStatus() {
            return this.suitabilityStatus;
        }

        public final List<String> getSatellites() {
            return this.satellites;
        }
    }
}
