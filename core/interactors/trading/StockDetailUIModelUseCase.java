package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StockDetailUIModelUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086\u0002¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/StockDetailUIModelUseCase;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "instrument", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "holding", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StockDetailUIModelUseCase {
    public static final int $stable = 0;

    public static /* synthetic */ StockDetailUIModel invoke$default(StockDetailUIModelUseCase stockDetailUIModelUseCase, PortfolioDefinition portfolioDefinition, DetailedInstrumentEntity detailedInstrumentEntity, PortfolioDefinition.Holding holding, int i, Object obj) {
        if ((i & 4) != 0) {
            holding = null;
        }
        return stockDetailUIModelUseCase.invoke(portfolioDefinition, detailedInstrumentEntity, holding);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final StockDetailUIModel invoke(PortfolioDefinition portfolio, DetailedInstrumentEntity instrument, PortfolioDefinition.Holding holding) {
        Double valueOf;
        Double valueOf2;
        double d;
        double d2;
        double doubleValue;
        String currency;
        Number number;
        Double accruedInterest;
        Number tradableQuantity;
        Number profitOrLossGross;
        Number marketValue;
        Number volumeWeightedAveragePriceGross;
        Number volumeWeightedAveragePriceNet;
        Number performanceGross;
        Number performanceNet;
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        String name = portfolio instanceof XoPortfolioEntity ? instrument.getName() : instrument.getDisplayName();
        String id = instrument.getId();
        String logo = instrument.getLogo();
        int logoPlaceholderRes = InstrumentUtilsKt.getLogoPlaceholderRes(instrument);
        String isin = instrument.getIsin();
        if (holding == null || (valueOf = holding.getQuantity()) == null) {
            valueOf = Double.valueOf(0.0d);
        }
        if (holding == null || (valueOf2 = holding.getTradableQuantity()) == null) {
            valueOf2 = Double.valueOf(0.0d);
        }
        int fractionalQuantityPrecision = instrument.getFractionalQuantityPrecision();
        DetailedInstrumentEntity.InstrumentPrice price = instrument.getPrice();
        double current = price != null ? price.getCurrent() : 0.0d;
        double doubleValue2 = (holding == null || (performanceNet = holding.getPerformanceNet()) == null) ? 0.0d : performanceNet.doubleValue();
        double doubleValue3 = (holding == null || (performanceGross = holding.getPerformanceGross()) == null) ? 0.0d : performanceGross.doubleValue();
        double doubleValue4 = (holding == null || (volumeWeightedAveragePriceNet = holding.getVolumeWeightedAveragePriceNet()) == null) ? 0.0d : volumeWeightedAveragePriceNet.doubleValue();
        double doubleValue5 = (holding == null || (volumeWeightedAveragePriceGross = holding.getVolumeWeightedAveragePriceGross()) == null) ? 0.0d : volumeWeightedAveragePriceGross.doubleValue();
        double doubleValue6 = (holding == null || (marketValue = holding.getMarketValue()) == null) ? 0.0d : marketValue.doubleValue();
        if (holding == null || (profitOrLossGross = holding.getProfitOrLossGross()) == null) {
            d = 0.0d;
            d2 = 0.0d;
        } else {
            d2 = profitOrLossGross.doubleValue();
            d = 0.0d;
        }
        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
        DetailedInstrumentEntity.InstrumentPrice price2 = instrument.getPrice();
        Date dateWithServerTimeStamp = mfTimeUtil.getDateWithServerTimeStamp(price2 != null ? price2.getUpdatedAt() : null);
        boolean z = holding != null;
        AssetTypeEntity assetType = instrument.getAssetType();
        if (((holding == null || (tradableQuantity = holding.getTradableQuantity()) == null) ? d : tradableQuantity.doubleValue()) > d) {
            doubleValue = instrument.getMinimumAdditionalAmount().doubleValue();
        } else {
            doubleValue = instrument.getMinimumInitialAmount().doubleValue();
        }
        List<InstrumentTickSize> tickSize = instrument.getTickSize();
        if (tickSize == null) {
            tickSize = CollectionsKt.emptyList();
        }
        List<InstrumentTickSize> list = tickSize;
        if (holding == null || (currency = holding.getCurrency()) == null) {
            currency = instrument.getCurrency();
        }
        String str = currency;
        Number number2 = valueOf;
        Double d3 = (Double) instrument.getDetails().asBondDetail(new Function1() { // from class: com.moneyfarm.core.interactors.trading.StockDetailUIModelUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Double invoke$lambda$0;
                invoke$lambda$0 = StockDetailUIModelUseCase.invoke$lambda$0((DetailedInstrumentEntity.Detail.Bond) obj);
                return invoke$lambda$0;
            }
        });
        if (d3 != null) {
            accruedInterest = d3;
        } else {
            if (holding == null) {
                number = null;
                return new StockDetailUIModel(id, null, logo, logoPlaceholderRes, isin, name, number2, valueOf2, fractionalQuantityPrecision, current, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, dateWithServerTimeStamp, z, assetType, doubleValue, list, str, number, holding == null ? holding.getAverageFxRate() : null, d2);
            }
            accruedInterest = holding.getAccruedInterest();
        }
        number = accruedInterest;
        return new StockDetailUIModel(id, null, logo, logoPlaceholderRes, isin, name, number2, valueOf2, fractionalQuantityPrecision, current, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, dateWithServerTimeStamp, z, assetType, doubleValue, list, str, number, holding == null ? holding.getAverageFxRate() : null, d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double invoke$lambda$0(DetailedInstrumentEntity.Detail.Bond it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DetailedInstrumentEntity.Detail.Bond.AccruedInterest accruedInterest = it.getAccruedInterest();
        if (accruedInterest != null) {
            return Double.valueOf(accruedInterest.getAmount());
        }
        return null;
    }
}
