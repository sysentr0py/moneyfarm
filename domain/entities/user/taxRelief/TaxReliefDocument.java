package com.moneyfarm.domain.entities.user.taxRelief;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaxReliefDocument.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;", "", "id", "", "status", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "taxResidence", "expirationDate", "", "documentType", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "documentId", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;Ljava/lang/String;Ljava/lang/Long;Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "getTaxResidence", "getExpirationDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDocumentType", "()Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "getDocumentId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;Ljava/lang/String;Ljava/lang/Long;Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TaxReliefDocument {
    private final String documentId;
    private final TaxReliefDocumentType documentType;
    private final Long expirationDate;
    private final String id;
    private final TaxReliefDocumentStatus status;
    private final String taxResidence;

    public static /* synthetic */ TaxReliefDocument copy$default(TaxReliefDocument taxReliefDocument, String str, TaxReliefDocumentStatus taxReliefDocumentStatus, String str2, Long l, TaxReliefDocumentType taxReliefDocumentType, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taxReliefDocument.id;
        }
        if ((i & 2) != 0) {
            taxReliefDocumentStatus = taxReliefDocument.status;
        }
        if ((i & 4) != 0) {
            str2 = taxReliefDocument.taxResidence;
        }
        if ((i & 8) != 0) {
            l = taxReliefDocument.expirationDate;
        }
        if ((i & 16) != 0) {
            taxReliefDocumentType = taxReliefDocument.documentType;
        }
        if ((i & 32) != 0) {
            str3 = taxReliefDocument.documentId;
        }
        TaxReliefDocumentType taxReliefDocumentType2 = taxReliefDocumentType;
        String str4 = str3;
        return taxReliefDocument.copy(str, taxReliefDocumentStatus, str2, l, taxReliefDocumentType2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final TaxReliefDocumentStatus getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTaxResidence() {
        return this.taxResidence;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getExpirationDate() {
        return this.expirationDate;
    }

    /* renamed from: component5, reason: from getter */
    public final TaxReliefDocumentType getDocumentType() {
        return this.documentType;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    public final TaxReliefDocument copy(String id, TaxReliefDocumentStatus status, String taxResidence, Long expirationDate, TaxReliefDocumentType documentType, String documentId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        return new TaxReliefDocument(id, status, taxResidence, expirationDate, documentType, documentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaxReliefDocument)) {
            return false;
        }
        TaxReliefDocument taxReliefDocument = (TaxReliefDocument) other;
        return Intrinsics.areEqual(this.id, taxReliefDocument.id) && this.status == taxReliefDocument.status && Intrinsics.areEqual(this.taxResidence, taxReliefDocument.taxResidence) && Intrinsics.areEqual(this.expirationDate, taxReliefDocument.expirationDate) && this.documentType == taxReliefDocument.documentType && Intrinsics.areEqual(this.documentId, taxReliefDocument.documentId);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.taxResidence.hashCode()) * 31;
        Long l = this.expirationDate;
        return ((((hashCode + (l == null ? 0 : l.hashCode())) * 31) + this.documentType.hashCode()) * 31) + this.documentId.hashCode();
    }

    public String toString() {
        return "TaxReliefDocument(id=" + this.id + ", status=" + this.status + ", taxResidence=" + this.taxResidence + ", expirationDate=" + this.expirationDate + ", documentType=" + this.documentType + ", documentId=" + this.documentId + ")";
    }

    public TaxReliefDocument(String id, TaxReliefDocumentStatus status, String taxResidence, Long l, TaxReliefDocumentType documentType, String documentId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        this.id = id;
        this.status = status;
        this.taxResidence = taxResidence;
        this.expirationDate = l;
        this.documentType = documentType;
        this.documentId = documentId;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final TaxReliefDocumentType getDocumentType() {
        return this.documentType;
    }

    public final Long getExpirationDate() {
        return this.expirationDate;
    }

    public final String getId() {
        return this.id;
    }

    public final TaxReliefDocumentStatus getStatus() {
        return this.status;
    }

    public final String getTaxResidence() {
        return this.taxResidence;
    }
}
