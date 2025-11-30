package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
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
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: Activities.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/Activities.Entry.Metadata.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Activities$Entry$Metadata$$serializer implements GeneratedSerializer<Activities.Entry.Metadata> {
    public static final Activities$Entry$Metadata$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Activities$Entry$Metadata$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Activities$Entry$Metadata$$serializer activities$Entry$Metadata$$serializer = new Activities$Entry$Metadata$$serializer();
        INSTANCE = activities$Entry$Metadata$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.Activities.Entry.Metadata", activities$Entry$Metadata$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, true);
        pluginGeneratedSerialDescriptor.addElement("currency", true);
        pluginGeneratedSerialDescriptor.addElement(StringLookupFactory.KEY_DATE, true);
        pluginGeneratedSerialDescriptor.addElement("fxRate", true);
        pluginGeneratedSerialDescriptor.addElement("instrumentName", true);
        pluginGeneratedSerialDescriptor.addElement("instrumentId", true);
        pluginGeneratedSerialDescriptor.addElement("isin", true);
        pluginGeneratedSerialDescriptor.addElement("price", true);
        pluginGeneratedSerialDescriptor.addElement("quantity", true);
        pluginGeneratedSerialDescriptor.addElement("type", true);
        pluginGeneratedSerialDescriptor.addElement("side", true);
        pluginGeneratedSerialDescriptor.addElement("valueDate", true);
        pluginGeneratedSerialDescriptor.addElement("priceUnit", true);
        pluginGeneratedSerialDescriptor.addElement("reason", true);
        pluginGeneratedSerialDescriptor.addElement("subReason", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Activities.Entry.Metadata.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) lazyArr[0].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[8].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[13].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[14].getValue())};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x013a. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Activities.Entry.Metadata deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        Activities.Entry.Metadata.PriceUnit priceUnit;
        String str;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        String str2;
        String str3;
        Number number;
        String str4;
        String str5;
        Activities.Entry.Metadata.ReasonType reasonType;
        String str6;
        String str7;
        Activities.Entry.Metadata.SubReasonType subReasonType;
        BigDecimal bigDecimal3;
        String str8;
        String str9;
        String str10;
        Activities.Entry.Metadata.SubReasonType subReasonType2;
        int i2;
        String str11;
        Activities.Entry.Metadata.SubReasonType subReasonType3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Activities.Entry.Metadata.$childSerializers;
        Activities.Entry.Metadata.SubReasonType subReasonType4 = null;
        if (beginStructure.decodeSequentially()) {
            BigDecimal bigDecimal4 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            String str12 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str13 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            Number number2 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            String str14 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str15 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str16 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            BigDecimal bigDecimal5 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            BigDecimal bigDecimal6 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            String str17 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str18 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str19 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            Activities.Entry.Metadata.PriceUnit priceUnit2 = (Activities.Entry.Metadata.PriceUnit) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            i = 32767;
            reasonType = (Activities.Entry.Metadata.ReasonType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            subReasonType = (Activities.Entry.Metadata.SubReasonType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            str3 = str18;
            str4 = str17;
            str2 = str16;
            str5 = str15;
            str8 = str14;
            bigDecimal = bigDecimal6;
            bigDecimal2 = bigDecimal5;
            number = number2;
            priceUnit = priceUnit2;
            str = str19;
            bigDecimal3 = bigDecimal4;
            str6 = str13;
            str7 = str12;
        } else {
            int i3 = 14;
            int i4 = 0;
            int i5 = 0;
            String str20 = null;
            String str21 = null;
            Activities.Entry.Metadata.PriceUnit priceUnit3 = null;
            String str22 = null;
            BigDecimal bigDecimal7 = null;
            BigDecimal bigDecimal8 = null;
            String str23 = null;
            String str24 = null;
            Activities.Entry.Metadata.ReasonType reasonType2 = null;
            BigDecimal bigDecimal9 = null;
            int i6 = 8;
            int i7 = 1;
            int i8 = 7;
            int i9 = 3;
            String str25 = null;
            Number number3 = null;
            String str26 = null;
            String str27 = null;
            while (i7 != 0) {
                int i10 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        i7 = i4;
                        str20 = str20;
                        i9 = 3;
                        i8 = 7;
                        i6 = 8;
                        bigDecimal9 = bigDecimal9;
                        subReasonType4 = subReasonType4;
                        i5 = i5;
                        i3 = 14;
                    case 0:
                        String str28 = str20;
                        int i11 = i4;
                        bigDecimal9 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i4].getValue(), bigDecimal9);
                        str21 = str21;
                        i5 |= 1;
                        subReasonType4 = subReasonType4;
                        i4 = i11;
                        str20 = str28;
                        i3 = 14;
                        i9 = 3;
                        i8 = 7;
                        i6 = 8;
                    case 1:
                        int i12 = i5;
                        Activities.Entry.Metadata.SubReasonType subReasonType5 = subReasonType4;
                        String str29 = str20;
                        str21 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str21);
                        int i13 = i12 | 2;
                        subReasonType4 = subReasonType5;
                        i3 = 14;
                        i9 = 3;
                        i8 = 7;
                        i6 = 8;
                        i5 = i13;
                        str20 = str29;
                    case 2:
                        i5 |= 4;
                        subReasonType4 = subReasonType4;
                        str20 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str20);
                        reasonType2 = reasonType2;
                        str21 = str21;
                        i3 = 14;
                        i9 = 3;
                        i8 = 7;
                        i6 = 8;
                    case 3:
                        str9 = str20;
                        str10 = str21;
                        int i14 = i5;
                        subReasonType2 = subReasonType4;
                        number3 = (Number) beginStructure.decodeNullableSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), number3);
                        i2 = i14 | 8;
                        str20 = str9;
                        subReasonType4 = subReasonType2;
                        i3 = 14;
                        i8 = 7;
                        i6 = 8;
                        i5 = i2;
                        str21 = str10;
                    case 4:
                        str9 = str20;
                        str10 = str21;
                        int i15 = i5;
                        subReasonType2 = subReasonType4;
                        str24 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str24);
                        i2 = i15 | 16;
                        str20 = str9;
                        subReasonType4 = subReasonType2;
                        i3 = 14;
                        i8 = 7;
                        i6 = 8;
                        i5 = i2;
                        str21 = str10;
                    case 5:
                        str9 = str20;
                        str10 = str21;
                        int i16 = i5;
                        subReasonType2 = subReasonType4;
                        str27 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str27);
                        i2 = i16 | 32;
                        str20 = str9;
                        subReasonType4 = subReasonType2;
                        i3 = 14;
                        i8 = 7;
                        i6 = 8;
                        i5 = i2;
                        str21 = str10;
                    case 6:
                        str9 = str20;
                        str10 = str21;
                        int i17 = i5;
                        subReasonType2 = subReasonType4;
                        str23 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str23);
                        i2 = i17 | 64;
                        str20 = str9;
                        subReasonType4 = subReasonType2;
                        i3 = 14;
                        i8 = 7;
                        i6 = 8;
                        i5 = i2;
                        str21 = str10;
                    case 7:
                        str10 = str21;
                        int i18 = i5;
                        bigDecimal8 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), bigDecimal8);
                        i2 = i18 | 128;
                        str20 = str20;
                        subReasonType4 = subReasonType4;
                        i3 = 14;
                        i6 = 8;
                        i5 = i2;
                        str21 = str10;
                    case 8:
                        str11 = str20;
                        str10 = str21;
                        int i19 = i5;
                        subReasonType3 = subReasonType4;
                        bigDecimal7 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), bigDecimal7);
                        i2 = i19 | 256;
                        str20 = str11;
                        subReasonType4 = subReasonType3;
                        i3 = 14;
                        i5 = i2;
                        str21 = str10;
                    case 9:
                        str11 = str20;
                        str10 = str21;
                        int i20 = i5;
                        subReasonType3 = subReasonType4;
                        str26 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str26);
                        i2 = i20 | 512;
                        str20 = str11;
                        subReasonType4 = subReasonType3;
                        i3 = 14;
                        i5 = i2;
                        str21 = str10;
                    case 10:
                        str11 = str20;
                        str10 = str21;
                        int i21 = i5;
                        subReasonType3 = subReasonType4;
                        str25 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str25);
                        i2 = i21 | 1024;
                        str20 = str11;
                        subReasonType4 = subReasonType3;
                        i3 = 14;
                        i5 = i2;
                        str21 = str10;
                    case 11:
                        str11 = str20;
                        str10 = str21;
                        int i22 = i5;
                        subReasonType3 = subReasonType4;
                        str22 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str22);
                        i2 = i22 | 2048;
                        str20 = str11;
                        subReasonType4 = subReasonType3;
                        i3 = 14;
                        i5 = i2;
                        str21 = str10;
                    case 12:
                        str11 = str20;
                        str10 = str21;
                        int i23 = i5;
                        subReasonType3 = subReasonType4;
                        priceUnit3 = (Activities.Entry.Metadata.PriceUnit) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), priceUnit3);
                        i2 = i23 | 4096;
                        str20 = str11;
                        subReasonType4 = subReasonType3;
                        i3 = 14;
                        i5 = i2;
                        str21 = str10;
                    case 13:
                        int i24 = i5;
                        String str30 = str20;
                        reasonType2 = (Activities.Entry.Metadata.ReasonType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), reasonType2);
                        int i25 = i24 | 8192;
                        subReasonType4 = subReasonType4;
                        str21 = str21;
                        i3 = 14;
                        i5 = i25;
                        str20 = str30;
                    case 14:
                        str10 = str21;
                        subReasonType4 = (Activities.Entry.Metadata.SubReasonType) beginStructure.decodeNullableSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), subReasonType4);
                        i5 |= 16384;
                        i3 = i10;
                        str21 = str10;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            i = i5;
            priceUnit = priceUnit3;
            str = str22;
            bigDecimal = bigDecimal7;
            bigDecimal2 = bigDecimal8;
            str2 = str23;
            str3 = str25;
            number = number3;
            str4 = str26;
            str5 = str27;
            reasonType = reasonType2;
            str6 = str20;
            str7 = str21;
            subReasonType = subReasonType4;
            bigDecimal3 = bigDecimal9;
            str8 = str24;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Activities.Entry.Metadata(i, bigDecimal3, str7, str6, number, str8, str5, str2, bigDecimal2, bigDecimal, str4, str3, str, priceUnit, reasonType, subReasonType, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Activities.Entry.Metadata value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Activities.Entry.Metadata.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
