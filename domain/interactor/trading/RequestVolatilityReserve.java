package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComputeVolatilityReserveUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/RequestVolatilityReserve;", "", "tradingType", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "price", "Ljava/math/BigDecimal;", "volatility", "fxRate", "quantity", "<init>", "(Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getTradingType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getPrice", "()Ljava/math/BigDecimal;", "getVolatility", "getFxRate", "getQuantity", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class RequestVolatilityReserve {
    private final BigDecimal fxRate;
    private final BigDecimal price;
    private final BigDecimal quantity;
    private final TradingTypeEntity tradingType;
    private final BigDecimal volatility;

    public static /* synthetic */ RequestVolatilityReserve copy$default(RequestVolatilityReserve requestVolatilityReserve, TradingTypeEntity tradingTypeEntity, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, int i, Object obj) {
        if ((i & 1) != 0) {
            tradingTypeEntity = requestVolatilityReserve.tradingType;
        }
        if ((i & 2) != 0) {
            bigDecimal = requestVolatilityReserve.price;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = requestVolatilityReserve.volatility;
        }
        if ((i & 8) != 0) {
            bigDecimal3 = requestVolatilityReserve.fxRate;
        }
        if ((i & 16) != 0) {
            bigDecimal4 = requestVolatilityReserve.quantity;
        }
        BigDecimal bigDecimal5 = bigDecimal4;
        BigDecimal bigDecimal6 = bigDecimal2;
        return requestVolatilityReserve.copy(tradingTypeEntity, bigDecimal, bigDecimal6, bigDecimal3, bigDecimal5);
    }

    /* renamed from: component1, reason: from getter */
    public final TradingTypeEntity getTradingType() {
        return this.tradingType;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getVolatility() {
        return this.volatility;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component5, reason: from getter */
    public final BigDecimal getQuantity() {
        return this.quantity;
    }

    public final RequestVolatilityReserve copy(TradingTypeEntity tradingType, BigDecimal price, BigDecimal volatility, BigDecimal fxRate, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(tradingType, "tradingType");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        return new RequestVolatilityReserve(tradingType, price, volatility, fxRate, quantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestVolatilityReserve)) {
            return false;
        }
        RequestVolatilityReserve requestVolatilityReserve = (RequestVolatilityReserve) other;
        return this.tradingType == requestVolatilityReserve.tradingType && Intrinsics.areEqual(this.price, requestVolatilityReserve.price) && Intrinsics.areEqual(this.volatility, requestVolatilityReserve.volatility) && Intrinsics.areEqual(this.fxRate, requestVolatilityReserve.fxRate) && Intrinsics.areEqual(this.quantity, requestVolatilityReserve.quantity);
    }

    public int hashCode() {
        int hashCode = ((this.tradingType.hashCode() * 31) + this.price.hashCode()) * 31;
        BigDecimal bigDecimal = this.volatility;
        int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.fxRate;
        return ((hashCode2 + (bigDecimal2 != null ? bigDecimal2.hashCode() : 0)) * 31) + this.quantity.hashCode();
    }

    public String toString() {
        return "RequestVolatilityReserve(tradingType=" + this.tradingType + ", price=" + this.price + ", volatility=" + this.volatility + ", fxRate=" + this.fxRate + ", quantity=" + this.quantity + ")";
    }

    public RequestVolatilityReserve(TradingTypeEntity tradingType, BigDecimal price, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(tradingType, "tradingType");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        this.tradingType = tradingType;
        this.price = price;
        this.volatility = bigDecimal;
        this.fxRate = bigDecimal2;
        this.quantity = quantity;
    }

    public final BigDecimal getFxRate() {
        return this.fxRate;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final BigDecimal getQuantity() {
        return this.quantity;
    }

    public final TradingTypeEntity getTradingType() {
        return this.tradingType;
    }

    public final BigDecimal getVolatility() {
        return this.volatility;
    }
}
