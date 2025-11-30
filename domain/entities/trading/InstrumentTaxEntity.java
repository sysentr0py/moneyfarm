package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTaxEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTaxEntity;", "", "type", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxTypeEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/InstrumentTaxTypeEntity;Ljava/math/BigDecimal;)V", "getType", "()Lcom/moneyfarm/domain/entities/trading/InstrumentTaxTypeEntity;", "getAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InstrumentTaxEntity {
    private final BigDecimal amount;
    private final InstrumentTaxTypeEntity type;

    public static /* synthetic */ InstrumentTaxEntity copy$default(InstrumentTaxEntity instrumentTaxEntity, InstrumentTaxTypeEntity instrumentTaxTypeEntity, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            instrumentTaxTypeEntity = instrumentTaxEntity.type;
        }
        if ((i & 2) != 0) {
            bigDecimal = instrumentTaxEntity.amount;
        }
        return instrumentTaxEntity.copy(instrumentTaxTypeEntity, bigDecimal);
    }

    /* renamed from: component1, reason: from getter */
    public final InstrumentTaxTypeEntity getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final InstrumentTaxEntity copy(InstrumentTaxTypeEntity type, BigDecimal amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new InstrumentTaxEntity(type, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentTaxEntity)) {
            return false;
        }
        InstrumentTaxEntity instrumentTaxEntity = (InstrumentTaxEntity) other;
        return this.type == instrumentTaxEntity.type && Intrinsics.areEqual(this.amount, instrumentTaxEntity.amount);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.amount.hashCode();
    }

    public String toString() {
        return "InstrumentTaxEntity(type=" + this.type + ", amount=" + this.amount + ")";
    }

    public InstrumentTaxEntity(InstrumentTaxTypeEntity type, BigDecimal amount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.type = type;
        this.amount = amount;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final InstrumentTaxTypeEntity getType() {
        return this.type;
    }
}
