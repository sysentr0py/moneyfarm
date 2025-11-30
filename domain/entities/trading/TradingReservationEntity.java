package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingReservationEntity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingReservationEntity;", "", "type", "Lcom/moneyfarm/domain/entities/trading/ReservationTypeEntity;", "value", "", "<init>", "(Lcom/moneyfarm/domain/entities/trading/ReservationTypeEntity;D)V", "getType", "()Lcom/moneyfarm/domain/entities/trading/ReservationTypeEntity;", "getValue", "()D", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingReservationEntity {
    private final ReservationTypeEntity type;
    private final double value;

    public TradingReservationEntity(ReservationTypeEntity type, double d) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = d;
    }

    public final ReservationTypeEntity getType() {
        return this.type;
    }

    public final double getValue() {
        return this.value;
    }
}
