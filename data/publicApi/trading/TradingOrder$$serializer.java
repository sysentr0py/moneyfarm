package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingOrder.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/trading/TradingOrder.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class TradingOrder$$serializer implements GeneratedSerializer<TradingOrder> {
    public static final TradingOrder$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TradingOrder$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TradingOrder$$serializer tradingOrder$$serializer = new TradingOrder$$serializer();
        INSTANCE = tradingOrder$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.trading.TradingOrder", tradingOrder$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("instrumentId", false);
        pluginGeneratedSerialDescriptor.addElement("portfolioId", false);
        pluginGeneratedSerialDescriptor.addElement("orderStatus", false);
        pluginGeneratedSerialDescriptor.addElement("side", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, false);
        pluginGeneratedSerialDescriptor.addElement("limitPrice", false);
        pluginGeneratedSerialDescriptor.addElement("timeInForce", false);
        pluginGeneratedSerialDescriptor.addElement("expiresOn", false);
        pluginGeneratedSerialDescriptor.addElement("createdAt", false);
        pluginGeneratedSerialDescriptor.addElement("updatedAt", false);
        pluginGeneratedSerialDescriptor.addElement("fxRate", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = TradingOrder.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, TradingOrderStatus$$serializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), TradingAmount$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00d0. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final TradingOrder deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        TradingSide tradingSide;
        Double d;
        TradingType tradingType;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        TradingAmount tradingAmount;
        Double d2;
        TradingOrderStatus tradingOrderStatus;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = TradingOrder.$childSerializers;
        int i2 = 10;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 2);
            TradingOrderStatus tradingOrderStatus2 = (TradingOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, 3, TradingOrderStatus$$serializer.INSTANCE, null);
            TradingSide tradingSide2 = (TradingSide) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            TradingType tradingType2 = (TradingType) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            TradingAmount tradingAmount2 = (TradingAmount) beginStructure.decodeSerializableElement(serialDescriptor, 6, TradingAmount$$serializer.INSTANCE, null);
            Double d3 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, null);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 8);
            String str8 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String decodeStringElement5 = beginStructure.decodeStringElement(serialDescriptor, 10);
            String decodeStringElement6 = beginStructure.decodeStringElement(serialDescriptor, 11);
            i = 8191;
            d = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, null);
            str6 = decodeStringElement5;
            str = str8;
            d2 = d3;
            tradingAmount = tradingAmount2;
            str5 = decodeStringElement4;
            str7 = decodeStringElement6;
            tradingSide = tradingSide2;
            str2 = decodeStringElement;
            tradingOrderStatus = tradingOrderStatus2;
            str4 = decodeStringElement3;
            str3 = decodeStringElement2;
            tradingType = tradingType2;
        } else {
            int i3 = 12;
            Double d4 = null;
            TradingAmount tradingAmount3 = null;
            TradingType tradingType3 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            int i4 = 5;
            int i5 = 4;
            boolean z = true;
            i = 0;
            TradingOrderStatus tradingOrderStatus3 = null;
            String str15 = null;
            Double d5 = null;
            tradingSide = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 12;
                        i5 = 4;
                        i4 = 5;
                    case 0:
                        str9 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        i3 = 12;
                        i2 = 10;
                        i5 = 4;
                        i4 = 5;
                    case 1:
                        str10 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i |= 2;
                        i3 = 12;
                        i2 = 10;
                        i5 = 4;
                        i4 = 5;
                    case 2:
                        str11 = beginStructure.decodeStringElement(serialDescriptor, 2);
                        i |= 4;
                        i3 = 12;
                        i2 = 10;
                        i5 = 4;
                        i4 = 5;
                    case 3:
                        tradingOrderStatus3 = (TradingOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, 3, TradingOrderStatus$$serializer.INSTANCE, tradingOrderStatus3);
                        i |= 8;
                        i3 = 12;
                        i2 = 10;
                        i5 = 4;
                        i4 = 5;
                    case 4:
                        tradingSide = (TradingSide) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), tradingSide);
                        i |= 16;
                        i3 = 12;
                        i2 = 10;
                        i4 = 5;
                    case 5:
                        tradingType3 = (TradingType) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), tradingType3);
                        i |= 32;
                        i3 = 12;
                        i2 = 10;
                    case 6:
                        tradingAmount3 = (TradingAmount) beginStructure.decodeSerializableElement(serialDescriptor, 6, TradingAmount$$serializer.INSTANCE, tradingAmount3);
                        i |= 64;
                        i3 = 12;
                        i2 = 10;
                    case 7:
                        d5 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, d5);
                        i |= 128;
                        i3 = 12;
                        i2 = 10;
                    case 8:
                        str12 = beginStructure.decodeStringElement(serialDescriptor, 8);
                        i |= 256;
                        i3 = 12;
                    case 9:
                        str15 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str15);
                        i |= 512;
                        i3 = 12;
                    case 10:
                        str13 = beginStructure.decodeStringElement(serialDescriptor, i2);
                        i |= 1024;
                    case 11:
                        str14 = beginStructure.decodeStringElement(serialDescriptor, 11);
                        i |= 2048;
                    case 12:
                        d4 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, DoubleSerializer.INSTANCE, d4);
                        i |= 4096;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            d = d4;
            tradingType = tradingType3;
            str = str15;
            str2 = str9;
            str3 = str10;
            str4 = str11;
            str5 = str12;
            str6 = str13;
            str7 = str14;
            tradingAmount = tradingAmount3;
            d2 = d5;
            tradingOrderStatus = tradingOrderStatus3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new TradingOrder(i, str2, str3, str4, tradingOrderStatus, tradingSide, tradingType, tradingAmount, d2, str5, str, str6, str7, d, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TradingOrder value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        TradingOrder.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
