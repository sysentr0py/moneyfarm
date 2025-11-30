package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarketFeesEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/MarketFeeEntity;", "", "type", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;D)V", "getType", "()Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "getAmount", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MarketFeeEntity {
    private final double amount;
    private final MarketFeeTypeEntity type;

    public static /* synthetic */ MarketFeeEntity copy$default(MarketFeeEntity marketFeeEntity, MarketFeeTypeEntity marketFeeTypeEntity, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            marketFeeTypeEntity = marketFeeEntity.type;
        }
        if ((i & 2) != 0) {
            d = marketFeeEntity.amount;
        }
        return marketFeeEntity.copy(marketFeeTypeEntity, d);
    }

    /* renamed from: component1, reason: from getter */
    public final MarketFeeTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    public final MarketFeeEntity copy(MarketFeeTypeEntity type, double amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MarketFeeEntity(type, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketFeeEntity)) {
            return false;
        }
        MarketFeeEntity marketFeeEntity = (MarketFeeEntity) other;
        return this.type == marketFeeEntity.type && Double.compare(this.amount, marketFeeEntity.amount) == 0;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Double.hashCode(this.amount);
    }

    public String toString() {
        return "MarketFeeEntity(type=" + this.type + ", amount=" + this.amount + ")";
    }

    public MarketFeeEntity(MarketFeeTypeEntity type, double d) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.amount = d;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final MarketFeeTypeEntity getType() {
        return this.type;
    }
}
