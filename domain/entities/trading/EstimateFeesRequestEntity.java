package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimateFeesRequestEntity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003JV\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "", "portfolioId", "", "instrumentId", "limitPrice", "", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "type", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "orderCadence", "Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getOrderCadence", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;)Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class EstimateFeesRequestEntity {
    private final TradingAmountEntity amount;
    private final String instrumentId;
    private final Double limitPrice;
    private final TradingOrderCadenceEntity orderCadence;
    private final String portfolioId;
    private final TradingSideEntity side;
    private final TradingTypeEntity type;

    public static /* synthetic */ EstimateFeesRequestEntity copy$default(EstimateFeesRequestEntity estimateFeesRequestEntity, String str, String str2, Double d, TradingSideEntity tradingSideEntity, TradingTypeEntity tradingTypeEntity, TradingAmountEntity tradingAmountEntity, TradingOrderCadenceEntity tradingOrderCadenceEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = estimateFeesRequestEntity.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = estimateFeesRequestEntity.instrumentId;
        }
        if ((i & 4) != 0) {
            d = estimateFeesRequestEntity.limitPrice;
        }
        if ((i & 8) != 0) {
            tradingSideEntity = estimateFeesRequestEntity.side;
        }
        if ((i & 16) != 0) {
            tradingTypeEntity = estimateFeesRequestEntity.type;
        }
        if ((i & 32) != 0) {
            tradingAmountEntity = estimateFeesRequestEntity.amount;
        }
        if ((i & 64) != 0) {
            tradingOrderCadenceEntity = estimateFeesRequestEntity.orderCadence;
        }
        TradingAmountEntity tradingAmountEntity2 = tradingAmountEntity;
        TradingOrderCadenceEntity tradingOrderCadenceEntity2 = tradingOrderCadenceEntity;
        TradingTypeEntity tradingTypeEntity2 = tradingTypeEntity;
        Double d2 = d;
        return estimateFeesRequestEntity.copy(str, str2, d2, tradingSideEntity, tradingTypeEntity2, tradingAmountEntity2, tradingOrderCadenceEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingOrderCadenceEntity getOrderCadence() {
        return this.orderCadence;
    }

    public final EstimateFeesRequestEntity copy(String portfolioId, String instrumentId, Double limitPrice, TradingSideEntity side, TradingTypeEntity type, TradingAmountEntity amount, TradingOrderCadenceEntity orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        return new EstimateFeesRequestEntity(portfolioId, instrumentId, limitPrice, side, type, amount, orderCadence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateFeesRequestEntity)) {
            return false;
        }
        EstimateFeesRequestEntity estimateFeesRequestEntity = (EstimateFeesRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, estimateFeesRequestEntity.portfolioId) && Intrinsics.areEqual(this.instrumentId, estimateFeesRequestEntity.instrumentId) && Intrinsics.areEqual((Object) this.limitPrice, (Object) estimateFeesRequestEntity.limitPrice) && this.side == estimateFeesRequestEntity.side && this.type == estimateFeesRequestEntity.type && Intrinsics.areEqual(this.amount, estimateFeesRequestEntity.amount) && this.orderCadence == estimateFeesRequestEntity.orderCadence;
    }

    public int hashCode() {
        int hashCode = ((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31;
        Double d = this.limitPrice;
        return ((((((((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.orderCadence.hashCode();
    }

    public String toString() {
        return "EstimateFeesRequestEntity(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", limitPrice=" + this.limitPrice + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", orderCadence=" + this.orderCadence + ")";
    }

    public EstimateFeesRequestEntity(String portfolioId, String instrumentId, Double d, TradingSideEntity side, TradingTypeEntity type, TradingAmountEntity amount, TradingOrderCadenceEntity orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.limitPrice = d;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.orderCadence = orderCadence;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final TradingTypeEntity getType() {
        return this.type;
    }

    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    public final TradingOrderCadenceEntity getOrderCadence() {
        return this.orderCadence;
    }
}
