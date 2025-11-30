package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequireW8BenSubmissionUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/RequestInstrumentTaxDocumentParams;", "", "documentId", "", "isFxDocument", "", "<init>", "(Ljava/lang/String;Z)V", "getDocumentId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class RequestInstrumentTaxDocumentParams {
    public static final int $stable = 0;
    private final String documentId;
    private final boolean isFxDocument;

    public static /* synthetic */ RequestInstrumentTaxDocumentParams copy$default(RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestInstrumentTaxDocumentParams.documentId;
        }
        if ((i & 2) != 0) {
            z = requestInstrumentTaxDocumentParams.isFxDocument;
        }
        return requestInstrumentTaxDocumentParams.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsFxDocument() {
        return this.isFxDocument;
    }

    public final RequestInstrumentTaxDocumentParams copy(String documentId, boolean isFxDocument) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        return new RequestInstrumentTaxDocumentParams(documentId, isFxDocument);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestInstrumentTaxDocumentParams)) {
            return false;
        }
        RequestInstrumentTaxDocumentParams requestInstrumentTaxDocumentParams = (RequestInstrumentTaxDocumentParams) other;
        return Intrinsics.areEqual(this.documentId, requestInstrumentTaxDocumentParams.documentId) && this.isFxDocument == requestInstrumentTaxDocumentParams.isFxDocument;
    }

    public int hashCode() {
        return (this.documentId.hashCode() * 31) + Boolean.hashCode(this.isFxDocument);
    }

    public String toString() {
        return "RequestInstrumentTaxDocumentParams(documentId=" + this.documentId + ", isFxDocument=" + this.isFxDocument + ")";
    }

    public RequestInstrumentTaxDocumentParams(String documentId, boolean z) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        this.documentId = documentId;
        this.isFxDocument = z;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final boolean isFxDocument() {
        return this.isFxDocument;
    }
}
