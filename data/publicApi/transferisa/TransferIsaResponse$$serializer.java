package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TransferIsa.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/transferisa/TransferIsaResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class TransferIsaResponse$$serializer implements GeneratedSerializer<TransferIsaResponse> {
    public static final TransferIsaResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TransferIsaResponse$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TransferIsaResponse$$serializer transferIsaResponse$$serializer = new TransferIsaResponse$$serializer();
        INSTANCE = transferIsaResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse", transferIsaResponse$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("source", false);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.DESTINATION, false);
        pluginGeneratedSerialDescriptor.addElement("transferDetails", false);
        pluginGeneratedSerialDescriptor.addElement("transferForm", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = TransferIsaResponse.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), TransferIsaSource$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(TransferIsaDestination$$serializer.INSTANCE), TransferIsaTransferDetails$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(TransferIsaResponse$TransferForm$$serializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0073. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final TransferIsaResponse deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        TransferIsaTransferDetails transferIsaTransferDetails;
        TransferIsaResponse.TransferForm transferForm;
        TransferIsaSource transferIsaSource;
        TransferIsaDestination transferIsaDestination;
        String str;
        TransferIsaResponse.Status status;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = TransferIsaResponse.$childSerializers;
        String str2 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            TransferIsaResponse.Status status2 = (TransferIsaResponse.Status) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            TransferIsaSource transferIsaSource2 = (TransferIsaSource) beginStructure.decodeSerializableElement(serialDescriptor, 2, TransferIsaSource$$serializer.INSTANCE, null);
            TransferIsaDestination transferIsaDestination2 = (TransferIsaDestination) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, TransferIsaDestination$$serializer.INSTANCE, null);
            TransferIsaTransferDetails transferIsaTransferDetails2 = (TransferIsaTransferDetails) beginStructure.decodeSerializableElement(serialDescriptor, 4, TransferIsaTransferDetails$$serializer.INSTANCE, null);
            status = status2;
            str = decodeStringElement;
            transferForm = (TransferIsaResponse.TransferForm) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, TransferIsaResponse$TransferForm$$serializer.INSTANCE, null);
            transferIsaDestination = transferIsaDestination2;
            transferIsaTransferDetails = transferIsaTransferDetails2;
            transferIsaSource = transferIsaSource2;
            i = 63;
        } else {
            boolean z = true;
            int i2 = 0;
            TransferIsaResponse.Status status3 = null;
            TransferIsaSource transferIsaSource3 = null;
            TransferIsaDestination transferIsaDestination3 = null;
            TransferIsaTransferDetails transferIsaTransferDetails3 = null;
            TransferIsaResponse.TransferForm transferForm2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                    case 0:
                        str2 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 |= 1;
                    case 1:
                        status3 = (TransferIsaResponse.Status) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), status3);
                        i2 |= 2;
                    case 2:
                        transferIsaSource3 = (TransferIsaSource) beginStructure.decodeSerializableElement(serialDescriptor, 2, TransferIsaSource$$serializer.INSTANCE, transferIsaSource3);
                        i2 |= 4;
                    case 3:
                        transferIsaDestination3 = (TransferIsaDestination) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, TransferIsaDestination$$serializer.INSTANCE, transferIsaDestination3);
                        i2 |= 8;
                    case 4:
                        transferIsaTransferDetails3 = (TransferIsaTransferDetails) beginStructure.decodeSerializableElement(serialDescriptor, 4, TransferIsaTransferDetails$$serializer.INSTANCE, transferIsaTransferDetails3);
                        i2 |= 16;
                    case 5:
                        transferForm2 = (TransferIsaResponse.TransferForm) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, TransferIsaResponse$TransferForm$$serializer.INSTANCE, transferForm2);
                        i2 |= 32;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            transferIsaTransferDetails = transferIsaTransferDetails3;
            transferForm = transferForm2;
            transferIsaSource = transferIsaSource3;
            transferIsaDestination = transferIsaDestination3;
            str = str2;
            status = status3;
            i = i2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new TransferIsaResponse(i, str, status, transferIsaSource, transferIsaDestination, transferIsaTransferDetails, transferForm, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TransferIsaResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        TransferIsaResponse.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
