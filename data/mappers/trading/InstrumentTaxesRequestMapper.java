package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxesRequest;
import com.moneyfarm.domain.entities.trading.InstrumentTaxesRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTaxesRequestMapper.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentTaxesRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxesRequestEntity;", "tradingTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;", "tradingSideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;)V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTaxesRequestMapper implements Mapper<InstrumentTaxesRequest, InstrumentTaxesRequestEntity> {
    private final TradingAmountMapper tradingAmountMapper;
    private final TradingSideMapper tradingSideMapper;
    private final TradingTypeMapper tradingTypeMapper;

    public InstrumentTaxesRequestMapper(TradingTypeMapper tradingTypeMapper, TradingSideMapper tradingSideMapper, TradingAmountMapper tradingAmountMapper) {
        Intrinsics.checkNotNullParameter(tradingTypeMapper, "tradingTypeMapper");
        Intrinsics.checkNotNullParameter(tradingSideMapper, "tradingSideMapper");
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        this.tradingTypeMapper = tradingTypeMapper;
        this.tradingSideMapper = tradingSideMapper;
        this.tradingAmountMapper = tradingAmountMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(InstrumentTaxesRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new IllegalArgumentException("This mapping is not supported");
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTaxesRequest mapTo(InstrumentTaxesRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new InstrumentTaxesRequest(to.getPortfolioId(), to.getInstrumentId(), this.tradingTypeMapper.mapTo(to.getOrderType()), this.tradingSideMapper.mapTo(to.getOrderSide()), this.tradingAmountMapper.mapTo(to.getAmount()), to.getLimitPrice());
    }
}
