package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.publicApi.trading.TradingOrderInstrument;
import com.moneyfarm.domain.entities.trading.TradingOrderInstrumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderInstrumentMapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/TradingOrderInstrumentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentEntity;", "priceMapper", "Lcom/moneyfarm/data/mappers/trading/TradingOrderInstrumentPriceMapper;", "assetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/TradingOrderInstrumentPriceMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingOrderInstrumentMapper implements Mapper<TradingOrderInstrument, TradingOrderInstrumentEntity> {
    private final InstrumentAssetTypeMapper assetTypeMapper;
    private final TradingOrderInstrumentPriceMapper priceMapper;

    public TradingOrderInstrumentMapper(TradingOrderInstrumentPriceMapper priceMapper, InstrumentAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(priceMapper, "priceMapper");
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        this.priceMapper = priceMapper;
        this.assetTypeMapper = assetTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TradingOrderInstrumentEntity mapFrom(TradingOrderInstrument from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new TradingOrderInstrumentEntity(from.getId(), from.getName(), from.getIsin(), from.getCurrency(), from.getAssetClassId(), this.assetTypeMapper.mapFrom(from.getAssetType()), this.priceMapper.mapFrom(from.getPrice()), from.getLogo());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(TradingOrderInstrumentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
