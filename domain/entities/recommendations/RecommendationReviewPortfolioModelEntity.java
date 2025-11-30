package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendationReviewPortfolioModelEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001eBS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity;", "Ljava/io/Serializable;", "portfolioLevel", "", "description", "", "bondsPercentage", "", "equitiesPercentage", "otherPercentage", "expectedPerformances", "", "Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns;", "expectedAnnualReturn", "", "<init>", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/Map;Ljava/lang/Number;)V", "getPortfolioLevel", "()I", "getDescription", "()Ljava/lang/String;", "getBondsPercentage", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getEquitiesPercentage", "getOtherPercentage", "getExpectedPerformances", "()Ljava/util/Map;", "getExpectedAnnualReturn", "()Ljava/lang/Number;", "Returns", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecommendationReviewPortfolioModelEntity implements Serializable {
    private final Double bondsPercentage;
    private final String description;
    private final Double equitiesPercentage;
    private final Number expectedAnnualReturn;
    private final Map<Integer, Returns> expectedPerformances;
    private final Double otherPercentage;
    private final int portfolioLevel;

    public RecommendationReviewPortfolioModelEntity(int i, String str, Double d, Double d2, Double d3, Map<Integer, Returns> expectedPerformances, Number expectedAnnualReturn) {
        Intrinsics.checkNotNullParameter(expectedPerformances, "expectedPerformances");
        Intrinsics.checkNotNullParameter(expectedAnnualReturn, "expectedAnnualReturn");
        this.portfolioLevel = i;
        this.description = str;
        this.bondsPercentage = d;
        this.equitiesPercentage = d2;
        this.otherPercentage = d3;
        this.expectedPerformances = expectedPerformances;
        this.expectedAnnualReturn = expectedAnnualReturn;
    }

    public final int getPortfolioLevel() {
        return this.portfolioLevel;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Double getBondsPercentage() {
        return this.bondsPercentage;
    }

    public final Double getEquitiesPercentage() {
        return this.equitiesPercentage;
    }

    public final Double getOtherPercentage() {
        return this.otherPercentage;
    }

    public final Map<Integer, Returns> getExpectedPerformances() {
        return this.expectedPerformances;
    }

    public final Number getExpectedAnnualReturn() {
        return this.expectedAnnualReturn;
    }

    /* compiled from: RecommendationReviewPortfolioModelEntity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns;", "Ljava/io/Serializable;", "best", "Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns$Value;", "expected", "<init>", "(Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns$Value;Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns$Value;)V", "getBest", "()Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns$Value;", "getExpected", "Value", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Returns implements Serializable {
        private final Value best;
        private final Value expected;

        /* compiled from: RecommendationReviewPortfolioModelEntity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity$Returns$Value;", "Ljava/io/Serializable;", "percentage", "", "value", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/Double;Ljava/math/BigDecimal;)V", "getPercentage", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getValue", "()Ljava/math/BigDecimal;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Value implements Serializable {
            private final Double percentage;
            private final BigDecimal value;

            public Value(Double d, BigDecimal bigDecimal) {
                this.percentage = d;
                this.value = bigDecimal;
            }

            public final Double getPercentage() {
                return this.percentage;
            }

            public final BigDecimal getValue() {
                return this.value;
            }
        }

        public Returns(Value value, Value value2) {
            this.best = value;
            this.expected = value2;
        }

        public final Value getBest() {
            return this.best;
        }

        public final Value getExpected() {
            return this.expected;
        }
    }
}
