package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTax;
import com.moneyfarm.domain.entities.trading.InstrumentTaxEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTaxMapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentTaxMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTax;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTaxEntity;", "instrumentTaxTypeMapper", "Lcom/moneyfarm/data/mappers/trading/InstrumentTaxTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/InstrumentTaxTypeMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTaxMapper implements Mapper<InstrumentTax, InstrumentTaxEntity> {
    private final InstrumentTaxTypeMapper instrumentTaxTypeMapper;

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentTaxMapper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public InstrumentTaxMapper(InstrumentTaxTypeMapper instrumentTaxTypeMapper) {
        Intrinsics.checkNotNullParameter(instrumentTaxTypeMapper, "instrumentTaxTypeMapper");
        this.instrumentTaxTypeMapper = instrumentTaxTypeMapper;
    }

    public /* synthetic */ InstrumentTaxMapper(InstrumentTaxTypeMapper instrumentTaxTypeMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new InstrumentTaxTypeMapper() : instrumentTaxTypeMapper);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTaxEntity mapFrom(InstrumentTax from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new InstrumentTaxEntity(this.instrumentTaxTypeMapper.mapFrom(from.getType()), from.getAmount());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(InstrumentTaxEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedOperationException("Mapping to API model is not currently supported.");
    }
}
