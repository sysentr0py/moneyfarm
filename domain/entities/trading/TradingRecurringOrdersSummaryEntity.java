package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRecurringOrdersSummaryEntity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "", "estimatedTotalMonthlyExpense", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getEstimatedTotalMonthlyExpense", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrdersSummaryEntity {
    private final BigDecimal estimatedTotalMonthlyExpense;

    public static /* synthetic */ TradingRecurringOrdersSummaryEntity copy$default(TradingRecurringOrdersSummaryEntity tradingRecurringOrdersSummaryEntity, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = tradingRecurringOrdersSummaryEntity.estimatedTotalMonthlyExpense;
        }
        return tradingRecurringOrdersSummaryEntity.copy(bigDecimal);
    }

    /* renamed from: component1, reason: from getter */
    public final BigDecimal getEstimatedTotalMonthlyExpense() {
        return this.estimatedTotalMonthlyExpense;
    }

    public final TradingRecurringOrdersSummaryEntity copy(BigDecimal estimatedTotalMonthlyExpense) {
        Intrinsics.checkNotNullParameter(estimatedTotalMonthlyExpense, "estimatedTotalMonthlyExpense");
        return new TradingRecurringOrdersSummaryEntity(estimatedTotalMonthlyExpense);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TradingRecurringOrdersSummaryEntity) && Intrinsics.areEqual(this.estimatedTotalMonthlyExpense, ((TradingRecurringOrdersSummaryEntity) other).estimatedTotalMonthlyExpense);
    }

    public int hashCode() {
        return this.estimatedTotalMonthlyExpense.hashCode();
    }

    public String toString() {
        return "TradingRecurringOrdersSummaryEntity(estimatedTotalMonthlyExpense=" + this.estimatedTotalMonthlyExpense + ")";
    }

    public TradingRecurringOrdersSummaryEntity(BigDecimal estimatedTotalMonthlyExpense) {
        Intrinsics.checkNotNullParameter(estimatedTotalMonthlyExpense, "estimatedTotalMonthlyExpense");
        this.estimatedTotalMonthlyExpense = estimatedTotalMonthlyExpense;
    }

    public final BigDecimal getEstimatedTotalMonthlyExpense() {
        return this.estimatedTotalMonthlyExpense;
    }
}
