package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.moneyfarm.data.publicApi.Portfolio;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Portfolio.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/Portfolio.Metadata.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/Portfolio$Metadata;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class Portfolio$Metadata$$serializer implements GeneratedSerializer<Portfolio.Metadata> {
    public static final Portfolio$Metadata$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Portfolio$Metadata$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Portfolio$Metadata$$serializer portfolio$Metadata$$serializer = new Portfolio$Metadata$$serializer();
        INSTANCE = portfolio$Metadata$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.Portfolio.Metadata", portfolio$Metadata$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("modelPortfolioId", false);
        pluginGeneratedSerialDescriptor.addElement(NotificationCompat.CATEGORY_RECOMMENDATION, false);
        pluginGeneratedSerialDescriptor.addElement("suitabilityStatus", false);
        pluginGeneratedSerialDescriptor.addElement("timeHorizonYears", false);
        pluginGeneratedSerialDescriptor.addElement("maxPortfolioLevels", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Portfolio.Metadata.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, Portfolio$Recommendation$$serializer.INSTANCE, lazyArr[2].getValue(), IntSerializer.INSTANCE, IntSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Portfolio.Metadata deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        int i2;
        int i3;
        String str;
        Portfolio.Recommendation recommendation;
        Portfolio.Suitability suitability;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Portfolio.Metadata.$childSerializers;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            Portfolio.Recommendation recommendation2 = (Portfolio.Recommendation) beginStructure.decodeSerializableElement(serialDescriptor, 1, Portfolio$Recommendation$$serializer.INSTANCE, null);
            suitability = (Portfolio.Suitability) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            str = decodeStringElement;
            i = beginStructure.decodeIntElement(serialDescriptor, 3);
            i2 = beginStructure.decodeIntElement(serialDescriptor, 4);
            i3 = 31;
            recommendation = recommendation2;
        } else {
            boolean z = true;
            int i4 = 0;
            int i5 = 0;
            String str2 = null;
            Portfolio.Recommendation recommendation3 = null;
            Portfolio.Suitability suitability2 = null;
            int i6 = 0;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    str2 = beginStructure.decodeStringElement(serialDescriptor, 0);
                    i5 |= 1;
                } else if (decodeElementIndex == 1) {
                    recommendation3 = (Portfolio.Recommendation) beginStructure.decodeSerializableElement(serialDescriptor, 1, Portfolio$Recommendation$$serializer.INSTANCE, recommendation3);
                    i5 |= 2;
                } else if (decodeElementIndex == 2) {
                    suitability2 = (Portfolio.Suitability) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), suitability2);
                    i5 |= 4;
                } else if (decodeElementIndex == 3) {
                    i4 = beginStructure.decodeIntElement(serialDescriptor, 3);
                    i5 |= 8;
                } else {
                    if (decodeElementIndex != 4) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    i6 = beginStructure.decodeIntElement(serialDescriptor, 4);
                    i5 |= 16;
                }
            }
            i = i4;
            i2 = i6;
            i3 = i5;
            str = str2;
            recommendation = recommendation3;
            suitability = suitability2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Portfolio.Metadata(i3, str, recommendation, suitability, i, i2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Portfolio.Metadata value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Portfolio.Metadata.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
