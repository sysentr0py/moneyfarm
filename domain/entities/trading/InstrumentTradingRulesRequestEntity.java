package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRulesRequestEntity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003JQ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;", "", "portfolioId", "", "instrumentId", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "amountType", "Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "limitPrice", "Ljava/math/BigDecimal;", "orderCadence", "Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getOrderType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getAmountType", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getLimitPrice", "()Ljava/math/BigDecimal;", "getOrderCadence", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderCadenceEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTradingRulesRequestEntity {
    private final TradingAmountTypeEntity amountType;
    private final String instrumentId;
    private final BigDecimal limitPrice;
    private final TradingOrderCadenceEntity orderCadence;
    private final TradingTypeEntity orderType;
    private final String portfolioId;
    private final TradingSideEntity side;

    public static /* synthetic */ InstrumentTradingRulesRequestEntity copy$default(InstrumentTradingRulesRequestEntity instrumentTradingRulesRequestEntity, String str, String str2, TradingTypeEntity tradingTypeEntity, TradingAmountTypeEntity tradingAmountTypeEntity, TradingSideEntity tradingSideEntity, BigDecimal bigDecimal, TradingOrderCadenceEntity tradingOrderCadenceEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentTradingRulesRequestEntity.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = instrumentTradingRulesRequestEntity.instrumentId;
        }
        if ((i & 4) != 0) {
            tradingTypeEntity = instrumentTradingRulesRequestEntity.orderType;
        }
        if ((i & 8) != 0) {
            tradingAmountTypeEntity = instrumentTradingRulesRequestEntity.amountType;
        }
        if ((i & 16) != 0) {
            tradingSideEntity = instrumentTradingRulesRequestEntity.side;
        }
        if ((i & 32) != 0) {
            bigDecimal = instrumentTradingRulesRequestEntity.limitPrice;
        }
        if ((i & 64) != 0) {
            tradingOrderCadenceEntity = instrumentTradingRulesRequestEntity.orderCadence;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        TradingOrderCadenceEntity tradingOrderCadenceEntity2 = tradingOrderCadenceEntity;
        TradingSideEntity tradingSideEntity2 = tradingSideEntity;
        TradingTypeEntity tradingTypeEntity2 = tradingTypeEntity;
        return instrumentTradingRulesRequestEntity.copy(str, str2, tradingTypeEntity2, tradingAmountTypeEntity, tradingSideEntity2, bigDecimal2, tradingOrderCadenceEntity2);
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
    public final TradingAmountTypeEntity getAmountType() {
        return this.amountType;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingOrderCadenceEntity getOrderCadence() {
        return this.orderCadence;
    }

    public final InstrumentTradingRulesRequestEntity copy(String portfolioId, String instrumentId, TradingTypeEntity orderType, TradingAmountTypeEntity amountType, TradingSideEntity side, BigDecimal limitPrice, TradingOrderCadenceEntity orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(amountType, "amountType");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        return new InstrumentTradingRulesRequestEntity(portfolioId, instrumentId, orderType, amountType, side, limitPrice, orderCadence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTradingRulesRequestEntity)) {
            return false;
        }
        InstrumentTradingRulesRequestEntity instrumentTradingRulesRequestEntity = (InstrumentTradingRulesRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, instrumentTradingRulesRequestEntity.portfolioId) && Intrinsics.areEqual(this.instrumentId, instrumentTradingRulesRequestEntity.instrumentId) && this.orderType == instrumentTradingRulesRequestEntity.orderType && this.amountType == instrumentTradingRulesRequestEntity.amountType && this.side == instrumentTradingRulesRequestEntity.side && Intrinsics.areEqual(this.limitPrice, instrumentTradingRulesRequestEntity.limitPrice) && this.orderCadence == instrumentTradingRulesRequestEntity.orderCadence;
    }

    public int hashCode() {
        int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.orderType.hashCode()) * 31) + this.amountType.hashCode()) * 31) + this.side.hashCode()) * 31;
        BigDecimal bigDecimal = this.limitPrice;
        return ((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.orderCadence.hashCode();
    }

    public String toString() {
        return "InstrumentTradingRulesRequestEntity(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", orderType=" + this.orderType + ", amountType=" + this.amountType + ", side=" + this.side + ", limitPrice=" + this.limitPrice + ", orderCadence=" + this.orderCadence + ")";
    }

    public InstrumentTradingRulesRequestEntity(String portfolioId, String instrumentId, TradingTypeEntity orderType, TradingAmountTypeEntity amountType, TradingSideEntity side, BigDecimal bigDecimal, TradingOrderCadenceEntity orderCadence) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(amountType, "amountType");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderCadence, "orderCadence");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.orderType = orderType;
        this.amountType = amountType;
        this.side = side;
        this.limitPrice = bigDecimal;
        this.orderCadence = orderCadence;
    }

    public /* synthetic */ InstrumentTradingRulesRequestEntity(String str, String str2, TradingTypeEntity tradingTypeEntity, TradingAmountTypeEntity tradingAmountTypeEntity, TradingSideEntity tradingSideEntity, BigDecimal bigDecimal, TradingOrderCadenceEntity tradingOrderCadenceEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, tradingTypeEntity, tradingAmountTypeEntity, tradingSideEntity, (i & 32) != 0 ? null : bigDecimal, tradingOrderCadenceEntity);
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

    public final TradingAmountTypeEntity getAmountType() {
        return this.amountType;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final BigDecimal getLimitPrice() {
        return this.limitPrice;
    }

    public final TradingOrderCadenceEntity getOrderCadence() {
        return this.orderCadence;
    }
}
