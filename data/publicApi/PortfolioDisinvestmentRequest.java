package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioDisinvestmentRequest.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0003:;<BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eB_\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003JS\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0010HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0006\u0010\u001cR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017¨\u0006="}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "", "id", "", "status", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "isLiquidation", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "reason", "createdAt", "updatedAt", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;ZLjava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;ZLjava/lang/Number;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "isLiquidation$annotations", "()Z", "getAmount$annotations", "getAmount", "()Ljava/lang/Number;", "getReason$annotations", "getReason", "getCreatedAt$annotations", "getCreatedAt", "getUpdatedAt$annotations", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioDisinvestmentRequest {
    private static final String CANCELLED_STATUS_KEY = "cancelled";
    private static final String COMPLETED_STATUS_KEY = "completed";
    private static final String PENDING_STATUS_KEY = "pending";

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final Number amount;

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName("id")
    private final String id;

    @SerializedName("isLiquidation")
    private final boolean isLiquidation;

    @SerializedName("reason")
    private final String reason;

    @SerializedName("status")
    private final Status status;

    @SerializedName("updatedAt")
    private final String updatedAt;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioDisinvestmentRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PortfolioDisinvestmentRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest.Status", Status.values(), new String[]{PENDING_STATUS_KEY, COMPLETED_STATUS_KEY, CANCELLED_STATUS_KEY}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ PortfolioDisinvestmentRequest copy$default(PortfolioDisinvestmentRequest portfolioDisinvestmentRequest, String str, Status status, boolean z, Number number, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioDisinvestmentRequest.id;
        }
        if ((i & 2) != 0) {
            status = portfolioDisinvestmentRequest.status;
        }
        if ((i & 4) != 0) {
            z = portfolioDisinvestmentRequest.isLiquidation;
        }
        if ((i & 8) != 0) {
            number = portfolioDisinvestmentRequest.amount;
        }
        if ((i & 16) != 0) {
            str2 = portfolioDisinvestmentRequest.reason;
        }
        if ((i & 32) != 0) {
            str3 = portfolioDisinvestmentRequest.createdAt;
        }
        if ((i & 64) != 0) {
            str4 = portfolioDisinvestmentRequest.updatedAt;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        boolean z2 = z;
        return portfolioDisinvestmentRequest.copy(str, status, z2, number, str7, str5, str6);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("reason")
    public static /* synthetic */ void getReason$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("updatedAt")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    @SerialName("isLiquidation")
    public static /* synthetic */ void isLiquidation$annotations() {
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
    public final boolean getIsLiquidation() {
        return this.isLiquidation;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component7, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final PortfolioDisinvestmentRequest copy(String id, Status status, boolean isLiquidation, Number amount, String reason, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new PortfolioDisinvestmentRequest(id, status, isLiquidation, amount, reason, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioDisinvestmentRequest)) {
            return false;
        }
        PortfolioDisinvestmentRequest portfolioDisinvestmentRequest = (PortfolioDisinvestmentRequest) other;
        return Intrinsics.areEqual(this.id, portfolioDisinvestmentRequest.id) && this.status == portfolioDisinvestmentRequest.status && this.isLiquidation == portfolioDisinvestmentRequest.isLiquidation && Intrinsics.areEqual(this.amount, portfolioDisinvestmentRequest.amount) && Intrinsics.areEqual(this.reason, portfolioDisinvestmentRequest.reason) && Intrinsics.areEqual(this.createdAt, portfolioDisinvestmentRequest.createdAt) && Intrinsics.areEqual(this.updatedAt, portfolioDisinvestmentRequest.updatedAt);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.isLiquidation)) * 31;
        Number number = this.amount;
        int hashCode2 = (hashCode + (number == null ? 0 : number.hashCode())) * 31;
        String str = this.reason;
        return ((((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    public String toString() {
        return "PortfolioDisinvestmentRequest(id=" + this.id + ", status=" + this.status + ", isLiquidation=" + this.isLiquidation + ", amount=" + this.amount + ", reason=" + this.reason + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public /* synthetic */ PortfolioDisinvestmentRequest(int i, String str, Status status, boolean z, Number number, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (103 != (i & 103)) {
            PluginExceptionsKt.throwMissingFieldException(i, 103, PortfolioDisinvestmentRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = status;
        this.isLiquidation = z;
        if ((i & 8) == 0) {
            this.amount = null;
        } else {
            this.amount = number;
        }
        if ((i & 16) == 0) {
            this.reason = null;
        } else {
            this.reason = str2;
        }
        this.createdAt = str3;
        this.updatedAt = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioDisinvestmentRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        output.encodeBooleanElement(serialDesc, 2, self.isLiquidation);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.amount != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.amount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.reason != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.reason);
        }
        output.encodeStringElement(serialDesc, 5, self.createdAt);
        output.encodeStringElement(serialDesc, 6, self.updatedAt);
    }

    public PortfolioDisinvestmentRequest(String id, Status status, boolean z, Number number, String str, String createdAt, String updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.status = status;
        this.isLiquidation = z;
        this.amount = number;
        this.reason = str;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioDisinvestmentRequest(String str, Status status, boolean z, Number number, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, status, z, number, r7, r8, r9);
        String str5;
        String str6;
        String str7;
        number = (i & 8) != 0 ? null : number;
        if ((i & 16) != 0) {
            str5 = str4;
            str6 = str3;
            str7 = null;
        } else {
            str5 = str4;
            str6 = str3;
            str7 = str2;
        }
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final boolean isLiquidation() {
        return this.isLiquidation;
    }

    public final Number getAmount() {
        return this.amount;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioDisinvestmentRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Pending", "Completed", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final String key;

        @SerializedName(PortfolioDisinvestmentRequest.PENDING_STATUS_KEY)
        @SerialName(PortfolioDisinvestmentRequest.PENDING_STATUS_KEY)
        public static final Status Pending = new Status("Pending", 0, PortfolioDisinvestmentRequest.PENDING_STATUS_KEY);

        @SerializedName(PortfolioDisinvestmentRequest.COMPLETED_STATUS_KEY)
        @SerialName(PortfolioDisinvestmentRequest.COMPLETED_STATUS_KEY)
        public static final Status Completed = new Status("Completed", 1, PortfolioDisinvestmentRequest.COMPLETED_STATUS_KEY);

        @SerializedName(PortfolioDisinvestmentRequest.CANCELLED_STATUS_KEY)
        @SerialName(PortfolioDisinvestmentRequest.CANCELLED_STATUS_KEY)
        public static final Status Cancelled = new Status("Cancelled", 2, PortfolioDisinvestmentRequest.CANCELLED_STATUS_KEY);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Pending, Completed, Cancelled};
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

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioDisinvestmentRequest.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Companion;", "", "<init>", "()V", "PENDING_STATUS_KEY", "", "CANCELLED_STATUS_KEY", "COMPLETED_STATUS_KEY", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PortfolioDisinvestmentRequest> serializer() {
            return PortfolioDisinvestmentRequest$$serializer.INSTANCE;
        }
    }
}
