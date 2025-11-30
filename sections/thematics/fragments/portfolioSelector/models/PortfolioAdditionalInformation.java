package com.moneyfarm.sections.thematics.fragments.portfolioSelector.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAdditionalInformation.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioAdditionalInformation;", "", "marketValue", "", "netContribution", "modelPortfolio", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "performanceBefore", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "performanceAfter", "<init>", "(DDLcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;)V", "getMarketValue", "()D", "getNetContribution", "getModelPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "getPerformanceBefore", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "getPerformanceAfter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class PortfolioAdditionalInformation {
    public static final int $stable = 8;
    private final double marketValue;
    private final ModelPortfolioEntity modelPortfolio;
    private final double netContribution;
    private final ModelPortfolioEntity.ExpectedPerformances performanceAfter;
    private final ModelPortfolioEntity.ExpectedPerformances performanceBefore;

    public static /* synthetic */ PortfolioAdditionalInformation copy$default(PortfolioAdditionalInformation portfolioAdditionalInformation, double d, double d2, ModelPortfolioEntity modelPortfolioEntity, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, ModelPortfolioEntity.ExpectedPerformances expectedPerformances2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = portfolioAdditionalInformation.marketValue;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = portfolioAdditionalInformation.netContribution;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            modelPortfolioEntity = portfolioAdditionalInformation.modelPortfolio;
        }
        ModelPortfolioEntity modelPortfolioEntity2 = modelPortfolioEntity;
        if ((i & 8) != 0) {
            expectedPerformances = portfolioAdditionalInformation.performanceBefore;
        }
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances3 = expectedPerformances;
        if ((i & 16) != 0) {
            expectedPerformances2 = portfolioAdditionalInformation.performanceAfter;
        }
        return portfolioAdditionalInformation.copy(d3, d4, modelPortfolioEntity2, expectedPerformances3, expectedPerformances2);
    }

    /* renamed from: component1, reason: from getter */
    public final double getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component2, reason: from getter */
    public final double getNetContribution() {
        return this.netContribution;
    }

    /* renamed from: component3, reason: from getter */
    public final ModelPortfolioEntity getModelPortfolio() {
        return this.modelPortfolio;
    }

    /* renamed from: component4, reason: from getter */
    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceBefore() {
        return this.performanceBefore;
    }

    /* renamed from: component5, reason: from getter */
    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceAfter() {
        return this.performanceAfter;
    }

    public final PortfolioAdditionalInformation copy(double marketValue, double netContribution, ModelPortfolioEntity modelPortfolio, ModelPortfolioEntity.ExpectedPerformances performanceBefore, ModelPortfolioEntity.ExpectedPerformances performanceAfter) {
        Intrinsics.checkNotNullParameter(modelPortfolio, "modelPortfolio");
        Intrinsics.checkNotNullParameter(performanceBefore, "performanceBefore");
        Intrinsics.checkNotNullParameter(performanceAfter, "performanceAfter");
        return new PortfolioAdditionalInformation(marketValue, netContribution, modelPortfolio, performanceBefore, performanceAfter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioAdditionalInformation)) {
            return false;
        }
        PortfolioAdditionalInformation portfolioAdditionalInformation = (PortfolioAdditionalInformation) other;
        return Double.compare(this.marketValue, portfolioAdditionalInformation.marketValue) == 0 && Double.compare(this.netContribution, portfolioAdditionalInformation.netContribution) == 0 && Intrinsics.areEqual(this.modelPortfolio, portfolioAdditionalInformation.modelPortfolio) && Intrinsics.areEqual(this.performanceBefore, portfolioAdditionalInformation.performanceBefore) && Intrinsics.areEqual(this.performanceAfter, portfolioAdditionalInformation.performanceAfter);
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.marketValue) * 31) + Double.hashCode(this.netContribution)) * 31) + this.modelPortfolio.hashCode()) * 31) + this.performanceBefore.hashCode()) * 31) + this.performanceAfter.hashCode();
    }

    public String toString() {
        return "PortfolioAdditionalInformation(marketValue=" + this.marketValue + ", netContribution=" + this.netContribution + ", modelPortfolio=" + this.modelPortfolio + ", performanceBefore=" + this.performanceBefore + ", performanceAfter=" + this.performanceAfter + ")";
    }

    public PortfolioAdditionalInformation(double d, double d2, ModelPortfolioEntity modelPortfolio, ModelPortfolioEntity.ExpectedPerformances performanceBefore, ModelPortfolioEntity.ExpectedPerformances performanceAfter) {
        Intrinsics.checkNotNullParameter(modelPortfolio, "modelPortfolio");
        Intrinsics.checkNotNullParameter(performanceBefore, "performanceBefore");
        Intrinsics.checkNotNullParameter(performanceAfter, "performanceAfter");
        this.marketValue = d;
        this.netContribution = d2;
        this.modelPortfolio = modelPortfolio;
        this.performanceBefore = performanceBefore;
        this.performanceAfter = performanceAfter;
    }

    public final double getMarketValue() {
        return this.marketValue;
    }

    public final double getNetContribution() {
        return this.netContribution;
    }

    public final ModelPortfolioEntity getModelPortfolio() {
        return this.modelPortfolio;
    }

    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceBefore() {
        return this.performanceBefore;
    }

    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceAfter() {
        return this.performanceAfter;
    }
}
