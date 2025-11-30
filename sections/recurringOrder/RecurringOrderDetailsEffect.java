package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderDetailsScreenState.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect;", "", "OpenInstrumentTradingActivity", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect$OpenInstrumentTradingActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface RecurringOrderDetailsEffect {

    /* compiled from: RecurringOrderDetailsScreenState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect$OpenInstrumentTradingActivity;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect;", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "", "portfolioId", "", "portfolioName", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;)V", "getPortfolioProductId", "()Ljava/lang/String;", "getPortfolioId", "()Ljava/lang/CharSequence;", "getPortfolioName", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OpenInstrumentTradingActivity implements RecurringOrderDetailsEffect {
        public static final int $stable = 8;
        private final CharSequence portfolioId;
        private final String portfolioName;
        private final String portfolioProductId;
        private final StockDetailUIModel stockDetailUIModel;

        public static /* synthetic */ OpenInstrumentTradingActivity copy$default(OpenInstrumentTradingActivity openInstrumentTradingActivity, String str, CharSequence charSequence, String str2, StockDetailUIModel stockDetailUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openInstrumentTradingActivity.portfolioProductId;
            }
            if ((i & 2) != 0) {
                charSequence = openInstrumentTradingActivity.portfolioId;
            }
            if ((i & 4) != 0) {
                str2 = openInstrumentTradingActivity.portfolioName;
            }
            if ((i & 8) != 0) {
                stockDetailUIModel = openInstrumentTradingActivity.stockDetailUIModel;
            }
            return openInstrumentTradingActivity.copy(str, charSequence, str2, stockDetailUIModel);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        /* renamed from: component2, reason: from getter */
        public final CharSequence getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component4, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        public final OpenInstrumentTradingActivity copy(String portfolioProductId, CharSequence portfolioId, String portfolioName, StockDetailUIModel stockDetailUIModel) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            return new OpenInstrumentTradingActivity(portfolioProductId, portfolioId, portfolioName, stockDetailUIModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenInstrumentTradingActivity)) {
                return false;
            }
            OpenInstrumentTradingActivity openInstrumentTradingActivity = (OpenInstrumentTradingActivity) other;
            return Intrinsics.areEqual(this.portfolioProductId, openInstrumentTradingActivity.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, openInstrumentTradingActivity.portfolioId) && Intrinsics.areEqual(this.portfolioName, openInstrumentTradingActivity.portfolioName) && Intrinsics.areEqual(this.stockDetailUIModel, openInstrumentTradingActivity.stockDetailUIModel);
        }

        public int hashCode() {
            return (((((this.portfolioProductId.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.stockDetailUIModel.hashCode();
        }

        public String toString() {
            String str = this.portfolioProductId;
            CharSequence charSequence = this.portfolioId;
            return "OpenInstrumentTradingActivity(portfolioProductId=" + str + ", portfolioId=" + ((Object) charSequence) + ", portfolioName=" + this.portfolioName + ", stockDetailUIModel=" + this.stockDetailUIModel + ")";
        }

        public OpenInstrumentTradingActivity(String portfolioProductId, CharSequence portfolioId, String portfolioName, StockDetailUIModel stockDetailUIModel) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            this.portfolioProductId = portfolioProductId;
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.stockDetailUIModel = stockDetailUIModel;
        }

        public final CharSequence getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }
    }
}
