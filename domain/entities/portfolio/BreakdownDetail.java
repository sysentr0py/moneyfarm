package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BreakdownDetail;", "", "instrument", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownInstrument;", "weight", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/BreakdownInstrument;Ljava/lang/Number;)V", "getInstrument", "()Lcom/moneyfarm/domain/entities/portfolio/BreakdownInstrument;", "getWeight", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BreakdownDetail {
    private final BreakdownInstrument instrument;
    private final Number weight;

    public static /* synthetic */ BreakdownDetail copy$default(BreakdownDetail breakdownDetail, BreakdownInstrument breakdownInstrument, Number number, int i, Object obj) {
        if ((i & 1) != 0) {
            breakdownInstrument = breakdownDetail.instrument;
        }
        if ((i & 2) != 0) {
            number = breakdownDetail.weight;
        }
        return breakdownDetail.copy(breakdownInstrument, number);
    }

    /* renamed from: component1, reason: from getter */
    public final BreakdownInstrument getInstrument() {
        return this.instrument;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getWeight() {
        return this.weight;
    }

    public final BreakdownDetail copy(BreakdownInstrument instrument, Number weight) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(weight, "weight");
        return new BreakdownDetail(instrument, weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakdownDetail)) {
            return false;
        }
        BreakdownDetail breakdownDetail = (BreakdownDetail) other;
        return Intrinsics.areEqual(this.instrument, breakdownDetail.instrument) && Intrinsics.areEqual(this.weight, breakdownDetail.weight);
    }

    public int hashCode() {
        return (this.instrument.hashCode() * 31) + this.weight.hashCode();
    }

    public String toString() {
        return "BreakdownDetail(instrument=" + this.instrument + ", weight=" + this.weight + ")";
    }

    public BreakdownDetail(BreakdownInstrument instrument, Number weight) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(weight, "weight");
        this.instrument = instrument;
        this.weight = weight;
    }

    public final BreakdownInstrument getInstrument() {
        return this.instrument;
    }

    public final Number getWeight() {
        return this.weight;
    }
}
