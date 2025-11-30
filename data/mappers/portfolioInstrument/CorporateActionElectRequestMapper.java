package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.instruments.CorporateActionElectRequest;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectRequestMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;", "<init>", "()V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionElectRequestMapper implements Mapper<CorporateActionElectRequest, CorporateActionElectRequestEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(CorporateActionElectRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new UnsupportedMapperSideException();
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionElectRequest mapTo(CorporateActionElectRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new CorporateActionElectRequest(to.getPortfolioId(), to.getOptionId(), to.getQuantity());
    }
}
