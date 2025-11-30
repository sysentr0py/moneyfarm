package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.Documents;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentsMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/user/DocumentsMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "documentTypeMapper", "Lcom/moneyfarm/data/mappers/user/DocumentTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/user/DocumentTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DocumentsMapper implements Mapper<Documents.Document, DocumentEntity> {
    private final DocumentTypeMapper documentTypeMapper;

    public DocumentsMapper(DocumentTypeMapper documentTypeMapper) {
        Intrinsics.checkNotNullParameter(documentTypeMapper, "documentTypeMapper");
        this.documentTypeMapper = documentTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public DocumentEntity mapFrom(Documents.Document from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new DocumentEntity(from.getUuid(), from.getFilename(), this.documentTypeMapper.mapFrom(from.getDocumentType()), from.getCreationDate());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Documents.Document mapTo(DocumentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("This mapper direction is unsupported");
    }
}
