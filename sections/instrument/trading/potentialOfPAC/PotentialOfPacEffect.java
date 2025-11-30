package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PotentialOfPacViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect;", "", "Idle", "NavigateToRecurringPlan", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect$Idle;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect$NavigateToRecurringPlan;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface PotentialOfPacEffect {

    /* compiled from: PotentialOfPacViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect$Idle;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Idle implements PotentialOfPacEffect {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1911796412;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
        }
    }

    /* compiled from: PotentialOfPacViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect$NavigateToRecurringPlan;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacEffect;", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;D)V", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getAmount", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateToRecurringPlan implements PotentialOfPacEffect {
        public static final int $stable = 8;
        private final double amount;
        private final StockDetailUIModel stockDetailUIModel;

        public static /* synthetic */ NavigateToRecurringPlan copy$default(NavigateToRecurringPlan navigateToRecurringPlan, StockDetailUIModel stockDetailUIModel, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                stockDetailUIModel = navigateToRecurringPlan.stockDetailUIModel;
            }
            if ((i & 2) != 0) {
                d = navigateToRecurringPlan.amount;
            }
            return navigateToRecurringPlan.copy(stockDetailUIModel, d);
        }

        /* renamed from: component1, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        /* renamed from: component2, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public final NavigateToRecurringPlan copy(StockDetailUIModel stockDetailUIModel, double amount) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            return new NavigateToRecurringPlan(stockDetailUIModel, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToRecurringPlan)) {
                return false;
            }
            NavigateToRecurringPlan navigateToRecurringPlan = (NavigateToRecurringPlan) other;
            return Intrinsics.areEqual(this.stockDetailUIModel, navigateToRecurringPlan.stockDetailUIModel) && Double.compare(this.amount, navigateToRecurringPlan.amount) == 0;
        }

        public int hashCode() {
            return (this.stockDetailUIModel.hashCode() * 31) + Double.hashCode(this.amount);
        }

        public String toString() {
            return "NavigateToRecurringPlan(stockDetailUIModel=" + this.stockDetailUIModel + ", amount=" + this.amount + ")";
        }

        public NavigateToRecurringPlan(StockDetailUIModel stockDetailUIModel, double d) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            this.stockDetailUIModel = stockDetailUIModel;
            this.amount = d;
        }

        public final double getAmount() {
            return this.amount;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }
    }
}
