package com.moneyfarm.data.mappers.transferisa;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaDestination;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaRequest;
import com.moneyfarm.domain.entities.transferisa.TransferIsaRequestEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/transferisa/TransferIsaRequestMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferIsaRequestMapper implements Mapper<TransferIsaRequest, TransferIsaRequestEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TransferIsaRequestEntity mapFrom(TransferIsaRequest from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new TransferIsaRequestEntity(TransferIsaMapperKt.map(from.getSource()), from.getDestination().getPortfolioId(), TransferIsaMapperKt.map(from.getTransferDetails()));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TransferIsaRequest mapTo(TransferIsaRequestEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new TransferIsaRequest(TransferIsaMapperKt.map(to.getSource()), new TransferIsaDestination(to.getPortfolioId()), TransferIsaMapperKt.map(to.getTransferDetails()));
    }
}
