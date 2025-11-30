package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: CorporateActionElectionOption.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class CorporateActionElectionOption$$serializer implements GeneratedSerializer<CorporateActionElectionOption> {
    public static final CorporateActionElectionOption$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CorporateActionElectionOption$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CorporateActionElectionOption$$serializer corporateActionElectionOption$$serializer = new CorporateActionElectionOption$$serializer();
        INSTANCE = corporateActionElectionOption$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption", corporateActionElectionOption$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("optionCode", false);
        pluginGeneratedSerialDescriptor.addElement("totalHoldings", false);
        pluginGeneratedSerialDescriptor.addElement("electedHoldings", false);
        pluginGeneratedSerialDescriptor.addElement("isDefaultOption", false);
        pluginGeneratedSerialDescriptor.addElement("minExercisableMultipleQuantity", true);
        pluginGeneratedSerialDescriptor.addElement("minExercisableQuantity", true);
        pluginGeneratedSerialDescriptor.addElement("price", true);
        pluginGeneratedSerialDescriptor.addElement("cashMovementType", true);
        pluginGeneratedSerialDescriptor.addElement("unelectedHoldings", true);
        pluginGeneratedSerialDescriptor.addElement("maximumElectableHoldings", true);
        pluginGeneratedSerialDescriptor.addElement("totalAvailableCash", true);
        pluginGeneratedSerialDescriptor.addElement("payDate", true);
        pluginGeneratedSerialDescriptor.addElement("replyDeadline", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = CorporateActionElectionOption.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[8].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[9].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[11].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0117. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final CorporateActionElectionOption deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        String str;
        int i;
        String str2;
        BigDecimal bigDecimal3;
        String str3;
        String str4;
        BigDecimal bigDecimal4;
        CorporateActionElectionOption.CashMovementType cashMovementType;
        BigDecimal bigDecimal5;
        BigDecimal bigDecimal6;
        BigDecimal bigDecimal7;
        BigDecimal bigDecimal8;
        boolean z;
        String str5;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = CorporateActionElectionOption.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            BigDecimal bigDecimal9 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            BigDecimal bigDecimal10 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(serialDescriptor, 4);
            BigDecimal bigDecimal11 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            BigDecimal bigDecimal12 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            BigDecimal bigDecimal13 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            CorporateActionElectionOption.CashMovementType cashMovementType2 = (CorporateActionElectionOption.CashMovementType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            BigDecimal bigDecimal14 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            BigDecimal bigDecimal15 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            BigDecimal bigDecimal16 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            i = 16383;
            str2 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            bigDecimal5 = bigDecimal15;
            bigDecimal8 = bigDecimal13;
            bigDecimal4 = bigDecimal9;
            bigDecimal2 = bigDecimal16;
            str4 = decodeStringElement;
            bigDecimal3 = bigDecimal14;
            cashMovementType = cashMovementType2;
            str = decodeStringElement2;
            bigDecimal7 = bigDecimal12;
            bigDecimal6 = bigDecimal10;
            bigDecimal = bigDecimal11;
            z = decodeBooleanElement;
        } else {
            int i2 = 0;
            boolean z4 = true;
            String str6 = null;
            BigDecimal bigDecimal17 = null;
            BigDecimal bigDecimal18 = null;
            String str7 = null;
            String str8 = null;
            int i3 = 10;
            int i4 = 9;
            int i5 = 7;
            int i6 = 6;
            int i7 = 5;
            int i8 = 3;
            int i9 = 8;
            boolean z5 = false;
            String str9 = null;
            BigDecimal bigDecimal19 = null;
            BigDecimal bigDecimal20 = null;
            CorporateActionElectionOption.CashMovementType cashMovementType3 = null;
            BigDecimal bigDecimal21 = null;
            bigDecimal = null;
            BigDecimal bigDecimal22 = null;
            BigDecimal bigDecimal23 = null;
            while (z4) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z4 = false;
                        str6 = str6;
                        i8 = 3;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 0:
                        str5 = str6;
                        z2 = z5;
                        str7 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 |= 1;
                        str6 = str5;
                        z5 = z2;
                        i8 = 3;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 1:
                        str5 = str6;
                        z2 = z5;
                        str8 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 |= 2;
                        str6 = str5;
                        z5 = z2;
                        i8 = 3;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 2:
                        str5 = str6;
                        z2 = z5;
                        bigDecimal17 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), bigDecimal17);
                        i2 |= 4;
                        str6 = str5;
                        z5 = z2;
                        i8 = 3;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 3:
                        bigDecimal23 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), bigDecimal23);
                        i2 |= 8;
                        str6 = str6;
                        z5 = z5;
                        i7 = 5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 4:
                        i2 |= 16;
                        str6 = str6;
                        z5 = beginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 5:
                        bigDecimal = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), bigDecimal);
                        i2 |= 32;
                        str6 = str6;
                        z5 = z5;
                        i6 = 6;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 6:
                        bigDecimal18 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), bigDecimal18);
                        i2 |= 64;
                        str6 = str6;
                        z5 = z5;
                        i5 = 7;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 7:
                        bigDecimal21 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), bigDecimal21);
                        i2 |= 128;
                        str6 = str6;
                        z5 = z5;
                        i9 = 8;
                        i4 = 9;
                        i3 = 10;
                    case 8:
                        cashMovementType3 = (CorporateActionElectionOption.CashMovementType) beginStructure.decodeNullableSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), cashMovementType3);
                        i2 |= 256;
                        str6 = str6;
                        z5 = z5;
                        i4 = 9;
                        i3 = 10;
                    case 9:
                        bigDecimal20 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), bigDecimal20);
                        i2 |= 512;
                        str6 = str6;
                        z5 = z5;
                        i3 = 10;
                    case 10:
                        z3 = z5;
                        bigDecimal22 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), bigDecimal22);
                        i2 |= 1024;
                        str6 = str6;
                        z5 = z3;
                    case 11:
                        z3 = z5;
                        bigDecimal19 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), bigDecimal19);
                        i2 |= 2048;
                        z5 = z3;
                    case 12:
                        z3 = z5;
                        str9 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str9);
                        i2 |= 4096;
                        z5 = z3;
                    case 13:
                        str6 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str6);
                        i2 |= 8192;
                        z5 = z5;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            boolean z6 = z5;
            String str10 = str8;
            bigDecimal2 = bigDecimal19;
            str = str10;
            i = i2;
            str2 = str9;
            bigDecimal3 = bigDecimal20;
            str3 = str6;
            str4 = str7;
            bigDecimal4 = bigDecimal17;
            cashMovementType = cashMovementType3;
            bigDecimal5 = bigDecimal22;
            bigDecimal6 = bigDecimal23;
            bigDecimal7 = bigDecimal18;
            bigDecimal8 = bigDecimal21;
            z = z6;
        }
        beginStructure.endStructure(serialDescriptor);
        return new CorporateActionElectionOption(i, str4, str, bigDecimal4, bigDecimal6, z, bigDecimal, bigDecimal7, bigDecimal8, cashMovementType, bigDecimal3, bigDecimal5, bigDecimal2, str2, str3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, CorporateActionElectionOption value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        CorporateActionElectionOption.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
