package com.moneyfarm.data.publicApi.pension;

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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.lang3.BooleanUtils;

/* compiled from: FindCheckTransferResponse.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0006=>?@ABBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010B_\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003JU\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0012HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001J%\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0001¢\u0006\u0002\b<R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0007\u0010 R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0017\u001a\u0004\b\t\u0010\"R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010%R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010(¨\u0006C"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "", "id", "", "status", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;", "cancellationReason", "isEmployerContributing", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;", "isProviderNameManual", "", "pensionProviderDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "employerDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;ZLcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;ZLcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;", "getCancellationReason$annotations", "getCancellationReason", "isEmployerContributing$annotations", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;", "isProviderNameManual$annotations", "()Z", "getPensionProviderDetails$annotations", "getPensionProviderDetails", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "getEmployerDetails$annotations", "getEmployerDetails", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "EmployerContribution", "PensionProviderDetails", "EmployerDetails", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class FindCheckTransferResponse {

    @SerializedName("cancellationReason")
    private final String cancellationReason;

    @SerializedName("employerDetails")
    private final EmployerDetails employerDetails;

    @SerializedName("id")
    private final String id;

    @SerializedName("isEmployerContributing")
    private final EmployerContribution isEmployerContributing;

    @SerializedName("isProviderNameManual")
    private final boolean isProviderNameManual;

    @SerializedName("pensionProviderDetails")
    private final PensionProviderDetails pensionProviderDetails;

    @SerializedName("status")
    private final Status status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = FindCheckTransferResponse._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = FindCheckTransferResponse._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse.Status", Status.values(), new String[]{"draft", "confirmed", "processing", "cancelled"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse.EmployerContribution", EmployerContribution.values(), new String[]{BooleanUtils.YES, "no"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ FindCheckTransferResponse copy$default(FindCheckTransferResponse findCheckTransferResponse, String str, Status status, String str2, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = findCheckTransferResponse.id;
        }
        if ((i & 2) != 0) {
            status = findCheckTransferResponse.status;
        }
        if ((i & 4) != 0) {
            str2 = findCheckTransferResponse.cancellationReason;
        }
        if ((i & 8) != 0) {
            employerContribution = findCheckTransferResponse.isEmployerContributing;
        }
        if ((i & 16) != 0) {
            z = findCheckTransferResponse.isProviderNameManual;
        }
        if ((i & 32) != 0) {
            pensionProviderDetails = findCheckTransferResponse.pensionProviderDetails;
        }
        if ((i & 64) != 0) {
            employerDetails = findCheckTransferResponse.employerDetails;
        }
        PensionProviderDetails pensionProviderDetails2 = pensionProviderDetails;
        EmployerDetails employerDetails2 = employerDetails;
        boolean z2 = z;
        String str3 = str2;
        return findCheckTransferResponse.copy(str, status, str3, employerContribution, z2, pensionProviderDetails2, employerDetails2);
    }

    @SerialName("cancellationReason")
    public static /* synthetic */ void getCancellationReason$annotations() {
    }

    @SerialName("employerDetails")
    public static /* synthetic */ void getEmployerDetails$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("pensionProviderDetails")
    public static /* synthetic */ void getPensionProviderDetails$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("isEmployerContributing")
    public static /* synthetic */ void isEmployerContributing$annotations() {
    }

    @SerialName("isProviderNameManual")
    public static /* synthetic */ void isProviderNameManual$annotations() {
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
    public final String getCancellationReason() {
        return this.cancellationReason;
    }

    /* renamed from: component4, reason: from getter */
    public final EmployerContribution getIsEmployerContributing() {
        return this.isEmployerContributing;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsProviderNameManual() {
        return this.isProviderNameManual;
    }

    /* renamed from: component6, reason: from getter */
    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    /* renamed from: component7, reason: from getter */
    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    public final FindCheckTransferResponse copy(String id, Status status, String cancellationReason, EmployerContribution isEmployerContributing, boolean isProviderNameManual, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        return new FindCheckTransferResponse(id, status, cancellationReason, isEmployerContributing, isProviderNameManual, pensionProviderDetails, employerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindCheckTransferResponse)) {
            return false;
        }
        FindCheckTransferResponse findCheckTransferResponse = (FindCheckTransferResponse) other;
        return Intrinsics.areEqual(this.id, findCheckTransferResponse.id) && this.status == findCheckTransferResponse.status && Intrinsics.areEqual(this.cancellationReason, findCheckTransferResponse.cancellationReason) && this.isEmployerContributing == findCheckTransferResponse.isEmployerContributing && this.isProviderNameManual == findCheckTransferResponse.isProviderNameManual && Intrinsics.areEqual(this.pensionProviderDetails, findCheckTransferResponse.pensionProviderDetails) && Intrinsics.areEqual(this.employerDetails, findCheckTransferResponse.employerDetails);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.status.hashCode()) * 31;
        String str = this.cancellationReason;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isEmployerContributing.hashCode()) * 31) + Boolean.hashCode(this.isProviderNameManual)) * 31;
        PensionProviderDetails pensionProviderDetails = this.pensionProviderDetails;
        int hashCode3 = (hashCode2 + (pensionProviderDetails == null ? 0 : pensionProviderDetails.hashCode())) * 31;
        EmployerDetails employerDetails = this.employerDetails;
        return hashCode3 + (employerDetails != null ? employerDetails.hashCode() : 0);
    }

    public String toString() {
        return "FindCheckTransferResponse(id=" + this.id + ", status=" + this.status + ", cancellationReason=" + this.cancellationReason + ", isEmployerContributing=" + this.isEmployerContributing + ", isProviderNameManual=" + this.isProviderNameManual + ", pensionProviderDetails=" + this.pensionProviderDetails + ", employerDetails=" + this.employerDetails + ")";
    }

    /* compiled from: FindCheckTransferResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FindCheckTransferResponse> serializer() {
            return FindCheckTransferResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FindCheckTransferResponse(int i, String str, Status status, String str2, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, SerializationConstructorMarker serializationConstructorMarker) {
        if (27 != (i & 27)) {
            PluginExceptionsKt.throwMissingFieldException(i, 27, FindCheckTransferResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = status;
        if ((i & 4) == 0) {
            this.cancellationReason = null;
        } else {
            this.cancellationReason = str2;
        }
        this.isEmployerContributing = employerContribution;
        this.isProviderNameManual = z;
        if ((i & 32) == 0) {
            this.pensionProviderDetails = null;
        } else {
            this.pensionProviderDetails = pensionProviderDetails;
        }
        if ((i & 64) == 0) {
            this.employerDetails = null;
        } else {
            this.employerDetails = employerDetails;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(FindCheckTransferResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cancellationReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.cancellationReason);
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.isEmployerContributing);
        output.encodeBooleanElement(serialDesc, 4, self.isProviderNameManual);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.pensionProviderDetails != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE, self.pensionProviderDetails);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.employerDetails == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE, self.employerDetails);
    }

    public FindCheckTransferResponse(String id, Status status, String str, EmployerContribution isEmployerContributing, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        this.id = id;
        this.status = status;
        this.cancellationReason = str;
        this.isEmployerContributing = isEmployerContributing;
        this.isProviderNameManual = z;
        this.pensionProviderDetails = pensionProviderDetails;
        this.employerDetails = employerDetails;
    }

    public /* synthetic */ FindCheckTransferResponse(String str, Status status, String str2, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, status, (i & 4) != 0 ? null : str2, employerContribution, z, (i & 32) != 0 ? null : pensionProviderDetails, (i & 64) != 0 ? null : employerDetails);
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getCancellationReason() {
        return this.cancellationReason;
    }

    public final EmployerContribution isEmployerContributing() {
        return this.isEmployerContributing;
    }

    public final boolean isProviderNameManual() {
        return this.isProviderNameManual;
    }

    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FindCheckTransferResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "DRAFT", "CONFIRMED", "PROCESSING", "CANCELLED", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        @SerializedName("draft")
        @SerialName("draft")
        public static final Status DRAFT = new Status("DRAFT", 0);

        @SerializedName("confirmed")
        @SerialName("confirmed")
        public static final Status CONFIRMED = new Status("CONFIRMED", 1);

        @SerializedName("processing")
        @SerialName("processing")
        public static final Status PROCESSING = new Status("PROCESSING", 2);

        @SerializedName("cancelled")
        @SerialName("cancelled")
        public static final Status CANCELLED = new Status("CANCELLED", 3);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{DRAFT, CONFIRMED, PROCESSING, CANCELLED};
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FindCheckTransferResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerContribution;", "", "<init>", "(Ljava/lang/String;I)V", "YES", "NO", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EmployerContribution {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EmployerContribution[] $VALUES;

        @SerializedName(BooleanUtils.YES)
        @SerialName(BooleanUtils.YES)
        public static final EmployerContribution YES = new EmployerContribution("YES", 0);

        @SerializedName("no")
        @SerialName("no")
        public static final EmployerContribution NO = new EmployerContribution("NO", 1);

        private static final /* synthetic */ EmployerContribution[] $values() {
            return new EmployerContribution[]{YES, NO};
        }

        public static EnumEntries<EmployerContribution> getEntries() {
            return $ENTRIES;
        }

        public static EmployerContribution valueOf(String str) {
            return (EmployerContribution) Enum.valueOf(EmployerContribution.class, str);
        }

        public static EmployerContribution[] values() {
            return (EmployerContribution[]) $VALUES.clone();
        }

        private EmployerContribution(String str, int i) {
        }

        static {
            EmployerContribution[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: FindCheckTransferResponse.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "", "pensionProvider", "", "policyReference", "estimatedPensionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPensionProvider$annotations", "()V", "getPensionProvider", "()Ljava/lang/String;", "getPolicyReference$annotations", "getPolicyReference", "getEstimatedPensionValue$annotations", "getEstimatedPensionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class PensionProviderDetails {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("estimatedPensionValue")
        private final Double estimatedPensionValue;

        @SerializedName("pensionProvider")
        private final String pensionProvider;

        @SerializedName("policyReference")
        private final String policyReference;

        public static /* synthetic */ PensionProviderDetails copy$default(PensionProviderDetails pensionProviderDetails, String str, String str2, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pensionProviderDetails.pensionProvider;
            }
            if ((i & 2) != 0) {
                str2 = pensionProviderDetails.policyReference;
            }
            if ((i & 4) != 0) {
                d = pensionProviderDetails.estimatedPensionValue;
            }
            return pensionProviderDetails.copy(str, str2, d);
        }

        @SerialName("estimatedPensionValue")
        public static /* synthetic */ void getEstimatedPensionValue$annotations() {
        }

        @SerialName("pensionProvider")
        public static /* synthetic */ void getPensionProvider$annotations() {
        }

        @SerialName("policyReference")
        public static /* synthetic */ void getPolicyReference$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getPensionProvider() {
            return this.pensionProvider;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPolicyReference() {
            return this.policyReference;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getEstimatedPensionValue() {
            return this.estimatedPensionValue;
        }

        public final PensionProviderDetails copy(String pensionProvider, String policyReference, Double estimatedPensionValue) {
            Intrinsics.checkNotNullParameter(pensionProvider, "pensionProvider");
            return new PensionProviderDetails(pensionProvider, policyReference, estimatedPensionValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PensionProviderDetails)) {
                return false;
            }
            PensionProviderDetails pensionProviderDetails = (PensionProviderDetails) other;
            return Intrinsics.areEqual(this.pensionProvider, pensionProviderDetails.pensionProvider) && Intrinsics.areEqual(this.policyReference, pensionProviderDetails.policyReference) && Intrinsics.areEqual((Object) this.estimatedPensionValue, (Object) pensionProviderDetails.estimatedPensionValue);
        }

        public int hashCode() {
            int hashCode = this.pensionProvider.hashCode() * 31;
            String str = this.policyReference;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Double d = this.estimatedPensionValue;
            return hashCode2 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            return "PensionProviderDetails(pensionProvider=" + this.pensionProvider + ", policyReference=" + this.policyReference + ", estimatedPensionValue=" + this.estimatedPensionValue + ")";
        }

        /* compiled from: FindCheckTransferResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$PensionProviderDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PensionProviderDetails> serializer() {
                return FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PensionProviderDetails(int i, String str, String str2, Double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.pensionProvider = str;
            if ((i & 2) == 0) {
                this.policyReference = null;
            } else {
                this.policyReference = str2;
            }
            if ((i & 4) == 0) {
                this.estimatedPensionValue = null;
            } else {
                this.estimatedPensionValue = d;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(PensionProviderDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.pensionProvider);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.policyReference != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.policyReference);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.estimatedPensionValue == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.estimatedPensionValue);
        }

        public PensionProviderDetails(String pensionProvider, String str, Double d) {
            Intrinsics.checkNotNullParameter(pensionProvider, "pensionProvider");
            this.pensionProvider = pensionProvider;
            this.policyReference = str;
            this.estimatedPensionValue = d;
        }

        public /* synthetic */ PensionProviderDetails(String str, String str2, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : d);
        }

        public final String getPensionProvider() {
            return this.pensionProvider;
        }

        public final String getPolicyReference() {
            return this.policyReference;
        }

        public final Double getEstimatedPensionValue() {
            return this.estimatedPensionValue;
        }
    }

    /* compiled from: FindCheckTransferResponse.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00060"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;", "", "employerName", "", "employmentLocation", "employmentIndustry", "employmentStartDate", "employmentEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEmployerName$annotations", "()V", "getEmployerName", "()Ljava/lang/String;", "getEmploymentLocation$annotations", "getEmploymentLocation", "getEmploymentIndustry$annotations", "getEmploymentIndustry", "getEmploymentStartDate$annotations", "getEmploymentStartDate", "getEmploymentEndDate$annotations", "getEmploymentEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class EmployerDetails {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("employerName")
        private final String employerName;

        @SerializedName("employmentEndDate")
        private final String employmentEndDate;

        @SerializedName("employmentIndustry")
        private final String employmentIndustry;

        @SerializedName("employmentLocation")
        private final String employmentLocation;

        @SerializedName("employmentStartDate")
        private final String employmentStartDate;

        public static /* synthetic */ EmployerDetails copy$default(EmployerDetails employerDetails, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = employerDetails.employerName;
            }
            if ((i & 2) != 0) {
                str2 = employerDetails.employmentLocation;
            }
            if ((i & 4) != 0) {
                str3 = employerDetails.employmentIndustry;
            }
            if ((i & 8) != 0) {
                str4 = employerDetails.employmentStartDate;
            }
            if ((i & 16) != 0) {
                str5 = employerDetails.employmentEndDate;
            }
            String str6 = str5;
            String str7 = str3;
            return employerDetails.copy(str, str2, str7, str4, str6);
        }

        @SerialName("employerName")
        public static /* synthetic */ void getEmployerName$annotations() {
        }

        @SerialName("employmentEndDate")
        public static /* synthetic */ void getEmploymentEndDate$annotations() {
        }

        @SerialName("employmentIndustry")
        public static /* synthetic */ void getEmploymentIndustry$annotations() {
        }

        @SerialName("employmentLocation")
        public static /* synthetic */ void getEmploymentLocation$annotations() {
        }

        @SerialName("employmentStartDate")
        public static /* synthetic */ void getEmploymentStartDate$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getEmployerName() {
            return this.employerName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEmploymentLocation() {
            return this.employmentLocation;
        }

        /* renamed from: component3, reason: from getter */
        public final String getEmploymentIndustry() {
            return this.employmentIndustry;
        }

        /* renamed from: component4, reason: from getter */
        public final String getEmploymentStartDate() {
            return this.employmentStartDate;
        }

        /* renamed from: component5, reason: from getter */
        public final String getEmploymentEndDate() {
            return this.employmentEndDate;
        }

        public final EmployerDetails copy(String employerName, String employmentLocation, String employmentIndustry, String employmentStartDate, String employmentEndDate) {
            Intrinsics.checkNotNullParameter(employerName, "employerName");
            return new EmployerDetails(employerName, employmentLocation, employmentIndustry, employmentStartDate, employmentEndDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmployerDetails)) {
                return false;
            }
            EmployerDetails employerDetails = (EmployerDetails) other;
            return Intrinsics.areEqual(this.employerName, employerDetails.employerName) && Intrinsics.areEqual(this.employmentLocation, employerDetails.employmentLocation) && Intrinsics.areEqual(this.employmentIndustry, employerDetails.employmentIndustry) && Intrinsics.areEqual(this.employmentStartDate, employerDetails.employmentStartDate) && Intrinsics.areEqual(this.employmentEndDate, employerDetails.employmentEndDate);
        }

        public int hashCode() {
            int hashCode = this.employerName.hashCode() * 31;
            String str = this.employmentLocation;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.employmentIndustry;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.employmentStartDate;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.employmentEndDate;
            return hashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "EmployerDetails(employerName=" + this.employerName + ", employmentLocation=" + this.employmentLocation + ", employmentIndustry=" + this.employmentIndustry + ", employmentStartDate=" + this.employmentStartDate + ", employmentEndDate=" + this.employmentEndDate + ")";
        }

        /* compiled from: FindCheckTransferResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse$EmployerDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<EmployerDetails> serializer() {
                return FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ EmployerDetails(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.employerName = str;
            if ((i & 2) == 0) {
                this.employmentLocation = null;
            } else {
                this.employmentLocation = str2;
            }
            if ((i & 4) == 0) {
                this.employmentIndustry = null;
            } else {
                this.employmentIndustry = str3;
            }
            if ((i & 8) == 0) {
                this.employmentStartDate = null;
            } else {
                this.employmentStartDate = str4;
            }
            if ((i & 16) == 0) {
                this.employmentEndDate = null;
            } else {
                this.employmentEndDate = str5;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(EmployerDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.employerName);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.employmentLocation != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.employmentLocation);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.employmentIndustry != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.employmentIndustry);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.employmentStartDate != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.employmentStartDate);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.employmentEndDate == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.employmentEndDate);
        }

        public EmployerDetails(String employerName, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(employerName, "employerName");
            this.employerName = employerName;
            this.employmentLocation = str;
            this.employmentIndustry = str2;
            this.employmentStartDate = str3;
            this.employmentEndDate = str4;
        }

        public /* synthetic */ EmployerDetails(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }

        public final String getEmployerName() {
            return this.employerName;
        }

        public final String getEmploymentLocation() {
            return this.employmentLocation;
        }

        public final String getEmploymentIndustry() {
            return this.employmentIndustry;
        }

        public final String getEmploymentStartDate() {
            return this.employmentStartDate;
        }

        public final String getEmploymentEndDate() {
            return this.employmentEndDate;
        }
    }
}
