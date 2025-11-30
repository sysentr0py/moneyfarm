package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderRequest;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRecurringOrderRequestMapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderRequestEntity;", "sideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;)V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingRecurringOrderRequestMapper implements Mapper<TradingRecurringOrderRequest, TradingRecurringOrderRequestEntity> {
    private final TradingSideMapper sideMapper;
    private final TradingAmountMapper tradingAmountMapper;

    public TradingRecurringOrderRequestMapper(TradingSideMapper sideMapper, TradingAmountMapper tradingAmountMapper) {
        Intrinsics.checkNotNullParameter(sideMapper, "sideMapper");
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        this.sideMapper = sideMapper;
        this.tradingAmountMapper = tradingAmountMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(TradingRecurringOrderRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new UnsupportedMapperSideException();
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingRecurringOrderRequest mapTo(TradingRecurringOrderRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new TradingRecurringOrderRequest(to.getPortfolioId(), to.getInstrumentId(), this.tradingAmountMapper.mapTo(to.getAmount()), this.sideMapper.mapTo(to.getSide()), to.getTimeInForce().getKey(), to.getDayOfMonth());
    }
}
