package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRulesRequestMapper.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesRequestEntity;", "tradingSideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "tradingTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;", "tradingAmountTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;)V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTradingRulesRequestMapper implements Mapper<InstrumentTradingRulesRequest, InstrumentTradingRulesRequestEntity> {
    private final TradingAmountTypeMapper tradingAmountTypeMapper;
    private final TradingSideMapper tradingSideMapper;
    private final TradingTypeMapper tradingTypeMapper;

    public InstrumentTradingRulesRequestMapper(TradingSideMapper tradingSideMapper, TradingTypeMapper tradingTypeMapper, TradingAmountTypeMapper tradingAmountTypeMapper) {
        Intrinsics.checkNotNullParameter(tradingSideMapper, "tradingSideMapper");
        Intrinsics.checkNotNullParameter(tradingTypeMapper, "tradingTypeMapper");
        Intrinsics.checkNotNullParameter(tradingAmountTypeMapper, "tradingAmountTypeMapper");
        this.tradingSideMapper = tradingSideMapper;
        this.tradingTypeMapper = tradingTypeMapper;
        this.tradingAmountTypeMapper = tradingAmountTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(InstrumentTradingRulesRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new IllegalArgumentException("This mapping is not supported");
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTradingRulesRequest mapTo(InstrumentTradingRulesRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new InstrumentTradingRulesRequest(to.getPortfolioId(), to.getInstrumentId(), this.tradingTypeMapper.mapTo(to.getOrderType()), this.tradingAmountTypeMapper.mapTo(to.getAmountType()), this.tradingSideMapper.mapTo(to.getSide()), to.getLimitPrice(), to.getOrderCadence().getKey());
    }
}
