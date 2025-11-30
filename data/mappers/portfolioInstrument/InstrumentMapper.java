package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.instruments.Instrument;
import com.moneyfarm.data.publicApi.instruments.InstrumentPrice;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentComponentWeightEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "instrumentAssetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentMapper implements Mapper<Instrument, InstrumentEntity> {
    private final InstrumentAssetTypeMapper instrumentAssetTypeMapper;

    public InstrumentMapper(InstrumentAssetTypeMapper instrumentAssetTypeMapper) {
        Intrinsics.checkNotNullParameter(instrumentAssetTypeMapper, "instrumentAssetTypeMapper");
        this.instrumentAssetTypeMapper = instrumentAssetTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentEntity mapFrom(Instrument from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String isin = from.getIsin();
        String name = from.getName();
        String id = from.getId();
        String assetClassName = from.getAssetClassName();
        InstrumentPrice price = from.getPrice();
        InstrumentEntity.InstrumentPrice instrumentPrice = price != null ? new InstrumentEntity.InstrumentPrice(price.getCurrent(), price.getEndOfDay(), price.getPreviousEndOfDay(), price.getOpening(), price.getUpdatedAt()) : null;
        String logo = from.getLogo();
        AssetTypeEntity mapFrom = this.instrumentAssetTypeMapper.mapFrom(from.getAssetType());
        List<Instrument.InstrumentSector> sectors = from.getSectors();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sectors, 10));
        Iterator<T> it = sectors.iterator();
        while (it.hasNext()) {
            arrayList.add(new InstrumentComponentWeightEntity(((Instrument.InstrumentSector) it.next()).getCode(), r11.getWeight()));
        }
        return new InstrumentEntity(mapFrom, isin, name, logo, id, from.getCurrency(), assetClassName, instrumentPrice, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Instrument mapTo(InstrumentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("This mapper is unsupported");
    }
}
