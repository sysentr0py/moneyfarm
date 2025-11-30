package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderRequestEntity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010(\u001a\u00020\u000fHÆ\u0003Jb\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;", "", "portfolioId", "", "instrumentId", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "type", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "expiresOn", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "limitPrice", "", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getExpiresOn", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getLimitPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)Lcom/moneyfarm/domain/entities/trading/TradingOrderRequestEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderRequestEntity {
    private final TradingAmountEntity amount;
    private final String expiresOn;
    private final String instrumentId;
    private final Double limitPrice;
    private final String portfolioId;
    private final TradingSideEntity side;
    private final TradingTimeInForce timeInForce;
    private final TradingTypeEntity type;

    public static /* synthetic */ TradingOrderRequestEntity copy$default(TradingOrderRequestEntity tradingOrderRequestEntity, String str, String str2, TradingSideEntity tradingSideEntity, TradingTypeEntity tradingTypeEntity, String str3, TradingAmountEntity tradingAmountEntity, Double d, TradingTimeInForce tradingTimeInForce, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderRequestEntity.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = tradingOrderRequestEntity.instrumentId;
        }
        if ((i & 4) != 0) {
            tradingSideEntity = tradingOrderRequestEntity.side;
        }
        if ((i & 8) != 0) {
            tradingTypeEntity = tradingOrderRequestEntity.type;
        }
        if ((i & 16) != 0) {
            str3 = tradingOrderRequestEntity.expiresOn;
        }
        if ((i & 32) != 0) {
            tradingAmountEntity = tradingOrderRequestEntity.amount;
        }
        if ((i & 64) != 0) {
            d = tradingOrderRequestEntity.limitPrice;
        }
        if ((i & 128) != 0) {
            tradingTimeInForce = tradingOrderRequestEntity.timeInForce;
        }
        Double d2 = d;
        TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
        String str4 = str3;
        TradingAmountEntity tradingAmountEntity2 = tradingAmountEntity;
        return tradingOrderRequestEntity.copy(str, str2, tradingSideEntity, tradingTypeEntity, str4, tradingAmountEntity2, d2, tradingTimeInForce2);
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
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getExpiresOn() {
        return this.expiresOn;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component8, reason: from getter */
    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final TradingOrderRequestEntity copy(String portfolioId, String instrumentId, TradingSideEntity side, TradingTypeEntity type, String expiresOn, TradingAmountEntity amount, Double limitPrice, TradingTimeInForce timeInForce) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        return new TradingOrderRequestEntity(portfolioId, instrumentId, side, type, expiresOn, amount, limitPrice, timeInForce);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderRequestEntity)) {
            return false;
        }
        TradingOrderRequestEntity tradingOrderRequestEntity = (TradingOrderRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, tradingOrderRequestEntity.portfolioId) && Intrinsics.areEqual(this.instrumentId, tradingOrderRequestEntity.instrumentId) && this.side == tradingOrderRequestEntity.side && this.type == tradingOrderRequestEntity.type && Intrinsics.areEqual(this.expiresOn, tradingOrderRequestEntity.expiresOn) && Intrinsics.areEqual(this.amount, tradingOrderRequestEntity.amount) && Intrinsics.areEqual((Object) this.limitPrice, (Object) tradingOrderRequestEntity.limitPrice) && this.timeInForce == tradingOrderRequestEntity.timeInForce;
    }

    public int hashCode() {
        int hashCode = ((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.side.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.expiresOn;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.amount.hashCode()) * 31;
        Double d = this.limitPrice;
        return ((hashCode2 + (d != null ? d.hashCode() : 0)) * 31) + this.timeInForce.hashCode();
    }

    public String toString() {
        return "TradingOrderRequestEntity(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", side=" + this.side + ", type=" + this.type + ", expiresOn=" + this.expiresOn + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ", timeInForce=" + this.timeInForce + ")";
    }

    public TradingOrderRequestEntity(String portfolioId, String instrumentId, TradingSideEntity side, TradingTypeEntity type, String str, TradingAmountEntity amount, Double d, TradingTimeInForce timeInForce) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.side = side;
        this.type = type;
        this.expiresOn = str;
        this.amount = amount;
        this.limitPrice = d;
        this.timeInForce = timeInForce;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final TradingTypeEntity getType() {
        return this.type;
    }

    public final String getExpiresOn() {
        return this.expiresOn;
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
}
