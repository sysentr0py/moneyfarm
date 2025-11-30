package com.moneyfarm.data.publicApi.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* compiled from: TransferIsaTransferDetails.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails.PartialTransferDetails.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaTransferDetails$PartialTransferDetails;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class TransferIsaTransferDetails$PartialTransferDetails$$serializer implements GeneratedSerializer<TransferIsaTransferDetails.PartialTransferDetails> {
    public static final TransferIsaTransferDetails$PartialTransferDetails$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TransferIsaTransferDetails$PartialTransferDetails$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TransferIsaTransferDetails$PartialTransferDetails$$serializer transferIsaTransferDetails$PartialTransferDetails$$serializer = new TransferIsaTransferDetails$PartialTransferDetails$$serializer();
        INSTANCE = transferIsaTransferDetails$PartialTransferDetails$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.transferisa.TransferIsaTransferDetails.PartialTransferDetails", transferIsaTransferDetails$PartialTransferDetails$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("currentYearContributionToTransfer", false);
        pluginGeneratedSerialDescriptor.addElement("previousYearContributionToTransfer", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = TransferIsaTransferDetails.PartialTransferDetails.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TransferIsaTransferDetails.PartialTransferDetails deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer currentYearContributionToTransfer;
        TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer previousYearContributionToTransfer;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = TransferIsaTransferDetails.PartialTransferDetails.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            currentYearContributionToTransfer = (TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            previousYearContributionToTransfer = (TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer) beginStructure.decodeSerializableElement(serialDescriptor, 1, TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer currentYearContributionToTransfer2 = null;
            TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer previousYearContributionToTransfer2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    currentYearContributionToTransfer2 = (TransferIsaTransferDetails.PartialTransferDetails.CurrentYearContributionToTransfer) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), currentYearContributionToTransfer2);
                    i2 |= 1;
                } else {
                    if (decodeElementIndex != 1) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    previousYearContributionToTransfer2 = (TransferIsaTransferDetails.PartialTransferDetails.PreviousYearContributionToTransfer) beginStructure.decodeSerializableElement(serialDescriptor, 1, TransferIsaTransferDetails$PartialTransferDetails$PreviousYearContributionToTransfer$$serializer.INSTANCE, previousYearContributionToTransfer2);
                    i2 |= 2;
                }
            }
            currentYearContributionToTransfer = currentYearContributionToTransfer2;
            previousYearContributionToTransfer = previousYearContributionToTransfer2;
            i = i2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new TransferIsaTransferDetails.PartialTransferDetails(i, currentYearContributionToTransfer, previousYearContributionToTransfer, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TransferIsaTransferDetails.PartialTransferDetails value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        TransferIsaTransferDetails.PartialTransferDetails.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
