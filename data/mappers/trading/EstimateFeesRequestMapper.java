package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.EstimateFeesRequest;
import com.moneyfarm.domain.entities.trading.EstimateFeesRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderCadenceEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: EstimateFeesRequestMapper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/EstimateFeesRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "Lcom/moneyfarm/domain/entities/trading/EstimateFeesRequestEntity;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "tradingSideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "tradingTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class EstimateFeesRequestMapper implements Mapper<EstimateFeesRequest, EstimateFeesRequestEntity> {
    private final TradingAmountMapper tradingAmountMapper;
    private final TradingSideMapper tradingSideMapper;
    private final TradingTypeMapper tradingTypeMapper;

    public EstimateFeesRequestMapper(TradingAmountMapper tradingAmountMapper, TradingSideMapper tradingSideMapper, TradingTypeMapper tradingTypeMapper) {
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        Intrinsics.checkNotNullParameter(tradingSideMapper, "tradingSideMapper");
        Intrinsics.checkNotNullParameter(tradingTypeMapper, "tradingTypeMapper");
        this.tradingAmountMapper = tradingAmountMapper;
        this.tradingSideMapper = tradingSideMapper;
        this.tradingTypeMapper = tradingTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public EstimateFeesRequestEntity mapFrom(EstimateFeesRequest from) {
        TradingOrderCadenceEntity tradingOrderCadenceEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        String portfolioId = from.getPortfolioId();
        String instrumentId = from.getInstrumentId();
        Double limitPrice = from.getLimitPrice();
        TradingSideEntity mapFrom = this.tradingSideMapper.mapFrom(from.getSide());
        TradingTypeEntity mapFrom2 = this.tradingTypeMapper.mapFrom(from.getType());
        TradingAmountEntity mapFrom3 = this.tradingAmountMapper.mapFrom(from.getAmount());
        String orderCadence = from.getOrderCadence();
        TradingOrderCadenceEntity[] values = TradingOrderCadenceEntity.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                tradingOrderCadenceEntity = null;
                break;
            }
            tradingOrderCadenceEntity = values[i];
            TradingOrderCadenceEntity tradingOrderCadenceEntity2 = tradingOrderCadenceEntity;
            if (orderCadence != null && StringsKt.equals(orderCadence, tradingOrderCadenceEntity2.getKey(), true)) {
                break;
            }
            i++;
        }
        TradingOrderCadenceEntity tradingOrderCadenceEntity3 = tradingOrderCadenceEntity;
        if (tradingOrderCadenceEntity3 == null) {
            tradingOrderCadenceEntity3 = TradingOrderCadenceEntity.UNDEFINED;
        }
        return new EstimateFeesRequestEntity(portfolioId, instrumentId, limitPrice, mapFrom, mapFrom2, mapFrom3, tradingOrderCadenceEntity3);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public EstimateFeesRequest mapTo(EstimateFeesRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new EstimateFeesRequest(to.getPortfolioId(), to.getInstrumentId(), to.getLimitPrice(), this.tradingSideMapper.mapTo(to.getSide()), this.tradingTypeMapper.mapTo(to.getType()), this.tradingAmountMapper.mapTo(to.getAmount()), to.getOrderCadence().getKey());
    }
}
