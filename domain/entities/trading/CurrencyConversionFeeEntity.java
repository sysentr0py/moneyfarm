package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimateFeesEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/CurrencyConversionFeeEntity;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "fxRate", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getAmount", "()Ljava/math/BigDecimal;", "getFxRate", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CurrencyConversionFeeEntity {
    private final BigDecimal amount;
    private final BigDecimal fxRate;

    public static /* synthetic */ CurrencyConversionFeeEntity copy$default(CurrencyConversionFeeEntity currencyConversionFeeEntity, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = currencyConversionFeeEntity.amount;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = currencyConversionFeeEntity.fxRate;
        }
        return currencyConversionFeeEntity.copy(bigDecimal, bigDecimal2);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getFxRate() {
        return this.fxRate;
    }

    public final CurrencyConversionFeeEntity copy(BigDecimal amount, BigDecimal fxRate) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fxRate, "fxRate");
        return new CurrencyConversionFeeEntity(amount, fxRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyConversionFeeEntity)) {
            return false;
        }
        CurrencyConversionFeeEntity currencyConversionFeeEntity = (CurrencyConversionFeeEntity) other;
        return Intrinsics.areEqual(this.amount, currencyConversionFeeEntity.amount) && Intrinsics.areEqual(this.fxRate, currencyConversionFeeEntity.fxRate);
    }

    public int hashCode() {
        return (this.amount.hashCode() * 31) + this.fxRate.hashCode();
    }

    public String toString() {
        return "CurrencyConversionFeeEntity(amount=" + this.amount + ", fxRate=" + this.fxRate + ")";
    }

    public CurrencyConversionFeeEntity(BigDecimal amount, BigDecimal fxRate) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fxRate, "fxRate");
        this.amount = amount;
        this.fxRate = fxRate;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final BigDecimal getFxRate() {
        return this.fxRate;
    }
}
