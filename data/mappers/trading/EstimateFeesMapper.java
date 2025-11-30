package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.AdvisoryFee;
import com.moneyfarm.data.publicApi.trading.CurrencyConversionFeeDetails;
import com.moneyfarm.data.publicApi.trading.EstimateFees;
import com.moneyfarm.data.publicApi.trading.MarketFeeDetail;
import com.moneyfarm.data.publicApi.trading.TradingFee;
import com.moneyfarm.domain.entities.portfolioInstrument.TradingFeesEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.domain.entities.trading.CurrencyConversionFeeEntity;
import com.moneyfarm.domain.entities.trading.EstimateFeesEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimateFeesMapper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\"\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/EstimateFeesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesEntity;", "marketFeeTypeMapper", "Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapCurrencyConversionFee", "Lcom/moneyfarm/domain/entities/trading/CurrencyConversionFeeEntity;", "conversionFee", "Lcom/moneyfarm/data/publicApi/trading/CurrencyConversionFeeDetails;", "mapMarketsFees", "Lcom/moneyfarm/domain/entities/trading/MarketFeesEntity;", "marketFees", "", "Lcom/moneyfarm/data/publicApi/trading/MarketFeeDetail;", "currencyConversionFee", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EstimateFeesMapper implements Mapper<EstimateFees, EstimateFeesEntity> {
    private final MarketFeeTypeMapper marketFeeTypeMapper;

    public EstimateFeesMapper(MarketFeeTypeMapper marketFeeTypeMapper) {
        Intrinsics.checkNotNullParameter(marketFeeTypeMapper, "marketFeeTypeMapper");
        this.marketFeeTypeMapper = marketFeeTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public EstimateFeesEntity mapFrom(EstimateFees from) {
        BigDecimal bigDecimal;
        Intrinsics.checkNotNullParameter(from, "from");
        AdvisoryFee advisoryFee = from.getAdvisoryFee();
        AdvisoryFeesEntity advisoryFeesEntity = advisoryFee != null ? new AdvisoryFeesEntity(advisoryFee.getAmount(), advisoryFee.getFeeRate(), advisoryFee.getVatRate()) : null;
        TradingFee tradingFee = from.getTradingFee();
        if (tradingFee == null || (bigDecimal = tradingFee.getAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal);
        return new EstimateFeesEntity(advisoryFeesEntity, new TradingFeesEntity(bigDecimal), mapCurrencyConversionFee(from.getCurrencyConversionFee()), mapMarketsFees(from.getMarketFees(), from.getCurrencyConversionFee()));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public EstimateFees mapTo(EstimateFeesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalArgumentException("This mapping is not supported");
    }

    private final CurrencyConversionFeeEntity mapCurrencyConversionFee(CurrencyConversionFeeDetails conversionFee) {
        BigDecimal amount;
        if (conversionFee == null || (amount = conversionFee.getAmount()) == null) {
            return null;
        }
        return new CurrencyConversionFeeEntity(amount, conversionFee.getFxRate());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0044, code lost:
    
        if (r7 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final MarketFeesEntity mapMarketsFees(List<MarketFeeDetail> marketFees, CurrencyConversionFeeDetails currencyConversionFee) {
        ArrayList arrayList;
        if (marketFees != null) {
            List<MarketFeeDetail> list = marketFees;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MarketFeeDetail marketFeeDetail : list) {
                arrayList2.add(new MarketFeeEntity(this.marketFeeTypeMapper.mapFrom(marketFeeDetail.getType()), marketFeeDetail.getAmount().doubleValue()));
            }
            arrayList = CollectionsKt.toMutableList((Collection) arrayList2);
        }
        arrayList = new ArrayList();
        if (currencyConversionFee != null && currencyConversionFee.getAmount().compareTo(BigDecimal.ZERO) > 0) {
            arrayList.add(new MarketFeeEntity(MarketFeeTypeEntity.CurrencyConversionFee, currencyConversionFee.getAmount().doubleValue()));
        }
        return new MarketFeesEntity(arrayList);
    }
}
