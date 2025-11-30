package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.TradingAmount;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingAmountMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingAmountMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingAmount;", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "tradingAmountTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingAmountTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingAmountMapper implements Mapper<TradingAmount, TradingAmountEntity> {
    private final TradingAmountTypeMapper tradingAmountTypeMapper;

    public TradingAmountMapper(TradingAmountTypeMapper tradingAmountTypeMapper) {
        Intrinsics.checkNotNullParameter(tradingAmountTypeMapper, "tradingAmountTypeMapper");
        this.tradingAmountTypeMapper = tradingAmountTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingAmountEntity mapFrom(TradingAmount from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new TradingAmountEntity(this.tradingAmountTypeMapper.mapFrom(from.getType()), from.getValue());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingAmount mapTo(TradingAmountEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new TradingAmount(this.tradingAmountTypeMapper.mapTo(to.getType()), to.getValue());
    }
}
