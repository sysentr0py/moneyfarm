package com.moneyfarm.data.publicApi.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: FindCheckTransferRequest.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/pension/FindCheckTransferRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class FindCheckTransferRequest$$serializer implements GeneratedSerializer<FindCheckTransferRequest> {
    public static final FindCheckTransferRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private FindCheckTransferRequest$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FindCheckTransferRequest$$serializer findCheckTransferRequest$$serializer = new FindCheckTransferRequest$$serializer();
        INSTANCE = findCheckTransferRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest", findCheckTransferRequest$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("isEmployerContributing", false);
        pluginGeneratedSerialDescriptor.addElement("isProviderNameManual", false);
        pluginGeneratedSerialDescriptor.addElement("pensionProviderDetails", true);
        pluginGeneratedSerialDescriptor.addElement("employerDetails", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = FindCheckTransferRequest.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FindCheckTransferRequest deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        boolean z;
        int i;
        FindCheckTransferRequest.EmployerContribution employerContribution;
        FindCheckTransferRequest.PensionProviderDetails pensionProviderDetails;
        FindCheckTransferRequest.EmployerDetails employerDetails;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = FindCheckTransferRequest.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            FindCheckTransferRequest.EmployerContribution employerContribution2 = (FindCheckTransferRequest.EmployerContribution) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            z = beginStructure.decodeBooleanElement(serialDescriptor, 1);
            FindCheckTransferRequest.PensionProviderDetails pensionProviderDetails2 = (FindCheckTransferRequest.PensionProviderDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE, null);
            employerContribution = employerContribution2;
            employerDetails = (FindCheckTransferRequest.EmployerDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE, null);
            pensionProviderDetails = pensionProviderDetails2;
            i = 15;
        } else {
            boolean z2 = true;
            z = false;
            FindCheckTransferRequest.EmployerContribution employerContribution3 = null;
            FindCheckTransferRequest.PensionProviderDetails pensionProviderDetails3 = null;
            FindCheckTransferRequest.EmployerDetails employerDetails2 = null;
            int i2 = 0;
            while (z2) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z2 = false;
                } else if (decodeElementIndex == 0) {
                    employerContribution3 = (FindCheckTransferRequest.EmployerContribution) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), employerContribution3);
                    i2 |= 1;
                } else if (decodeElementIndex == 1) {
                    z = beginStructure.decodeBooleanElement(serialDescriptor, 1);
                    i2 |= 2;
                } else if (decodeElementIndex == 2) {
                    pensionProviderDetails3 = (FindCheckTransferRequest.PensionProviderDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, FindCheckTransferRequest$PensionProviderDetails$$serializer.INSTANCE, pensionProviderDetails3);
                    i2 |= 4;
                } else {
                    if (decodeElementIndex != 3) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    employerDetails2 = (FindCheckTransferRequest.EmployerDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, FindCheckTransferRequest$EmployerDetails$$serializer.INSTANCE, employerDetails2);
                    i2 |= 8;
                }
            }
            i = i2;
            employerContribution = employerContribution3;
            pensionProviderDetails = pensionProviderDetails3;
            employerDetails = employerDetails2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new FindCheckTransferRequest(i, employerContribution, z, pensionProviderDetails, employerDetails, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FindCheckTransferRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        FindCheckTransferRequest.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
