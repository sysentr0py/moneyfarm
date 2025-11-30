package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimateFeesEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "", "advisoryFee", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "tradingFeeAmount", "Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "currencyConversionsFee", "Lcom/moneyfarm/domain/entities/trading/CurrencyConversionFeeEntity;", "marketFeeDetailEntity", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;Lcom/moneyfarm/domain/entities/trading/CurrencyConversionFeeEntity;Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;)V", "getAdvisoryFee", "()Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "getTradingFeeAmount", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/TradingFeesEntity;", "getCurrencyConversionsFee", "()Lcom/moneyfarm/domain/entities/trading/CurrencyConversionFeeEntity;", "getMarketFeeDetailEntity", "()Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class EstimateFeesEntity {
    private final AdvisoryFeesEntity advisoryFee;
    private final CurrencyConversionFeeEntity currencyConversionsFee;
    private final MarketFeesEntity marketFeeDetailEntity;
    private final TradingFeesEntity tradingFeeAmount;

    public EstimateFeesEntity() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ EstimateFeesEntity copy$default(EstimateFeesEntity estimateFeesEntity, AdvisoryFeesEntity advisoryFeesEntity, TradingFeesEntity tradingFeesEntity, CurrencyConversionFeeEntity currencyConversionFeeEntity, MarketFeesEntity marketFeesEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            advisoryFeesEntity = estimateFeesEntity.advisoryFee;
        }
        if ((i & 2) != 0) {
            tradingFeesEntity = estimateFeesEntity.tradingFeeAmount;
        }
        if ((i & 4) != 0) {
            currencyConversionFeeEntity = estimateFeesEntity.currencyConversionsFee;
        }
        if ((i & 8) != 0) {
            marketFeesEntity = estimateFeesEntity.marketFeeDetailEntity;
        }
        return estimateFeesEntity.copy(advisoryFeesEntity, tradingFeesEntity, currencyConversionFeeEntity, marketFeesEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final AdvisoryFeesEntity getAdvisoryFee() {
        return this.advisoryFee;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingFeesEntity getTradingFeeAmount() {
        return this.tradingFeeAmount;
    }

    /* renamed from: component3, reason: from getter */
    public final CurrencyConversionFeeEntity getCurrencyConversionsFee() {
        return this.currencyConversionsFee;
    }

    /* renamed from: component4, reason: from getter */
    public final MarketFeesEntity getMarketFeeDetailEntity() {
        return this.marketFeeDetailEntity;
    }

    public final EstimateFeesEntity copy(AdvisoryFeesEntity advisoryFee, TradingFeesEntity tradingFeeAmount, CurrencyConversionFeeEntity currencyConversionsFee, MarketFeesEntity marketFeeDetailEntity) {
        Intrinsics.checkNotNullParameter(marketFeeDetailEntity, "marketFeeDetailEntity");
        return new EstimateFeesEntity(advisoryFee, tradingFeeAmount, currencyConversionsFee, marketFeeDetailEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateFeesEntity)) {
            return false;
        }
        EstimateFeesEntity estimateFeesEntity = (EstimateFeesEntity) other;
        return Intrinsics.areEqual(this.advisoryFee, estimateFeesEntity.advisoryFee) && Intrinsics.areEqual(this.tradingFeeAmount, estimateFeesEntity.tradingFeeAmount) && Intrinsics.areEqual(this.currencyConversionsFee, estimateFeesEntity.currencyConversionsFee) && Intrinsics.areEqual(this.marketFeeDetailEntity, estimateFeesEntity.marketFeeDetailEntity);
    }

    public int hashCode() {
        AdvisoryFeesEntity advisoryFeesEntity = this.advisoryFee;
        int hashCode = (advisoryFeesEntity == null ? 0 : advisoryFeesEntity.hashCode()) * 31;
        TradingFeesEntity tradingFeesEntity = this.tradingFeeAmount;
        int hashCode2 = (hashCode + (tradingFeesEntity == null ? 0 : tradingFeesEntity.hashCode())) * 31;
        CurrencyConversionFeeEntity currencyConversionFeeEntity = this.currencyConversionsFee;
        return ((hashCode2 + (currencyConversionFeeEntity != null ? currencyConversionFeeEntity.hashCode() : 0)) * 31) + this.marketFeeDetailEntity.hashCode();
    }

    public String toString() {
        return "EstimateFeesEntity(advisoryFee=" + this.advisoryFee + ", tradingFeeAmount=" + this.tradingFeeAmount + ", currencyConversionsFee=" + this.currencyConversionsFee + ", marketFeeDetailEntity=" + this.marketFeeDetailEntity + ")";
    }

    public EstimateFeesEntity(AdvisoryFeesEntity advisoryFeesEntity, TradingFeesEntity tradingFeesEntity, CurrencyConversionFeeEntity currencyConversionFeeEntity, MarketFeesEntity marketFeeDetailEntity) {
        Intrinsics.checkNotNullParameter(marketFeeDetailEntity, "marketFeeDetailEntity");
        this.advisoryFee = advisoryFeesEntity;
        this.tradingFeeAmount = tradingFeesEntity;
        this.currencyConversionsFee = currencyConversionFeeEntity;
        this.marketFeeDetailEntity = marketFeeDetailEntity;
    }

    public final AdvisoryFeesEntity getAdvisoryFee() {
        return this.advisoryFee;
    }

    public final TradingFeesEntity getTradingFeeAmount() {
        return this.tradingFeeAmount;
    }

    public final CurrencyConversionFeeEntity getCurrencyConversionsFee() {
        return this.currencyConversionsFee;
    }

    public /* synthetic */ EstimateFeesEntity(AdvisoryFeesEntity advisoryFeesEntity, TradingFeesEntity tradingFeesEntity, CurrencyConversionFeeEntity currencyConversionFeeEntity, MarketFeesEntity marketFeesEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : advisoryFeesEntity, (i & 2) != 0 ? null : tradingFeesEntity, (i & 4) != 0 ? null : currencyConversionFeeEntity, (i & 8) != 0 ? new MarketFeesEntity(CollectionsKt.emptyList()) : marketFeesEntity);
    }

    public final MarketFeesEntity getMarketFeeDetailEntity() {
        return this.marketFeeDetailEntity;
    }
}
