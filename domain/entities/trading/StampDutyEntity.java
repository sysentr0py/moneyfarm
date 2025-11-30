package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* compiled from: StampDutyEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/StampDutyEntity;", "", "stampDutyAmount", "", "<init>", "(D)V", "getStampDutyAmount", "()D", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class StampDutyEntity {
    private final double stampDutyAmount;

    public static /* synthetic */ StampDutyEntity copy$default(StampDutyEntity stampDutyEntity, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = stampDutyEntity.stampDutyAmount;
        }
        return stampDutyEntity.copy(d);
    }

    /* renamed from: component1, reason: from getter */
    public final double getStampDutyAmount() {
        return this.stampDutyAmount;
    }

    public final StampDutyEntity copy(double stampDutyAmount) {
        return new StampDutyEntity(stampDutyAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StampDutyEntity) && Double.compare(this.stampDutyAmount, ((StampDutyEntity) other).stampDutyAmount) == 0;
    }

    public int hashCode() {
        return Double.hashCode(this.stampDutyAmount);
    }

    public String toString() {
        return "StampDutyEntity(stampDutyAmount=" + this.stampDutyAmount + ")";
    }

    public StampDutyEntity(double d) {
        this.stampDutyAmount = d;
    }

    public final double getStampDutyAmount() {
        return this.stampDutyAmount;
    }
}
