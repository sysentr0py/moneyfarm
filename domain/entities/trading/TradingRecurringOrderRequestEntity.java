package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRecurringOrderRequestEntity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;", "", "portfolioId", "", "instrumentId", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "dayOfMonth", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;I)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getDayOfMonth", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrderRequestEntity {
    private final TradingAmountEntity amount;
    private final int dayOfMonth;
    private final String instrumentId;
    private final String portfolioId;
    private final TradingSideEntity side;
    private final TradingTimeInForce timeInForce;

    public static /* synthetic */ TradingRecurringOrderRequestEntity copy$default(TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity, String str, String str2, TradingAmountEntity tradingAmountEntity, TradingSideEntity tradingSideEntity, TradingTimeInForce tradingTimeInForce, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tradingRecurringOrderRequestEntity.portfolioId;
        }
        if ((i2 & 2) != 0) {
            str2 = tradingRecurringOrderRequestEntity.instrumentId;
        }
        if ((i2 & 4) != 0) {
            tradingAmountEntity = tradingRecurringOrderRequestEntity.amount;
        }
        if ((i2 & 8) != 0) {
            tradingSideEntity = tradingRecurringOrderRequestEntity.side;
        }
        if ((i2 & 16) != 0) {
            tradingTimeInForce = tradingRecurringOrderRequestEntity.timeInForce;
        }
        if ((i2 & 32) != 0) {
            i = tradingRecurringOrderRequestEntity.dayOfMonth;
        }
        TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
        int i3 = i;
        return tradingRecurringOrderRequestEntity.copy(str, str2, tradingAmountEntity, tradingSideEntity, tradingTimeInForce2, i3);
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
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    /* renamed from: component6, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final TradingRecurringOrderRequestEntity copy(String portfolioId, String instrumentId, TradingAmountEntity amount, TradingSideEntity side, TradingTimeInForce timeInForce, int dayOfMonth) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        return new TradingRecurringOrderRequestEntity(portfolioId, instrumentId, amount, side, timeInForce, dayOfMonth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingRecurringOrderRequestEntity)) {
            return false;
        }
        TradingRecurringOrderRequestEntity tradingRecurringOrderRequestEntity = (TradingRecurringOrderRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, tradingRecurringOrderRequestEntity.portfolioId) && Intrinsics.areEqual(this.instrumentId, tradingRecurringOrderRequestEntity.instrumentId) && Intrinsics.areEqual(this.amount, tradingRecurringOrderRequestEntity.amount) && this.side == tradingRecurringOrderRequestEntity.side && this.timeInForce == tradingRecurringOrderRequestEntity.timeInForce && this.dayOfMonth == tradingRecurringOrderRequestEntity.dayOfMonth;
    }

    public int hashCode() {
        return (((((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.side.hashCode()) * 31) + this.timeInForce.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth);
    }

    public String toString() {
        return "TradingRecurringOrderRequestEntity(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", amount=" + this.amount + ", side=" + this.side + ", timeInForce=" + this.timeInForce + ", dayOfMonth=" + this.dayOfMonth + ")";
    }

    public TradingRecurringOrderRequestEntity(String portfolioId, String instrumentId, TradingAmountEntity amount, TradingSideEntity side, TradingTimeInForce timeInForce, int i) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.amount = amount;
        this.side = side;
        this.timeInForce = timeInForce;
        this.dayOfMonth = i;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }
}
