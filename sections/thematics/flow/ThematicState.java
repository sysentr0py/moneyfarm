package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.core.mvi.State;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.sections.thematics.models.Theme;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicState.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u008a\u0001\u0010>\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020+HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010#\u001a\u0004\b&\u0010\"R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010#\u001a\u0004\b'\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010*\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b1\u0010\"R\u0013\u00102\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b3\u0010\"¨\u0006G"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "Lcom/moneyfarm/core/mvi/State;", "themesList", "", "Lcom/moneyfarm/sections/thematics/models/Theme;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", NotificationCompat.CATEGORY_RECOMMENDATION, "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "portfolioModel", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "suitability", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "promisedAmount", "", "performanceAfter", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "monthlyContributions", "portfolioTopUpAmount", "thematicThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "<init>", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;)V", "getThemesList", "()Ljava/util/List;", "getPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "getRecommendation", "()Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;", "getPortfolioModel", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "getSuitability", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "getPromisedAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPerformanceAfter", "()Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "getMonthlyContributions", "getPortfolioTopUpAmount", "getThematicThreshold", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "portfolioName", "getPortfolioName", "portfolioNetContribution", "getPortfolioNetContribution", "portfolioMarketValue", "getPortfolioMarketValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsEntity;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;)Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class ThematicState implements State {
    public static final int $stable = 8;
    private final Double monthlyContributions;
    private final ModelPortfolioEntity.ExpectedPerformances performanceAfter;
    private final PortfolioEntity portfolio;
    private final ModelPortfolioEntity portfolioModel;
    private final Double portfolioTopUpAmount;
    private final Double promisedAmount;
    private final PortfolioRecommendationsEntity recommendation;
    private final PortfolioSuitabilityTypeEntity suitability;
    private final PortfolioConstraintAmountRange thematicThreshold;
    private final List<Theme> themesList;

    public ThematicState() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ ThematicState copy$default(ThematicState thematicState, List list, PortfolioEntity portfolioEntity, PortfolioRecommendationsEntity portfolioRecommendationsEntity, ModelPortfolioEntity modelPortfolioEntity, PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity, Double d, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, Double d2, Double d3, PortfolioConstraintAmountRange portfolioConstraintAmountRange, int i, Object obj) {
        if ((i & 1) != 0) {
            list = thematicState.themesList;
        }
        if ((i & 2) != 0) {
            portfolioEntity = thematicState.portfolio;
        }
        if ((i & 4) != 0) {
            portfolioRecommendationsEntity = thematicState.recommendation;
        }
        if ((i & 8) != 0) {
            modelPortfolioEntity = thematicState.portfolioModel;
        }
        if ((i & 16) != 0) {
            portfolioSuitabilityTypeEntity = thematicState.suitability;
        }
        if ((i & 32) != 0) {
            d = thematicState.promisedAmount;
        }
        if ((i & 64) != 0) {
            expectedPerformances = thematicState.performanceAfter;
        }
        if ((i & 128) != 0) {
            d2 = thematicState.monthlyContributions;
        }
        if ((i & 256) != 0) {
            d3 = thematicState.portfolioTopUpAmount;
        }
        if ((i & 512) != 0) {
            portfolioConstraintAmountRange = thematicState.thematicThreshold;
        }
        Double d4 = d3;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange2 = portfolioConstraintAmountRange;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances2 = expectedPerformances;
        Double d5 = d2;
        PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity2 = portfolioSuitabilityTypeEntity;
        Double d6 = d;
        return thematicState.copy(list, portfolioEntity, portfolioRecommendationsEntity, modelPortfolioEntity, portfolioSuitabilityTypeEntity2, d6, expectedPerformances2, d5, d4, portfolioConstraintAmountRange2);
    }

    public final List<Theme> component1() {
        return this.themesList;
    }

    /* renamed from: component10, reason: from getter */
    public final PortfolioConstraintAmountRange getThematicThreshold() {
        return this.thematicThreshold;
    }

    /* renamed from: component2, reason: from getter */
    public final PortfolioEntity getPortfolio() {
        return this.portfolio;
    }

    /* renamed from: component3, reason: from getter */
    public final PortfolioRecommendationsEntity getRecommendation() {
        return this.recommendation;
    }

    /* renamed from: component4, reason: from getter */
    public final ModelPortfolioEntity getPortfolioModel() {
        return this.portfolioModel;
    }

    /* renamed from: component5, reason: from getter */
    public final PortfolioSuitabilityTypeEntity getSuitability() {
        return this.suitability;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getPromisedAmount() {
        return this.promisedAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceAfter() {
        return this.performanceAfter;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getMonthlyContributions() {
        return this.monthlyContributions;
    }

    /* renamed from: component9, reason: from getter */
    public final Double getPortfolioTopUpAmount() {
        return this.portfolioTopUpAmount;
    }

    public final ThematicState copy(List<Theme> themesList, PortfolioEntity portfolio, PortfolioRecommendationsEntity recommendation, ModelPortfolioEntity portfolioModel, PortfolioSuitabilityTypeEntity suitability, Double promisedAmount, ModelPortfolioEntity.ExpectedPerformances performanceAfter, Double monthlyContributions, Double portfolioTopUpAmount, PortfolioConstraintAmountRange thematicThreshold) {
        Intrinsics.checkNotNullParameter(themesList, "themesList");
        return new ThematicState(themesList, portfolio, recommendation, portfolioModel, suitability, promisedAmount, performanceAfter, monthlyContributions, portfolioTopUpAmount, thematicThreshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThematicState)) {
            return false;
        }
        ThematicState thematicState = (ThematicState) other;
        return Intrinsics.areEqual(this.themesList, thematicState.themesList) && Intrinsics.areEqual(this.portfolio, thematicState.portfolio) && Intrinsics.areEqual(this.recommendation, thematicState.recommendation) && Intrinsics.areEqual(this.portfolioModel, thematicState.portfolioModel) && this.suitability == thematicState.suitability && Intrinsics.areEqual((Object) this.promisedAmount, (Object) thematicState.promisedAmount) && Intrinsics.areEqual(this.performanceAfter, thematicState.performanceAfter) && Intrinsics.areEqual((Object) this.monthlyContributions, (Object) thematicState.monthlyContributions) && Intrinsics.areEqual((Object) this.portfolioTopUpAmount, (Object) thematicState.portfolioTopUpAmount) && Intrinsics.areEqual(this.thematicThreshold, thematicState.thematicThreshold);
    }

    public int hashCode() {
        int hashCode = this.themesList.hashCode() * 31;
        PortfolioEntity portfolioEntity = this.portfolio;
        int hashCode2 = (hashCode + (portfolioEntity == null ? 0 : portfolioEntity.hashCode())) * 31;
        PortfolioRecommendationsEntity portfolioRecommendationsEntity = this.recommendation;
        int hashCode3 = (hashCode2 + (portfolioRecommendationsEntity == null ? 0 : portfolioRecommendationsEntity.hashCode())) * 31;
        ModelPortfolioEntity modelPortfolioEntity = this.portfolioModel;
        int hashCode4 = (hashCode3 + (modelPortfolioEntity == null ? 0 : modelPortfolioEntity.hashCode())) * 31;
        PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity = this.suitability;
        int hashCode5 = (hashCode4 + (portfolioSuitabilityTypeEntity == null ? 0 : portfolioSuitabilityTypeEntity.hashCode())) * 31;
        Double d = this.promisedAmount;
        int hashCode6 = (hashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances = this.performanceAfter;
        int hashCode7 = (hashCode6 + (expectedPerformances == null ? 0 : expectedPerformances.hashCode())) * 31;
        Double d2 = this.monthlyContributions;
        int hashCode8 = (hashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.portfolioTopUpAmount;
        int hashCode9 = (hashCode8 + (d3 == null ? 0 : d3.hashCode())) * 31;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange = this.thematicThreshold;
        return hashCode9 + (portfolioConstraintAmountRange != null ? portfolioConstraintAmountRange.hashCode() : 0);
    }

    public String toString() {
        return "ThematicState(themesList=" + this.themesList + ", portfolio=" + this.portfolio + ", recommendation=" + this.recommendation + ", portfolioModel=" + this.portfolioModel + ", suitability=" + this.suitability + ", promisedAmount=" + this.promisedAmount + ", performanceAfter=" + this.performanceAfter + ", monthlyContributions=" + this.monthlyContributions + ", portfolioTopUpAmount=" + this.portfolioTopUpAmount + ", thematicThreshold=" + this.thematicThreshold + ")";
    }

    public ThematicState(List<Theme> themesList, PortfolioEntity portfolioEntity, PortfolioRecommendationsEntity portfolioRecommendationsEntity, ModelPortfolioEntity modelPortfolioEntity, PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity, Double d, ModelPortfolioEntity.ExpectedPerformances expectedPerformances, Double d2, Double d3, PortfolioConstraintAmountRange portfolioConstraintAmountRange) {
        Intrinsics.checkNotNullParameter(themesList, "themesList");
        this.themesList = themesList;
        this.portfolio = portfolioEntity;
        this.recommendation = portfolioRecommendationsEntity;
        this.portfolioModel = modelPortfolioEntity;
        this.suitability = portfolioSuitabilityTypeEntity;
        this.promisedAmount = d;
        this.performanceAfter = expectedPerformances;
        this.monthlyContributions = d2;
        this.portfolioTopUpAmount = d3;
        this.thematicThreshold = portfolioConstraintAmountRange;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ThematicState(java.util.List r2, com.moneyfarm.domain.entities.portfolio.PortfolioEntity r3, com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity r4, com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity r5, com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity r6, java.lang.Double r7, com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity.ExpectedPerformances r8, java.lang.Double r9, java.lang.Double r10, com.moneyfarm.domain.entities.PortfolioConstraintAmountRange r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r1 = this;
            r13 = r12 & 1
            if (r13 == 0) goto L8
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r13 = r12 & 2
            r0 = 0
            if (r13 == 0) goto Le
            r3 = r0
        Le:
            r13 = r12 & 4
            if (r13 == 0) goto L13
            r4 = r0
        L13:
            r13 = r12 & 8
            if (r13 == 0) goto L18
            r5 = r0
        L18:
            r13 = r12 & 16
            if (r13 == 0) goto L1d
            r6 = r0
        L1d:
            r13 = r12 & 32
            if (r13 == 0) goto L22
            r7 = r0
        L22:
            r13 = r12 & 64
            if (r13 == 0) goto L27
            r8 = r0
        L27:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L2c
            r9 = r0
        L2c:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L31
            r10 = r0
        L31:
            r12 = r12 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L41
            r13 = r0
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L4c
        L41:
            r13 = r11
            r12 = r10
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L4c:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.thematics.flow.ThematicState.<init>(java.util.List, com.moneyfarm.domain.entities.portfolio.PortfolioEntity, com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity, com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity, com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity, java.lang.Double, com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity$ExpectedPerformances, java.lang.Double, java.lang.Double, com.moneyfarm.domain.entities.PortfolioConstraintAmountRange, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final List<Theme> getThemesList() {
        return this.themesList;
    }

    public final PortfolioEntity getPortfolio() {
        return this.portfolio;
    }

    public final PortfolioRecommendationsEntity getRecommendation() {
        return this.recommendation;
    }

    public final ModelPortfolioEntity getPortfolioModel() {
        return this.portfolioModel;
    }

    public final PortfolioSuitabilityTypeEntity getSuitability() {
        return this.suitability;
    }

    public final Double getPromisedAmount() {
        return this.promisedAmount;
    }

    public final ModelPortfolioEntity.ExpectedPerformances getPerformanceAfter() {
        return this.performanceAfter;
    }

    public final Double getMonthlyContributions() {
        return this.monthlyContributions;
    }

    public final Double getPortfolioTopUpAmount() {
        return this.portfolioTopUpAmount;
    }

    public final PortfolioConstraintAmountRange getThematicThreshold() {
        return this.thematicThreshold;
    }

    public final String getPortfolioId() {
        PortfolioEntity portfolioEntity = this.portfolio;
        if (portfolioEntity != null) {
            return portfolioEntity.getId();
        }
        return null;
    }

    public final String getPortfolioName() {
        PortfolioEntity portfolioEntity = this.portfolio;
        if (portfolioEntity != null) {
            return portfolioEntity.getName();
        }
        return null;
    }

    public final Double getPortfolioNetContribution() {
        Number netContribution;
        PortfolioEntity portfolioEntity = this.portfolio;
        if (portfolioEntity == null || (netContribution = portfolioEntity.getNetContribution()) == null) {
            return null;
        }
        return Double.valueOf(netContribution.doubleValue());
    }

    public final Double getPortfolioMarketValue() {
        Number marketValue;
        PortfolioEntity portfolioEntity = this.portfolio;
        if (portfolioEntity == null || (marketValue = portfolioEntity.getMarketValue()) == null) {
            return null;
        }
        return Double.valueOf(marketValue.doubleValue());
    }
}
