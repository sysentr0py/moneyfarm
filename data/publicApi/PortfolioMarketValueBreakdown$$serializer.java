package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* compiled from: PortfolioMarketValueBreakdown.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class PortfolioMarketValueBreakdown$$serializer implements GeneratedSerializer<PortfolioMarketValueBreakdown> {
    public static final PortfolioMarketValueBreakdown$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private PortfolioMarketValueBreakdown$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PortfolioMarketValueBreakdown$$serializer portfolioMarketValueBreakdown$$serializer = new PortfolioMarketValueBreakdown$$serializer();
        INSTANCE = portfolioMarketValueBreakdown$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown", portfolioMarketValueBreakdown$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement(TypedValues.CycleType.S_WAVE_PERIOD, false);
        pluginGeneratedSerialDescriptor.addElement("marketValue", false);
        pluginGeneratedSerialDescriptor.addElement("marketImpact", false);
        pluginGeneratedSerialDescriptor.addElement("investments", false);
        pluginGeneratedSerialDescriptor.addElement("disinvestments", false);
        pluginGeneratedSerialDescriptor.addElement("dividends", false);
        pluginGeneratedSerialDescriptor.addElement("coupons", false);
        pluginGeneratedSerialDescriptor.addElement("fees", false);
        pluginGeneratedSerialDescriptor.addElement("taxes", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = PortfolioMarketValueBreakdown.$childSerializers;
        return new KSerializer[]{PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE, PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue()};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00c1. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final PortfolioMarketValueBreakdown deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        Number number;
        Number number2;
        Number number3;
        PortfolioMarketValueBreakdown.Period period;
        Number number4;
        Number number5;
        List list;
        PortfolioMarketValueBreakdown.MarketValue marketValue;
        Number number6;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = PortfolioMarketValueBreakdown.$childSerializers;
        int i2 = 7;
        int i3 = 6;
        PortfolioMarketValueBreakdown.Period period2 = null;
        if (beginStructure.decodeSequentially()) {
            PortfolioMarketValueBreakdown.Period period3 = (PortfolioMarketValueBreakdown.Period) beginStructure.decodeSerializableElement(serialDescriptor, 0, PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE, null);
            PortfolioMarketValueBreakdown.MarketValue marketValue2 = (PortfolioMarketValueBreakdown.MarketValue) beginStructure.decodeSerializableElement(serialDescriptor, 1, PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE, null);
            number5 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            Number number7 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Number number8 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Number number9 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            Number number10 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            List list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            number3 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            list = list2;
            number6 = number10;
            number4 = number9;
            number = number8;
            marketValue = marketValue2;
            number2 = number7;
            i = 511;
            period = period3;
        } else {
            int i4 = 5;
            int i5 = 3;
            int i6 = 4;
            int i7 = 2;
            boolean z = true;
            int i8 = 0;
            Number number11 = null;
            Number number12 = null;
            List list3 = null;
            Number number13 = null;
            Number number14 = null;
            Number number15 = null;
            PortfolioMarketValueBreakdown.MarketValue marketValue3 = null;
            Number number16 = null;
            while (z) {
                int i9 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 0:
                        period2 = (PortfolioMarketValueBreakdown.Period) beginStructure.decodeSerializableElement(serialDescriptor, 0, PortfolioMarketValueBreakdown$Period$$serializer.INSTANCE, period2);
                        i8 |= 1;
                        i2 = 7;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 1:
                        marketValue3 = (PortfolioMarketValueBreakdown.MarketValue) beginStructure.decodeSerializableElement(serialDescriptor, 1, PortfolioMarketValueBreakdown$MarketValue$$serializer.INSTANCE, marketValue3);
                        i8 |= 2;
                        i2 = 7;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 2:
                        number16 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), number16);
                        i8 |= 4;
                        i2 = 7;
                        i3 = 6;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 3:
                        number15 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), number15);
                        i8 |= 8;
                        i2 = 7;
                        i3 = 6;
                        i6 = 4;
                        i4 = 5;
                    case 4:
                        number14 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), number14);
                        i8 |= 16;
                        i2 = 7;
                        i3 = 6;
                        i4 = 5;
                    case 5:
                        number13 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), number13);
                        i8 |= 32;
                        i2 = 7;
                        i3 = 6;
                    case 6:
                        number12 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), number12);
                        i8 |= 64;
                        i3 = i9;
                        i2 = 7;
                    case 7:
                        list3 = (List) beginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list3);
                        i8 |= 128;
                        i3 = i9;
                    case 8:
                        number11 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), number11);
                        i8 |= 256;
                        i3 = i9;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            Number number17 = number15;
            number = number14;
            number2 = number17;
            number3 = number11;
            period = period2;
            number4 = number13;
            number5 = number16;
            list = list3;
            marketValue = marketValue3;
            number6 = number12;
            i = i8;
        }
        beginStructure.endStructure(serialDescriptor);
        return new PortfolioMarketValueBreakdown(i, period, marketValue, number5, number2, number, number4, number6, list, number3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PortfolioMarketValueBreakdown value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        PortfolioMarketValueBreakdown.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
