package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingStatus.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "", "status", "Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;", "operation", "Lcom/moneyfarm/domain/entities/trading/CancellationOperation;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;Lcom/moneyfarm/domain/entities/trading/CancellationOperation;)V", "getStatus", "()Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "getUser", "()Lcom/moneyfarm/domain/entities/trading/CancellationRequestUser;", "getOperation", "()Lcom/moneyfarm/domain/entities/trading/CancellationOperation;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingCancellation {
    private final CancellationOperation operation;
    private final TradingCancellationStatus status;
    private final CancellationRequestUser user;

    public static /* synthetic */ TradingCancellation copy$default(TradingCancellation tradingCancellation, TradingCancellationStatus tradingCancellationStatus, CancellationRequestUser cancellationRequestUser, CancellationOperation cancellationOperation, int i, Object obj) {
        if ((i & 1) != 0) {
            tradingCancellationStatus = tradingCancellation.status;
        }
        if ((i & 2) != 0) {
            cancellationRequestUser = tradingCancellation.user;
        }
        if ((i & 4) != 0) {
            cancellationOperation = tradingCancellation.operation;
        }
        return tradingCancellation.copy(tradingCancellationStatus, cancellationRequestUser, cancellationOperation);
    }

    /* renamed from: component1, reason: from getter */
    public final TradingCancellationStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final CancellationRequestUser getUser() {
        return this.user;
    }

    /* renamed from: component3, reason: from getter */
    public final CancellationOperation getOperation() {
        return this.operation;
    }

    public final TradingCancellation copy(TradingCancellationStatus status, CancellationRequestUser user, CancellationOperation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new TradingCancellation(status, user, operation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingCancellation)) {
            return false;
        }
        TradingCancellation tradingCancellation = (TradingCancellation) other;
        return this.status == tradingCancellation.status && this.user == tradingCancellation.user && this.operation == tradingCancellation.operation;
    }

    public int hashCode() {
        TradingCancellationStatus tradingCancellationStatus = this.status;
        int hashCode = (tradingCancellationStatus == null ? 0 : tradingCancellationStatus.hashCode()) * 31;
        CancellationRequestUser cancellationRequestUser = this.user;
        return ((hashCode + (cancellationRequestUser != null ? cancellationRequestUser.hashCode() : 0)) * 31) + this.operation.hashCode();
    }

    public String toString() {
        return "TradingCancellation(status=" + this.status + ", user=" + this.user + ", operation=" + this.operation + ")";
    }

    public TradingCancellation(TradingCancellationStatus tradingCancellationStatus, CancellationRequestUser cancellationRequestUser, CancellationOperation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.status = tradingCancellationStatus;
        this.user = cancellationRequestUser;
        this.operation = operation;
    }

    public final CancellationOperation getOperation() {
        return this.operation;
    }

    public final TradingCancellationStatus getStatus() {
        return this.status;
    }

    public final CancellationRequestUser getUser() {
        return this.user;
    }
}
