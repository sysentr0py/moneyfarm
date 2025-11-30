package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdentificationDocumentEntity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001f !\"B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "", "id", "", "status", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "documentType", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "details", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Details;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Details;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "getDocumentType", "()Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "getDetails", "()Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Details;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Details", "Type", "RequestType", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class IdentificationDocumentEntity {
    private final Details details;
    private final Type documentType;
    private final String id;
    private final Status status;

    public static /* synthetic */ IdentificationDocumentEntity copy$default(IdentificationDocumentEntity identificationDocumentEntity, String str, Status status, Type type, Details details, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identificationDocumentEntity.id;
        }
        if ((i & 2) != 0) {
            status = identificationDocumentEntity.status;
        }
        if ((i & 4) != 0) {
            type = identificationDocumentEntity.documentType;
        }
        if ((i & 8) != 0) {
            details = identificationDocumentEntity.details;
        }
        return identificationDocumentEntity.copy(str, status, type, details);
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

    public final IdentificationDocumentEntity copy(String id, Status status, Type documentType, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        return new IdentificationDocumentEntity(id, status, documentType, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentificationDocumentEntity)) {
            return false;
        }
        IdentificationDocumentEntity identificationDocumentEntity = (IdentificationDocumentEntity) other;
        return Intrinsics.areEqual(this.id, identificationDocumentEntity.id) && this.status == identificationDocumentEntity.status && this.documentType == identificationDocumentEntity.documentType && Intrinsics.areEqual(this.details, identificationDocumentEntity.details);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.documentType.hashCode()) * 31;
        Details details = this.details;
        return hashCode + (details == null ? 0 : details.hashCode());
    }

    public String toString() {
        return "IdentificationDocumentEntity(id=" + this.id + ", status=" + this.status + ", documentType=" + this.documentType + ", details=" + this.details + ")";
    }

    /* compiled from: IdentificationDocumentEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Details;", "", "placeOfIssue", "", "number", "issueDate", "expirationDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlaceOfIssue", "()Ljava/lang/String;", "getNumber", "getIssueDate", "getExpirationDate", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Details {
        private final String expirationDate;
        private final String issueDate;
        private final String number;
        private final String placeOfIssue;

        public Details() {
            this(null, null, null, null, 15, null);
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

        public Details(String str, String str2, String str3, String str4) {
            this.placeOfIssue = str;
            this.number = str2;
            this.issueDate = str3;
            this.expirationDate = str4;
        }

        public /* synthetic */ Details(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }

        public final String getExpirationDate() {
            return this.expirationDate;
        }

        public final String getIssueDate() {
            return this.issueDate;
        }

        public final String getNumber() {
            return this.number;
        }

        public final String getPlaceOfIssue() {
            return this.placeOfIssue;
        }
    }

    public IdentificationDocumentEntity(String id, Status status, Type documentType, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        this.id = id;
        this.status = status;
        this.documentType = documentType;
        this.details = details;
    }

    public /* synthetic */ IdentificationDocumentEntity(String str, Status status, Type type, Details details, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, status, type, (i & 8) != 0 ? null : details);
    }

    public final Details getDetails() {
        return this.details;
    }

    public final Type getDocumentType() {
        return this.documentType;
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "IdCard", "FiscalCode", "Passport", "DrivingLicense", "ProofOfAddress", "IdentificationDocument", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type IdCard = new Type("IdCard", 0);
        public static final Type FiscalCode = new Type("FiscalCode", 1);
        public static final Type Passport = new Type("Passport", 2);
        public static final Type DrivingLicense = new Type("DrivingLicense", 3);
        public static final Type ProofOfAddress = new Type("ProofOfAddress", 4);
        public static final Type IdentificationDocument = new Type("IdentificationDocument", 5);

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

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;", "", "<init>", "(Ljava/lang/String;I)V", "Onboarding", "UserIdentification", "DocumentUpdate", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RequestType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType Onboarding = new RequestType("Onboarding", 0);
        public static final RequestType UserIdentification = new RequestType("UserIdentification", 1);
        public static final RequestType DocumentUpdate = new RequestType("DocumentUpdate", 2);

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

        private RequestType(String str, int i) {
        }

        static {
            RequestType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IdentificationDocumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "ToValidate", "Validated", "Rejected", "Draft", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status ToValidate = new Status("ToValidate", 0);
        public static final Status Validated = new Status("Validated", 1);
        public static final Status Rejected = new Status("Rejected", 2);
        public static final Status Draft = new Status("Draft", 3);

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

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
