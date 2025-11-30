package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTickSize.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "Ljava/io/Serializable;", "minPrice", "Ljava/math/BigDecimal;", "maxPrice", "tickSize", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getMinPrice", "()Ljava/math/BigDecimal;", "getMaxPrice", "getTickSize", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTickSize implements Serializable {
    private final BigDecimal maxPrice;
    private final BigDecimal minPrice;
    private final BigDecimal tickSize;

    public static /* synthetic */ InstrumentTickSize copy$default(InstrumentTickSize instrumentTickSize, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = instrumentTickSize.minPrice;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = instrumentTickSize.maxPrice;
        }
        if ((i & 4) != 0) {
            bigDecimal3 = instrumentTickSize.tickSize;
        }
        return instrumentTickSize.copy(bigDecimal, bigDecimal2, bigDecimal3);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getMinPrice() {
        return this.minPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getMaxPrice() {
        return this.maxPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getTickSize() {
        return this.tickSize;
    }

    public final InstrumentTickSize copy(BigDecimal minPrice, BigDecimal maxPrice, BigDecimal tickSize) {
        Intrinsics.checkNotNullParameter(minPrice, "minPrice");
        Intrinsics.checkNotNullParameter(tickSize, "tickSize");
        return new InstrumentTickSize(minPrice, maxPrice, tickSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTickSize)) {
            return false;
        }
        InstrumentTickSize instrumentTickSize = (InstrumentTickSize) other;
        return Intrinsics.areEqual(this.minPrice, instrumentTickSize.minPrice) && Intrinsics.areEqual(this.maxPrice, instrumentTickSize.maxPrice) && Intrinsics.areEqual(this.tickSize, instrumentTickSize.tickSize);
    }

    public int hashCode() {
        int hashCode = this.minPrice.hashCode() * 31;
        BigDecimal bigDecimal = this.maxPrice;
        return ((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.tickSize.hashCode();
    }

    public String toString() {
        return "InstrumentTickSize(minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", tickSize=" + this.tickSize + ")";
    }

    public InstrumentTickSize(BigDecimal minPrice, BigDecimal bigDecimal, BigDecimal tickSize) {
        Intrinsics.checkNotNullParameter(minPrice, "minPrice");
        Intrinsics.checkNotNullParameter(tickSize, "tickSize");
        this.minPrice = minPrice;
        this.maxPrice = bigDecimal;
        this.tickSize = tickSize;
    }

    public final BigDecimal getMaxPrice() {
        return this.maxPrice;
    }

    public final BigDecimal getMinPrice() {
        return this.minPrice;
    }

    public final BigDecimal getTickSize() {
        return this.tickSize;
    }
}
