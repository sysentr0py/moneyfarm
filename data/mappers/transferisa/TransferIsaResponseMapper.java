package com.moneyfarm.data.mappers.transferisa;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaDestination;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaSource;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/transferisa/TransferIsaResponseMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferIsaResponseMapper implements Mapper<TransferIsaResponse, TransferIsaResponseEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public TransferIsaResponseEntity mapFrom(TransferIsaResponse from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        TransferIsaResponse.Status status = from.getStatus();
        TransferIsaResponseEntity.Status map = status != null ? TransferIsaMapperKt.map(status) : null;
        TransferIsaSourceEntity map2 = TransferIsaMapperKt.map(from.getSource());
        TransferIsaDestination destination = from.getDestination();
        String portfolioId = destination != null ? destination.getPortfolioId() : null;
        TransferIsaTransferDetailsEntity map3 = TransferIsaMapperKt.map(from.getTransferDetails());
        TransferIsaResponse.TransferForm transferForm = from.getTransferForm();
        return new TransferIsaResponseEntity(id, map, map2, portfolioId, map3, transferForm != null ? transferForm.getDocumentKey() : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public TransferIsaResponse mapTo(TransferIsaResponseEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        String id = to.getId();
        TransferIsaResponseEntity.Status status = to.getStatus();
        TransferIsaResponse.Status map = status != null ? TransferIsaMapperKt.map(status) : null;
        TransferIsaSource map2 = TransferIsaMapperKt.map(to.getSource());
        String portfolioId = to.getPortfolioId();
        TransferIsaDestination transferIsaDestination = portfolioId != null ? new TransferIsaDestination(portfolioId) : null;
        TransferIsaTransferDetails map3 = TransferIsaMapperKt.map(to.getTransferDetails());
        String documentKey = to.getDocumentKey();
        return new TransferIsaResponse(id, map, map2, transferIsaDestination, map3, documentKey != null ? new TransferIsaResponse.TransferForm(documentKey) : null);
    }
}
