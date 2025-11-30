package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.data.publicApi.instruments.DetailedInstrument;
import java.math.BigDecimal;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: DetailedInstrument.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/instruments/DetailedInstrument.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class DetailedInstrument$$serializer implements GeneratedSerializer<DetailedInstrument> {
    public static final DetailedInstrument$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private DetailedInstrument$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        DetailedInstrument$$serializer detailedInstrument$$serializer = new DetailedInstrument$$serializer();
        INSTANCE = detailedInstrument$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.instruments.DetailedInstrument", detailedInstrument$$serializer, 28);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("displayName", false);
        pluginGeneratedSerialDescriptor.addElement("logo", false);
        pluginGeneratedSerialDescriptor.addElement("isin", false);
        pluginGeneratedSerialDescriptor.addElement("exchange", false);
        pluginGeneratedSerialDescriptor.addElement("currency", false);
        pluginGeneratedSerialDescriptor.addElement("price", false);
        pluginGeneratedSerialDescriptor.addElement("priceHistory", false);
        pluginGeneratedSerialDescriptor.addElement("description", false);
        pluginGeneratedSerialDescriptor.addElement("assetClassId", false);
        pluginGeneratedSerialDescriptor.addElement("assetClassName", false);
        pluginGeneratedSerialDescriptor.addElement("assetClassSpecification", false);
        pluginGeneratedSerialDescriptor.addElement("assetType", false);
        pluginGeneratedSerialDescriptor.addElement("issuer", false);
        pluginGeneratedSerialDescriptor.addElement("issuerCountryCode", false);
        pluginGeneratedSerialDescriptor.addElement("averageBidOfferSpread", false);
        pluginGeneratedSerialDescriptor.addElement("geographies", false);
        pluginGeneratedSerialDescriptor.addElement("sectors", false);
        pluginGeneratedSerialDescriptor.addElement("minimumInitialAmount", false);
        pluginGeneratedSerialDescriptor.addElement("minimumInitialQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("minimumAdditionalQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("minimumAdditionalAmount", false);
        pluginGeneratedSerialDescriptor.addElement("supportedOrderTypes", false);
        pluginGeneratedSerialDescriptor.addElement("tickSize", false);
        pluginGeneratedSerialDescriptor.addElement("complexityClassification", false);
        pluginGeneratedSerialDescriptor.addElement("details", false);
        pluginGeneratedSerialDescriptor.addElement("fractionalQuantityPrecision", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = DetailedInstrument.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(InstrumentPrice$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(InstrumentPriceHistory$$serializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[13].getValue()), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), lazyArr[17].getValue(), lazyArr[18].getValue(), lazyArr[19].getValue(), lazyArr[20].getValue(), lazyArr[21].getValue(), lazyArr[22].getValue(), lazyArr[23].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[24].getValue()), lazyArr[25].getValue(), DetailedInstrument$FlattedDetails$$serializer.INSTANCE, IntSerializer.INSTANCE};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x01e7. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final DetailedInstrument deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        InstrumentPrice instrumentPrice;
        List list;
        Double d;
        InstrumentPriceHistory instrumentPriceHistory;
        DetailedInstrument.Complexity complexity;
        DetailedInstrument.FlattedDetails flattedDetails;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Number number;
        AssetType assetType;
        int i;
        String str11;
        String str12;
        String str13;
        Number number2;
        List list2;
        Number number3;
        List list3;
        BigDecimal bigDecimal;
        int i2;
        Number number4;
        DetailedInstrument.FlattedDetails flattedDetails2;
        AssetType assetType2;
        AssetType assetType3;
        Number number5;
        DetailedInstrument.FlattedDetails flattedDetails3;
        AssetType assetType4;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = DetailedInstrument.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 2);
            str = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 4);
            String decodeStringElement5 = beginStructure.decodeStringElement(serialDescriptor, 5);
            String decodeStringElement6 = beginStructure.decodeStringElement(serialDescriptor, 6);
            InstrumentPrice instrumentPrice2 = (InstrumentPrice) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, InstrumentPrice$$serializer.INSTANCE, null);
            InstrumentPriceHistory instrumentPriceHistory2 = (InstrumentPriceHistory) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, InstrumentPriceHistory$$serializer.INSTANCE, null);
            String decodeStringElement7 = beginStructure.decodeStringElement(serialDescriptor, 9);
            String decodeStringElement8 = beginStructure.decodeStringElement(serialDescriptor, 10);
            String decodeStringElement9 = beginStructure.decodeStringElement(serialDescriptor, 11);
            String decodeStringElement10 = beginStructure.decodeStringElement(serialDescriptor, 12);
            str6 = decodeStringElement8;
            AssetType assetType5 = (AssetType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            String decodeStringElement11 = beginStructure.decodeStringElement(serialDescriptor, 14);
            String decodeStringElement12 = beginStructure.decodeStringElement(serialDescriptor, 15);
            Double d2 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 16, DoubleSerializer.INSTANCE, null);
            List list4 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            List list5 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), null);
            Number number6 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), null);
            Number number7 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 20, (DeserializationStrategy) lazyArr[20].getValue(), null);
            Number number8 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), null);
            Number number9 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 22, (DeserializationStrategy) lazyArr[22].getValue(), null);
            List list6 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 23, (DeserializationStrategy) lazyArr[23].getValue(), null);
            BigDecimal bigDecimal2 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 24, (DeserializationStrategy) lazyArr[24].getValue(), null);
            i2 = 268435455;
            complexity = (DetailedInstrument.Complexity) beginStructure.decodeSerializableElement(serialDescriptor, 25, (DeserializationStrategy) lazyArr[25].getValue(), null);
            flattedDetails = (DetailedInstrument.FlattedDetails) beginStructure.decodeSerializableElement(serialDescriptor, 26, DetailedInstrument$FlattedDetails$$serializer.INSTANCE, null);
            i = beginStructure.decodeIntElement(serialDescriptor, 27);
            bigDecimal = bigDecimal2;
            list3 = list6;
            number4 = number9;
            number = number8;
            number3 = number7;
            number2 = number6;
            list2 = list5;
            list = list4;
            str11 = decodeStringElement2;
            d = d2;
            assetType = assetType5;
            str5 = decodeStringElement7;
            instrumentPrice = instrumentPrice2;
            str4 = decodeStringElement6;
            str3 = decodeStringElement5;
            instrumentPriceHistory = instrumentPriceHistory2;
            str2 = decodeStringElement4;
            str13 = decodeStringElement3;
            str10 = decodeStringElement12;
            str9 = decodeStringElement11;
            str12 = decodeStringElement;
            str7 = decodeStringElement9;
            str8 = decodeStringElement10;
        } else {
            BigDecimal bigDecimal3 = null;
            boolean z = true;
            int i5 = 0;
            int i6 = 0;
            DetailedInstrument.FlattedDetails flattedDetails4 = null;
            Number number10 = null;
            Number number11 = null;
            List list7 = null;
            List list8 = null;
            AssetType assetType6 = null;
            Number number12 = null;
            Number number13 = null;
            Double d3 = null;
            InstrumentPriceHistory instrumentPriceHistory3 = null;
            List list9 = null;
            DetailedInstrument.Complexity complexity2 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            InstrumentPrice instrumentPrice3 = null;
            while (z) {
                InstrumentPriceHistory instrumentPriceHistory4 = instrumentPriceHistory3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        z = false;
                        flattedDetails4 = flattedDetails4;
                        i5 = i5;
                        assetType6 = assetType3;
                    case 0:
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str24 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        flattedDetails4 = flattedDetails4;
                        i5 |= 1;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 1:
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str23 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        flattedDetails4 = flattedDetails4;
                        i5 |= 2;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 2:
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str25 = beginStructure.decodeStringElement(serialDescriptor, 2);
                        flattedDetails4 = flattedDetails4;
                        i5 |= 4;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 3:
                        flattedDetails3 = flattedDetails4;
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str26 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str26);
                        i5 |= 8;
                        flattedDetails4 = flattedDetails3;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 4:
                        flattedDetails3 = flattedDetails4;
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str14 = beginStructure.decodeStringElement(serialDescriptor, 4);
                        i5 |= 16;
                        flattedDetails4 = flattedDetails3;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 5:
                        flattedDetails3 = flattedDetails4;
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str15 = beginStructure.decodeStringElement(serialDescriptor, 5);
                        i5 |= 32;
                        flattedDetails4 = flattedDetails3;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 6:
                        flattedDetails3 = flattedDetails4;
                        number5 = number10;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        str16 = beginStructure.decodeStringElement(serialDescriptor, 6);
                        i5 |= 64;
                        flattedDetails4 = flattedDetails3;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 7:
                        flattedDetails3 = flattedDetails4;
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        number5 = number10;
                        instrumentPrice3 = (InstrumentPrice) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, InstrumentPrice$$serializer.INSTANCE, instrumentPrice3);
                        i5 |= 128;
                        flattedDetails4 = flattedDetails3;
                        number10 = number5;
                        assetType6 = assetType3;
                    case 8:
                        assetType3 = assetType6;
                        instrumentPriceHistory3 = (InstrumentPriceHistory) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, InstrumentPriceHistory$$serializer.INSTANCE, instrumentPriceHistory4);
                        i5 |= 256;
                        flattedDetails4 = flattedDetails4;
                        assetType6 = assetType3;
                    case 9:
                        flattedDetails2 = flattedDetails4;
                        assetType2 = assetType6;
                        str17 = beginStructure.decodeStringElement(serialDescriptor, 9);
                        i5 |= 512;
                        assetType6 = assetType2;
                        flattedDetails4 = flattedDetails2;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    case 10:
                        flattedDetails2 = flattedDetails4;
                        assetType2 = assetType6;
                        str18 = beginStructure.decodeStringElement(serialDescriptor, 10);
                        i5 |= 1024;
                        assetType6 = assetType2;
                        flattedDetails4 = flattedDetails2;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    case 11:
                        flattedDetails2 = flattedDetails4;
                        assetType2 = assetType6;
                        str19 = beginStructure.decodeStringElement(serialDescriptor, 11);
                        i5 |= 2048;
                        assetType6 = assetType2;
                        flattedDetails4 = flattedDetails2;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    case 12:
                        flattedDetails2 = flattedDetails4;
                        assetType2 = assetType6;
                        str20 = beginStructure.decodeStringElement(serialDescriptor, 12);
                        i5 |= 4096;
                        assetType6 = assetType2;
                        flattedDetails4 = flattedDetails2;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    case 13:
                        flattedDetails2 = flattedDetails4;
                        assetType6 = (AssetType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), assetType6);
                        i5 |= 8192;
                        flattedDetails4 = flattedDetails2;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    case 14:
                        assetType4 = assetType6;
                        str21 = beginStructure.decodeStringElement(serialDescriptor, 14);
                        i5 |= 16384;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 15:
                        assetType4 = assetType6;
                        str22 = beginStructure.decodeStringElement(serialDescriptor, 15);
                        i3 = 32768;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 16:
                        assetType4 = assetType6;
                        d3 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 16, DoubleSerializer.INSTANCE, d3);
                        i3 = 65536;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 17:
                        assetType4 = assetType6;
                        list8 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), list8);
                        i3 = 131072;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 18:
                        assetType4 = assetType6;
                        list7 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), list7);
                        i4 = 262144;
                        i5 |= i4;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 19:
                        assetType4 = assetType6;
                        number11 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), number11);
                        i3 = 524288;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 20:
                        assetType4 = assetType6;
                        number13 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 20, (DeserializationStrategy) lazyArr[20].getValue(), number13);
                        i4 = 1048576;
                        i5 |= i4;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 21:
                        assetType4 = assetType6;
                        number10 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), number10);
                        i3 = 2097152;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 22:
                        assetType4 = assetType6;
                        number12 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 22, (DeserializationStrategy) lazyArr[22].getValue(), number12);
                        i4 = 4194304;
                        i5 |= i4;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 23:
                        assetType4 = assetType6;
                        list9 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 23, (DeserializationStrategy) lazyArr[23].getValue(), list9);
                        i3 = 8388608;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 24:
                        assetType4 = assetType6;
                        bigDecimal3 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 24, (DeserializationStrategy) lazyArr[24].getValue(), bigDecimal3);
                        i4 = 16777216;
                        i5 |= i4;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 25:
                        assetType4 = assetType6;
                        complexity2 = (DetailedInstrument.Complexity) beginStructure.decodeSerializableElement(serialDescriptor, 25, (DeserializationStrategy) lazyArr[25].getValue(), complexity2);
                        i3 = 33554432;
                        i5 |= i3;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 26:
                        assetType4 = assetType6;
                        flattedDetails4 = (DetailedInstrument.FlattedDetails) beginStructure.decodeSerializableElement(serialDescriptor, 26, DetailedInstrument$FlattedDetails$$serializer.INSTANCE, flattedDetails4);
                        i4 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        i5 |= i4;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                        assetType6 = assetType4;
                    case 27:
                        i6 = beginStructure.decodeIntElement(serialDescriptor, 27);
                        i5 |= 134217728;
                        instrumentPriceHistory3 = instrumentPriceHistory4;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            AssetType assetType7 = assetType6;
            str = str26;
            instrumentPrice = instrumentPrice3;
            list = list8;
            d = d3;
            instrumentPriceHistory = instrumentPriceHistory3;
            complexity = complexity2;
            flattedDetails = flattedDetails4;
            str2 = str14;
            str3 = str15;
            str4 = str16;
            str5 = str17;
            str6 = str18;
            str7 = str19;
            str8 = str20;
            str9 = str21;
            str10 = str22;
            number = number10;
            assetType = assetType7;
            i = i6;
            str11 = str23;
            str12 = str24;
            str13 = str25;
            number2 = number11;
            list2 = list7;
            number3 = number13;
            list3 = list9;
            bigDecimal = bigDecimal3;
            i2 = i5;
            number4 = number12;
        }
        beginStructure.endStructure(serialDescriptor);
        return new DetailedInstrument(i2, str12, str11, str13, str, str2, str3, str4, instrumentPrice, instrumentPriceHistory, str5, str6, str7, str8, assetType, str9, str10, d, list, list2, number2, number3, number, number4, list3, bigDecimal, complexity, flattedDetails, i, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, DetailedInstrument value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        DetailedInstrument.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
