package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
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

/* compiled from: Portfolio.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/Portfolio.Recommendation.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Recommendation;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Portfolio$Recommendation$$serializer implements GeneratedSerializer<Portfolio.Recommendation> {
    public static final Portfolio$Recommendation$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Portfolio$Recommendation$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Portfolio$Recommendation$$serializer portfolio$Recommendation$$serializer = new Portfolio$Recommendation$$serializer();
        INSTANCE = portfolio$Recommendation$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.Portfolio.Recommendation", portfolio$Recommendation$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("timeHorizonYears", false);
        pluginGeneratedSerialDescriptor.addElement("investmentStyle", false);
        pluginGeneratedSerialDescriptor.addElement("investmentAllocation", false);
        pluginGeneratedSerialDescriptor.addElement("riskLevel", false);
        pluginGeneratedSerialDescriptor.addElement("modelPortfolioId", false);
        pluginGeneratedSerialDescriptor.addElement("suitabilityStatus", false);
        pluginGeneratedSerialDescriptor.addElement(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Portfolio.Recommendation.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), IntSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[6].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue())};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x008f. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Portfolio.Recommendation deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        InvestmentAllocation investmentAllocation;
        String str2;
        List list;
        Portfolio.Suitability suitability;
        int i;
        int i2;
        InvestmentStyle investmentStyle;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Portfolio.Recommendation.$childSerializers;
        int i4 = 5;
        int i5 = 3;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            int decodeIntElement = beginStructure.decodeIntElement(serialDescriptor, 1);
            InvestmentStyle investmentStyle2 = (InvestmentStyle) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            InvestmentAllocation investmentAllocation2 = (InvestmentAllocation) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            int decodeIntElement2 = beginStructure.decodeIntElement(serialDescriptor, 4);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 5);
            Portfolio.Suitability suitability2 = (Portfolio.Suitability) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            list = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            str2 = decodeStringElement;
            str = decodeStringElement2;
            i3 = decodeIntElement2;
            suitability = suitability2;
            investmentAllocation = investmentAllocation2;
            investmentStyle = investmentStyle2;
            i2 = decodeIntElement;
            i = 255;
        } else {
            boolean z = true;
            int i6 = 0;
            int i7 = 0;
            List list2 = null;
            Portfolio.Suitability suitability3 = null;
            String str3 = null;
            InvestmentStyle investmentStyle3 = null;
            str = null;
            int i8 = 0;
            InvestmentAllocation investmentAllocation3 = null;
            while (z) {
                int i9 = i5;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i5 = 3;
                    case 0:
                        i8 |= 1;
                        str3 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 = 5;
                        i5 = 3;
                    case 1:
                        i7 = beginStructure.decodeIntElement(serialDescriptor, 1);
                        i8 |= 2;
                        i4 = 5;
                        i5 = 3;
                    case 2:
                        investmentStyle3 = (InvestmentStyle) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), investmentStyle3);
                        i8 |= 4;
                        i4 = 5;
                        i5 = 3;
                    case 3:
                        investmentAllocation3 = (InvestmentAllocation) beginStructure.decodeNullableSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), investmentAllocation3);
                        i8 |= 8;
                        i5 = i9;
                        i4 = 5;
                    case 4:
                        i6 = beginStructure.decodeIntElement(serialDescriptor, 4);
                        i8 |= 16;
                        i5 = i9;
                    case 5:
                        str = beginStructure.decodeStringElement(serialDescriptor, i4);
                        i8 |= 32;
                        i5 = i9;
                    case 6:
                        suitability3 = (Portfolio.Suitability) beginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), suitability3);
                        i8 |= 64;
                        i5 = i9;
                    case 7:
                        list2 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), list2);
                        i8 |= 128;
                        i5 = i9;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str4 = str3;
            investmentAllocation = investmentAllocation3;
            str2 = str4;
            list = list2;
            suitability = suitability3;
            i = i8;
            i2 = i7;
            investmentStyle = investmentStyle3;
            i3 = i6;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Portfolio.Recommendation(i, str2, i2, investmentStyle, investmentAllocation, i3, str, suitability, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Portfolio.Recommendation value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Portfolio.Recommendation.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
