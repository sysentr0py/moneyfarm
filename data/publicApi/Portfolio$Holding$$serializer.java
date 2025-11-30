package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Portfolio;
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

/* compiled from: Portfolio.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/Portfolio.Holding.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Portfolio$Holding$$serializer implements GeneratedSerializer<Portfolio.Holding> {
    public static final Portfolio$Holding$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Portfolio$Holding$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Portfolio$Holding$$serializer portfolio$Holding$$serializer = new Portfolio$Holding$$serializer();
        INSTANCE = portfolio$Holding$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.Portfolio.Holding", portfolio$Holding$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("instrument", false);
        pluginGeneratedSerialDescriptor.addElement("quantity", false);
        pluginGeneratedSerialDescriptor.addElement("tradableQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("price", false);
        pluginGeneratedSerialDescriptor.addElement("marketValue", false);
        pluginGeneratedSerialDescriptor.addElement("volumeWeightedAveragePriceGross", false);
        pluginGeneratedSerialDescriptor.addElement("volumeWeightedAveragePriceNet", false);
        pluginGeneratedSerialDescriptor.addElement("performanceGross", false);
        pluginGeneratedSerialDescriptor.addElement("performanceNet", false);
        pluginGeneratedSerialDescriptor.addElement("profitOrLossGross", false);
        pluginGeneratedSerialDescriptor.addElement("currency", false);
        pluginGeneratedSerialDescriptor.addElement("accruedInterest", false);
        pluginGeneratedSerialDescriptor.addElement("averageFxRate", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Portfolio.Holding.$childSerializers;
        return new KSerializer[]{Portfolio$Holding$Instrument$$serializer.INSTANCE, lazyArr[1].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[11].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue())};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0122. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Portfolio.Holding deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        String str;
        Number number5;
        Number number6;
        Number number7;
        Portfolio.Holding.Instrument instrument;
        Number number8;
        Number number9;
        Number number10;
        Number number11;
        Number number12;
        Portfolio.Holding.Instrument instrument2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Portfolio.Holding.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            Portfolio.Holding.Instrument instrument3 = (Portfolio.Holding.Instrument) beginStructure.decodeSerializableElement(serialDescriptor, 0, Portfolio$Holding$Instrument$$serializer.INSTANCE, null);
            Number number13 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            Number number14 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            number7 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Number number15 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Number number16 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            Number number17 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            Number number18 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            Number number19 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            Number number20 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 10);
            i = 8191;
            number8 = number17;
            number11 = number13;
            number5 = number19;
            number6 = number15;
            number = number16;
            number9 = number14;
            number2 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            str = decodeStringElement;
            number4 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            number3 = number20;
            number10 = number18;
            instrument = instrument3;
        } else {
            int i2 = 12;
            Portfolio.Holding.Instrument instrument4 = null;
            Number number21 = null;
            String str2 = null;
            int i3 = 9;
            int i4 = 7;
            int i5 = 6;
            int i6 = 5;
            int i7 = 3;
            int i8 = 8;
            int i9 = 4;
            int i10 = 2;
            int i11 = 1;
            boolean z = true;
            i = 0;
            Number number22 = null;
            Number number23 = null;
            Number number24 = null;
            Number number25 = null;
            Number number26 = null;
            Number number27 = null;
            Number number28 = null;
            number = null;
            Number number29 = null;
            Number number30 = null;
            while (z) {
                int i12 = i2;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        number12 = number21;
                        z = false;
                        number21 = number12;
                        i2 = 12;
                        i11 = 1;
                        i10 = 2;
                        i7 = 3;
                        i9 = 4;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 0:
                        number12 = number21;
                        instrument4 = (Portfolio.Holding.Instrument) beginStructure.decodeSerializableElement(serialDescriptor, 0, Portfolio$Holding$Instrument$$serializer.INSTANCE, instrument4);
                        i |= 1;
                        number21 = number12;
                        i2 = 12;
                        i11 = 1;
                        i10 = 2;
                        i7 = 3;
                        i9 = 4;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 1:
                        number22 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), number22);
                        i |= 2;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i10 = 2;
                        i7 = 3;
                        i9 = 4;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 2:
                        number30 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), number30);
                        i |= 4;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i7 = 3;
                        i9 = 4;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 3:
                        number29 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), number29);
                        i |= 8;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i9 = 4;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 4:
                        number27 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), number27);
                        i |= 16;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i6 = 5;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 5:
                        number = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), number);
                        i |= 32;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i5 = 6;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 6:
                        number26 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), number26);
                        i |= 64;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i4 = 7;
                        i8 = 8;
                        i3 = 9;
                    case 7:
                        number25 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), number25);
                        i |= 128;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i8 = 8;
                        i3 = 9;
                    case 8:
                        number24 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), number24);
                        i |= 256;
                        number21 = number21;
                        instrument4 = instrument4;
                        i2 = 12;
                        i3 = 9;
                    case 9:
                        instrument2 = instrument4;
                        number28 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), number28);
                        i |= 512;
                        number21 = number21;
                        instrument4 = instrument2;
                        i2 = 12;
                    case 10:
                        instrument2 = instrument4;
                        str2 = beginStructure.decodeStringElement(serialDescriptor, 10);
                        i |= 1024;
                        instrument4 = instrument2;
                        i2 = 12;
                    case 11:
                        instrument2 = instrument4;
                        number23 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), number23);
                        i |= 2048;
                        instrument4 = instrument2;
                        i2 = 12;
                    case 12:
                        number21 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, i12, (DeserializationStrategy) lazyArr[i12].getValue(), number21);
                        i |= 4096;
                        i2 = i12;
                        instrument4 = instrument4;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            number2 = number23;
            number3 = number28;
            number4 = number21;
            str = str2;
            number5 = number24;
            number6 = number27;
            number7 = number29;
            instrument = instrument4;
            number8 = number26;
            number9 = number30;
            number10 = number25;
            number11 = number22;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Portfolio.Holding(i, instrument, number11, number9, number7, number6, number, number8, number10, number5, number3, str, number2, number4, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Portfolio.Holding value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Portfolio.Holding.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
