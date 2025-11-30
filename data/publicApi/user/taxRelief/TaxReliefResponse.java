package com.moneyfarm.data.publicApi.user.taxRelief;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: TaxReliefResponse.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\fHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013¨\u00064"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "", "id", "", "status", "taxResidence", "expirationDate", "documentType", "documentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "getTaxResidence$annotations", "getTaxResidence", "getExpirationDate$annotations", "getExpirationDate", "getDocumentType$annotations", "getDocumentType", "getDocumentId$annotations", "getDocumentId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TaxReliefResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("documentId")
    private final String documentId;

    @SerializedName("documentType")
    private final String documentType;

    @SerializedName("expirationDate")
    private final String expirationDate;

    @SerializedName("id")
    private final String id;

    @SerializedName("status")
    private final String status;

    @SerializedName("taxResidence")
    private final String taxResidence;

    public static /* synthetic */ TaxReliefResponse copy$default(TaxReliefResponse taxReliefResponse, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taxReliefResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = taxReliefResponse.status;
        }
        if ((i & 4) != 0) {
            str3 = taxReliefResponse.taxResidence;
        }
        if ((i & 8) != 0) {
            str4 = taxReliefResponse.expirationDate;
        }
        if ((i & 16) != 0) {
            str5 = taxReliefResponse.documentType;
        }
        if ((i & 32) != 0) {
            str6 = taxReliefResponse.documentId;
        }
        String str7 = str5;
        String str8 = str6;
        return taxReliefResponse.copy(str, str2, str3, str4, str7, str8);
    }

    @SerialName("documentId")
    public static /* synthetic */ void getDocumentId$annotations() {
    }

    @SerialName("documentType")
    public static /* synthetic */ void getDocumentType$annotations() {
    }

    @SerialName("expirationDate")
    public static /* synthetic */ void getExpirationDate$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("taxResidence")
    public static /* synthetic */ void getTaxResidence$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTaxResidence() {
        return this.taxResidence;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDocumentType() {
        return this.documentType;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    public final TaxReliefResponse copy(String id, String status, String taxResidence, String expirationDate, String documentType, String documentId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        return new TaxReliefResponse(id, status, taxResidence, expirationDate, documentType, documentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaxReliefResponse)) {
            return false;
        }
        TaxReliefResponse taxReliefResponse = (TaxReliefResponse) other;
        return Intrinsics.areEqual(this.id, taxReliefResponse.id) && Intrinsics.areEqual(this.status, taxReliefResponse.status) && Intrinsics.areEqual(this.taxResidence, taxReliefResponse.taxResidence) && Intrinsics.areEqual(this.expirationDate, taxReliefResponse.expirationDate) && Intrinsics.areEqual(this.documentType, taxReliefResponse.documentType) && Intrinsics.areEqual(this.documentId, taxReliefResponse.documentId);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.taxResidence.hashCode()) * 31) + this.expirationDate.hashCode()) * 31) + this.documentType.hashCode()) * 31) + this.documentId.hashCode();
    }

    public String toString() {
        return "TaxReliefResponse(id=" + this.id + ", status=" + this.status + ", taxResidence=" + this.taxResidence + ", expirationDate=" + this.expirationDate + ", documentType=" + this.documentType + ", documentId=" + this.documentId + ")";
    }

    /* compiled from: TaxReliefResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TaxReliefResponse> serializer() {
            return TaxReliefResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TaxReliefResponse(int i, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, TaxReliefResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = str2;
        this.taxResidence = str3;
        this.expirationDate = str4;
        this.documentType = str5;
        this.documentId = str6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TaxReliefResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.status);
        output.encodeStringElement(serialDesc, 2, self.taxResidence);
        output.encodeStringElement(serialDesc, 3, self.expirationDate);
        output.encodeStringElement(serialDesc, 4, self.documentType);
        output.encodeStringElement(serialDesc, 5, self.documentId);
    }

    public TaxReliefResponse(String id, String status, String taxResidence, String expirationDate, String documentType, String documentId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        this.id = id;
        this.status = status;
        this.taxResidence = taxResidence;
        this.expirationDate = expirationDate;
        this.documentType = documentType;
        this.documentId = documentId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTaxResidence() {
        return this.taxResidence;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    public final String getDocumentId() {
        return this.documentId;
    }
}
