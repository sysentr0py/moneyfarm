package com.moneyfarm.sections.instrument.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailsInstrumentUIModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "", "portfolioBasedStock", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "instrumentBasedStock", "detailedInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "marketStatus", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "activeRecurringOrder", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)V", "getPortfolioBasedStock", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getInstrumentBasedStock", "getDetailedInstrumentEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getMarketStatus", "()Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "getActiveRecurringOrder", "()Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class DetailsInstrumentUIModel {
    public static final int $stable = 8;
    private final TradingRecurringOrderEntity activeRecurringOrder;
    private final DetailedInstrumentEntity detailedInstrumentEntity;
    private final StockDetailUIModel instrumentBasedStock;
    private final UIMarketStatus marketStatus;
    private final StockDetailUIModel portfolioBasedStock;

    public static /* synthetic */ DetailsInstrumentUIModel copy$default(DetailsInstrumentUIModel detailsInstrumentUIModel, StockDetailUIModel stockDetailUIModel, StockDetailUIModel stockDetailUIModel2, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus uIMarketStatus, TradingRecurringOrderEntity tradingRecurringOrderEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            stockDetailUIModel = detailsInstrumentUIModel.portfolioBasedStock;
        }
        if ((i & 2) != 0) {
            stockDetailUIModel2 = detailsInstrumentUIModel.instrumentBasedStock;
        }
        if ((i & 4) != 0) {
            detailedInstrumentEntity = detailsInstrumentUIModel.detailedInstrumentEntity;
        }
        if ((i & 8) != 0) {
            uIMarketStatus = detailsInstrumentUIModel.marketStatus;
        }
        if ((i & 16) != 0) {
            tradingRecurringOrderEntity = detailsInstrumentUIModel.activeRecurringOrder;
        }
        TradingRecurringOrderEntity tradingRecurringOrderEntity2 = tradingRecurringOrderEntity;
        DetailedInstrumentEntity detailedInstrumentEntity2 = detailedInstrumentEntity;
        return detailsInstrumentUIModel.copy(stockDetailUIModel, stockDetailUIModel2, detailedInstrumentEntity2, uIMarketStatus, tradingRecurringOrderEntity2);
    }

    /* renamed from: component1, reason: from getter */
    public final StockDetailUIModel getPortfolioBasedStock() {
        return this.portfolioBasedStock;
    }

    /* renamed from: component2, reason: from getter */
    public final StockDetailUIModel getInstrumentBasedStock() {
        return this.instrumentBasedStock;
    }

    /* renamed from: component3, reason: from getter */
    public final DetailedInstrumentEntity getDetailedInstrumentEntity() {
        return this.detailedInstrumentEntity;
    }

    /* renamed from: component4, reason: from getter */
    public final UIMarketStatus getMarketStatus() {
        return this.marketStatus;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingRecurringOrderEntity getActiveRecurringOrder() {
        return this.activeRecurringOrder;
    }

    public final DetailsInstrumentUIModel copy(StockDetailUIModel portfolioBasedStock, StockDetailUIModel instrumentBasedStock, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus marketStatus, TradingRecurringOrderEntity activeRecurringOrder) {
        Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
        Intrinsics.checkNotNullParameter(instrumentBasedStock, "instrumentBasedStock");
        return new DetailsInstrumentUIModel(portfolioBasedStock, instrumentBasedStock, detailedInstrumentEntity, marketStatus, activeRecurringOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsInstrumentUIModel)) {
            return false;
        }
        DetailsInstrumentUIModel detailsInstrumentUIModel = (DetailsInstrumentUIModel) other;
        return Intrinsics.areEqual(this.portfolioBasedStock, detailsInstrumentUIModel.portfolioBasedStock) && Intrinsics.areEqual(this.instrumentBasedStock, detailsInstrumentUIModel.instrumentBasedStock) && Intrinsics.areEqual(this.detailedInstrumentEntity, detailsInstrumentUIModel.detailedInstrumentEntity) && Intrinsics.areEqual(this.marketStatus, detailsInstrumentUIModel.marketStatus) && Intrinsics.areEqual(this.activeRecurringOrder, detailsInstrumentUIModel.activeRecurringOrder);
    }

    public int hashCode() {
        int hashCode = ((this.portfolioBasedStock.hashCode() * 31) + this.instrumentBasedStock.hashCode()) * 31;
        DetailedInstrumentEntity detailedInstrumentEntity = this.detailedInstrumentEntity;
        int hashCode2 = (hashCode + (detailedInstrumentEntity == null ? 0 : detailedInstrumentEntity.hashCode())) * 31;
        UIMarketStatus uIMarketStatus = this.marketStatus;
        int hashCode3 = (hashCode2 + (uIMarketStatus == null ? 0 : uIMarketStatus.hashCode())) * 31;
        TradingRecurringOrderEntity tradingRecurringOrderEntity = this.activeRecurringOrder;
        return hashCode3 + (tradingRecurringOrderEntity != null ? tradingRecurringOrderEntity.hashCode() : 0);
    }

    public String toString() {
        return "DetailsInstrumentUIModel(portfolioBasedStock=" + this.portfolioBasedStock + ", instrumentBasedStock=" + this.instrumentBasedStock + ", detailedInstrumentEntity=" + this.detailedInstrumentEntity + ", marketStatus=" + this.marketStatus + ", activeRecurringOrder=" + this.activeRecurringOrder + ")";
    }

    public DetailsInstrumentUIModel(StockDetailUIModel portfolioBasedStock, StockDetailUIModel instrumentBasedStock, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus uIMarketStatus, TradingRecurringOrderEntity tradingRecurringOrderEntity) {
        Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
        Intrinsics.checkNotNullParameter(instrumentBasedStock, "instrumentBasedStock");
        this.portfolioBasedStock = portfolioBasedStock;
        this.instrumentBasedStock = instrumentBasedStock;
        this.detailedInstrumentEntity = detailedInstrumentEntity;
        this.marketStatus = uIMarketStatus;
        this.activeRecurringOrder = tradingRecurringOrderEntity;
    }

    public final StockDetailUIModel getPortfolioBasedStock() {
        return this.portfolioBasedStock;
    }

    public final StockDetailUIModel getInstrumentBasedStock() {
        return this.instrumentBasedStock;
    }

    public final DetailedInstrumentEntity getDetailedInstrumentEntity() {
        return this.detailedInstrumentEntity;
    }

    public final UIMarketStatus getMarketStatus() {
        return this.marketStatus;
    }

    public final TradingRecurringOrderEntity getActiveRecurringOrder() {
        return this.activeRecurringOrder;
    }
}
