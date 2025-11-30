package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderEntity.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014\u0012\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014\u0012\n\u0010\u0016\u001a\u00060\u0013j\u0002`\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010'J\t\u0010:\u001a\u00020\u0011HÆ\u0003J\u0016\u0010;\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014HÆ\u0003¢\u0006\u0002\u0010,J\r\u0010<\u001a\u00060\u0013j\u0002`\u0014HÆ\u0003J\r\u0010=\u001a\u00060\u0013j\u0002`\u0014HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010'J¤\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\f\b\u0002\u0010\u0015\u001a\u00060\u0013j\u0002`\u00142\f\b\u0002\u0010\u0016\u001a\u00060\u0013j\u0002`\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001b\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0015\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u0016\u001a\u00060\u0013j\u0002`\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010(\u001a\u0004\b1\u0010'¨\u0006G"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "", "id", "", "instrumentId", "portfolioId", "orderStatus", "Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusEntity;", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "type", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "limitPrice", "", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "expiresOn", "", "Lcom/moneyfarm/domain/entities/DateTime;", "createdAt", "updatedAt", "fxRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/Long;JJLjava/lang/Double;)V", "getId", "()Ljava/lang/String;", "getInstrumentId", "getPortfolioId", "getOrderStatus", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusEntity;", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getExpiresOn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "()J", "getUpdatedAt", "getFxRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/Long;JJLjava/lang/Double;)Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderEntity {
    private final TradingAmountEntity amount;
    private final long createdAt;
    private final Long expiresOn;
    private final Double fxRate;
    private final String id;
    private final String instrumentId;
    private final Double limitPrice;
    private final TradingOrderStatusEntity orderStatus;
    private final String portfolioId;
    private final TradingSideEntity side;
    private final TradingTimeInForce timeInForce;
    private final TradingTypeEntity type;
    private final long updatedAt;

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final Long getExpiresOn() {
        return this.expiresOn;
    }

    /* renamed from: component11, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component12, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component13, reason: from getter */
    public final Double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingOrderStatusEntity getOrderStatus() {
        return this.orderStatus;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component9, reason: from getter */
    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final TradingOrderEntity copy(String id, String instrumentId, String portfolioId, TradingOrderStatusEntity orderStatus, TradingSideEntity side, TradingTypeEntity type, TradingAmountEntity amount, Double limitPrice, TradingTimeInForce timeInForce, Long expiresOn, long createdAt, long updatedAt, Double fxRate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        return new TradingOrderEntity(id, instrumentId, portfolioId, orderStatus, side, type, amount, limitPrice, timeInForce, expiresOn, createdAt, updatedAt, fxRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderEntity)) {
            return false;
        }
        TradingOrderEntity tradingOrderEntity = (TradingOrderEntity) other;
        return Intrinsics.areEqual(this.id, tradingOrderEntity.id) && Intrinsics.areEqual(this.instrumentId, tradingOrderEntity.instrumentId) && Intrinsics.areEqual(this.portfolioId, tradingOrderEntity.portfolioId) && Intrinsics.areEqual(this.orderStatus, tradingOrderEntity.orderStatus) && this.side == tradingOrderEntity.side && this.type == tradingOrderEntity.type && Intrinsics.areEqual(this.amount, tradingOrderEntity.amount) && Intrinsics.areEqual((Object) this.limitPrice, (Object) tradingOrderEntity.limitPrice) && this.timeInForce == tradingOrderEntity.timeInForce && Intrinsics.areEqual(this.expiresOn, tradingOrderEntity.expiresOn) && this.createdAt == tradingOrderEntity.createdAt && this.updatedAt == tradingOrderEntity.updatedAt && Intrinsics.areEqual((Object) this.fxRate, (Object) tradingOrderEntity.fxRate);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.orderStatus.hashCode()) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31) + this.amount.hashCode()) * 31;
        Double d = this.limitPrice;
        int hashCode2 = (((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.timeInForce.hashCode()) * 31;
        Long l = this.expiresOn;
        int hashCode3 = (((((hashCode2 + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31;
        Double d2 = this.fxRate;
        return hashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "TradingOrderEntity(id=" + this.id + ", instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ", orderStatus=" + this.orderStatus + ", side=" + this.side + ", type=" + this.type + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ", timeInForce=" + this.timeInForce + ", expiresOn=" + this.expiresOn + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", fxRate=" + this.fxRate + ")";
    }

    public TradingOrderEntity(String id, String instrumentId, String portfolioId, TradingOrderStatusEntity orderStatus, TradingSideEntity side, TradingTypeEntity type, TradingAmountEntity amount, Double d, TradingTimeInForce timeInForce, Long l, long j, long j2, Double d2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        this.id = id;
        this.instrumentId = instrumentId;
        this.portfolioId = portfolioId;
        this.orderStatus = orderStatus;
        this.side = side;
        this.type = type;
        this.amount = amount;
        this.limitPrice = d;
        this.timeInForce = timeInForce;
        this.expiresOn = l;
        this.createdAt = j;
        this.updatedAt = j2;
        this.fxRate = d2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TradingOrderStatusEntity getOrderStatus() {
        return this.orderStatus;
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

    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final Long getExpiresOn() {
        return this.expiresOn;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Double getFxRate() {
        return this.fxRate;
    }
}
