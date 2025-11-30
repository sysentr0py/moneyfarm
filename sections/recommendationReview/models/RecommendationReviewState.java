package com.moneyfarm.sections.recommendationReview.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.ModelPortfolioComponentsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendationReviewState.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002OPB\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\u0004\b\u001d\u0010\u001eJM\u00105\u001a\u0002062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u00108\u001a\u0004\u0018\u00010\n2\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u0002062\u0006\u00108\u001a\u00020\nJ\u000e\u0010@\u001a\u0002062\u0006\u0010A\u001a\u00020\u0013J\u0006\u0010B\u001a\u00020\u0013J\u0006\u0010C\u001a\u00020\nJ\u0006\u0010D\u001a\u00020:J\u0006\u0010E\u001a\u00020<J\u0006\u0010F\u001a\u00020\u0011J\u0006\u0010G\u001a\u00020\nJ\b\u0010H\u001a\u0004\u0018\u00010IJ\b\u0010J\u001a\u0004\u0018\u00010\u0003J\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\fJ\u0006\u0010L\u001a\u00020MJ\u0006\u0010N\u001a\u00020MR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0018\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006Q"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;", "Ljava/io/Serializable;", "portfolioId", "", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "portfolioSuitabilityType", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioSuitabilityType;", "portfolioSuitabilityReason", "remainingYears", "", "totalPortfolioLevels", "", "maxPortfolioLevel", "remotePortfolioProfile", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioProfile;", "supportedTimeHorizonYears", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "portfolioRecommendations", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "selectedPortfolioProfile", "marketValue", "", "netContribution", "monthlyContributions", "availableSatellites", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component;", "deprecatedSatellites", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioSuitabilityType;Ljava/lang/String;ILjava/util/List;ILcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioProfile;Ljava/util/List;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioProfile;DDDLjava/util/List;Ljava/util/Set;)V", "getPortfolioId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getPortfolioSuitabilityType", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioSuitabilityType;", "getPortfolioSuitabilityReason", "getRemainingYears", "()I", "getTotalPortfolioLevels", "()Ljava/util/List;", "getMaxPortfolioLevel", "getRemotePortfolioProfile", "()Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioProfile;", "getSupportedTimeHorizonYears", "getMarketValue", "()D", "getNetContribution", "getMonthlyContributions", "getAvailableSatellites", "getDeprecatedSatellites", "()Ljava/util/Set;", "changePortfolioProfile", "", "timeHorizonType", "level", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "(Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;)V", "changeSelectedPortfolioLevel", "changePortfolioRecommendations", "recommendations", "getPortfolioRecommendations", "getSelectedLevel", "getSelectedInvestmentStyle", "getSelectedInvestmentAllocation", "getSelectedTimeHorizon", "getSelectedTimeHorizonYears", "getSelectedModelPortfolio", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity$AvailablePortfolio;", "getSelectedModelPortfolioId", "getSelectedThemes", "isSelectedPortfolioSuitableForThematics", "", "hasChanges", "PortfolioSuitabilityType", "PortfolioProfile", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecommendationReviewState implements Serializable {
    public static final int $stable = 8;
    private final List<ModelPortfolioComponentsEntity.Component> availableSatellites;
    private final Set<String> deprecatedSatellites;
    private final double marketValue;
    private final int maxPortfolioLevel;
    private final double monthlyContributions;
    private final double netContribution;
    private final String portfolioId;
    private PortfolioRecommendationsEntity portfolioRecommendations;
    private final String portfolioSuitabilityReason;
    private final PortfolioSuitabilityType portfolioSuitabilityType;
    private final ProductEntity product;
    private final int remainingYears;
    private final PortfolioProfile remotePortfolioProfile;
    private PortfolioProfile selectedPortfolioProfile;
    private final List<TimeHorizonEntity> supportedTimeHorizonYears;
    private final List<Integer> totalPortfolioLevels;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendationReviewState(String portfolioId, ProductEntity product, PortfolioSuitabilityType portfolioSuitabilityType, String portfolioSuitabilityReason, int i, List<Integer> totalPortfolioLevels, int i2, PortfolioProfile remotePortfolioProfile, List<? extends TimeHorizonEntity> supportedTimeHorizonYears, PortfolioRecommendationsEntity portfolioRecommendations, PortfolioProfile selectedPortfolioProfile, double d, double d2, double d3, List<ModelPortfolioComponentsEntity.Component> availableSatellites, Set<String> deprecatedSatellites) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(portfolioSuitabilityType, "portfolioSuitabilityType");
        Intrinsics.checkNotNullParameter(portfolioSuitabilityReason, "portfolioSuitabilityReason");
        Intrinsics.checkNotNullParameter(totalPortfolioLevels, "totalPortfolioLevels");
        Intrinsics.checkNotNullParameter(remotePortfolioProfile, "remotePortfolioProfile");
        Intrinsics.checkNotNullParameter(supportedTimeHorizonYears, "supportedTimeHorizonYears");
        Intrinsics.checkNotNullParameter(portfolioRecommendations, "portfolioRecommendations");
        Intrinsics.checkNotNullParameter(selectedPortfolioProfile, "selectedPortfolioProfile");
        Intrinsics.checkNotNullParameter(availableSatellites, "availableSatellites");
        Intrinsics.checkNotNullParameter(deprecatedSatellites, "deprecatedSatellites");
        this.portfolioId = portfolioId;
        this.product = product;
        this.portfolioSuitabilityType = portfolioSuitabilityType;
        this.portfolioSuitabilityReason = portfolioSuitabilityReason;
        this.remainingYears = i;
        this.totalPortfolioLevels = totalPortfolioLevels;
        this.maxPortfolioLevel = i2;
        this.remotePortfolioProfile = remotePortfolioProfile;
        this.supportedTimeHorizonYears = supportedTimeHorizonYears;
        this.portfolioRecommendations = portfolioRecommendations;
        this.selectedPortfolioProfile = selectedPortfolioProfile;
        this.marketValue = d;
        this.netContribution = d2;
        this.monthlyContributions = d3;
        this.availableSatellites = availableSatellites;
        this.deprecatedSatellites = deprecatedSatellites;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final ProductEntity getProduct() {
        return this.product;
    }

    public final PortfolioSuitabilityType getPortfolioSuitabilityType() {
        return this.portfolioSuitabilityType;
    }

    public final String getPortfolioSuitabilityReason() {
        return this.portfolioSuitabilityReason;
    }

    public final int getRemainingYears() {
        return this.remainingYears;
    }

    public final List<Integer> getTotalPortfolioLevels() {
        return this.totalPortfolioLevels;
    }

    public final int getMaxPortfolioLevel() {
        return this.maxPortfolioLevel;
    }

    public final PortfolioProfile getRemotePortfolioProfile() {
        return this.remotePortfolioProfile;
    }

    public final List<TimeHorizonEntity> getSupportedTimeHorizonYears() {
        return this.supportedTimeHorizonYears;
    }

    public final double getMarketValue() {
        return this.marketValue;
    }

    public final double getNetContribution() {
        return this.netContribution;
    }

    public final double getMonthlyContributions() {
        return this.monthlyContributions;
    }

    public final List<ModelPortfolioComponentsEntity.Component> getAvailableSatellites() {
        return this.availableSatellites;
    }

    public final Set<String> getDeprecatedSatellites() {
        return this.deprecatedSatellites;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void changePortfolioProfile$default(RecommendationReviewState recommendationReviewState, TimeHorizonEntity timeHorizonEntity, Integer num, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            timeHorizonEntity = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            investmentStyleEntity = null;
        }
        if ((i & 8) != 0) {
            investmentAllocationEntity = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        recommendationReviewState.changePortfolioProfile(timeHorizonEntity, num, investmentStyleEntity, investmentAllocationEntity, list);
    }

    public final void changePortfolioProfile(TimeHorizonEntity timeHorizonType, Integer level, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<String> satellites) {
        if (timeHorizonType == null) {
            timeHorizonType = this.selectedPortfolioProfile.getTimeHorizon();
        }
        TimeHorizonEntity timeHorizonEntity = timeHorizonType;
        int intValue = level != null ? level.intValue() : this.selectedPortfolioProfile.getLevel();
        if (investmentStyle == null) {
            investmentStyle = this.selectedPortfolioProfile.getInvestmentStyle();
        }
        InvestmentStyleEntity investmentStyleEntity = investmentStyle;
        if (investmentAllocation == null) {
            investmentAllocation = this.selectedPortfolioProfile.getInvestmentAllocation();
        }
        InvestmentAllocationEntity investmentAllocationEntity = investmentAllocation;
        if (satellites == null) {
            satellites = this.selectedPortfolioProfile.getSelectedSatellites();
        }
        this.selectedPortfolioProfile = new PortfolioProfile(timeHorizonEntity, intValue, investmentStyleEntity, investmentAllocationEntity, satellites);
    }

    public final void changeSelectedPortfolioLevel(int level) {
        if (level != -1) {
            this.selectedPortfolioProfile = PortfolioProfile.copy$default(this.selectedPortfolioProfile, null, level, null, null, null, 29, null);
        }
    }

    public final void changePortfolioRecommendations(PortfolioRecommendationsEntity recommendations) {
        Intrinsics.checkNotNullParameter(recommendations, "recommendations");
        this.portfolioRecommendations = recommendations;
    }

    public final PortfolioRecommendationsEntity getPortfolioRecommendations() {
        return this.portfolioRecommendations;
    }

    public final int getSelectedLevel() {
        return this.selectedPortfolioProfile.getLevel();
    }

    public final InvestmentStyleEntity getSelectedInvestmentStyle() {
        return this.selectedPortfolioProfile.getInvestmentStyle();
    }

    public final InvestmentAllocationEntity getSelectedInvestmentAllocation() {
        return this.selectedPortfolioProfile.getInvestmentAllocation();
    }

    public final TimeHorizonEntity getSelectedTimeHorizon() {
        return this.selectedPortfolioProfile.getTimeHorizon();
    }

    public final int getSelectedTimeHorizonYears() {
        return this.selectedPortfolioProfile.getTimeHorizon().getDefaultYear();
    }

    public final PortfolioRecommendationsEntity.AvailablePortfolio getSelectedModelPortfolio() {
        Object obj;
        Iterator<T> it = getPortfolioRecommendations().getAvailablePortfolios().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((PortfolioRecommendationsEntity.AvailablePortfolio) obj).getRiskLevel() == getSelectedLevel()) {
                break;
            }
        }
        return (PortfolioRecommendationsEntity.AvailablePortfolio) obj;
    }

    public final String getSelectedModelPortfolioId() {
        PortfolioRecommendationsEntity.AvailablePortfolio selectedModelPortfolio = getSelectedModelPortfolio();
        if (selectedModelPortfolio != null) {
            return selectedModelPortfolio.getModelPortfolioId();
        }
        return null;
    }

    public final List<String> getSelectedThemes() {
        return this.selectedPortfolioProfile.getSelectedSatellites();
    }

    public final boolean isSelectedPortfolioSuitableForThematics() {
        return this.selectedPortfolioProfile.isSuitableForThematics();
    }

    public final boolean hasChanges() {
        return !Intrinsics.areEqual(this.remotePortfolioProfile, this.selectedPortfolioProfile);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RecommendationReviewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioSuitabilityType;", "", "<init>", "(Ljava/lang/String;I)V", "UnsuitableConservative", "SuitableConservative", "Suitable", "SuitableAggressive", "UnsuitableAggressive", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class PortfolioSuitabilityType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PortfolioSuitabilityType[] $VALUES;
        public static final PortfolioSuitabilityType UnsuitableConservative = new PortfolioSuitabilityType("UnsuitableConservative", 0);
        public static final PortfolioSuitabilityType SuitableConservative = new PortfolioSuitabilityType("SuitableConservative", 1);
        public static final PortfolioSuitabilityType Suitable = new PortfolioSuitabilityType("Suitable", 2);
        public static final PortfolioSuitabilityType SuitableAggressive = new PortfolioSuitabilityType("SuitableAggressive", 3);
        public static final PortfolioSuitabilityType UnsuitableAggressive = new PortfolioSuitabilityType("UnsuitableAggressive", 4);

        private static final /* synthetic */ PortfolioSuitabilityType[] $values() {
            return new PortfolioSuitabilityType[]{UnsuitableConservative, SuitableConservative, Suitable, SuitableAggressive, UnsuitableAggressive};
        }

        public static EnumEntries<PortfolioSuitabilityType> getEntries() {
            return $ENTRIES;
        }

        public static PortfolioSuitabilityType valueOf(String str) {
            return (PortfolioSuitabilityType) Enum.valueOf(PortfolioSuitabilityType.class, str);
        }

        public static PortfolioSuitabilityType[] values() {
            return (PortfolioSuitabilityType[]) $VALUES.clone();
        }

        private PortfolioSuitabilityType(String str, int i) {
        }

        static {
            PortfolioSuitabilityType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: RecommendationReviewState.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JA\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\t\u0010%\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState$PortfolioProfile;", "Ljava/io/Serializable;", "timeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "level", "", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "selectedSatellites", "", "", "<init>", "(Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;ILcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;)V", "getTimeHorizon", "()Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "getLevel", "()I", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getSelectedSatellites", "()Ljava/util/List;", "isSuitableForThematics", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "component1", "component2", "component3", "component4", "component5", "copy", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PortfolioProfile implements Serializable {
        public static final int $stable = 8;
        private final InvestmentAllocationEntity investmentAllocation;
        private final InvestmentStyleEntity investmentStyle;
        private final int level;
        private final List<String> selectedSatellites;
        private final TimeHorizonEntity timeHorizon;

        public static /* synthetic */ PortfolioProfile copy$default(PortfolioProfile portfolioProfile, TimeHorizonEntity timeHorizonEntity, int i, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                timeHorizonEntity = portfolioProfile.timeHorizon;
            }
            if ((i2 & 2) != 0) {
                i = portfolioProfile.level;
            }
            if ((i2 & 4) != 0) {
                investmentStyleEntity = portfolioProfile.investmentStyle;
            }
            if ((i2 & 8) != 0) {
                investmentAllocationEntity = portfolioProfile.investmentAllocation;
            }
            if ((i2 & 16) != 0) {
                list = portfolioProfile.selectedSatellites;
            }
            List list2 = list;
            InvestmentStyleEntity investmentStyleEntity2 = investmentStyleEntity;
            return portfolioProfile.copy(timeHorizonEntity, i, investmentStyleEntity2, investmentAllocationEntity, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final TimeHorizonEntity getTimeHorizon() {
            return this.timeHorizon;
        }

        /* renamed from: component2, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<String> component5() {
            return this.selectedSatellites;
        }

        public final PortfolioProfile copy(TimeHorizonEntity timeHorizon, int level, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<String> selectedSatellites) {
            Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(selectedSatellites, "selectedSatellites");
            return new PortfolioProfile(timeHorizon, level, investmentStyle, investmentAllocation, selectedSatellites);
        }

        public String toString() {
            return "PortfolioProfile(timeHorizon=" + this.timeHorizon + ", level=" + this.level + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", selectedSatellites=" + this.selectedSatellites + ")";
        }

        public PortfolioProfile(TimeHorizonEntity timeHorizon, int i, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<String> selectedSatellites) {
            Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(selectedSatellites, "selectedSatellites");
            this.timeHorizon = timeHorizon;
            this.level = i;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.selectedSatellites = selectedSatellites;
        }

        public final TimeHorizonEntity getTimeHorizon() {
            return this.timeHorizon;
        }

        public final int getLevel() {
            return this.level;
        }

        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<String> getSelectedSatellites() {
            return this.selectedSatellites;
        }

        public final boolean isSuitableForThematics() {
            return this.level >= 3 && this.investmentAllocation == InvestmentAllocationEntity.Managed && !(this.timeHorizon instanceof TimeHorizonEntity.Short);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioProfile)) {
                return false;
            }
            PortfolioProfile portfolioProfile = (PortfolioProfile) other;
            return Intrinsics.areEqual(this.timeHorizon.getClass(), portfolioProfile.timeHorizon.getClass()) && this.level == portfolioProfile.level && this.investmentStyle == portfolioProfile.investmentStyle && this.investmentAllocation == portfolioProfile.investmentAllocation && Intrinsics.areEqual(CollectionsKt.sorted(this.selectedSatellites), CollectionsKt.sorted(portfolioProfile.selectedSatellites));
        }

        public int hashCode() {
            return (((((((this.timeHorizon.hashCode() * 31) + Integer.hashCode(this.level)) * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + Arrays.hashCode(this.selectedSatellites.toArray(new String[0]));
        }
    }
}
