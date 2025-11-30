package com.moneyfarm.sections.instrument.routes;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: InstrumentDetailRoute.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/sections/instrument/routes/InstrumentDetailRoute.PotentialOfPacScreen.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes10.dex */
public final /* synthetic */ class InstrumentDetailRoute$PotentialOfPacScreen$$serializer implements GeneratedSerializer<InstrumentDetailRoute.PotentialOfPacScreen> {
    public static final int $stable;
    public static final InstrumentDetailRoute$PotentialOfPacScreen$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private InstrumentDetailRoute$PotentialOfPacScreen$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InstrumentDetailRoute$PotentialOfPacScreen$$serializer instrumentDetailRoute$PotentialOfPacScreen$$serializer = new InstrumentDetailRoute$PotentialOfPacScreen$$serializer();
        INSTANCE = instrumentDetailRoute$PotentialOfPacScreen$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute.PotentialOfPacScreen", instrumentDetailRoute$PotentialOfPacScreen$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement(InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, false);
        pluginGeneratedSerialDescriptor.addElement("portfolioId", false);
        pluginGeneratedSerialDescriptor.addElement("portfolioName", false);
        pluginGeneratedSerialDescriptor.addElement("instrumentId", false);
        pluginGeneratedSerialDescriptor.addElement("title", false);
        pluginGeneratedSerialDescriptor.addElement("sector", false);
        pluginGeneratedSerialDescriptor.addElement("isin", false);
        pluginGeneratedSerialDescriptor.addElement("logoUrl", false);
        pluginGeneratedSerialDescriptor.addElement("placeholderRes", false);
        pluginGeneratedSerialDescriptor.addElement("textToCopy", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x008f. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final InstrumentDetailRoute.PotentialOfPacScreen deserialize(Decoder decoder) {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i2;
        String str9;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        int i3 = 9;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 2);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 3);
            String str10 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str11 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str12 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str13 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            int decodeIntElement = beginStructure.decodeIntElement(serialDescriptor, 8);
            str7 = decodeStringElement3;
            str2 = decodeStringElement2;
            str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            str9 = str13;
            str = str12;
            str5 = str11;
            i2 = decodeIntElement;
            str6 = str10;
            i = 1023;
            str4 = decodeStringElement;
            str8 = decodeStringElement4;
        } else {
            boolean z = true;
            int i4 = 0;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            int i5 = 0;
            String str22 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 9;
                    case 0:
                        i5 |= 1;
                        str18 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 = 9;
                    case 1:
                        i5 |= 2;
                        str19 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i3 = 9;
                    case 2:
                        str20 = beginStructure.decodeStringElement(serialDescriptor, 2);
                        i5 |= 4;
                        i3 = 9;
                    case 3:
                        str21 = beginStructure.decodeStringElement(serialDescriptor, 3);
                        i5 |= 8;
                        i3 = 9;
                    case 4:
                        str22 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str22);
                        i5 |= 16;
                        i3 = 9;
                    case 5:
                        str17 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str17);
                        i5 |= 32;
                        i3 = 9;
                    case 6:
                        str16 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str16);
                        i5 |= 64;
                    case 7:
                        str14 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str14);
                        i5 |= 128;
                    case 8:
                        i4 = beginStructure.decodeIntElement(serialDescriptor, 8);
                        i5 |= 256;
                    case 9:
                        str15 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, StringSerializer.INSTANCE, str15);
                        i5 |= 512;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str23 = str19;
            str = str16;
            str2 = str23;
            str3 = str15;
            i = i5;
            str4 = str18;
            str5 = str17;
            str6 = str22;
            str7 = str20;
            str8 = str21;
            i2 = i4;
            str9 = str14;
        }
        beginStructure.endStructure(serialDescriptor);
        return new InstrumentDetailRoute.PotentialOfPacScreen(i, str4, str2, str7, str8, str6, str5, str, str9, i2, str3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InstrumentDetailRoute.PotentialOfPacScreen value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        InstrumentDetailRoute.PotentialOfPacScreen.write$Self$app_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
