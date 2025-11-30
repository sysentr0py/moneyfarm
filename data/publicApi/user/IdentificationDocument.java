package com.moneyfarm.data.publicApi.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: IdentificationDocumentsResponse.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 52\u00020\u0001:\u0006012345B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\rHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d¨\u00066"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument;", "", "id", "", "status", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "documentType", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "details", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "getDocumentType$annotations", "getDocumentType", "()Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Details", "Type", "RequestType", "Status", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class IdentificationDocument {

    @SerializedName("details")
    private final Details details;

    @SerializedName("documentType")
    private final Type documentType;

    @SerializedName("id")
    private final String id;

    @SerializedName("status")
    private final Status status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.IdentificationDocument$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = IdentificationDocument._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.IdentificationDocument$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = IdentificationDocument._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.IdentificationDocument.Status", Status.values(), new String[]{"to-validate", "validated", "rejected", "draft"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.IdentificationDocument.Type", Type.values(), new String[]{"id-card", "fiscal-code", "passport", "driving-license", "proof-of-address", "identification-document"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    public static /* synthetic */ IdentificationDocument copy$default(IdentificationDocument identificationDocument, String str, Status status, Type type, Details details, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identificationDocument.id;
        }
        if ((i & 2) != 0) {
            status = identificationDocument.status;
        }
        if ((i & 4) != 0) {
            type = identificationDocument.documentType;
        }
        if ((i & 8) != 0) {
            details = identificationDocument.details;
        }
        return identificationDocument.copy(str, status, type, details);
    }

    @SerialName("details")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("documentType")
    public static /* synthetic */ void getDocumentType$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final Type getDocumentType() {
        return this.documentType;
    }

    /* renamed from: component4, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    public final IdentificationDocument copy(String id, Status status, Type documentType, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        return new IdentificationDocument(id, status, documentType, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentificationDocument)) {
            return false;
        }
        IdentificationDocument identificationDocument = (IdentificationDocument) other;
        return Intrinsics.areEqual(this.id, identificationDocument.id) && this.status == identificationDocument.status && this.documentType == identificationDocument.documentType && Intrinsics.areEqual(this.details, identificationDocument.details);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.documentType.hashCode()) * 31;
        Details details = this.details;
        return hashCode + (details == null ? 0 : details.hashCode());
    }

    public String toString() {
        return "IdentificationDocument(id=" + this.id + ", status=" + this.status + ", documentType=" + this.documentType + ", details=" + this.details + ")";
    }

    /* compiled from: IdentificationDocumentsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<IdentificationDocument> serializer() {
            return IdentificationDocument$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ IdentificationDocument(int i, String str, Status status, Type type, Details details, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, IdentificationDocument$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = status;
        this.documentType = type;
        if ((i & 8) == 0) {
            this.details = null;
        } else {
            this.details = details;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(IdentificationDocument self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.documentType);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.details == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, IdentificationDocument$Details$$serializer.INSTANCE, self.details);
    }

    public IdentificationDocument(String id, Status status, Type documentType, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        this.id = id;
        this.status = status;
        this.documentType = documentType;
        this.details = details;
    }

    public /* synthetic */ IdentificationDocument(String str, Status status, Type type, Details details, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, status, type, (i & 8) != 0 ? null : details);
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Type getDocumentType() {
        return this.documentType;
    }

    public final Details getDetails() {
        return this.details;
    }

    /* compiled from: IdentificationDocumentsResponse.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;", "", "placeOfIssue", "", "number", "issueDate", "expirationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlaceOfIssue$annotations", "()V", "getPlaceOfIssue", "()Ljava/lang/String;", "getNumber$annotations", "getNumber", "getIssueDate$annotations", "getIssueDate", "getExpirationDate$annotations", "getExpirationDate", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Details {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("expirationDate")
        private final String expirationDate;

        @SerializedName("issueDate")
        private final String issueDate;

        @SerializedName("number")
        private final String number;

        @SerializedName("placeOfIssue")
        private final String placeOfIssue;

        public Details() {
            this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Details copy$default(Details details, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = details.placeOfIssue;
            }
            if ((i & 2) != 0) {
                str2 = details.number;
            }
            if ((i & 4) != 0) {
                str3 = details.issueDate;
            }
            if ((i & 8) != 0) {
                str4 = details.expirationDate;
            }
            return details.copy(str, str2, str3, str4);
        }

        @SerialName("expirationDate")
        public static /* synthetic */ void getExpirationDate$annotations() {
        }

        @SerialName("issueDate")
        public static /* synthetic */ void getIssueDate$annotations() {
        }

        @SerialName("number")
        public static /* synthetic */ void getNumber$annotations() {
        }

        @SerialName("placeOfIssue")
        public static /* synthetic */ void getPlaceOfIssue$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getPlaceOfIssue() {
            return this.placeOfIssue;
        }

        /* renamed from: component2, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIssueDate() {
            return this.issueDate;
        }

        /* renamed from: component4, reason: from getter */
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        public final Details copy(String placeOfIssue, String number, String issueDate, String expirationDate) {
            return new Details(placeOfIssue, number, issueDate, expirationDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.areEqual(this.placeOfIssue, details.placeOfIssue) && Intrinsics.areEqual(this.number, details.number) && Intrinsics.areEqual(this.issueDate, details.issueDate) && Intrinsics.areEqual(this.expirationDate, details.expirationDate);
        }

        public int hashCode() {
            String str = this.placeOfIssue;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.number;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.issueDate;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.expirationDate;
            return hashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "Details(placeOfIssue=" + this.placeOfIssue + ", number=" + this.number + ", issueDate=" + this.issueDate + ", expirationDate=" + this.expirationDate + ")";
        }

        /* compiled from: IdentificationDocumentsResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Details;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Details> serializer() {
                return IdentificationDocument$Details$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Details(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.placeOfIssue = null;
            } else {
                this.placeOfIssue = str;
            }
            if ((i & 2) == 0) {
                this.number = null;
            } else {
                this.number = str2;
            }
            if ((i & 4) == 0) {
                this.issueDate = null;
            } else {
                this.issueDate = str3;
            }
            if ((i & 8) == 0) {
                this.expirationDate = null;
            } else {
                this.expirationDate = str4;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Details self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.placeOfIssue != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.placeOfIssue);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.number != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.number);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.issueDate != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.issueDate);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.expirationDate == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.expirationDate);
        }

        public Details(String str, String str2, String str3, String str4) {
            this.placeOfIssue = str;
            this.number = str2;
            this.issueDate = str3;
            this.expirationDate = str4;
        }

        public /* synthetic */ Details(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }

        public final String getPlaceOfIssue() {
            return this.placeOfIssue;
        }

        public final String getNumber() {
            return this.number;
        }

        public final String getIssueDate() {
            return this.issueDate;
        }

        public final String getExpirationDate() {
            return this.expirationDate;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentsResponse.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey$data_playStoreRelease", "()Ljava/lang/String;", "IdCard", "FiscalCode", "Passport", "DrivingLicense", "ProofOfAddress", "IdentificationDocument", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String key;

        @SerializedName("id-card")
        @SerialName("id-card")
        public static final Type IdCard = new Type("IdCard", 0, "id-card");

        @SerializedName("fiscal-code")
        @SerialName("fiscal-code")
        public static final Type FiscalCode = new Type("FiscalCode", 1, "fiscal-code");

        @SerializedName("passport")
        @SerialName("passport")
        public static final Type Passport = new Type("Passport", 2, "passport");

        @SerializedName("driving-license")
        @SerialName("driving-license")
        public static final Type DrivingLicense = new Type("DrivingLicense", 3, "driving-license");

        @SerializedName("proof-of-address")
        @SerialName("proof-of-address")
        public static final Type ProofOfAddress = new Type("ProofOfAddress", 4, "proof-of-address");

        @SerializedName("identification-document")
        @SerialName("identification-document")
        public static final Type IdentificationDocument = new Type("IdentificationDocument", 5, "identification-document");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{IdCard, FiscalCode, Passport, DrivingLicense, ProofOfAddress, IdentificationDocument};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i, String str2) {
            this.key = str2;
        }

        /* renamed from: getKey$data_playStoreRelease, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentsResponse.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey$data_playStoreRelease", "()Ljava/lang/String;", "Onboarding", "UserIdentification", "DocumentUpdate", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RequestType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RequestType[] $VALUES;
        private final String key;

        @SerializedName("onboarding")
        @SerialName("onboarding")
        public static final RequestType Onboarding = new RequestType("Onboarding", 0, "onboarding");

        @SerializedName("user-identification")
        @SerialName("user-identification")
        public static final RequestType UserIdentification = new RequestType("UserIdentification", 1, "user-identification");

        @SerializedName("document-update")
        @SerialName("document-update")
        public static final RequestType DocumentUpdate = new RequestType("DocumentUpdate", 2, "document-update");

        private static final /* synthetic */ RequestType[] $values() {
            return new RequestType[]{Onboarding, UserIdentification, DocumentUpdate};
        }

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        private RequestType(String str, int i, String str2) {
            this.key = str2;
        }

        /* renamed from: getKey$data_playStoreRelease, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        static {
            RequestType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentsResponse.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey$data_playStoreRelease", "()Ljava/lang/String;", "ToValidate", "Validated", "Rejected", "Draft", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final String key;

        @SerializedName("to-validate")
        @SerialName("to-validate")
        public static final Status ToValidate = new Status("ToValidate", 0, "to-validate");

        @SerializedName("validated")
        @SerialName("validated")
        public static final Status Validated = new Status("Validated", 1, "validated");

        @SerializedName("rejected")
        @SerialName("rejected")
        public static final Status Rejected = new Status("Rejected", 2, "rejected");

        @SerializedName("draft")
        @SerialName("draft")
        public static final Status Draft = new Status("Draft", 3, "draft");

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{ToValidate, Validated, Rejected, Draft};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        /* renamed from: getKey$data_playStoreRelease, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
