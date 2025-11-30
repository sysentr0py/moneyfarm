package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingInstrumentBaseConfig.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010-\u001a\u00020\u0003HÆ\u0003Jh\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00032\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013R\u0013\u0010\"\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u00065"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "", "isBusy", "", "instrument", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "detailedInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "marketStatus", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "activeRecurringOrder", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "portfolioDefinition", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "fxRate", "", "canTradeFxInstruments", "<init>", "(ZLcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/lang/Double;Z)V", "()Z", "getInstrument", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getDetailedInstrumentEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getMarketStatus", "()Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "getActiveRecurringOrder", "()Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "getPortfolioDefinition", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "getFxRate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCanTradeFxInstruments", "fxRateFormatted", "", "getFxRateFormatted", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ZLcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/lang/Double;Z)Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class TradingInstrumentBaseConfig {
    public static final int $stable = 8;
    private final TradingRecurringOrderEntity activeRecurringOrder;
    private final boolean canTradeFxInstruments;
    private final DetailedInstrumentEntity detailedInstrumentEntity;
    private final Double fxRate;
    private final StockDetailUIModel instrument;
    private final boolean isBusy;
    private final UIMarketStatus marketStatus;
    private final PortfolioDefinition portfolioDefinition;

    public static /* synthetic */ TradingInstrumentBaseConfig copy$default(TradingInstrumentBaseConfig tradingInstrumentBaseConfig, boolean z, StockDetailUIModel stockDetailUIModel, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus uIMarketStatus, TradingRecurringOrderEntity tradingRecurringOrderEntity, PortfolioDefinition portfolioDefinition, Double d, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = tradingInstrumentBaseConfig.isBusy;
        }
        if ((i & 2) != 0) {
            stockDetailUIModel = tradingInstrumentBaseConfig.instrument;
        }
        if ((i & 4) != 0) {
            detailedInstrumentEntity = tradingInstrumentBaseConfig.detailedInstrumentEntity;
        }
        if ((i & 8) != 0) {
            uIMarketStatus = tradingInstrumentBaseConfig.marketStatus;
        }
        if ((i & 16) != 0) {
            tradingRecurringOrderEntity = tradingInstrumentBaseConfig.activeRecurringOrder;
        }
        if ((i & 32) != 0) {
            portfolioDefinition = tradingInstrumentBaseConfig.portfolioDefinition;
        }
        if ((i & 64) != 0) {
            d = tradingInstrumentBaseConfig.fxRate;
        }
        if ((i & 128) != 0) {
            z2 = tradingInstrumentBaseConfig.canTradeFxInstruments;
        }
        Double d2 = d;
        boolean z3 = z2;
        TradingRecurringOrderEntity tradingRecurringOrderEntity2 = tradingRecurringOrderEntity;
        PortfolioDefinition portfolioDefinition2 = portfolioDefinition;
        return tradingInstrumentBaseConfig.copy(z, stockDetailUIModel, detailedInstrumentEntity, uIMarketStatus, tradingRecurringOrderEntity2, portfolioDefinition2, d2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsBusy() {
        return this.isBusy;
    }

    /* renamed from: component2, reason: from getter */
    public final StockDetailUIModel getInstrument() {
        return this.instrument;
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

    /* renamed from: component6, reason: from getter */
    public final PortfolioDefinition getPortfolioDefinition() {
        return this.portfolioDefinition;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCanTradeFxInstruments() {
        return this.canTradeFxInstruments;
    }

    public final TradingInstrumentBaseConfig copy(boolean isBusy, StockDetailUIModel instrument, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus marketStatus, TradingRecurringOrderEntity activeRecurringOrder, PortfolioDefinition portfolioDefinition, Double fxRate, boolean canTradeFxInstruments) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        return new TradingInstrumentBaseConfig(isBusy, instrument, detailedInstrumentEntity, marketStatus, activeRecurringOrder, portfolioDefinition, fxRate, canTradeFxInstruments);
    }

    public boolean equals(Object r5) {
        if (this == r5) {
            return true;
        }
        if (!(r5 instanceof TradingInstrumentBaseConfig)) {
            return false;
        }
        TradingInstrumentBaseConfig tradingInstrumentBaseConfig = (TradingInstrumentBaseConfig) r5;
        return this.isBusy == tradingInstrumentBaseConfig.isBusy && Intrinsics.areEqual(this.instrument, tradingInstrumentBaseConfig.instrument) && Intrinsics.areEqual(this.detailedInstrumentEntity, tradingInstrumentBaseConfig.detailedInstrumentEntity) && Intrinsics.areEqual(this.marketStatus, tradingInstrumentBaseConfig.marketStatus) && Intrinsics.areEqual(this.activeRecurringOrder, tradingInstrumentBaseConfig.activeRecurringOrder) && Intrinsics.areEqual(this.portfolioDefinition, tradingInstrumentBaseConfig.portfolioDefinition) && Intrinsics.areEqual((Object) this.fxRate, (Object) tradingInstrumentBaseConfig.fxRate) && this.canTradeFxInstruments == tradingInstrumentBaseConfig.canTradeFxInstruments;
    }

    public int hashCode() {
        int hashCode = ((Boolean.hashCode(this.isBusy) * 31) + this.instrument.hashCode()) * 31;
        DetailedInstrumentEntity detailedInstrumentEntity = this.detailedInstrumentEntity;
        int hashCode2 = (hashCode + (detailedInstrumentEntity == null ? 0 : detailedInstrumentEntity.hashCode())) * 31;
        UIMarketStatus uIMarketStatus = this.marketStatus;
        int hashCode3 = (hashCode2 + (uIMarketStatus == null ? 0 : uIMarketStatus.hashCode())) * 31;
        TradingRecurringOrderEntity tradingRecurringOrderEntity = this.activeRecurringOrder;
        int hashCode4 = (hashCode3 + (tradingRecurringOrderEntity == null ? 0 : tradingRecurringOrderEntity.hashCode())) * 31;
        PortfolioDefinition portfolioDefinition = this.portfolioDefinition;
        int hashCode5 = (hashCode4 + (portfolioDefinition == null ? 0 : portfolioDefinition.hashCode())) * 31;
        Double d = this.fxRate;
        return ((hashCode5 + (d != null ? d.hashCode() : 0)) * 31) + Boolean.hashCode(this.canTradeFxInstruments);
    }

    public String toString() {
        return "TradingInstrumentBaseConfig(isBusy=" + this.isBusy + ", instrument=" + this.instrument + ", detailedInstrumentEntity=" + this.detailedInstrumentEntity + ", marketStatus=" + this.marketStatus + ", activeRecurringOrder=" + this.activeRecurringOrder + ", portfolioDefinition=" + this.portfolioDefinition + ", fxRate=" + this.fxRate + ", canTradeFxInstruments=" + this.canTradeFxInstruments + ")";
    }

    public TradingInstrumentBaseConfig(boolean z, StockDetailUIModel instrument, DetailedInstrumentEntity detailedInstrumentEntity, UIMarketStatus uIMarketStatus, TradingRecurringOrderEntity tradingRecurringOrderEntity, PortfolioDefinition portfolioDefinition, Double d, boolean z2) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        this.isBusy = z;
        this.instrument = instrument;
        this.detailedInstrumentEntity = detailedInstrumentEntity;
        this.marketStatus = uIMarketStatus;
        this.activeRecurringOrder = tradingRecurringOrderEntity;
        this.portfolioDefinition = portfolioDefinition;
        this.fxRate = d;
        this.canTradeFxInstruments = z2;
    }

    public final boolean isBusy() {
        return this.isBusy;
    }

    public final StockDetailUIModel getInstrument() {
        return this.instrument;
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

    public final PortfolioDefinition getPortfolioDefinition() {
        return this.portfolioDefinition;
    }

    public final Double getFxRate() {
        return this.fxRate;
    }

    public final boolean getCanTradeFxInstruments() {
        return this.canTradeFxInstruments;
    }

    public final String getFxRateFormatted() {
        PortfolioDefinition.Account account;
        Double d = this.fxRate;
        String str = null;
        if (d == null) {
            return null;
        }
        double doubleValue = d.doubleValue();
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        DetailedInstrumentEntity detailedInstrumentEntity = this.detailedInstrumentEntity;
        String currency = detailedInstrumentEntity != null ? detailedInstrumentEntity.getCurrency() : null;
        PortfolioDefinition portfolioDefinition = this.portfolioDefinition;
        if (portfolioDefinition != null && (account = portfolioDefinition.getAccount()) != null) {
            str = account.getCurrency();
        }
        return mfStringUtils.formatFxRate(currency, str, Double.valueOf(doubleValue));
    }
}
