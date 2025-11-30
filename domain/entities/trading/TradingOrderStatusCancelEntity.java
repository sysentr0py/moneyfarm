package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderStatusCancelEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusCancelEntity;", "", "id", "", "status", "Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "requestedBy", "Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "getRequestedBy", "()Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderStatusCancelEntity {
    private final String id;
    private final CancellationRequestUser requestedBy;
    private final TradingCancellationStatus status;

    public static /* synthetic */ TradingOrderStatusCancelEntity copy$default(TradingOrderStatusCancelEntity tradingOrderStatusCancelEntity, String str, TradingCancellationStatus tradingCancellationStatus, CancellationRequestUser cancellationRequestUser, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderStatusCancelEntity.id;
        }
        if ((i & 2) != 0) {
            tradingCancellationStatus = tradingOrderStatusCancelEntity.status;
        }
        if ((i & 4) != 0) {
            cancellationRequestUser = tradingOrderStatusCancelEntity.requestedBy;
        }
        return tradingOrderStatusCancelEntity.copy(str, tradingCancellationStatus, cancellationRequestUser);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingCancellationStatus getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final CancellationRequestUser getRequestedBy() {
        return this.requestedBy;
    }

    public final TradingOrderStatusCancelEntity copy(String id, TradingCancellationStatus status, CancellationRequestUser requestedBy) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(requestedBy, "requestedBy");
        return new TradingOrderStatusCancelEntity(id, status, requestedBy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderStatusCancelEntity)) {
            return false;
        }
        TradingOrderStatusCancelEntity tradingOrderStatusCancelEntity = (TradingOrderStatusCancelEntity) other;
        return Intrinsics.areEqual(this.id, tradingOrderStatusCancelEntity.id) && this.status == tradingOrderStatusCancelEntity.status && this.requestedBy == tradingOrderStatusCancelEntity.requestedBy;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.requestedBy.hashCode();
    }

    public String toString() {
        return "TradingOrderStatusCancelEntity(id=" + this.id + ", status=" + this.status + ", requestedBy=" + this.requestedBy + ")";
    }

    public TradingOrderStatusCancelEntity(String id, TradingCancellationStatus status, CancellationRequestUser requestedBy) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(requestedBy, "requestedBy");
        this.id = id;
        this.status = status;
        this.requestedBy = requestedBy;
    }

    public final String getId() {
        return this.id;
    }

    public final CancellationRequestUser getRequestedBy() {
        return this.requestedBy;
    }

    public final TradingCancellationStatus getStatus() {
        return this.status;
    }
}
