package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.trading.TradingCost;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrder;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingCostEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.mapper.Mapper;
import defpackage.read;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TradingRecurringOrderMapper.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrderMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "sideMapper", "Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;", "statusMapper", "Lcom/moneyfarm/data/mappers/trading/RecurringOrderStatusMapper;", "tradingAmountMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "tradingOrderInstrumentMapper", "Lcom/moneyfarm/data/mappers/trading/TradingOrderInstrumentMapper;", "marketFeeTypeMapper", "Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingSideMapper;Lcom/moneyfarm/data/mappers/trading/RecurringOrderStatusMapper;Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;Lcom/moneyfarm/data/mappers/trading/TradingOrderInstrumentMapper;Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingRecurringOrderMapper implements Mapper<TradingRecurringOrder, TradingRecurringOrderEntity> {
    private final MarketFeeTypeMapper marketFeeTypeMapper;
    private final TradingSideMapper sideMapper;
    private final RecurringOrderStatusMapper statusMapper;
    private final TradingAmountMapper tradingAmountMapper;
    private final TradingOrderInstrumentMapper tradingOrderInstrumentMapper;

    public TradingRecurringOrderMapper(TradingSideMapper sideMapper, RecurringOrderStatusMapper statusMapper, TradingAmountMapper tradingAmountMapper, TradingOrderInstrumentMapper tradingOrderInstrumentMapper, MarketFeeTypeMapper marketFeeTypeMapper) {
        Intrinsics.checkNotNullParameter(sideMapper, "sideMapper");
        Intrinsics.checkNotNullParameter(statusMapper, "statusMapper");
        Intrinsics.checkNotNullParameter(tradingAmountMapper, "tradingAmountMapper");
        Intrinsics.checkNotNullParameter(tradingOrderInstrumentMapper, "tradingOrderInstrumentMapper");
        Intrinsics.checkNotNullParameter(marketFeeTypeMapper, "marketFeeTypeMapper");
        this.sideMapper = sideMapper;
        this.statusMapper = statusMapper;
        this.tradingAmountMapper = tradingAmountMapper;
        this.tradingOrderInstrumentMapper = tradingOrderInstrumentMapper;
        this.marketFeeTypeMapper = marketFeeTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingRecurringOrderEntity mapFrom(TradingRecurringOrder from) {
        TradingTimeInForce tradingTimeInForce;
        TradingRecurringOrderMapper tradingRecurringOrderMapper = this;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String portfolioId = from.getPortfolioId();
        TradingOrderInstrumentEntity mapFrom = tradingRecurringOrderMapper.tradingOrderInstrumentMapper.mapFrom(from.getInstrument());
        TradingAmountEntity mapFrom2 = tradingRecurringOrderMapper.tradingAmountMapper.mapFrom(from.getAmount());
        TradingSideEntity mapFrom3 = tradingRecurringOrderMapper.sideMapper.mapFrom(from.getSide());
        RecurringOrderStatusEntity mapFrom4 = tradingRecurringOrderMapper.statusMapper.mapFrom(from.getStatus());
        String timeInForce = from.getTimeInForce();
        TradingTimeInForce[] values = TradingTimeInForce.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                tradingTimeInForce = null;
                break;
            }
            tradingTimeInForce = values[i];
            TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
            if (timeInForce != null && StringsKt.equals(timeInForce, tradingTimeInForce2.getKey(), true)) {
                break;
            }
            i++;
        }
        TradingTimeInForce tradingTimeInForce3 = tradingTimeInForce;
        if (tradingTimeInForce3 != null) {
            TradingTimeInForce tradingTimeInForce4 = tradingTimeInForce3;
            String createdAt = from.getCreatedAt();
            String updatedAt = from.getUpdatedAt();
            List<TradingCost> estimatedCosts = from.getEstimatedCosts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(estimatedCosts, 10));
            for (Iterator it = estimatedCosts.iterator(); it.hasNext(); it = it) {
                TradingCost tradingCost = (TradingCost) it.next();
                arrayList.add(new TradingCostEntity(tradingRecurringOrderMapper.marketFeeTypeMapper.mapFrom(tradingCost.getType()), tradingCost.getAmount()));
                tradingRecurringOrderMapper = this;
            }
            ArrayList arrayList2 = arrayList;
            int dayOfMonth = from.getDayOfMonth();
            String nextExecutionDate = from.getNextExecutionDate();
            return new TradingRecurringOrderEntity(id, portfolioId, mapFrom, mapFrom2, mapFrom3, mapFrom4, tradingTimeInForce4, createdAt, updatedAt, arrayList2, dayOfMonth, nextExecutionDate != null ? read.parseDate(nextExecutionDate) : null);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(TradingRecurringOrderEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
