package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderStatusEntity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusEntity;", "", "status", "Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "details", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;", "costs", "", "Lcom/moneyfarm/domain/entities/trading/TradingCostEntity;", "credits", "Lcom/moneyfarm/domain/entities/trading/TradingCreditEntity;", "tradingReservation", "Lcom/moneyfarm/domain/entities/trading/TradingReservationEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/TradingStatus;Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getStatus", "()Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "getDetails", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity;", "getCosts", "()Ljava/util/List;", "getCredits", "getTradingReservation", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderStatusEntity {
    private final List<TradingCostEntity> costs;
    private final List<TradingCreditEntity> credits;
    private final TradingOrderDetailEntity details;
    private final TradingStatus status;
    private final List<TradingReservationEntity> tradingReservation;

    public static /* synthetic */ TradingOrderStatusEntity copy$default(TradingOrderStatusEntity tradingOrderStatusEntity, TradingStatus tradingStatus, TradingOrderDetailEntity tradingOrderDetailEntity, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            tradingStatus = tradingOrderStatusEntity.status;
        }
        if ((i & 2) != 0) {
            tradingOrderDetailEntity = tradingOrderStatusEntity.details;
        }
        if ((i & 4) != 0) {
            list = tradingOrderStatusEntity.costs;
        }
        if ((i & 8) != 0) {
            list2 = tradingOrderStatusEntity.credits;
        }
        if ((i & 16) != 0) {
            list3 = tradingOrderStatusEntity.tradingReservation;
        }
        List list4 = list3;
        List list5 = list;
        return tradingOrderStatusEntity.copy(tradingStatus, tradingOrderDetailEntity, list5, list2, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final TradingStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingOrderDetailEntity getDetails() {
        return this.details;
    }

    public final List<TradingCostEntity> component3() {
        return this.costs;
    }

    public final List<TradingCreditEntity> component4() {
        return this.credits;
    }

    public final List<TradingReservationEntity> component5() {
        return this.tradingReservation;
    }

    public final TradingOrderStatusEntity copy(TradingStatus status, TradingOrderDetailEntity details, List<TradingCostEntity> costs, List<TradingCreditEntity> credits, List<TradingReservationEntity> tradingReservation) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(tradingReservation, "tradingReservation");
        return new TradingOrderStatusEntity(status, details, costs, credits, tradingReservation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderStatusEntity)) {
            return false;
        }
        TradingOrderStatusEntity tradingOrderStatusEntity = (TradingOrderStatusEntity) other;
        return this.status == tradingOrderStatusEntity.status && Intrinsics.areEqual(this.details, tradingOrderStatusEntity.details) && Intrinsics.areEqual(this.costs, tradingOrderStatusEntity.costs) && Intrinsics.areEqual(this.credits, tradingOrderStatusEntity.credits) && Intrinsics.areEqual(this.tradingReservation, tradingOrderStatusEntity.tradingReservation);
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.details.hashCode()) * 31) + this.costs.hashCode()) * 31) + this.credits.hashCode()) * 31) + this.tradingReservation.hashCode();
    }

    public String toString() {
        return "TradingOrderStatusEntity(status=" + this.status + ", details=" + this.details + ", costs=" + this.costs + ", credits=" + this.credits + ", tradingReservation=" + this.tradingReservation + ")";
    }

    public TradingOrderStatusEntity(TradingStatus status, TradingOrderDetailEntity details, List<TradingCostEntity> costs, List<TradingCreditEntity> credits, List<TradingReservationEntity> tradingReservation) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(tradingReservation, "tradingReservation");
        this.status = status;
        this.details = details;
        this.costs = costs;
        this.credits = credits;
        this.tradingReservation = tradingReservation;
    }

    public final TradingStatus getStatus() {
        return this.status;
    }

    public final TradingOrderDetailEntity getDetails() {
        return this.details;
    }

    public final List<TradingCostEntity> getCosts() {
        return this.costs;
    }

    public final List<TradingCreditEntity> getCredits() {
        return this.credits;
    }

    public final List<TradingReservationEntity> getTradingReservation() {
        return this.tradingReservation;
    }
}
