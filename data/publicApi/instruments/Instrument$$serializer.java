package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Instrument.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/instruments/Instrument.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Instrument$$serializer implements GeneratedSerializer<Instrument> {
    public static final Instrument$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Instrument$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Instrument$$serializer instrument$$serializer = new Instrument$$serializer();
        INSTANCE = instrument$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.instruments.Instrument", instrument$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("assetType", false);
        pluginGeneratedSerialDescriptor.addElement("currency", false);
        pluginGeneratedSerialDescriptor.addElement("exchange", false);
        pluginGeneratedSerialDescriptor.addElement("isin", false);
        pluginGeneratedSerialDescriptor.addElement("assetClassName", false);
        pluginGeneratedSerialDescriptor.addElement("price", false);
        pluginGeneratedSerialDescriptor.addElement("issuer", false);
        pluginGeneratedSerialDescriptor.addElement("logo", false);
        pluginGeneratedSerialDescriptor.addElement("sectors", false);
        pluginGeneratedSerialDescriptor.addElement("geographies", false);
        pluginGeneratedSerialDescriptor.addElement("capitalization", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Instrument.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(InstrumentPrice$$serializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[10].getValue(), lazyArr[11].getValue(), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00cf. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Instrument deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        String str2;
        String str3;
        Long l;
        String str4;
        InstrumentPrice instrumentPrice;
        String str5;
        String str6;
        List list;
        List list2;
        int i;
        String str7;
        String str8;
        AssetType assetType;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Instrument.$childSerializers;
        int i2 = 9;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            AssetType assetType2 = (AssetType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 3);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 4);
            String decodeStringElement5 = beginStructure.decodeStringElement(serialDescriptor, 5);
            String decodeStringElement6 = beginStructure.decodeStringElement(serialDescriptor, 6);
            InstrumentPrice instrumentPrice2 = (InstrumentPrice) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, InstrumentPrice$$serializer.INSTANCE, null);
            String decodeStringElement7 = beginStructure.decodeStringElement(serialDescriptor, 8);
            String str9 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            List list3 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            l = (Long) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, LongSerializer.INSTANCE, null);
            str4 = str9;
            instrumentPrice = instrumentPrice2;
            str6 = decodeStringElement5;
            str8 = decodeStringElement7;
            list = list3;
            str = decodeStringElement;
            str2 = decodeStringElement3;
            i = 8191;
            assetType = assetType2;
            str5 = decodeStringElement4;
            str7 = decodeStringElement2;
            str3 = decodeStringElement6;
        } else {
            int i3 = 12;
            Long l2 = null;
            List list4 = null;
            List list5 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            boolean z = true;
            int i4 = 0;
            AssetType assetType3 = null;
            String str17 = null;
            InstrumentPrice instrumentPrice3 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 12;
                    case 0:
                        str10 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 12;
                        i2 = 9;
                    case 1:
                        str11 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i4 |= 2;
                        i3 = 12;
                        i2 = 9;
                    case 2:
                        assetType3 = (AssetType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), assetType3);
                        i4 |= 4;
                        i3 = 12;
                        i2 = 9;
                    case 3:
                        str12 = beginStructure.decodeStringElement(serialDescriptor, 3);
                        i4 |= 8;
                        i3 = 12;
                    case 4:
                        str13 = beginStructure.decodeStringElement(serialDescriptor, 4);
                        i4 |= 16;
                        i3 = 12;
                    case 5:
                        str14 = beginStructure.decodeStringElement(serialDescriptor, 5);
                        i4 |= 32;
                        i3 = 12;
                    case 6:
                        str15 = beginStructure.decodeStringElement(serialDescriptor, 6);
                        i4 |= 64;
                        i3 = 12;
                    case 7:
                        instrumentPrice3 = (InstrumentPrice) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, InstrumentPrice$$serializer.INSTANCE, instrumentPrice3);
                        i4 |= 128;
                        i3 = 12;
                    case 8:
                        str16 = beginStructure.decodeStringElement(serialDescriptor, 8);
                        i4 |= 256;
                        i3 = 12;
                    case 9:
                        str17 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, StringSerializer.INSTANCE, str17);
                        i4 |= 512;
                        i3 = 12;
                    case 10:
                        list4 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), list4);
                        i4 |= 1024;
                        i3 = 12;
                    case 11:
                        list5 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), list5);
                        i4 |= 2048;
                        i3 = 12;
                    case 12:
                        l2 = (Long) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, LongSerializer.INSTANCE, l2);
                        i4 |= 4096;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            str = str10;
            str2 = str12;
            str3 = str15;
            l = l2;
            str4 = str17;
            instrumentPrice = instrumentPrice3;
            str5 = str13;
            str6 = str14;
            list = list4;
            list2 = list5;
            i = i4;
            str7 = str11;
            str8 = str16;
            assetType = assetType3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Instrument(i, str, str7, assetType, str2, str5, str6, str3, instrumentPrice, str8, str4, list, list2, l, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Instrument value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Instrument.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
