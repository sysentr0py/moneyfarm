package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import java.util.List;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ModelPortfolio.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/ModelPortfolio.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class ModelPortfolio$$serializer implements GeneratedSerializer<ModelPortfolio> {
    public static final ModelPortfolio$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private ModelPortfolio$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ModelPortfolio$$serializer modelPortfolio$$serializer = new ModelPortfolio$$serializer();
        INSTANCE = modelPortfolio$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.ModelPortfolio", modelPortfolio$$serializer, 12);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("riskLevel", false);
        pluginGeneratedSerialDescriptor.addElement("complexityLevel", false);
        pluginGeneratedSerialDescriptor.addElement("expectedAnnualReturn", false);
        pluginGeneratedSerialDescriptor.addElement("expectedAnnualVolatility", false);
        pluginGeneratedSerialDescriptor.addElement("investmentAllocation", false);
        pluginGeneratedSerialDescriptor.addElement("investmentStyle", false);
        pluginGeneratedSerialDescriptor.addElement("assetClasses", false);
        pluginGeneratedSerialDescriptor.addElement("components", false);
        pluginGeneratedSerialDescriptor.addElement("instruments", false);
        pluginGeneratedSerialDescriptor.addElement("expectedPerformance", false);
        pluginGeneratedSerialDescriptor.addElement("historicalPerformance", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = ModelPortfolio.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, IntSerializer.INSTANCE, lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE, lazyArr[11].getValue()};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00ec. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final ModelPortfolio deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        InvestmentStyle investmentStyle;
        int i;
        int i2;
        List list;
        List list2;
        Number number;
        List list3;
        ModelPortfolio.ExpectedPerformances expectedPerformances;
        String str;
        List list4;
        InvestmentAllocation investmentAllocation;
        int i3;
        Number number2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = ModelPortfolio.$childSerializers;
        int i4 = 0;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            int decodeIntElement = beginStructure.decodeIntElement(serialDescriptor, 1);
            int decodeIntElement2 = beginStructure.decodeIntElement(serialDescriptor, 2);
            Number number3 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Number number4 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            InvestmentAllocation investmentAllocation2 = (InvestmentAllocation) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            InvestmentStyle investmentStyle2 = (InvestmentStyle) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            List list5 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            List list6 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            List list7 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            ModelPortfolio.ExpectedPerformances expectedPerformances2 = (ModelPortfolio.ExpectedPerformances) beginStructure.decodeSerializableElement(serialDescriptor, 10, ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE, null);
            i2 = 4095;
            list2 = list5;
            i3 = decodeIntElement;
            list3 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            expectedPerformances = expectedPerformances2;
            list4 = list7;
            list = list6;
            str = decodeStringElement;
            investmentAllocation = investmentAllocation2;
            number = number3;
            number2 = number4;
            investmentStyle = investmentStyle2;
            i = decodeIntElement2;
        } else {
            int i5 = 11;
            Number number5 = null;
            String str2 = null;
            int i6 = 9;
            int i7 = 7;
            int i8 = 6;
            int i9 = 5;
            int i10 = 3;
            int i11 = 8;
            int i12 = 4;
            boolean z = true;
            int i13 = 0;
            List list8 = null;
            List list9 = null;
            List list10 = null;
            List list11 = null;
            InvestmentAllocation investmentAllocation3 = null;
            ModelPortfolio.ExpectedPerformances expectedPerformances3 = null;
            investmentStyle = null;
            Number number6 = null;
            int i14 = 0;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i5 = 11;
                        i10 = 3;
                        i12 = 4;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 0:
                        str2 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i5 = 11;
                        i10 = 3;
                        i12 = 4;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 1:
                        i13 = beginStructure.decodeIntElement(serialDescriptor, 1);
                        i4 |= 2;
                        i5 = 11;
                        i10 = 3;
                        i12 = 4;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 2:
                        i14 = beginStructure.decodeIntElement(serialDescriptor, 2);
                        i4 |= 4;
                        i5 = 11;
                        i12 = 4;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 3:
                        number6 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), number6);
                        i4 |= 8;
                        i5 = 11;
                        i12 = 4;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 4:
                        number5 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i12, (DeserializationStrategy) lazyArr[i12].getValue(), number5);
                        i4 |= 16;
                        i5 = 11;
                        i9 = 5;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 5:
                        investmentAllocation3 = (InvestmentAllocation) beginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), investmentAllocation3);
                        i4 |= 32;
                        i5 = 11;
                        i8 = 6;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 6:
                        investmentStyle = (InvestmentStyle) beginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), investmentStyle);
                        i4 |= 64;
                        i5 = 11;
                        i7 = 7;
                        i11 = 8;
                        i6 = 9;
                    case 7:
                        list11 = (List) beginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), list11);
                        i4 |= 128;
                        i5 = 11;
                        i11 = 8;
                        i6 = 9;
                    case 8:
                        list10 = (List) beginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), list10);
                        i4 |= 256;
                        i5 = 11;
                        i6 = 9;
                    case 9:
                        list9 = (List) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), list9);
                        i4 |= 512;
                        i5 = 11;
                    case 10:
                        expectedPerformances3 = (ModelPortfolio.ExpectedPerformances) beginStructure.decodeSerializableElement(serialDescriptor, 10, ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE, expectedPerformances3);
                        i4 |= 1024;
                        i5 = 11;
                    case 11:
                        list8 = (List) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list8);
                        i4 |= 2048;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            List list12 = list10;
            i = i14;
            i2 = i4;
            list = list12;
            Number number7 = number6;
            list2 = list11;
            number = number7;
            list3 = list8;
            expectedPerformances = expectedPerformances3;
            str = str2;
            list4 = list9;
            investmentAllocation = investmentAllocation3;
            i3 = i13;
            number2 = number5;
        }
        beginStructure.endStructure(serialDescriptor);
        return new ModelPortfolio(i2, str, i3, i, number, number2, investmentAllocation, investmentStyle, list2, list, list4, expectedPerformances, list3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ModelPortfolio value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        ModelPortfolio.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
