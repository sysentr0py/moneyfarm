package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentComponentWeightEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentComponentWeightEntity;", "Ljava/io/Serializable;", "code", "", "weight", "", "<init>", "(Ljava/lang/String;D)V", "getCode", "()Ljava/lang/String;", "getWeight", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentComponentWeightEntity implements Serializable {
    private final String code;
    private final double weight;

    public static /* synthetic */ InstrumentComponentWeightEntity copy$default(InstrumentComponentWeightEntity instrumentComponentWeightEntity, String str, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentComponentWeightEntity.code;
        }
        if ((i & 2) != 0) {
            d = instrumentComponentWeightEntity.weight;
        }
        return instrumentComponentWeightEntity.copy(str, d);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    public final InstrumentComponentWeightEntity copy(String code, double weight) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new InstrumentComponentWeightEntity(code, weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentComponentWeightEntity)) {
            return false;
        }
        InstrumentComponentWeightEntity instrumentComponentWeightEntity = (InstrumentComponentWeightEntity) other;
        return Intrinsics.areEqual(this.code, instrumentComponentWeightEntity.code) && Double.compare(this.weight, instrumentComponentWeightEntity.weight) == 0;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + Double.hashCode(this.weight);
    }

    public String toString() {
        return "InstrumentComponentWeightEntity(code=" + this.code + ", weight=" + this.weight + ")";
    }

    public InstrumentComponentWeightEntity(String code, double d) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.weight = d;
    }

    public final String getCode() {
        return this.code;
    }

    public final double getWeight() {
        return this.weight;
    }
}
