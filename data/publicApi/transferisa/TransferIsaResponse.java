package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* compiled from: TransferIsa.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0004<=>?B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fBW\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003JK\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0011HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010$R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010'¨\u0006@"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "", "id", "", "status", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;", "source", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;", "transferDetails", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "transferForm", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;", "getSource$annotations", "getSource", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", "getDestination$annotations", "getDestination", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;", "getTransferDetails$annotations", "getTransferDetails", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "getTransferForm$annotations", "getTransferForm", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "TransferForm", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaResponse {

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    private final TransferIsaDestination destination;

    @SerializedName("id")
    private final String id;

    @SerializedName("source")
    private final TransferIsaSource source;

    @SerializedName("status")
    private final Status status;

    @SerializedName("transferDetails")
    private final TransferIsaTransferDetails transferDetails;

    @SerializedName("transferForm")
    private final TransferForm transferForm;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TransferIsaResponse._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse.Status", Status.values(), new String[]{"requested", "awaiting-funds", "processing-funds", "completed", "cancelled"}, new Annotation[][]{null, null, null, null, null}, null);
    }

    public static /* synthetic */ TransferIsaResponse copy$default(TransferIsaResponse transferIsaResponse, String str, Status status, TransferIsaSource transferIsaSource, TransferIsaDestination transferIsaDestination, TransferIsaTransferDetails transferIsaTransferDetails, TransferForm transferForm, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaResponse.id;
        }
        if ((i & 2) != 0) {
            status = transferIsaResponse.status;
        }
        if ((i & 4) != 0) {
            transferIsaSource = transferIsaResponse.source;
        }
        if ((i & 8) != 0) {
            transferIsaDestination = transferIsaResponse.destination;
        }
        if ((i & 16) != 0) {
            transferIsaTransferDetails = transferIsaResponse.transferDetails;
        }
        if ((i & 32) != 0) {
            transferForm = transferIsaResponse.transferForm;
        }
        TransferIsaTransferDetails transferIsaTransferDetails2 = transferIsaTransferDetails;
        TransferForm transferForm2 = transferForm;
        return transferIsaResponse.copy(str, status, transferIsaSource, transferIsaDestination, transferIsaTransferDetails2, transferForm2);
    }

    @SerialName(FirebaseAnalytics.Param.DESTINATION)
    public static /* synthetic */ void getDestination$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("source")
    public static /* synthetic */ void getSource$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    @SerialName("transferDetails")
    public static /* synthetic */ void getTransferDetails$annotations() {
    }

    @SerialName("transferForm")
    public static /* synthetic */ void getTransferForm$annotations() {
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
    public final TransferIsaSource getSource() {
        return this.source;
    }

    /* renamed from: component4, reason: from getter */
    public final TransferIsaDestination getDestination() {
        return this.destination;
    }

    /* renamed from: component5, reason: from getter */
    public final TransferIsaTransferDetails getTransferDetails() {
        return this.transferDetails;
    }

    /* renamed from: component6, reason: from getter */
    public final TransferForm getTransferForm() {
        return this.transferForm;
    }

    public final TransferIsaResponse copy(String id, Status status, TransferIsaSource source, TransferIsaDestination destination, TransferIsaTransferDetails transferDetails, TransferForm transferForm) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        return new TransferIsaResponse(id, status, source, destination, transferDetails, transferForm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaResponse)) {
            return false;
        }
        TransferIsaResponse transferIsaResponse = (TransferIsaResponse) other;
        return Intrinsics.areEqual(this.id, transferIsaResponse.id) && this.status == transferIsaResponse.status && Intrinsics.areEqual(this.source, transferIsaResponse.source) && Intrinsics.areEqual(this.destination, transferIsaResponse.destination) && Intrinsics.areEqual(this.transferDetails, transferIsaResponse.transferDetails) && Intrinsics.areEqual(this.transferForm, transferIsaResponse.transferForm);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        Status status = this.status;
        int hashCode2 = (((hashCode + (status == null ? 0 : status.hashCode())) * 31) + this.source.hashCode()) * 31;
        TransferIsaDestination transferIsaDestination = this.destination;
        int hashCode3 = (((hashCode2 + (transferIsaDestination == null ? 0 : transferIsaDestination.hashCode())) * 31) + this.transferDetails.hashCode()) * 31;
        TransferForm transferForm = this.transferForm;
        return hashCode3 + (transferForm != null ? transferForm.hashCode() : 0);
    }

    public String toString() {
        return "TransferIsaResponse(id=" + this.id + ", status=" + this.status + ", source=" + this.source + ", destination=" + this.destination + ", transferDetails=" + this.transferDetails + ", transferForm=" + this.transferForm + ")";
    }

    /* compiled from: TransferIsa.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TransferIsaResponse> serializer() {
            return TransferIsaResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TransferIsaResponse(int i, String str, Status status, TransferIsaSource transferIsaSource, TransferIsaDestination transferIsaDestination, TransferIsaTransferDetails transferIsaTransferDetails, TransferForm transferForm, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, TransferIsaResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.status = status;
        this.source = transferIsaSource;
        this.destination = transferIsaDestination;
        this.transferDetails = transferIsaTransferDetails;
        this.transferForm = transferForm;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TransferIsaResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 2, TransferIsaSource$$serializer.INSTANCE, self.source);
        output.encodeNullableSerializableElement(serialDesc, 3, TransferIsaDestination$$serializer.INSTANCE, self.destination);
        output.encodeSerializableElement(serialDesc, 4, TransferIsaTransferDetails$$serializer.INSTANCE, self.transferDetails);
        output.encodeNullableSerializableElement(serialDesc, 5, TransferIsaResponse$TransferForm$$serializer.INSTANCE, self.transferForm);
    }

    public TransferIsaResponse(String id, Status status, TransferIsaSource source, TransferIsaDestination transferIsaDestination, TransferIsaTransferDetails transferDetails, TransferForm transferForm) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        this.id = id;
        this.status = status;
        this.source = source;
        this.destination = transferIsaDestination;
        this.transferDetails = transferDetails;
        this.transferForm = transferForm;
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final TransferIsaSource getSource() {
        return this.source;
    }

    public final TransferIsaDestination getDestination() {
        return this.destination;
    }

    public final TransferIsaTransferDetails getTransferDetails() {
        return this.transferDetails;
    }

    public final TransferForm getTransferForm() {
        return this.transferForm;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferIsa.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Requested", "AwaitingFunds", "ProcessingFunds", "Completed", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        @SerializedName("requested")
        @SerialName("requested")
        public static final Status Requested = new Status("Requested", 0);

        @SerializedName("awaiting-funds")
        @SerialName("awaiting-funds")
        public static final Status AwaitingFunds = new Status("AwaitingFunds", 1);

        @SerializedName("processing-funds")
        @SerialName("processing-funds")
        public static final Status ProcessingFunds = new Status("ProcessingFunds", 2);

        @SerializedName("completed")
        @SerialName("completed")
        public static final Status Completed = new Status("Completed", 3);

        @SerializedName("cancelled")
        @SerialName("cancelled")
        public static final Status Cancelled = new Status("Cancelled", 4);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Requested, AwaitingFunds, ProcessingFunds, Completed, Cancelled};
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

    /* compiled from: TransferIsa.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;", "", "documentKey", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDocumentKey$annotations", "()V", "getDocumentKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class TransferForm {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("documentKey")
        private final String documentKey;

        public static /* synthetic */ TransferForm copy$default(TransferForm transferForm, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = transferForm.documentKey;
            }
            return transferForm.copy(str);
        }

        @SerialName("documentKey")
        public static /* synthetic */ void getDocumentKey$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getDocumentKey() {
            return this.documentKey;
        }

        public final TransferForm copy(String documentKey) {
            Intrinsics.checkNotNullParameter(documentKey, "documentKey");
            return new TransferForm(documentKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TransferForm) && Intrinsics.areEqual(this.documentKey, ((TransferForm) other).documentKey);
        }

        public int hashCode() {
            return this.documentKey.hashCode();
        }

        public String toString() {
            return "TransferForm(documentKey=" + this.documentKey + ")";
        }

        /* compiled from: TransferIsa.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse$TransferForm;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<TransferForm> serializer() {
                return TransferIsaResponse$TransferForm$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TransferForm(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TransferIsaResponse$TransferForm$$serializer.INSTANCE.getDescriptor());
            }
            this.documentKey = str;
        }

        public TransferForm(String documentKey) {
            Intrinsics.checkNotNullParameter(documentKey, "documentKey");
            this.documentKey = documentKey;
        }

        public final String getDocumentKey() {
            return this.documentKey;
        }
    }
}
