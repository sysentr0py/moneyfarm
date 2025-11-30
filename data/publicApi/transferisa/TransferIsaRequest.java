package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* compiled from: TransferIsa.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "", "source", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", FirebaseAnalytics.Param.DESTINATION, "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;", "transferDetails", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "<init>", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSource$annotations", "()V", "getSource", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaSource;", "getDestination$annotations", "getDestination", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaDestination;", "getTransferDetails$annotations", "getTransferDetails", "()Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    private final TransferIsaDestination destination;

    @SerializedName("source")
    private final TransferIsaSource source;

    @SerializedName("transferDetails")
    private final TransferIsaTransferDetails transferDetails;

    public static /* synthetic */ TransferIsaRequest copy$default(TransferIsaRequest transferIsaRequest, TransferIsaSource transferIsaSource, TransferIsaDestination transferIsaDestination, TransferIsaTransferDetails transferIsaTransferDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            transferIsaSource = transferIsaRequest.source;
        }
        if ((i & 2) != 0) {
            transferIsaDestination = transferIsaRequest.destination;
        }
        if ((i & 4) != 0) {
            transferIsaTransferDetails = transferIsaRequest.transferDetails;
        }
        return transferIsaRequest.copy(transferIsaSource, transferIsaDestination, transferIsaTransferDetails);
    }

    @SerialName(FirebaseAnalytics.Param.DESTINATION)
    public static /* synthetic */ void getDestination$annotations() {
    }

    @SerialName("source")
    public static /* synthetic */ void getSource$annotations() {
    }

    @SerialName("transferDetails")
    public static /* synthetic */ void getTransferDetails$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final TransferIsaSource getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final TransferIsaDestination getDestination() {
        return this.destination;
    }

    /* renamed from: component3, reason: from getter */
    public final TransferIsaTransferDetails getTransferDetails() {
        return this.transferDetails;
    }

    public final TransferIsaRequest copy(TransferIsaSource source, TransferIsaDestination destination, TransferIsaTransferDetails transferDetails) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        return new TransferIsaRequest(source, destination, transferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaRequest)) {
            return false;
        }
        TransferIsaRequest transferIsaRequest = (TransferIsaRequest) other;
        return Intrinsics.areEqual(this.source, transferIsaRequest.source) && Intrinsics.areEqual(this.destination, transferIsaRequest.destination) && Intrinsics.areEqual(this.transferDetails, transferIsaRequest.transferDetails);
    }

    public int hashCode() {
        return (((this.source.hashCode() * 31) + this.destination.hashCode()) * 31) + this.transferDetails.hashCode();
    }

    public String toString() {
        return "TransferIsaRequest(source=" + this.source + ", destination=" + this.destination + ", transferDetails=" + this.transferDetails + ")";
    }

    /* compiled from: TransferIsa.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TransferIsaRequest> serializer() {
            return TransferIsaRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TransferIsaRequest(int i, TransferIsaSource transferIsaSource, TransferIsaDestination transferIsaDestination, TransferIsaTransferDetails transferIsaTransferDetails, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, TransferIsaRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.source = transferIsaSource;
        this.destination = transferIsaDestination;
        this.transferDetails = transferIsaTransferDetails;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TransferIsaRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, TransferIsaSource$$serializer.INSTANCE, self.source);
        output.encodeSerializableElement(serialDesc, 1, TransferIsaDestination$$serializer.INSTANCE, self.destination);
        output.encodeSerializableElement(serialDesc, 2, TransferIsaTransferDetails$$serializer.INSTANCE, self.transferDetails);
    }

    public TransferIsaRequest(TransferIsaSource source, TransferIsaDestination destination, TransferIsaTransferDetails transferDetails) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        this.source = source;
        this.destination = destination;
        this.transferDetails = transferDetails;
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
}
