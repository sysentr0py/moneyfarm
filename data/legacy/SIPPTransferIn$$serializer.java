package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
import java.util.Map;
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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: SIPPTransferIn.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/legacy/SIPPTransferIn.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class SIPPTransferIn$$serializer implements GeneratedSerializer<SIPPTransferIn> {
    public static final SIPPTransferIn$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private SIPPTransferIn$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        SIPPTransferIn$$serializer sIPPTransferIn$$serializer = new SIPPTransferIn$$serializer();
        INSTANCE = sIPPTransferIn$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.legacy.SIPPTransferIn", sIPPTransferIn$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_PROVIDER_ID, true);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_PROVIDER_NAME, true);
        pluginGeneratedSerialDescriptor.addElement("providerFormattedAddress", true);
        pluginGeneratedSerialDescriptor.addElement("customProviderData", true);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_POLICY_NUMBER, true);
        pluginGeneratedSerialDescriptor.addElement("requestDate", true);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_VALUATION_DATE, true);
        pluginGeneratedSerialDescriptor.addElement("expirationDate", true);
        pluginGeneratedSerialDescriptor.addElement("transferInSource", true);
        pluginGeneratedSerialDescriptor.addElement("status", true);
        pluginGeneratedSerialDescriptor.addElement("supportedSubmissionType", true);
        pluginGeneratedSerialDescriptor.addElement("fullAmount", true);
        pluginGeneratedSerialDescriptor.addElement("isFullTransfer", true);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, true);
        pluginGeneratedSerialDescriptor.addElement("isCrystallised", true);
        pluginGeneratedSerialDescriptor.addElement("hasBankruptcyOrder", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = SIPPTransferIn.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[9].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue()), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[14].getValue()), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x014f. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final SIPPTransferIn deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        String str;
        String str2;
        BigDecimal bigDecimal;
        String str3;
        Map map;
        String str4;
        BigDecimal bigDecimal2;
        String str5;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        String str6;
        String str7;
        String str8;
        SIPPTransferIn.TransferInSource transferInSource;
        String str9;
        Map map2;
        String str10;
        String str11;
        Boolean bool4;
        String str12;
        Boolean bool5;
        String str13;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = SIPPTransferIn.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            String str14 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            String str15 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str16 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            Map map3 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Map map4 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            String str17 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str18 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str19 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str20 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            SIPPTransferIn.TransferInSource transferInSource2 = (SIPPTransferIn.TransferInSource) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            String str21 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str22 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            BigDecimal bigDecimal3 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            Boolean bool6 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, BooleanSerializer.INSTANCE, null);
            BigDecimal bigDecimal4 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            i = 131071;
            str = str18;
            str6 = str15;
            str8 = str20;
            map2 = map4;
            str4 = str17;
            str2 = str16;
            bigDecimal2 = bigDecimal3;
            str7 = str22;
            bool2 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 15, BooleanSerializer.INSTANCE, null);
            bool = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 16, BooleanSerializer.INSTANCE, null);
            str5 = str19;
            bigDecimal = bigDecimal4;
            bool3 = bool6;
            str9 = str14;
            str3 = str21;
            transferInSource = transferInSource2;
            map = map3;
        } else {
            boolean z = true;
            int i2 = 3;
            String str23 = null;
            Boolean bool7 = null;
            Map map5 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            String str27 = null;
            SIPPTransferIn.TransferInSource transferInSource3 = null;
            Map map6 = null;
            BigDecimal bigDecimal5 = null;
            Boolean bool8 = null;
            BigDecimal bigDecimal6 = null;
            Boolean bool9 = null;
            String str28 = null;
            int i3 = 9;
            int i4 = 4;
            String str29 = null;
            String str30 = null;
            i = 0;
            String str31 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        str10 = str23;
                        str11 = str28;
                        z = false;
                        bool7 = bool7;
                        i2 = 3;
                        i4 = 4;
                        i3 = 9;
                        str28 = str11;
                        str23 = str10;
                    case 0:
                        str10 = str23;
                        str11 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str28);
                        i |= 1;
                        bool7 = bool7;
                        str31 = str31;
                        i2 = 3;
                        i4 = 4;
                        i3 = 9;
                        str28 = str11;
                        str23 = str10;
                    case 1:
                        str31 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str31);
                        i |= 2;
                        bool7 = bool7;
                        str23 = str23;
                        i2 = 3;
                        i4 = 4;
                        i3 = 9;
                    case 2:
                        str23 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str23);
                        i |= 4;
                        bool7 = bool7;
                        str31 = str31;
                        i2 = 3;
                        i4 = 4;
                        i3 = 9;
                    case 3:
                        map6 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), map6);
                        i |= 8;
                        bool7 = bool7;
                        str31 = str31;
                        i4 = 4;
                        i3 = 9;
                    case 4:
                        bool4 = bool7;
                        str12 = str31;
                        map5 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), map5);
                        i |= 16;
                        bool7 = bool4;
                        str31 = str12;
                        i3 = 9;
                    case 5:
                        bool4 = bool7;
                        str12 = str31;
                        str30 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str30);
                        i |= 32;
                        bool7 = bool4;
                        str31 = str12;
                        i3 = 9;
                    case 6:
                        bool4 = bool7;
                        str12 = str31;
                        str27 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str27);
                        i |= 64;
                        bool7 = bool4;
                        str31 = str12;
                        i3 = 9;
                    case 7:
                        bool4 = bool7;
                        str12 = str31;
                        str26 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str26);
                        i |= 128;
                        bool7 = bool4;
                        str31 = str12;
                        i3 = 9;
                    case 8:
                        bool4 = bool7;
                        str12 = str31;
                        str25 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str25);
                        i |= 256;
                        bool7 = bool4;
                        str31 = str12;
                        i3 = 9;
                    case 9:
                        bool5 = bool7;
                        str13 = str31;
                        transferInSource3 = (SIPPTransferIn.TransferInSource) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), transferInSource3);
                        i |= 512;
                        bool7 = bool5;
                        str31 = str13;
                    case 10:
                        bool5 = bool7;
                        str13 = str31;
                        str29 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str29);
                        i |= 1024;
                        bool7 = bool5;
                        str31 = str13;
                    case 11:
                        bool5 = bool7;
                        str13 = str31;
                        str24 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str24);
                        i |= 2048;
                        bool7 = bool5;
                        str31 = str13;
                    case 12:
                        str13 = str31;
                        bigDecimal5 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), bigDecimal5);
                        i |= 4096;
                        bool7 = bool7;
                        bool8 = bool8;
                        str31 = str13;
                    case 13:
                        str13 = str31;
                        bool8 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, BooleanSerializer.INSTANCE, bool8);
                        i |= 8192;
                        bool7 = bool7;
                        bigDecimal6 = bigDecimal6;
                        str31 = str13;
                    case 14:
                        str13 = str31;
                        bigDecimal6 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), bigDecimal6);
                        i |= 16384;
                        bool7 = bool7;
                        bool9 = bool9;
                        str31 = str13;
                    case 15:
                        str13 = str31;
                        bool5 = bool7;
                        bool9 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 15, BooleanSerializer.INSTANCE, bool9);
                        i |= 32768;
                        bool7 = bool5;
                        str31 = str13;
                    case 16:
                        bool7 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 16, BooleanSerializer.INSTANCE, bool7);
                        i |= 65536;
                        str31 = str31;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str32 = str23;
            String str33 = str28;
            String str34 = str31;
            String str35 = str30;
            str = str27;
            str2 = str32;
            bigDecimal = bigDecimal6;
            str3 = str29;
            map = map6;
            str4 = str35;
            bigDecimal2 = bigDecimal5;
            str5 = str26;
            bool = bool7;
            bool2 = bool9;
            bool3 = bool8;
            str6 = str34;
            str7 = str24;
            str8 = str25;
            transferInSource = transferInSource3;
            str9 = str33;
            map2 = map5;
        }
        beginStructure.endStructure(serialDescriptor);
        return new SIPPTransferIn(i, str9, str6, str2, map, map2, str4, str, str5, str8, transferInSource, str3, str7, bigDecimal2, bool3, bigDecimal, bool2, bool, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, SIPPTransferIn value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        SIPPTransferIn.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
