package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.data.publicApi.Portfolio;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Portfolio.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/Portfolio.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Portfolio$$serializer implements GeneratedSerializer<Portfolio> {
    public static final Portfolio$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Portfolio$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Portfolio$$serializer portfolio$$serializer = new Portfolio$$serializer();
        INSTANCE = portfolio$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.Portfolio", portfolio$$serializer, 16);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("canBeClosed", false);
        pluginGeneratedSerialDescriptor.addElement("marketValue", false);
        pluginGeneratedSerialDescriptor.addElement(InvestmentStyleKt.CASH_KEY, false);
        pluginGeneratedSerialDescriptor.addElement("tradableCash", false);
        pluginGeneratedSerialDescriptor.addElement("reservedCash", false);
        pluginGeneratedSerialDescriptor.addElement("unsettledCash", false);
        pluginGeneratedSerialDescriptor.addElement("withdrawableCash", false);
        pluginGeneratedSerialDescriptor.addElement("netContribution", false);
        pluginGeneratedSerialDescriptor.addElement("assetClasses", false);
        pluginGeneratedSerialDescriptor.addElement("holdings", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("firstInvestmentOn", false);
        pluginGeneratedSerialDescriptor.addElement("metadata", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Portfolio.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, Portfolio$Account$$serializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), lazyArr[11].getValue(), lazyArr[12].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[13].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(Portfolio$Metadata$$serializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0149. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Portfolio deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        Number number;
        String str;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        Portfolio.Status status;
        BigDecimal bigDecimal3;
        Portfolio.Metadata metadata;
        String str2;
        List list;
        boolean z;
        BigDecimal bigDecimal4;
        Number number2;
        List list2;
        String str3;
        BigDecimal bigDecimal5;
        Portfolio.Account account;
        Portfolio.Metadata metadata2;
        List list3;
        Portfolio.Account account2;
        Portfolio.Account account3;
        Portfolio.Metadata metadata3;
        Portfolio.Account account4;
        Portfolio.Metadata metadata4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Portfolio.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            Portfolio.Account account5 = (Portfolio.Account) beginStructure.decodeSerializableElement(serialDescriptor, 2, Portfolio$Account$$serializer.INSTANCE, null);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(serialDescriptor, 3);
            Number number3 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            BigDecimal bigDecimal6 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            BigDecimal bigDecimal7 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            BigDecimal bigDecimal8 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            BigDecimal bigDecimal9 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            BigDecimal bigDecimal10 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            Number number4 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            List list4 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            List list5 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            Portfolio.Status status2 = (Portfolio.Status) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            i = 65535;
            str2 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            bigDecimal3 = bigDecimal9;
            z = decodeBooleanElement;
            metadata = (Portfolio.Metadata) beginStructure.decodeNullableSerializableElement(serialDescriptor, 15, Portfolio$Metadata$$serializer.INSTANCE, null);
            number = number4;
            bigDecimal5 = bigDecimal10;
            status = status2;
            list2 = list5;
            list = list4;
            str3 = decodeStringElement;
            bigDecimal = bigDecimal8;
            bigDecimal2 = bigDecimal7;
            bigDecimal4 = bigDecimal6;
            number2 = number3;
            account = account5;
            str = decodeStringElement2;
        } else {
            boolean z2 = false;
            int i2 = 8;
            int i3 = 4;
            boolean z3 = true;
            Portfolio.Metadata metadata5 = null;
            List list6 = null;
            BigDecimal bigDecimal11 = null;
            BigDecimal bigDecimal12 = null;
            BigDecimal bigDecimal13 = null;
            Number number5 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            int i4 = 10;
            int i5 = 9;
            int i6 = 7;
            int i7 = 6;
            int i8 = 5;
            i = 0;
            Portfolio.Account account6 = null;
            Portfolio.Status status3 = null;
            List list7 = null;
            Number number6 = null;
            BigDecimal bigDecimal14 = null;
            BigDecimal bigDecimal15 = null;
            while (z3) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        metadata2 = metadata5;
                        list3 = list6;
                        account2 = account6;
                        z3 = false;
                        account6 = account2;
                        metadata5 = metadata2;
                        list6 = list3;
                        i3 = 4;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 0:
                        metadata2 = metadata5;
                        list3 = list6;
                        account2 = account6;
                        str4 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        account6 = account2;
                        metadata5 = metadata2;
                        list6 = list3;
                        i3 = 4;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 1:
                        metadata2 = metadata5;
                        list3 = list6;
                        account2 = account6;
                        str5 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i |= 2;
                        account6 = account2;
                        metadata5 = metadata2;
                        list6 = list3;
                        i3 = 4;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 2:
                        metadata2 = metadata5;
                        list3 = list6;
                        account6 = (Portfolio.Account) beginStructure.decodeSerializableElement(serialDescriptor, 2, Portfolio$Account$$serializer.INSTANCE, account6);
                        i |= 4;
                        metadata5 = metadata2;
                        list6 = list3;
                        i3 = 4;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 3:
                        account3 = account6;
                        metadata3 = metadata5;
                        z2 = beginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i |= 8;
                        metadata5 = metadata3;
                        account6 = account3;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 4:
                        account3 = account6;
                        metadata3 = metadata5;
                        number5 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), number5);
                        i |= 16;
                        metadata5 = metadata3;
                        account6 = account3;
                        i8 = 5;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 5:
                        bigDecimal13 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), bigDecimal13);
                        i |= 32;
                        metadata5 = metadata5;
                        account6 = account6;
                        i7 = 6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 6:
                        bigDecimal12 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), bigDecimal12);
                        i |= 64;
                        metadata5 = metadata5;
                        account6 = account6;
                        i6 = 7;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 7:
                        bigDecimal11 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), bigDecimal11);
                        i |= 128;
                        metadata5 = metadata5;
                        account6 = account6;
                        i2 = 8;
                        i5 = 9;
                        i4 = 10;
                    case 8:
                        bigDecimal15 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), bigDecimal15);
                        i |= 256;
                        metadata5 = metadata5;
                        account6 = account6;
                        i5 = 9;
                        i4 = 10;
                    case 9:
                        bigDecimal14 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), bigDecimal14);
                        i |= 512;
                        metadata5 = metadata5;
                        account6 = account6;
                        i4 = 10;
                    case 10:
                        account4 = account6;
                        number6 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), number6);
                        i |= 1024;
                        metadata5 = metadata5;
                        str6 = str6;
                        account6 = account4;
                    case 11:
                        account4 = account6;
                        metadata4 = metadata5;
                        list6 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), list6);
                        i |= 2048;
                        metadata5 = metadata4;
                        account6 = account4;
                    case 12:
                        account4 = account6;
                        metadata4 = metadata5;
                        list7 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), list7);
                        i |= 4096;
                        metadata5 = metadata4;
                        account6 = account4;
                    case 13:
                        account4 = account6;
                        metadata4 = metadata5;
                        status3 = (Portfolio.Status) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), status3);
                        i |= 8192;
                        metadata5 = metadata4;
                        account6 = account4;
                    case 14:
                        account4 = account6;
                        metadata4 = metadata5;
                        str6 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str6);
                        i |= 16384;
                        metadata5 = metadata4;
                        account6 = account4;
                    case 15:
                        metadata5 = (Portfolio.Metadata) beginStructure.decodeNullableSerializableElement(serialDescriptor, 15, Portfolio$Metadata$$serializer.INSTANCE, metadata5);
                        i |= 32768;
                        account6 = account6;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str7 = str5;
            number = number6;
            str = str7;
            bigDecimal = bigDecimal11;
            bigDecimal2 = bigDecimal12;
            status = status3;
            bigDecimal3 = bigDecimal15;
            metadata = metadata5;
            str2 = str6;
            list = list6;
            z = z2;
            bigDecimal4 = bigDecimal13;
            number2 = number5;
            list2 = list7;
            str3 = str4;
            bigDecimal5 = bigDecimal14;
            account = account6;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Portfolio(i, str3, str, account, z, number2, bigDecimal4, bigDecimal2, bigDecimal, bigDecimal3, bigDecimal5, number, list, list2, status, str2, metadata, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Portfolio value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Portfolio.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
