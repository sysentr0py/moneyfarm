package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* compiled from: TransferIsa.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/transferisa/TransferIsaRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class TransferIsaRequest$$serializer implements GeneratedSerializer<TransferIsaRequest> {
    public static final TransferIsaRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TransferIsaRequest$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TransferIsaRequest$$serializer transferIsaRequest$$serializer = new TransferIsaRequest$$serializer();
        INSTANCE = transferIsaRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.transferisa.TransferIsaRequest", transferIsaRequest$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("source", false);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.DESTINATION, false);
        pluginGeneratedSerialDescriptor.addElement("transferDetails", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{TransferIsaSource$$serializer.INSTANCE, TransferIsaDestination$$serializer.INSTANCE, TransferIsaTransferDetails$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TransferIsaRequest deserialize(Decoder decoder) {
        int i;
        TransferIsaSource transferIsaSource;
        TransferIsaDestination transferIsaDestination;
        TransferIsaTransferDetails transferIsaTransferDetails;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        TransferIsaSource transferIsaSource2 = null;
        if (beginStructure.decodeSequentially()) {
            TransferIsaSource transferIsaSource3 = (TransferIsaSource) beginStructure.decodeSerializableElement(serialDescriptor, 0, TransferIsaSource$$serializer.INSTANCE, null);
            TransferIsaDestination transferIsaDestination2 = (TransferIsaDestination) beginStructure.decodeSerializableElement(serialDescriptor, 1, TransferIsaDestination$$serializer.INSTANCE, null);
            transferIsaSource = transferIsaSource3;
            transferIsaTransferDetails = (TransferIsaTransferDetails) beginStructure.decodeSerializableElement(serialDescriptor, 2, TransferIsaTransferDetails$$serializer.INSTANCE, null);
            transferIsaDestination = transferIsaDestination2;
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            TransferIsaDestination transferIsaDestination3 = null;
            TransferIsaTransferDetails transferIsaTransferDetails2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    transferIsaSource2 = (TransferIsaSource) beginStructure.decodeSerializableElement(serialDescriptor, 0, TransferIsaSource$$serializer.INSTANCE, transferIsaSource2);
                    i2 |= 1;
                } else if (decodeElementIndex == 1) {
                    transferIsaDestination3 = (TransferIsaDestination) beginStructure.decodeSerializableElement(serialDescriptor, 1, TransferIsaDestination$$serializer.INSTANCE, transferIsaDestination3);
                    i2 |= 2;
                } else {
                    if (decodeElementIndex != 2) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    transferIsaTransferDetails2 = (TransferIsaTransferDetails) beginStructure.decodeSerializableElement(serialDescriptor, 2, TransferIsaTransferDetails$$serializer.INSTANCE, transferIsaTransferDetails2);
                    i2 |= 4;
                }
            }
            i = i2;
            transferIsaSource = transferIsaSource2;
            transferIsaDestination = transferIsaDestination3;
            transferIsaTransferDetails = transferIsaTransferDetails2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new TransferIsaRequest(i, transferIsaSource, transferIsaDestination, transferIsaTransferDetails, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TransferIsaRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        TransferIsaRequest.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
