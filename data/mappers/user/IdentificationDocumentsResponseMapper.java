package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.IdentificationDocument;
import com.moneyfarm.data.publicApi.user.IdentificationDocumentsResponse;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentificationDocumentsResponseMapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0016\u0010\r\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/user/IdentificationDocumentsResponseMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocumentsResponse;", "", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "statusMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentStatusMapper;", "documentTypeMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/user/IdentificationDocumentStatusMapper;Lcom/moneyfarm/data/mappers/user/IdentificationDocumentTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class IdentificationDocumentsResponseMapper implements Mapper<IdentificationDocumentsResponse, List<? extends IdentificationDocumentEntity>> {
    private final IdentificationDocumentTypeMapper documentTypeMapper;
    private final IdentificationDocumentStatusMapper statusMapper;

    public IdentificationDocumentsResponseMapper(IdentificationDocumentStatusMapper statusMapper, IdentificationDocumentTypeMapper documentTypeMapper) {
        Intrinsics.checkNotNullParameter(statusMapper, "statusMapper");
        Intrinsics.checkNotNullParameter(documentTypeMapper, "documentTypeMapper");
        this.statusMapper = statusMapper;
        this.documentTypeMapper = documentTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public /* bridge */ /* synthetic */ IdentificationDocumentsResponse mapTo(List<? extends IdentificationDocumentEntity> list) {
        return mapTo2((List<IdentificationDocumentEntity>) list);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public List<IdentificationDocumentEntity> mapFrom(IdentificationDocumentsResponse from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<IdentificationDocument> items = from.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (IdentificationDocument identificationDocument : items) {
            String id = identificationDocument.getId();
            IdentificationDocumentEntity.Status mapFrom = this.statusMapper.mapFrom(identificationDocument.getStatus());
            IdentificationDocumentEntity.Type mapFrom2 = this.documentTypeMapper.mapFrom(identificationDocument.getDocumentType());
            IdentificationDocument.Details details = identificationDocument.getDetails();
            arrayList.add(new IdentificationDocumentEntity(id, mapFrom, mapFrom2, details != null ? new IdentificationDocumentEntity.Details(details.getPlaceOfIssue(), details.getNumber(), details.getIssueDate(), details.getExpirationDate()) : null));
        }
        return arrayList;
    }

    /* renamed from: mapTo, reason: avoid collision after fix types in other method */
    public IdentificationDocumentsResponse mapTo2(List<IdentificationDocumentEntity> to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("This mapper direction is unsupported");
    }
}
