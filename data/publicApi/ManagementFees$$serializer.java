package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import java.util.List;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ManagementFees.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/ManagementFees.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class ManagementFees$$serializer implements GeneratedSerializer<ManagementFees> {
    public static final ManagementFees$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private ManagementFees$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ManagementFees$$serializer managementFees$$serializer = new ManagementFees$$serializer();
        INSTANCE = managementFees$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.ManagementFees", managementFees$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("product", false);
        pluginGeneratedSerialDescriptor.addElement("distributionChannel", false);
        pluginGeneratedSerialDescriptor.addElement("investmentStyle", false);
        pluginGeneratedSerialDescriptor.addElement("investmentAllocation", false);
        pluginGeneratedSerialDescriptor.addElement("brackets", false);
        pluginGeneratedSerialDescriptor.addElement("freeAmount", true);
        pluginGeneratedSerialDescriptor.addElement("vatRate", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = ManagementFees.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) lazyArr[0].getValue()), StringSerializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), lazyArr[4].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), lazyArr[6].getValue()};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0099. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final ManagementFees deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        InvestmentStyle investmentStyle;
        InvestmentAllocation investmentAllocation;
        List list;
        Number number;
        Number number2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = ManagementFees.$childSerializers;
        int i3 = 6;
        int i4 = 5;
        int i5 = 2;
        Product product = null;
        if (beginStructure.decodeSequentially()) {
            Product product2 = (Product) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 1);
            InvestmentStyle investmentStyle2 = (InvestmentStyle) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            InvestmentAllocation investmentAllocation2 = (InvestmentAllocation) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            List list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Number number3 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            number = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            product = product2;
            i = 127;
            number2 = number3;
            investmentAllocation = investmentAllocation2;
            list = list2;
            investmentStyle = investmentStyle2;
            str = decodeStringElement;
        } else {
            boolean z = true;
            int i6 = 0;
            Number number4 = null;
            Number number5 = null;
            str = null;
            investmentStyle = null;
            investmentAllocation = null;
            list = null;
            while (z) {
                int i7 = i5;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i4 = 5;
                        i5 = 2;
                    case 0:
                        product = (Product) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), product);
                        i6 |= 1;
                        i3 = 6;
                        i4 = 5;
                        i5 = 2;
                    case 1:
                        i2 = i7;
                        str = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i6 |= 2;
                        i5 = i2;
                        i3 = 6;
                    case 2:
                        i2 = i7;
                        investmentStyle = (InvestmentStyle) beginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i7].getValue(), investmentStyle);
                        i6 |= 4;
                        i5 = i2;
                        i3 = 6;
                    case 3:
                        investmentAllocation = (InvestmentAllocation) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), investmentAllocation);
                        i6 |= 8;
                        i5 = i7;
                    case 4:
                        list = (List) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list);
                        i6 |= 16;
                        i5 = i7;
                    case 5:
                        number5 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), number5);
                        i6 |= 32;
                        i5 = i7;
                    case 6:
                        number4 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), number4);
                        i6 |= 64;
                        i5 = i7;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            number = number4;
            number2 = number5;
            i = i6;
        }
        beginStructure.endStructure(serialDescriptor);
        return new ManagementFees(i, product, str, investmentStyle, investmentAllocation, list, number2, number, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ManagementFees value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        ManagementFees.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
