package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrdersSummary;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrdersSummaryEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRecurringOrdersSummaryMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingRecurringOrdersSummaryMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrdersSummary;", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrdersSummaryEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingRecurringOrdersSummaryMapper implements Mapper<TradingRecurringOrdersSummary, TradingRecurringOrdersSummaryEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingRecurringOrdersSummaryEntity mapFrom(TradingRecurringOrdersSummary from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new TradingRecurringOrdersSummaryEntity(from.getEstimatedTotalMonthlyExpense());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(TradingRecurringOrdersSummaryEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
