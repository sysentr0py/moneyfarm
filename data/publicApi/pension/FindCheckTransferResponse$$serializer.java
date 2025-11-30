package com.moneyfarm.data.publicApi.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse;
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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: FindCheckTransferResponse.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/pension/FindCheckTransferResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class FindCheckTransferResponse$$serializer implements GeneratedSerializer<FindCheckTransferResponse> {
    public static final FindCheckTransferResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private FindCheckTransferResponse$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FindCheckTransferResponse$$serializer findCheckTransferResponse$$serializer = new FindCheckTransferResponse$$serializer();
        INSTANCE = findCheckTransferResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse", findCheckTransferResponse$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("cancellationReason", true);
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
        lazyArr = FindCheckTransferResponse.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, lazyArr[1].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[3].getValue(), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0080. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final FindCheckTransferResponse deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        FindCheckTransferResponse.EmployerDetails employerDetails;
        int i;
        FindCheckTransferResponse.Status status;
        FindCheckTransferResponse.EmployerContribution employerContribution;
        FindCheckTransferResponse.PensionProviderDetails pensionProviderDetails;
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = FindCheckTransferResponse.$childSerializers;
        int i2 = 6;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            FindCheckTransferResponse.Status status2 = (FindCheckTransferResponse.Status) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            String str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            FindCheckTransferResponse.EmployerContribution employerContribution2 = (FindCheckTransferResponse.EmployerContribution) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(serialDescriptor, 4);
            FindCheckTransferResponse.PensionProviderDetails pensionProviderDetails2 = (FindCheckTransferResponse.PensionProviderDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE, null);
            employerContribution = employerContribution2;
            str = decodeStringElement;
            employerDetails = (FindCheckTransferResponse.EmployerDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE, null);
            pensionProviderDetails = pensionProviderDetails2;
            z = decodeBooleanElement;
            str2 = str3;
            status = status2;
            i = 127;
        } else {
            boolean z2 = true;
            boolean z3 = false;
            FindCheckTransferResponse.EmployerDetails employerDetails2 = null;
            String str4 = null;
            FindCheckTransferResponse.Status status3 = null;
            String str5 = null;
            FindCheckTransferResponse.EmployerContribution employerContribution3 = null;
            int i3 = 0;
            FindCheckTransferResponse.PensionProviderDetails pensionProviderDetails3 = null;
            while (z2) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z2 = false;
                    case 0:
                        str4 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        i2 = 6;
                    case 1:
                        status3 = (FindCheckTransferResponse.Status) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), status3);
                        i3 |= 2;
                        i2 = 6;
                    case 2:
                        str5 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str5);
                        i3 |= 4;
                        i2 = 6;
                    case 3:
                        employerContribution3 = (FindCheckTransferResponse.EmployerContribution) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), employerContribution3);
                        i3 |= 8;
                    case 4:
                        z3 = beginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i3 |= 16;
                    case 5:
                        pensionProviderDetails3 = (FindCheckTransferResponse.PensionProviderDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, FindCheckTransferResponse$PensionProviderDetails$$serializer.INSTANCE, pensionProviderDetails3);
                        i3 |= 32;
                    case 6:
                        employerDetails2 = (FindCheckTransferResponse.EmployerDetails) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, FindCheckTransferResponse$EmployerDetails$$serializer.INSTANCE, employerDetails2);
                        i3 |= 64;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            employerDetails = employerDetails2;
            i = i3;
            status = status3;
            employerContribution = employerContribution3;
            pensionProviderDetails = pensionProviderDetails3;
            str = str4;
            str2 = str5;
            z = z3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new FindCheckTransferResponse(i, str, status, str2, employerContribution, z, pensionProviderDetails, employerDetails, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FindCheckTransferResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        FindCheckTransferResponse.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
