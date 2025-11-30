package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.InvestmentStrategyKt;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.lang3.StringUtils;

/* compiled from: Document.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 O2\u00020\u0001:\u0004LMNOB\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fB\u007f\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\b\u00100\u001a\u0004\u0018\u000101J\u0006\u00102\u001a\u00020\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0086\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0006HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001d\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001d\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u001cR \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001d\u0012\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u001cR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b(\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b)\u0010\u0015R\u0013\u0010*\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u0010.\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b/\u0010\u0017¨\u0006P"}, d2 = {"Lcom/moneyfarm/data/legacy/Document;", "", "id", "", "userFullName", "year", "", "quarter", "version", "status", "documentType", "creationDate", "mManagementStrategy", "mBinaryUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getUserFullName$annotations", "getUserFullName", "getYear$annotations", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuarter$annotations", "getQuarter", "getVersion$annotations", "getVersion", "getStatus$annotations", "getStatus", "getDocumentType$annotations", "getDocumentType", "getCreationDate$annotations", "getCreationDate", "getMManagementStrategy$annotations", "getMBinaryUrl$annotations", "managementStrategy", "Lcom/moneyfarm/data/legacy/Document$ManagementStrategy;", "getManagementStrategy", "()Lcom/moneyfarm/data/legacy/Document$ManagementStrategy;", "url", "getUrl", "getType", "Lcom/moneyfarm/data/legacy/Document$Type;", "getPeriodLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/data/legacy/Document;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "ManagementStrategy", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Document {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("creationDate")
    private final String creationDate;

    @SerializedName("documentType")
    private final String documentType;

    @SerializedName("id")
    private final String id;

    @SerializedName("binaryUrl")
    private final String mBinaryUrl;

    @SerializedName("managementStrategy")
    private final String mManagementStrategy;

    @SerializedName("quarter")
    private final Integer quarter;

    @SerializedName("status")
    private final String status;

    @SerializedName("userFullName")
    private final String userFullName;

    @SerializedName("version")
    private final Integer version;

    @SerializedName("year")
    private final Integer year;

    /* compiled from: Document.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.AccountStatementIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.AccountStatementUK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.CTV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.ExPostStatement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Document() {
        this((String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    /* renamed from: component10, reason: from getter */
    private final String getMBinaryUrl() {
        return this.mBinaryUrl;
    }

    /* renamed from: component9, reason: from getter */
    private final String getMManagementStrategy() {
        return this.mManagementStrategy;
    }

    public static /* synthetic */ Document copy$default(Document document, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = document.id;
        }
        if ((i & 2) != 0) {
            str2 = document.userFullName;
        }
        if ((i & 4) != 0) {
            num = document.year;
        }
        if ((i & 8) != 0) {
            num2 = document.quarter;
        }
        if ((i & 16) != 0) {
            num3 = document.version;
        }
        if ((i & 32) != 0) {
            str3 = document.status;
        }
        if ((i & 64) != 0) {
            str4 = document.documentType;
        }
        if ((i & 128) != 0) {
            str5 = document.creationDate;
        }
        if ((i & 256) != 0) {
            str6 = document.mManagementStrategy;
        }
        if ((i & 512) != 0) {
            str7 = document.mBinaryUrl;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        Integer num4 = num3;
        String str12 = str3;
        return document.copy(str, str2, num, num2, num4, str12, str10, str11, str8, str9);
    }

    @SerialName("creationDate")
    public static /* synthetic */ void getCreationDate$annotations() {
    }

    @SerialName("documentType")
    public static /* synthetic */ void getDocumentType$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("binaryUrl")
    private static /* synthetic */ void getMBinaryUrl$annotations() {
    }

    @SerialName("managementStrategy")
    private static /* synthetic */ void getMManagementStrategy$annotations() {
    }

    @SerialName("quarter")
    public static /* synthetic */ void getQuarter$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("userFullName")
    public static /* synthetic */ void getUserFullName$annotations() {
    }

    @SerialName("version")
    public static /* synthetic */ void getVersion$annotations() {
    }

    @SerialName("year")
    public static /* synthetic */ void getYear$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUserFullName() {
        return this.userFullName;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getQuarter() {
        return this.quarter;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getVersion() {
        return this.version;
    }

    /* renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDocumentType() {
        return this.documentType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCreationDate() {
        return this.creationDate;
    }

    public final Document copy(String id, String userFullName, Integer year, Integer quarter, Integer version, String status, String documentType, String creationDate, String mManagementStrategy, String mBinaryUrl) {
        return new Document(id, userFullName, year, quarter, version, status, documentType, creationDate, mManagementStrategy, mBinaryUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Document)) {
            return false;
        }
        Document document = (Document) other;
        return Intrinsics.areEqual(this.id, document.id) && Intrinsics.areEqual(this.userFullName, document.userFullName) && Intrinsics.areEqual(this.year, document.year) && Intrinsics.areEqual(this.quarter, document.quarter) && Intrinsics.areEqual(this.version, document.version) && Intrinsics.areEqual(this.status, document.status) && Intrinsics.areEqual(this.documentType, document.documentType) && Intrinsics.areEqual(this.creationDate, document.creationDate) && Intrinsics.areEqual(this.mManagementStrategy, document.mManagementStrategy) && Intrinsics.areEqual(this.mBinaryUrl, document.mBinaryUrl);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userFullName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.year;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.quarter;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.version;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.status;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.documentType;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.creationDate;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mManagementStrategy;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mBinaryUrl;
        return hashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "Document(id=" + this.id + ", userFullName=" + this.userFullName + ", year=" + this.year + ", quarter=" + this.quarter + ", version=" + this.version + ", status=" + this.status + ", documentType=" + this.documentType + ", creationDate=" + this.creationDate + ", mManagementStrategy=" + this.mManagementStrategy + ", mBinaryUrl=" + this.mBinaryUrl + ")";
    }

    /* compiled from: Document.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/Document$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/Document;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Document> serializer() {
            return Document$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Document(int i, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.userFullName = null;
        } else {
            this.userFullName = str2;
        }
        if ((i & 4) == 0) {
            this.year = null;
        } else {
            this.year = num;
        }
        if ((i & 8) == 0) {
            this.quarter = null;
        } else {
            this.quarter = num2;
        }
        if ((i & 16) == 0) {
            this.version = null;
        } else {
            this.version = num3;
        }
        if ((i & 32) == 0) {
            this.status = null;
        } else {
            this.status = str3;
        }
        if ((i & 64) == 0) {
            this.documentType = null;
        } else {
            this.documentType = str4;
        }
        if ((i & 128) == 0) {
            this.creationDate = null;
        } else {
            this.creationDate = str5;
        }
        if ((i & 256) == 0) {
            this.mManagementStrategy = null;
        } else {
            this.mManagementStrategy = str6;
        }
        if ((i & 512) == 0) {
            this.mBinaryUrl = null;
        } else {
            this.mBinaryUrl = str7;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Document self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.userFullName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.userFullName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.year != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.year);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.quarter != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.quarter);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.version != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.version);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.status != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.documentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.documentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.creationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.creationDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.mManagementStrategy != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.mManagementStrategy);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.mBinaryUrl == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.mBinaryUrl);
    }

    public Document(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7) {
        this.id = str;
        this.userFullName = str2;
        this.year = num;
        this.quarter = num2;
        this.version = num3;
        this.status = str3;
        this.documentType = str4;
        this.creationDate = str5;
        this.mManagementStrategy = str6;
        this.mBinaryUrl = str7;
    }

    public /* synthetic */ Document(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserFullName() {
        return this.userFullName;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final Integer getQuarter() {
        return this.quarter;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    public final String getCreationDate() {
        return this.creationDate;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Document.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/data/legacy/Document$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AccountStatementUK", "AccountStatementIT", "CTV", "ExPostStatement", "IdentificationDocument", "Invoice", "PIP", "SignedContract", "SIPP", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String key;
        public static final Type AccountStatementUK = new Type("AccountStatementUK", 0, "AccountStatement");
        public static final Type AccountStatementIT = new Type("AccountStatementIT", 1, "ItalianAccountStatement");
        public static final Type CTV = new Type("CTV", 2, "CTV");
        public static final Type ExPostStatement = new Type("ExPostStatement", 3, "ExPostStatement");
        public static final Type IdentificationDocument = new Type("IdentificationDocument", 4, "IdentificationDocument");
        public static final Type Invoice = new Type("Invoice", 5, "Invoice");
        public static final Type PIP = new Type("PIP", 6, "PIP");
        public static final Type SignedContract = new Type("SignedContract", 7, "SignedContract");
        public static final Type SIPP = new Type("SIPP", 8, "SIPP");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{AccountStatementUK, AccountStatementIT, CTV, ExPostStatement, IdentificationDocument, Invoice, PIP, SignedContract, SIPP};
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

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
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
    /* compiled from: Document.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/Document$ManagementStrategy;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Advisory", "Discretionary", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ManagementStrategy implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ManagementStrategy[] $VALUES;
        public static final ManagementStrategy Advisory = new ManagementStrategy("Advisory", 0, InvestmentStrategyKt.ADVISORY_KEY);
        public static final ManagementStrategy Discretionary = new ManagementStrategy("Discretionary", 1, InvestmentStrategyKt.DISCRETIONARY_KEY);
        private final String key;

        private static final /* synthetic */ ManagementStrategy[] $values() {
            return new ManagementStrategy[]{Advisory, Discretionary};
        }

        public static EnumEntries<ManagementStrategy> getEntries() {
            return $ENTRIES;
        }

        public static ManagementStrategy valueOf(String str) {
            return (ManagementStrategy) Enum.valueOf(ManagementStrategy.class, str);
        }

        public static ManagementStrategy[] values() {
            return (ManagementStrategy[]) $VALUES.clone();
        }

        private ManagementStrategy(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ManagementStrategy[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final ManagementStrategy getManagementStrategy() {
        ManagementStrategy managementStrategy;
        String str = this.mManagementStrategy;
        ManagementStrategy[] values = ManagementStrategy.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                managementStrategy = null;
                break;
            }
            managementStrategy = values[i];
            ManagementStrategy managementStrategy2 = managementStrategy;
            if (str != null && StringsKt.equals(str, managementStrategy2.getKey(), true)) {
                break;
            }
            i++;
        }
        return managementStrategy;
    }

    public final String getUrl() {
        String str = this.mBinaryUrl;
        if (str == null) {
            return null;
        }
        if (StringsKt.startsWith$default(str, DomExceptionUtils.SEPARATOR, false, 2, (Object) null)) {
            str = StringsKt.replaceFirst$default(str, DomExceptionUtils.SEPARATOR, "", false, 4, (Object) null);
        }
        String str2 = str;
        return StringsKt.startsWith$default(str2, "api/", false, 2, (Object) null) ? StringsKt.replaceFirst$default(str2, "api/", "", false, 4, (Object) null) : str2;
    }

    public final Type getType() {
        Type type;
        String str = this.documentType;
        Type[] values = Type.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                type = null;
                break;
            }
            type = values[i];
            Type type2 = type;
            if (str != null && StringsKt.equals(str, type2.getKey(), true)) {
                break;
            }
            i++;
        }
        return type;
    }

    public final String getPeriodLabel() {
        Type type = getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return ExifInterface.GPS_DIRECTION_TRUE + this.quarter + StringUtils.SPACE + this.year;
        }
        if (i != 2) {
            if (i != 3 && i != 4) {
                return "";
            }
            Object obj = this.year;
            return String.valueOf(obj != null ? obj : "");
        }
        return "Q" + this.quarter + StringUtils.SPACE + this.year;
    }
}
