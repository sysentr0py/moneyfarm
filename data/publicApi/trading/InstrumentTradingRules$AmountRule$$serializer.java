package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRules;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InstrumentTradingRules.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/trading/InstrumentTradingRules.AmountRule.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class InstrumentTradingRules$AmountRule$$serializer implements GeneratedSerializer<InstrumentTradingRules.AmountRule> {
    public static final InstrumentTradingRules$AmountRule$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private InstrumentTradingRules$AmountRule$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InstrumentTradingRules$AmountRule$$serializer instrumentTradingRules$AmountRule$$serializer = new InstrumentTradingRules$AmountRule$$serializer();
        INSTANCE = instrumentTradingRules$AmountRule$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.trading.InstrumentTradingRules.AmountRule", instrumentTradingRules$AmountRule$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("minimum", false);
        pluginGeneratedSerialDescriptor.addElement("maximum", false);
        pluginGeneratedSerialDescriptor.addElement("fractionalPrecision", true);
        pluginGeneratedSerialDescriptor.addElement("volatilityReserve", true);
        pluginGeneratedSerialDescriptor.addElement("costsBreakdown", true);
        pluginGeneratedSerialDescriptor.addElement("availableCashToInvest", true);
        pluginGeneratedSerialDescriptor.addElement("maximumAllowedInvestment", true);
        pluginGeneratedSerialDescriptor.addElement("maximumSuitableInvestment", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = InstrumentTradingRules.AmountRule.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), lazyArr[1].getValue(), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue())};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00b0. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final InstrumentTradingRules.AmountRule deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        BigDecimal bigDecimal;
        Integer num;
        InstrumentTradingRules.AmountRule.VolatilityReserve volatilityReserve;
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        List list;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = InstrumentTradingRules.AmountRule.$childSerializers;
        int i2 = 7;
        int i3 = 4;
        BigDecimal bigDecimal5 = null;
        if (beginStructure.decodeSequentially()) {
            BigDecimal bigDecimal6 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            BigDecimal bigDecimal7 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            Integer num2 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            InstrumentTradingRules.AmountRule.VolatilityReserve volatilityReserve2 = (InstrumentTradingRules.AmountRule.VolatilityReserve) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE, null);
            List list2 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            BigDecimal bigDecimal8 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            BigDecimal bigDecimal9 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            bigDecimal2 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            bigDecimal5 = bigDecimal6;
            volatilityReserve = volatilityReserve2;
            num = num2;
            i = 255;
            bigDecimal3 = bigDecimal9;
            bigDecimal4 = bigDecimal8;
            list = list2;
            bigDecimal = bigDecimal7;
        } else {
            int i4 = 1;
            boolean z = true;
            int i5 = 0;
            BigDecimal bigDecimal10 = null;
            BigDecimal bigDecimal11 = null;
            BigDecimal bigDecimal12 = null;
            List list3 = null;
            bigDecimal = null;
            num = null;
            volatilityReserve = null;
            while (z) {
                int i6 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        i3 = 4;
                        i4 = 1;
                    case 0:
                        bigDecimal5 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), bigDecimal5);
                        i5 |= 1;
                        i2 = 7;
                        i3 = 4;
                        i4 = 1;
                    case 1:
                        bigDecimal = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), bigDecimal);
                        i5 |= 2;
                        i2 = 7;
                        i3 = 4;
                    case 2:
                        num = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num);
                        i5 |= 4;
                        i2 = 7;
                        i3 = 4;
                    case 3:
                        volatilityReserve = (InstrumentTradingRules.AmountRule.VolatilityReserve) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, InstrumentTradingRules$AmountRule$VolatilityReserve$$serializer.INSTANCE, volatilityReserve);
                        i5 |= 8;
                        i2 = 7;
                        i3 = 4;
                    case 4:
                        list3 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), list3);
                        i5 |= 16;
                        i3 = i6;
                        i2 = 7;
                    case 5:
                        bigDecimal12 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), bigDecimal12);
                        i5 |= 32;
                        i3 = i6;
                    case 6:
                        bigDecimal11 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), bigDecimal11);
                        i5 |= 64;
                        i3 = i6;
                    case 7:
                        bigDecimal10 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), bigDecimal10);
                        i5 |= 128;
                        i3 = i6;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            bigDecimal2 = bigDecimal10;
            bigDecimal3 = bigDecimal11;
            bigDecimal4 = bigDecimal12;
            list = list3;
            i = i5;
        }
        beginStructure.endStructure(serialDescriptor);
        return new InstrumentTradingRules.AmountRule(i, bigDecimal5, bigDecimal, num, volatilityReserve, list, bigDecimal4, bigDecimal3, bigDecimal2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InstrumentTradingRules.AmountRule value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        InstrumentTradingRules.AmountRule.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
