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

/* compiled from: FindCheckTransferRequest.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0005./012B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\rHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0002\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0004\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "", "isEmployerContributing", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;", "isProviderNameManual", "", "pensionProviderDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "employerDetails", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;", "<init>", "(Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;ZLcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;ZLcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "isEmployerContributing$annotations", "()V", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;", "isProviderNameManual$annotations", "()Z", "getPensionProviderDetails$annotations", "getPensionProviderDetails", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "getEmployerDetails$annotations", "getEmployerDetails", "()Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "EmployerContribution", "PensionProviderDetails", "EmployerDetails", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class FindCheckTransferRequest {

    @SerializedName("employerDetails")
    private final EmployerDetails employerDetails;

    @SerializedName("isEmployerContributing")
    private final EmployerContribution isEmployerContributing;

    @SerializedName("isProviderNameManual")
    private final boolean isProviderNameManual;

    @SerializedName("pensionProviderDetails")
    private final PensionProviderDetails pensionProviderDetails;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = FindCheckTransferRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest.EmployerContribution", EmployerContribution.values(), new String[]{BooleanUtils.YES, "no"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ FindCheckTransferRequest copy$default(FindCheckTransferRequest findCheckTransferRequest, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            employerContribution = findCheckTransferRequest.isEmployerContributing;
        }
        if ((i & 2) != 0) {
            z = findCheckTransferRequest.isProviderNameManual;
        }
        if ((i & 4) != 0) {
            pensionProviderDetails = findCheckTransferRequest.pensionProviderDetails;
        }
        if ((i & 8) != 0) {
            employerDetails = findCheckTransferRequest.employerDetails;
        }
        return findCheckTransferRequest.copy(employerContribution, z, pensionProviderDetails, employerDetails);
    }

    @SerialName("employerDetails")
    public static /* synthetic */ void getEmployerDetails$annotations() {
    }

    @SerialName("pensionProviderDetails")
    public static /* synthetic */ void getPensionProviderDetails$annotations() {
    }

    @SerialName("isEmployerContributing")
    public static /* synthetic */ void isEmployerContributing$annotations() {
    }

    @SerialName("isProviderNameManual")
    public static /* synthetic */ void isProviderNameManual$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final EmployerContribution getIsEmployerContributing() {
        return this.isEmployerContributing;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsProviderNameManual() {
        return this.isProviderNameManual;
    }

    /* renamed from: component3, reason: from getter */
    public final PensionProviderDetails getPensionProviderDetails() {
        return this.pensionProviderDetails;
    }

    /* renamed from: component4, reason: from getter */
    public final EmployerDetails getEmployerDetails() {
        return this.employerDetails;
    }

    public final FindCheckTransferRequest copy(EmployerContribution isEmployerContributing, boolean isProviderNameManual, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        return new FindCheckTransferRequest(isEmployerContributing, isProviderNameManual, pensionProviderDetails, employerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindCheckTransferRequest)) {
            return false;
        }
        FindCheckTransferRequest findCheckTransferRequest = (FindCheckTransferRequest) other;
        return this.isEmployerContributing == findCheckTransferRequest.isEmployerContributing && this.isProviderNameManual == findCheckTransferRequest.isProviderNameManual && Intrinsics.areEqual(this.pensionProviderDetails, findCheckTransferRequest.pensionProviderDetails) && Intrinsics.areEqual(this.employerDetails, findCheckTransferRequest.employerDetails);
    }

    public int hashCode() {
        int hashCode = ((this.isEmployerContributing.hashCode() * 31) + Boolean.hashCode(this.isProviderNameManual)) * 31;
        PensionProviderDetails pensionProviderDetails = this.pensionProviderDetails;
        int hashCode2 = (hashCode + (pensionProviderDetails == null ? 0 : pensionProviderDetails.hashCode())) * 31;
        EmployerDetails employerDetails = this.employerDetails;
        return hashCode2 + (employerDetails != null ? employerDetails.hashCode() : 0);
    }

    public String toString() {
        return "FindCheckTransferRequest(isEmployerContributing=" + this.isEmployerContributing + ", isProviderNameManual=" + this.isProviderNameManual + ", pensionProviderDetails=" + this.pensionProviderDetails + ", employerDetails=" + this.employerDetails + ")";
    }

    /* compiled from: FindCheckTransferRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FindCheckTransferRequest> serializer() {
            return FindCheckTransferRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FindCheckTransferRequest(int i, EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, FindCheckTransferRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.isEmployerContributing = employerContribution;
        this.isProviderNameManual = z;
        if ((i & 4) == 0) {
            this.pensionProviderDetails = null;
        } else {
            this.pensionProviderDetails = pensionProviderDetails;
        }
        if ((i & 8) == 0) {
            this.employerDetails = null;
        } else {
            this.employerDetails = employerDetails;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(FindCheckTransferRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.isEmployerContributing);
        output.encodeBooleanElement(serialDesc, 1, self.isProviderNameManual);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.pensionProviderDetails != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE, self.pensionProviderDetails);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.employerDetails == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE, self.employerDetails);
    }

    public FindCheckTransferRequest(EmployerContribution isEmployerContributing, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails) {
        Intrinsics.checkNotNullParameter(isEmployerContributing, "isEmployerContributing");
        this.isEmployerContributing = isEmployerContributing;
        this.isProviderNameManual = z;
        this.pensionProviderDetails = pensionProviderDetails;
        this.employerDetails = employerDetails;
    }

    public /* synthetic */ FindCheckTransferRequest(EmployerContribution employerContribution, boolean z, PensionProviderDetails pensionProviderDetails, EmployerDetails employerDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(employerContribution, z, (i & 4) != 0 ? null : pensionProviderDetails, (i & 8) != 0 ? null : employerDetails);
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
    /* compiled from: FindCheckTransferRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerContribution;", "", "<init>", "(Ljava/lang/String;I)V", "YES", "NO", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

    /* compiled from: FindCheckTransferRequest.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "", "pensionProvider", "", "policyReference", "estimatedPensionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPensionProvider$annotations", "()V", "getPensionProvider", "()Ljava/lang/String;", "getPolicyReference$annotations", "getPolicyReference", "getEstimatedPensionValue$annotations", "getEstimatedPensionValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

        /* compiled from: FindCheckTransferRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$PensionProviderDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PensionProviderDetails> serializer() {
                return FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PensionProviderDetails(int i, String str, String str2, Double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE.getDescriptor());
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

    /* compiled from: FindCheckTransferRequest.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00060"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;", "", "employerName", "", "employmentLocation", "employmentIndustry", "employmentStartDate", "employmentEndDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEmployerName$annotations", "()V", "getEmployerName", "()Ljava/lang/String;", "getEmploymentLocation$annotations", "getEmploymentLocation", "getEmploymentIndustry$annotations", "getEmploymentIndustry", "getEmploymentStartDate$annotations", "getEmploymentStartDate", "getEmploymentEndDate$annotations", "getEmploymentEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

        /* compiled from: FindCheckTransferRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest$EmployerDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<EmployerDetails> serializer() {
                return FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ EmployerDetails(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE.getDescriptor());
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
