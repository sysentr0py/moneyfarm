package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JM\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BreakdownItemEntity;", "", "id", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "marketValue", "", "marketValuePercentage", "profitOrLoss", "profitOrLossPerformance", "details", "", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownDetail;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;)V", "getId", "()Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "getMarketValue", "()Ljava/lang/Number;", "getMarketValuePercentage", "getProfitOrLoss", "getProfitOrLossPerformance", "getDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BreakdownItemEntity {
    private final List<BreakdownDetail> details;
    private final BreakdownIdType id;
    private final Number marketValue;
    private final Number marketValuePercentage;
    private final Number profitOrLoss;
    private final Number profitOrLossPerformance;

    public static /* synthetic */ BreakdownItemEntity copy$default(BreakdownItemEntity breakdownItemEntity, BreakdownIdType breakdownIdType, Number number, Number number2, Number number3, Number number4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            breakdownIdType = breakdownItemEntity.id;
        }
        if ((i & 2) != 0) {
            number = breakdownItemEntity.marketValue;
        }
        if ((i & 4) != 0) {
            number2 = breakdownItemEntity.marketValuePercentage;
        }
        if ((i & 8) != 0) {
            number3 = breakdownItemEntity.profitOrLoss;
        }
        if ((i & 16) != 0) {
            number4 = breakdownItemEntity.profitOrLossPerformance;
        }
        if ((i & 32) != 0) {
            list = breakdownItemEntity.details;
        }
        Number number5 = number4;
        List list2 = list;
        return breakdownItemEntity.copy(breakdownIdType, number, number2, number3, number5, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final BreakdownIdType getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getMarketValuePercentage() {
        return this.marketValuePercentage;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getProfitOrLossPerformance() {
        return this.profitOrLossPerformance;
    }

    public final List<BreakdownDetail> component6() {
        return this.details;
    }

    public final BreakdownItemEntity copy(BreakdownIdType id, Number marketValue, Number marketValuePercentage, Number profitOrLoss, Number profitOrLossPerformance, List<BreakdownDetail> details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketValuePercentage, "marketValuePercentage");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(profitOrLossPerformance, "profitOrLossPerformance");
        return new BreakdownItemEntity(id, marketValue, marketValuePercentage, profitOrLoss, profitOrLossPerformance, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakdownItemEntity)) {
            return false;
        }
        BreakdownItemEntity breakdownItemEntity = (BreakdownItemEntity) other;
        return this.id == breakdownItemEntity.id && Intrinsics.areEqual(this.marketValue, breakdownItemEntity.marketValue) && Intrinsics.areEqual(this.marketValuePercentage, breakdownItemEntity.marketValuePercentage) && Intrinsics.areEqual(this.profitOrLoss, breakdownItemEntity.profitOrLoss) && Intrinsics.areEqual(this.profitOrLossPerformance, breakdownItemEntity.profitOrLossPerformance) && Intrinsics.areEqual(this.details, breakdownItemEntity.details);
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.marketValue.hashCode()) * 31) + this.marketValuePercentage.hashCode()) * 31) + this.profitOrLoss.hashCode()) * 31) + this.profitOrLossPerformance.hashCode()) * 31;
        List<BreakdownDetail> list = this.details;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "BreakdownItemEntity(id=" + this.id + ", marketValue=" + this.marketValue + ", marketValuePercentage=" + this.marketValuePercentage + ", profitOrLoss=" + this.profitOrLoss + ", profitOrLossPerformance=" + this.profitOrLossPerformance + ", details=" + this.details + ")";
    }

    public BreakdownItemEntity(BreakdownIdType id, Number marketValue, Number marketValuePercentage, Number profitOrLoss, Number profitOrLossPerformance, List<BreakdownDetail> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(marketValuePercentage, "marketValuePercentage");
        Intrinsics.checkNotNullParameter(profitOrLoss, "profitOrLoss");
        Intrinsics.checkNotNullParameter(profitOrLossPerformance, "profitOrLossPerformance");
        this.id = id;
        this.marketValue = marketValue;
        this.marketValuePercentage = marketValuePercentage;
        this.profitOrLoss = profitOrLoss;
        this.profitOrLossPerformance = profitOrLossPerformance;
        this.details = list;
    }

    public final BreakdownIdType getId() {
        return this.id;
    }

    public final Number getMarketValue() {
        return this.marketValue;
    }

    public final Number getMarketValuePercentage() {
        return this.marketValuePercentage;
    }

    public final Number getProfitOrLoss() {
        return this.profitOrLoss;
    }

    public final Number getProfitOrLossPerformance() {
        return this.profitOrLossPerformance;
    }

    public final List<BreakdownDetail> getDetails() {
        return this.details;
    }
}
