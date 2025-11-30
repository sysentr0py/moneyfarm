package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "", "availableToInvest", "", "breakdowns", "", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownEntity;", "portfolios", "", "profitOrLoss", "totalMarketValue", "<init>", "(Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;)V", "getAvailableToInvest", "()Ljava/lang/Number;", "getBreakdowns", "()Ljava/util/List;", "getPortfolios", "getProfitOrLoss", "getTotalMarketValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioBreakdownEntity {
    private final Number availableToInvest;
    private final List<BreakdownEntity> breakdowns;
    private final List<String> portfolios;
    private final Number profitOrLoss;
    private final Number totalMarketValue;

    public static /* synthetic */ PortfolioBreakdownEntity copy$default(PortfolioBreakdownEntity portfolioBreakdownEntity, Number number, List list, List list2, Number number2, Number number3, int i, Object obj) {
        if ((i & 1) != 0) {
            number = portfolioBreakdownEntity.availableToInvest;
        }
        if ((i & 2) != 0) {
            list = portfolioBreakdownEntity.breakdowns;
        }
        if ((i & 4) != 0) {
            list2 = portfolioBreakdownEntity.portfolios;
        }
        if ((i & 8) != 0) {
            number2 = portfolioBreakdownEntity.profitOrLoss;
        }
        if ((i & 16) != 0) {
            number3 = portfolioBreakdownEntity.totalMarketValue;
        }
        Number number4 = number3;
        List list3 = list2;
        return portfolioBreakdownEntity.copy(number, list, list3, number2, number4);
    }

    /* renamed from: component1, reason: from getter */
    public final Number getAvailableToInvest() {
        return this.availableToInvest;
    }

    public final List<BreakdownEntity> component2() {
        return this.breakdowns;
    }

    public final List<String> component3() {
        return this.portfolios;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }

    public final PortfolioBreakdownEntity copy(Number availableToInvest, List<BreakdownEntity> breakdowns, List<String> portfolios, Number profitOrLoss, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(breakdowns, "breakdowns");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        return new PortfolioBreakdownEntity(availableToInvest, breakdowns, portfolios, profitOrLoss, totalMarketValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioBreakdownEntity)) {
            return false;
        }
        PortfolioBreakdownEntity portfolioBreakdownEntity = (PortfolioBreakdownEntity) other;
        return Intrinsics.areEqual(this.availableToInvest, portfolioBreakdownEntity.availableToInvest) && Intrinsics.areEqual(this.breakdowns, portfolioBreakdownEntity.breakdowns) && Intrinsics.areEqual(this.portfolios, portfolioBreakdownEntity.portfolios) && Intrinsics.areEqual(this.profitOrLoss, portfolioBreakdownEntity.profitOrLoss) && Intrinsics.areEqual(this.totalMarketValue, portfolioBreakdownEntity.totalMarketValue);
    }

    public int hashCode() {
        return (((((((this.availableToInvest.hashCode() * 31) + this.breakdowns.hashCode()) * 31) + this.portfolios.hashCode()) * 31) + this.profitOrLoss.hashCode()) * 31) + this.totalMarketValue.hashCode();
    }

    public String toString() {
        return "PortfolioBreakdownEntity(availableToInvest=" + this.availableToInvest + ", breakdowns=" + this.breakdowns + ", portfolios=" + this.portfolios + ", profitOrLoss=" + this.profitOrLoss + ", totalMarketValue=" + this.totalMarketValue + ")";
    }

    public PortfolioBreakdownEntity(Number availableToInvest, List<BreakdownEntity> breakdowns, List<String> portfolios, Number profitOrLoss, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableToInvest, "availableToInvest");
        Intrinsics.checkNotNullParameter(breakdowns, "breakdowns");
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        this.availableToInvest = availableToInvest;
        this.breakdowns = breakdowns;
        this.portfolios = portfolios;
        this.profitOrLoss = profitOrLoss;
        this.totalMarketValue = totalMarketValue;
    }

    public final Number getAvailableToInvest() {
        return this.availableToInvest;
    }

    public final List<BreakdownEntity> getBreakdowns() {
        return this.breakdowns;
    }

    public final List<String> getPortfolios() {
        return this.portfolios;
    }

    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }
}
