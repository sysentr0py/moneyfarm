package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingRecurringOrder.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/trading/TradingRecurringOrder.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class TradingRecurringOrder$$serializer implements GeneratedSerializer<TradingRecurringOrder> {
    public static final TradingRecurringOrder$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TradingRecurringOrder$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TradingRecurringOrder$$serializer tradingRecurringOrder$$serializer = new TradingRecurringOrder$$serializer();
        INSTANCE = tradingRecurringOrder$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.trading.TradingRecurringOrder", tradingRecurringOrder$$serializer, 12);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("portfolioId", false);
        pluginGeneratedSerialDescriptor.addElement("instrument", false);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, false);
        pluginGeneratedSerialDescriptor.addElement("side", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("timeInForce", false);
        pluginGeneratedSerialDescriptor.addElement("createdAt", false);
        pluginGeneratedSerialDescriptor.addElement("updatedAt", false);
        pluginGeneratedSerialDescriptor.addElement("estimatedCosts", false);
        pluginGeneratedSerialDescriptor.addElement("dayOfMonth", false);
        pluginGeneratedSerialDescriptor.addElement("nextExecutionDate", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = TradingRecurringOrder.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, TradingOrderInstrument$$serializer.INSTANCE, TradingAmount$$serializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[9].getValue(), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00be. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final TradingRecurringOrder deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        List list;
        TradingOrderInstrument tradingOrderInstrument;
        String str2;
        String str3;
        int i;
        TradingSide tradingSide;
        String str4;
        TradingAmount tradingAmount;
        String str5;
        String str6;
        RecurringOrderStatus recurringOrderStatus;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = TradingRecurringOrder.$childSerializers;
        int i3 = 10;
        String str7 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            TradingOrderInstrument tradingOrderInstrument2 = (TradingOrderInstrument) beginStructure.decodeSerializableElement(serialDescriptor, 2, TradingOrderInstrument$$serializer.INSTANCE, null);
            TradingAmount tradingAmount2 = (TradingAmount) beginStructure.decodeSerializableElement(serialDescriptor, 3, TradingAmount$$serializer.INSTANCE, null);
            tradingSide = (TradingSide) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            RecurringOrderStatus recurringOrderStatus2 = (RecurringOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 6);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 7);
            String decodeStringElement5 = beginStructure.decodeStringElement(serialDescriptor, 8);
            List list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            int decodeIntElement = beginStructure.decodeIntElement(serialDescriptor, 10);
            tradingAmount = tradingAmount2;
            i2 = 4095;
            tradingOrderInstrument = tradingOrderInstrument2;
            str5 = decodeStringElement2;
            recurringOrderStatus = recurringOrderStatus2;
            list = list2;
            str4 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            i = decodeIntElement;
            str6 = decodeStringElement4;
            str2 = decodeStringElement3;
            str3 = decodeStringElement5;
            str = decodeStringElement;
        } else {
            int i4 = 11;
            RecurringOrderStatus recurringOrderStatus3 = null;
            TradingSide tradingSide2 = null;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            int i5 = 5;
            int i6 = 4;
            boolean z = true;
            int i7 = 0;
            int i8 = 0;
            String str12 = null;
            List list3 = null;
            TradingAmount tradingAmount3 = null;
            TradingOrderInstrument tradingOrderInstrument3 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i4 = 11;
                        i6 = 4;
                        i5 = 5;
                    case 0:
                        i7 |= 1;
                        str7 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 = 11;
                        i3 = 10;
                        i6 = 4;
                        i5 = 5;
                    case 1:
                        str8 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i7 |= 2;
                        i4 = 11;
                        i3 = 10;
                        i6 = 4;
                        i5 = 5;
                    case 2:
                        tradingOrderInstrument3 = (TradingOrderInstrument) beginStructure.decodeSerializableElement(serialDescriptor, 2, TradingOrderInstrument$$serializer.INSTANCE, tradingOrderInstrument3);
                        i7 |= 4;
                        i4 = 11;
                        i3 = 10;
                        i6 = 4;
                        i5 = 5;
                    case 3:
                        tradingAmount3 = (TradingAmount) beginStructure.decodeSerializableElement(serialDescriptor, 3, TradingAmount$$serializer.INSTANCE, tradingAmount3);
                        i7 |= 8;
                        i4 = 11;
                        i3 = 10;
                        i6 = 4;
                        i5 = 5;
                    case 4:
                        tradingSide2 = (TradingSide) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), tradingSide2);
                        i7 |= 16;
                        i4 = 11;
                        i3 = 10;
                        i5 = 5;
                    case 5:
                        recurringOrderStatus3 = (RecurringOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), recurringOrderStatus3);
                        i7 |= 32;
                        i4 = 11;
                        i3 = 10;
                    case 6:
                        str9 = beginStructure.decodeStringElement(serialDescriptor, 6);
                        i7 |= 64;
                        i4 = 11;
                    case 7:
                        str10 = beginStructure.decodeStringElement(serialDescriptor, 7);
                        i7 |= 128;
                    case 8:
                        str11 = beginStructure.decodeStringElement(serialDescriptor, 8);
                        i7 |= 256;
                    case 9:
                        list3 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), list3);
                        i7 |= 512;
                    case 10:
                        i8 = beginStructure.decodeIntElement(serialDescriptor, i3);
                        i7 |= 1024;
                    case 11:
                        str12 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, StringSerializer.INSTANCE, str12);
                        i7 |= 2048;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            str = str7;
            list = list3;
            tradingOrderInstrument = tradingOrderInstrument3;
            str2 = str9;
            str3 = str11;
            i = i8;
            tradingSide = tradingSide2;
            str4 = str12;
            tradingAmount = tradingAmount3;
            str5 = str8;
            str6 = str10;
            recurringOrderStatus = recurringOrderStatus3;
            i2 = i7;
        }
        beginStructure.endStructure(serialDescriptor);
        return new TradingRecurringOrder(i2, str, str5, tradingOrderInstrument, tradingAmount, tradingSide, recurringOrderStatus, str2, str6, str3, list, i, str4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TradingRecurringOrder value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        TradingRecurringOrder.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
