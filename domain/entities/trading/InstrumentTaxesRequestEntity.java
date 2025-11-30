package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTaxesRequestEntity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;", "", "portfolioId", "", "instrumentId", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "orderSide", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "limitPrice", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/math/BigDecimal;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getOrderType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getOrderSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getLimitPrice", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTaxesRequestEntity {
    private final TradingAmountEntity amount;
    private final String instrumentId;
    private final BigDecimal limitPrice;
    private final TradingSideEntity orderSide;
    private final TradingTypeEntity orderType;
    private final String portfolioId;

    public static /* synthetic */ InstrumentTaxesRequestEntity copy$default(InstrumentTaxesRequestEntity instrumentTaxesRequestEntity, String str, String str2, TradingTypeEntity tradingTypeEntity, TradingSideEntity tradingSideEntity, TradingAmountEntity tradingAmountEntity, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTaxesRequestEntity.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = instrumentTaxesRequestEntity.instrumentId;
        }
        if ((i & 4) != 0) {
            tradingTypeEntity = instrumentTaxesRequestEntity.orderType;
        }
        if ((i & 8) != 0) {
            tradingSideEntity = instrumentTaxesRequestEntity.orderSide;
        }
        if ((i & 16) != 0) {
            tradingAmountEntity = instrumentTaxesRequestEntity.amount;
        }
        if ((i & 32) != 0) {
            bigDecimal = instrumentTaxesRequestEntity.limitPrice;
        }
        TradingAmountEntity tradingAmountEntity2 = tradingAmountEntity;
        BigDecimal bigDecimal2 = bigDecimal;
        return instrumentTaxesRequestEntity.copy(str, str2, tradingTypeEntity, tradingSideEntity, tradingAmountEntity2, bigDecimal2);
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
    public final TradingTypeEntity getOrderType() {
        return this.orderType;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSideEntity getOrderSide() {
        return this.orderSide;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    public final InstrumentTaxesRequestEntity copy(String portfolioId, String instrumentId, TradingTypeEntity orderType, TradingSideEntity orderSide, TradingAmountEntity amount, BigDecimal limitPrice) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderSide, "orderSide");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new InstrumentTaxesRequestEntity(portfolioId, instrumentId, orderType, orderSide, amount, limitPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTaxesRequestEntity)) {
            return false;
        }
        InstrumentTaxesRequestEntity instrumentTaxesRequestEntity = (InstrumentTaxesRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, instrumentTaxesRequestEntity.portfolioId) && Intrinsics.areEqual(this.instrumentId, instrumentTaxesRequestEntity.instrumentId) && this.orderType == instrumentTaxesRequestEntity.orderType && this.orderSide == instrumentTaxesRequestEntity.orderSide && Intrinsics.areEqual(this.amount, instrumentTaxesRequestEntity.amount) && Intrinsics.areEqual(this.limitPrice, instrumentTaxesRequestEntity.limitPrice);
    }

    public int hashCode() {
        int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.orderType.hashCode()) * 31) + this.orderSide.hashCode()) * 31) + this.amount.hashCode()) * 31;
        BigDecimal bigDecimal = this.limitPrice;
        return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
    }

    public String toString() {
        return "InstrumentTaxesRequestEntity(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", orderType=" + this.orderType + ", orderSide=" + this.orderSide + ", amount=" + this.amount + ", limitPrice=" + this.limitPrice + ")";
    }

    public InstrumentTaxesRequestEntity(String portfolioId, String instrumentId, TradingTypeEntity orderType, TradingSideEntity orderSide, TradingAmountEntity amount, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderSide, "orderSide");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.orderType = orderType;
        this.orderSide = orderSide;
        this.amount = amount;
        this.limitPrice = bigDecimal;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingTypeEntity getOrderType() {
        return this.orderType;
    }

    public final TradingSideEntity getOrderSide() {
        return this.orderSide;
    }

    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }
}
