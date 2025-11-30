package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.onfido.android.sdk.capture.analytics.IdentityInteractor;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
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

/* compiled from: TransferIsaTransferDetails.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0004%&'(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "", "type", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;", "partialTransferDetails", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;", "<init>", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;", "getPartialTransferDetails$annotations", "getPartialTransferDetails", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "PartialTransferDetails", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaTransferDetails {

    @SerializedName("partialTransferDetails")
    private final PartialTransferDetails partialTransferDetails;

    @SerializedName("type")
    private final Type type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TransferIsaTransferDetails._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails.Type", Type.values(), new String[]{IdentityInteractor.FULL_SDK_VERSION_SUFFIX, "partial"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ TransferIsaTransferDetails copy$default(TransferIsaTransferDetails transferIsaTransferDetails, Type type, PartialTransferDetails partialTransferDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            type = transferIsaTransferDetails.type;
        }
        if ((i & 2) != 0) {
            partialTransferDetails = transferIsaTransferDetails.partialTransferDetails;
        }
        return transferIsaTransferDetails.copy(type, partialTransferDetails);
    }

    @SerialName("partialTransferDetails")
    public static /* synthetic */ void getPartialTransferDetails$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final PartialTransferDetails getPartialTransferDetails() {
        return this.partialTransferDetails;
    }

    public final TransferIsaTransferDetails copy(Type type, PartialTransferDetails partialTransferDetails) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TransferIsaTransferDetails(type, partialTransferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaTransferDetails)) {
            return false;
        }
        TransferIsaTransferDetails transferIsaTransferDetails = (TransferIsaTransferDetails) other;
        return this.type == transferIsaTransferDetails.type && Intrinsics.areEqual(this.partialTransferDetails, transferIsaTransferDetails.partialTransferDetails);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        PartialTransferDetails partialTransferDetails = this.partialTransferDetails;
        return hashCode + (partialTransferDetails == null ? 0 : partialTransferDetails.hashCode());
    }

    public String toString() {
        return "TransferIsaTransferDetails(type=" + this.type + ", partialTransferDetails=" + this.partialTransferDetails + ")";
    }

    /* compiled from: TransferIsaTransferDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TransferIsaTransferDetails> serializer() {
            return TransferIsaTransferDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TransferIsaTransferDetails(int i, Type type, PartialTransferDetails partialTransferDetails, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TransferIsaTransferDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.type = type;
        this.partialTransferDetails = partialTransferDetails;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TransferIsaTransferDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.type);
        output.encodeNullableSerializableElement(serialDesc, 1, TransferIsaTransferDetails$PartialTransferDetails$$serializer.INSTANCE, self.partialTransferDetails);
    }

    public TransferIsaTransferDetails(Type type, PartialTransferDetails partialTransferDetails) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.partialTransferDetails = partialTransferDetails;
    }

    public final Type getType() {
        return this.type;
    }

    public final PartialTransferDetails getPartialTransferDetails() {
        return this.partialTransferDetails;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferIsaTransferDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Full", "Partial", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;

        @SerializedName(IdentityInteractor.FULL_SDK_VERSION_SUFFIX)
        @SerialName(IdentityInteractor.FULL_SDK_VERSION_SUFFIX)
        public static final Type Full = new Type("Full", 0);

        @SerializedName("partial")
        @SerialName("partial")
        public static final Type Partial = new Type("Partial", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Full, Partial};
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

    /* compiled from: TransferIsaTransferDetails.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0004%&'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;", "", "currentYearContributionToTransfer", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;", "previousYearContributionToTransfer", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;", "<init>", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCurrentYearContributionToTransfer$annotations", "()V", "getCurrentYearContributionToTransfer", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;", "getPreviousYearContributionToTransfer$annotations", "getPreviousYearContributionToTransfer", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "CurrentYearContributionToTransfer", "PreviousYearContributionToTransfer", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class PartialTransferDetails {

        @SerializedName("currentYearContributionToTransfer")
        private final CurrentYearContributionToTransfer currentYearContributionToTransfer;

        @SerializedName("previousYearContributionToTransfer")
        private final PreviousYearContributionToTransfer previousYearContributionToTransfer;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails$PartialTransferDetails$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = TransferIsaTransferDetails.PartialTransferDetails._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer", CurrentYearContributionToTransfer.values(), new String[]{ECommerceParamNames.TOTAL, "none"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ PartialTransferDetails copy$default(PartialTransferDetails partialTransferDetails, CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer, int i, Object obj) {
            if ((i & 1) != 0) {
                currentYearContributionToTransfer = partialTransferDetails.currentYearContributionToTransfer;
            }
            if ((i & 2) != 0) {
                previousYearContributionToTransfer = partialTransferDetails.previousYearContributionToTransfer;
            }
            return partialTransferDetails.copy(currentYearContributionToTransfer, previousYearContributionToTransfer);
        }

        @SerialName("currentYearContributionToTransfer")
        public static /* synthetic */ void getCurrentYearContributionToTransfer$annotations() {
        }

        @SerialName("previousYearContributionToTransfer")
        public static /* synthetic */ void getPreviousYearContributionToTransfer$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final CurrentYearContributionToTransfer getCurrentYearContributionToTransfer() {
            return this.currentYearContributionToTransfer;
        }

        /* renamed from: component2, reason: from getter */
        public final PreviousYearContributionToTransfer getPreviousYearContributionToTransfer() {
            return this.previousYearContributionToTransfer;
        }

        public final PartialTransferDetails copy(CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer) {
            Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "currentYearContributionToTransfer");
            Intrinsics.checkNotNullParameter(previousYearContributionToTransfer, "previousYearContributionToTransfer");
            return new PartialTransferDetails(currentYearContributionToTransfer, previousYearContributionToTransfer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartialTransferDetails)) {
                return false;
            }
            PartialTransferDetails partialTransferDetails = (PartialTransferDetails) other;
            return this.currentYearContributionToTransfer == partialTransferDetails.currentYearContributionToTransfer && Intrinsics.areEqual(this.previousYearContributionToTransfer, partialTransferDetails.previousYearContributionToTransfer);
        }

        public int hashCode() {
            return (this.currentYearContributionToTransfer.hashCode() * 31) + this.previousYearContributionToTransfer.hashCode();
        }

        public String toString() {
            return "PartialTransferDetails(currentYearContributionToTransfer=" + this.currentYearContributionToTransfer + ", previousYearContributionToTransfer=" + this.previousYearContributionToTransfer + ")";
        }

        /* compiled from: TransferIsaTransferDetails.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PartialTransferDetails> serializer() {
                return TransferIsaTransferDetails$PartialTransferDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PartialTransferDetails(int i, CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, TransferIsaTransferDetails$PartialTransferDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.currentYearContributionToTransfer = currentYearContributionToTransfer;
            this.previousYearContributionToTransfer = previousYearContributionToTransfer;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(PartialTransferDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.currentYearContributionToTransfer);
            output.encodeSerializableElement(serialDesc, 1, TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE, self.previousYearContributionToTransfer);
        }

        public PartialTransferDetails(CurrentYearContributionToTransfer currentYearContributionToTransfer, PreviousYearContributionToTransfer previousYearContributionToTransfer) {
            Intrinsics.checkNotNullParameter(currentYearContributionToTransfer, "currentYearContributionToTransfer");
            Intrinsics.checkNotNullParameter(previousYearContributionToTransfer, "previousYearContributionToTransfer");
            this.currentYearContributionToTransfer = currentYearContributionToTransfer;
            this.previousYearContributionToTransfer = previousYearContributionToTransfer;
        }

        public final CurrentYearContributionToTransfer getCurrentYearContributionToTransfer() {
            return this.currentYearContributionToTransfer;
        }

        public final PreviousYearContributionToTransfer getPreviousYearContributionToTransfer() {
            return this.previousYearContributionToTransfer;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TransferIsaTransferDetails.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$CurrentYearContributionToTransfer;", "", "<init>", "(Ljava/lang/String;I)V", "Total", "None", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class CurrentYearContributionToTransfer {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ CurrentYearContributionToTransfer[] $VALUES;

            @SerializedName(ECommerceParamNames.TOTAL)
            @SerialName(ECommerceParamNames.TOTAL)
            public static final CurrentYearContributionToTransfer Total = new CurrentYearContributionToTransfer("Total", 0);

            @SerializedName("none")
            @SerialName("none")
            public static final CurrentYearContributionToTransfer None = new CurrentYearContributionToTransfer("None", 1);

            private static final /* synthetic */ CurrentYearContributionToTransfer[] $values() {
                return new CurrentYearContributionToTransfer[]{Total, None};
            }

            public static EnumEntries<CurrentYearContributionToTransfer> getEntries() {
                return $ENTRIES;
            }

            public static CurrentYearContributionToTransfer valueOf(String str) {
                return (CurrentYearContributionToTransfer) Enum.valueOf(CurrentYearContributionToTransfer.class, str);
            }

            public static CurrentYearContributionToTransfer[] values() {
                return (CurrentYearContributionToTransfer[]) $VALUES.clone();
            }

            private CurrentYearContributionToTransfer(String str, int i) {
            }

            static {
                CurrentYearContributionToTransfer[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* compiled from: TransferIsaTransferDetails.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;", "", "type", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "getAmount$annotations", "getAmount", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class PreviousYearContributionToTransfer {

            @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            private final Number amount;

            @SerializedName("type")
            private final Type type;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer.Type", Type.values(), new String[]{ECommerceParamNames.TOTAL, "partial", "none"}, new Annotation[][]{null, null, null}, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ PreviousYearContributionToTransfer copy$default(PreviousYearContributionToTransfer previousYearContributionToTransfer, Type type, Number number, int i, Object obj) {
                if ((i & 1) != 0) {
                    type = previousYearContributionToTransfer.type;
                }
                if ((i & 2) != 0) {
                    number = previousYearContributionToTransfer.amount;
                }
                return previousYearContributionToTransfer.copy(type, number);
            }

            @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            public static /* synthetic */ void getAmount$annotations() {
            }

            @SerialName("type")
            public static /* synthetic */ void getType$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final Type getType() {
                return this.type;
            }

            /* renamed from: component2, reason: from getter */
            public final Number getAmount() {
                return this.amount;
            }

            public final PreviousYearContributionToTransfer copy(Type type, Number amount) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new PreviousYearContributionToTransfer(type, amount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreviousYearContributionToTransfer)) {
                    return false;
                }
                PreviousYearContributionToTransfer previousYearContributionToTransfer = (PreviousYearContributionToTransfer) other;
                return this.type == previousYearContributionToTransfer.type && Intrinsics.areEqual(this.amount, previousYearContributionToTransfer.amount);
            }

            public int hashCode() {
                int hashCode = this.type.hashCode() * 31;
                Number number = this.amount;
                return hashCode + (number == null ? 0 : number.hashCode());
            }

            public String toString() {
                return "PreviousYearContributionToTransfer(type=" + this.type + ", amount=" + this.amount + ")";
            }

            /* compiled from: TransferIsaTransferDetails.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<PreviousYearContributionToTransfer> serializer() {
                    return TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ PreviousYearContributionToTransfer(int i, Type type, Number number, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE.getDescriptor());
                }
                this.type = type;
                this.amount = number;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(PreviousYearContributionToTransfer self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.amount);
            }

            public PreviousYearContributionToTransfer(Type type, Number number) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.type = type;
                this.amount = number;
            }

            public final Type getType() {
                return this.type;
            }

            public final Number getAmount() {
                return this.amount;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: TransferIsaTransferDetails.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Total", "Partial", "None", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Type {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Type[] $VALUES;

                @SerializedName(ECommerceParamNames.TOTAL)
                @SerialName(ECommerceParamNames.TOTAL)
                public static final Type Total = new Type("Total", 0);

                @SerializedName("partial")
                @SerialName("partial")
                public static final Type Partial = new Type("Partial", 1);

                @SerializedName("none")
                @SerialName("none")
                public static final Type None = new Type("None", 2);

                private static final /* synthetic */ Type[] $values() {
                    return new Type[]{Total, Partial, None};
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
        }
    }
}
