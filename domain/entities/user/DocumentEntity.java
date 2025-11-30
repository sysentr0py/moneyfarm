package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentEntity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "Ljava/io/Serializable;", "id", "", "filename", "documentType", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "creationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/DocumentEntityType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getFilename", "getDocumentType", "()Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "getCreationDate", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DocumentEntity implements Serializable {
    private final String creationDate;
    private final DocumentEntityType documentType;
    private final String filename;
    private final String id;

    public DocumentEntity(String id, String filename, DocumentEntityType documentType, String creationDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(creationDate, "creationDate");
        this.id = id;
        this.filename = filename;
        this.documentType = documentType;
        this.creationDate = creationDate;
    }

    public final String getCreationDate() {
        return this.creationDate;
    }

    public final DocumentEntityType getDocumentType() {
        return this.documentType;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final String getId() {
        return this.id;
    }
}
