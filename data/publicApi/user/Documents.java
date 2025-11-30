package com.moneyfarm.data.publicApi.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.user.Documents;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Documents.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0004\u001e\u001f !B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\bHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/moneyfarm/data/publicApi/user/Documents;", "", "items", "", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Document", "DocumentType", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Documents {
    private static final String EX_ANTE_REPORT_KEY = "ex-ante-report";
    private static final String EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY = "ex-ante-suitability-and-costs-assessment-report";
    private static final String EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY = "ex-ante-suitability-assessment-report";
    private static final String JISA_APPLICATION_FORM_KEY = "jisa-application-form";
    private static final String LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY = "life-insurance-contract-kit-moneyfarm";
    private static final String LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY = "life-insurance-contract-kit-proposal";
    private static final String LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY = "life-insurance-investment-line-proposal";
    private static final String PIP_COST_SHEET_DOCUMENT_KEY = "pip-cost-sheet-document";
    private static final String SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY = "sipp-v2-disclosure-illustration";
    private static final String SIPP_V2_KEY_FEATURES_KEY = "sipp-v2-key-features";
    private static final String SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY = "sipp-v2-post-sale-transfer-illustration";
    private static final String SIPP_V2_PRE_SALE_ILLUSTRATION_KEY = "sipp-v2-pre-sale-illustration";
    private static final String SIPP_V2_WELCOME_PACK_KEY = "sipp-v2-welcome-pack";
    private static final String W_8BEN_KEY = "w-8ben";
    private final List<Document> items;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.Documents$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Documents._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Documents$Document$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Documents copy$default(Documents documents, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = documents.items;
        }
        return documents.copy(list);
    }

    public final List<Document> component1() {
        return this.items;
    }

    public final Documents copy(List<Document> items) {
        return new Documents(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Documents) && Intrinsics.areEqual(this.items, ((Documents) other).items);
    }

    public int hashCode() {
        List<Document> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "Documents(items=" + this.items + ")";
    }

    /* compiled from: Documents.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J3\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u000bHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006."}, d2 = {"Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "", "uuid", "", "filename", "documentType", "Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;", "creationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUuid$annotations", "()V", "getUuid", "()Ljava/lang/String;", "getFilename$annotations", "getFilename", "getDocumentType$annotations", "getDocumentType", "()Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;", "getCreationDate$annotations", "getCreationDate", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Document {

        @SerializedName("createdAt")
        private final String creationDate;

        @SerializedName("type")
        private final DocumentType documentType;

        @SerializedName("filename")
        private final String filename;

        @SerializedName("uuid")
        private final String uuid;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.Documents$Document$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Documents.Document._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.Documents.DocumentType", DocumentType.values(), new String[]{Documents.JISA_APPLICATION_FORM_KEY, Documents.EX_ANTE_REPORT_KEY, Documents.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY, Documents.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY, Documents.PIP_COST_SHEET_DOCUMENT_KEY, Documents.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY, Documents.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY, Documents.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY, Documents.SIPP_V2_KEY_FEATURES_KEY, Documents.SIPP_V2_PRE_SALE_ILLUSTRATION_KEY, Documents.SIPP_V2_WELCOME_PACK_KEY, Documents.SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY, Documents.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY, Documents.W_8BEN_KEY}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
        }

        public static /* synthetic */ Document copy$default(Document document, String str, String str2, DocumentType documentType, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = document.uuid;
            }
            if ((i & 2) != 0) {
                str2 = document.filename;
            }
            if ((i & 4) != 0) {
                documentType = document.documentType;
            }
            if ((i & 8) != 0) {
                str3 = document.creationDate;
            }
            return document.copy(str, str2, documentType, str3);
        }

        @SerialName("createdAt")
        public static /* synthetic */ void getCreationDate$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getDocumentType$annotations() {
        }

        @SerialName("filename")
        public static /* synthetic */ void getFilename$annotations() {
        }

        @SerialName("uuid")
        public static /* synthetic */ void getUuid$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        /* renamed from: component3, reason: from getter */
        public final DocumentType getDocumentType() {
            return this.documentType;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCreationDate() {
            return this.creationDate;
        }

        public final Document copy(String uuid, String filename, DocumentType documentType, String creationDate) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(creationDate, "creationDate");
            return new Document(uuid, filename, documentType, creationDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Document)) {
                return false;
            }
            Document document = (Document) other;
            return Intrinsics.areEqual(this.uuid, document.uuid) && Intrinsics.areEqual(this.filename, document.filename) && this.documentType == document.documentType && Intrinsics.areEqual(this.creationDate, document.creationDate);
        }

        public int hashCode() {
            int hashCode = ((this.uuid.hashCode() * 31) + this.filename.hashCode()) * 31;
            DocumentType documentType = this.documentType;
            return ((hashCode + (documentType == null ? 0 : documentType.hashCode())) * 31) + this.creationDate.hashCode();
        }

        public String toString() {
            return "Document(uuid=" + this.uuid + ", filename=" + this.filename + ", documentType=" + this.documentType + ", creationDate=" + this.creationDate + ")";
        }

        /* compiled from: Documents.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/Documents$Document$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Document> serializer() {
                return Documents$Document$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Document(int i, String str, String str2, DocumentType documentType, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, Documents$Document$$serializer.INSTANCE.getDescriptor());
            }
            this.uuid = str;
            this.filename = str2;
            this.documentType = documentType;
            this.creationDate = str3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Document self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.uuid);
            output.encodeStringElement(serialDesc, 1, self.filename);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.documentType);
            output.encodeStringElement(serialDesc, 3, self.creationDate);
        }

        public Document(String uuid, String filename, DocumentType documentType, String creationDate) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(filename, "filename");
            Intrinsics.checkNotNullParameter(creationDate, "creationDate");
            this.uuid = uuid;
            this.filename = filename;
            this.documentType = documentType;
            this.creationDate = creationDate;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public final String getFilename() {
            return this.filename;
        }

        public final DocumentType getDocumentType() {
            return this.documentType;
        }

        public final String getCreationDate() {
            return this.creationDate;
        }
    }

    public /* synthetic */ Documents(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, Documents$$serializer.INSTANCE.getDescriptor());
        }
        this.items = list;
    }

    public Documents(List<Document> list) {
        this.items = list;
    }

    public final List<Document> getItems() {
        return this.items;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Documents.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;", "", "queryString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getQueryString", "()Ljava/lang/String;", "JISA_APPLICATION_FORM", "EX_ANTE_REPORT", "EX_ANTE_SUITABILITY_ASSESSMENT_REPORT", "EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT", "PIP_COST_SHEET_DOCUMENT", "LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL", "LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM", "LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL", "SIPP_V2_KEY_FEATURES", "SIPP_V2_PRE_SALE_ILLUSTRATION", "SIPP_V2_WELCOME_PACK", "SIPP_V2_DISCLOSURE_ILLUSTRATION", "SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION", "W_8BEN", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DocumentType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DocumentType[] $VALUES;
        private final String queryString;

        @SerializedName(Documents.JISA_APPLICATION_FORM_KEY)
        @SerialName(Documents.JISA_APPLICATION_FORM_KEY)
        public static final DocumentType JISA_APPLICATION_FORM = new DocumentType("JISA_APPLICATION_FORM", 0, Documents.JISA_APPLICATION_FORM_KEY);

        @SerializedName(Documents.EX_ANTE_REPORT_KEY)
        @SerialName(Documents.EX_ANTE_REPORT_KEY)
        public static final DocumentType EX_ANTE_REPORT = new DocumentType("EX_ANTE_REPORT", 1, Documents.EX_ANTE_REPORT_KEY);

        @SerializedName(Documents.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY)
        @SerialName(Documents.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY)
        public static final DocumentType EX_ANTE_SUITABILITY_ASSESSMENT_REPORT = new DocumentType("EX_ANTE_SUITABILITY_ASSESSMENT_REPORT", 2, Documents.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY);

        @SerializedName(Documents.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY)
        @SerialName(Documents.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY)
        public static final DocumentType EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT = new DocumentType("EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT", 3, Documents.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY);

        @SerializedName(Documents.PIP_COST_SHEET_DOCUMENT_KEY)
        @SerialName(Documents.PIP_COST_SHEET_DOCUMENT_KEY)
        public static final DocumentType PIP_COST_SHEET_DOCUMENT = new DocumentType("PIP_COST_SHEET_DOCUMENT", 4, Documents.PIP_COST_SHEET_DOCUMENT_KEY);

        @SerializedName(Documents.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY)
        @SerialName(Documents.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY)
        public static final DocumentType LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL = new DocumentType("LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL", 5, Documents.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY);

        @SerializedName(Documents.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY)
        @SerialName(Documents.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY)
        public static final DocumentType LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM = new DocumentType("LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM", 6, Documents.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY);

        @SerializedName(Documents.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY)
        @SerialName(Documents.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY)
        public static final DocumentType LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL = new DocumentType("LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL", 7, Documents.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY);

        @SerializedName(Documents.SIPP_V2_KEY_FEATURES_KEY)
        @SerialName(Documents.SIPP_V2_KEY_FEATURES_KEY)
        public static final DocumentType SIPP_V2_KEY_FEATURES = new DocumentType("SIPP_V2_KEY_FEATURES", 8, Documents.SIPP_V2_KEY_FEATURES_KEY);

        @SerializedName(Documents.SIPP_V2_PRE_SALE_ILLUSTRATION_KEY)
        @SerialName(Documents.SIPP_V2_PRE_SALE_ILLUSTRATION_KEY)
        public static final DocumentType SIPP_V2_PRE_SALE_ILLUSTRATION = new DocumentType("SIPP_V2_PRE_SALE_ILLUSTRATION", 9, Documents.SIPP_V2_PRE_SALE_ILLUSTRATION_KEY);

        @SerializedName(Documents.SIPP_V2_WELCOME_PACK_KEY)
        @SerialName(Documents.SIPP_V2_WELCOME_PACK_KEY)
        public static final DocumentType SIPP_V2_WELCOME_PACK = new DocumentType("SIPP_V2_WELCOME_PACK", 10, Documents.SIPP_V2_WELCOME_PACK_KEY);

        @SerializedName(Documents.SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY)
        @SerialName(Documents.SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY)
        public static final DocumentType SIPP_V2_DISCLOSURE_ILLUSTRATION = new DocumentType("SIPP_V2_DISCLOSURE_ILLUSTRATION", 11, Documents.SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY);

        @SerializedName(Documents.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY)
        @SerialName(Documents.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY)
        public static final DocumentType SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION = new DocumentType("SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION", 12, Documents.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY);

        @SerializedName(Documents.W_8BEN_KEY)
        @SerialName(Documents.W_8BEN_KEY)
        public static final DocumentType W_8BEN = new DocumentType("W_8BEN", 13, Documents.W_8BEN_KEY);

        private static final /* synthetic */ DocumentType[] $values() {
            return new DocumentType[]{JISA_APPLICATION_FORM, EX_ANTE_REPORT, EX_ANTE_SUITABILITY_ASSESSMENT_REPORT, EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT, PIP_COST_SHEET_DOCUMENT, LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL, LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM, LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL, SIPP_V2_KEY_FEATURES, SIPP_V2_PRE_SALE_ILLUSTRATION, SIPP_V2_WELCOME_PACK, SIPP_V2_DISCLOSURE_ILLUSTRATION, SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION, W_8BEN};
        }

        public static EnumEntries<DocumentType> getEntries() {
            return $ENTRIES;
        }

        public static DocumentType valueOf(String str) {
            return (DocumentType) Enum.valueOf(DocumentType.class, str);
        }

        public static DocumentType[] values() {
            return (DocumentType[]) $VALUES.clone();
        }

        private DocumentType(String str, int i, String str2) {
            this.queryString = str2;
        }

        public final String getQueryString() {
            return this.queryString;
        }

        static {
            DocumentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: Documents.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/Documents$Companion;", "", "<init>", "()V", "JISA_APPLICATION_FORM_KEY", "", "EX_ANTE_REPORT_KEY", "EX_ANTE_SUITABILITY_ASSESSMENT_REPORT_KEY", "EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT_KEY", "PIP_COST_SHEET_DOCUMENT_KEY", "LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL_KEY", "LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM_KEY", "LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL_KEY", "SIPP_V2_KEY_FEATURES_KEY", "SIPP_V2_PRE_SALE_ILLUSTRATION_KEY", "SIPP_V2_WELCOME_PACK_KEY", "SIPP_V2_DISCLOSURE_ILLUSTRATION_KEY", "SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION_KEY", "W_8BEN_KEY", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/Documents;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Documents> serializer() {
            return Documents$$serializer.INSTANCE;
        }
    }
}
