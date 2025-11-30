package com.moneyfarm.sections.guidedjourney.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.guidedjourney.model.Step;
import com.moneyfarm.sections.guidedjourney.shared.Illustration;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.List;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Step.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/sections/guidedjourney/model/Step.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/sections/guidedjourney/model/Step;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes10.dex */
public final /* synthetic */ class Step$$serializer implements GeneratedSerializer<Step> {
    public static final int $stable;
    public static final Step$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Step$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Step$$serializer step$$serializer = new Step$$serializer();
        INSTANCE = step$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.sections.guidedjourney.model.Step", step$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("trackingId", false);
        pluginGeneratedSerialDescriptor.addElement("style", false);
        pluginGeneratedSerialDescriptor.addElement("illustration", false);
        pluginGeneratedSerialDescriptor.addElement(RRWebOptionsEvent.EVENT_TAG, false);
        pluginGeneratedSerialDescriptor.addElement("featureIcons", false);
        pluginGeneratedSerialDescriptor.addElement("featureParams", false);
        pluginGeneratedSerialDescriptor.addElement("alertIds", false);
        pluginGeneratedSerialDescriptor.addElement("cta", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Step.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[2].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue()), BuiltinSerializersKt.getNullable(Step$Cta$$serializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00ba. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Step deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        Illustration illustration;
        List list;
        String str;
        Step.Cta cta;
        List list2;
        String str2;
        List list3;
        StepStyle stepStyle;
        Map map;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = Step.$childSerializers;
        int i2 = 8;
        int i3 = 6;
        String str3 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String str4 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            StepStyle stepStyle2 = (StepStyle) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            Illustration illustration2 = (Illustration) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            List list4 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            List list5 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            Map map2 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            stepStyle = stepStyle2;
            str = str4;
            list2 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            cta = (Step.Cta) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, Step$Cta$$serializer.INSTANCE, null);
            map = map2;
            list = list5;
            illustration = illustration2;
            list3 = list4;
            str2 = decodeStringElement;
            i = 511;
        } else {
            int i4 = 5;
            int i5 = 3;
            int i6 = 4;
            int i7 = 2;
            boolean z = true;
            int i8 = 0;
            Step.Cta cta2 = null;
            Map map3 = null;
            List list6 = null;
            List list7 = null;
            List list8 = null;
            illustration = null;
            String str5 = null;
            StepStyle stepStyle3 = null;
            while (z) {
                int i9 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 0:
                        str3 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i8 |= 1;
                        i2 = 8;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 1:
                        str5 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str5);
                        i8 |= 2;
                        i2 = 8;
                        i3 = 6;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 2:
                        stepStyle3 = (StepStyle) beginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), stepStyle3);
                        i8 |= 4;
                        i2 = 8;
                        i3 = 6;
                        i5 = 3;
                        i6 = 4;
                        i4 = 5;
                    case 3:
                        illustration = (Illustration) beginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), illustration);
                        i8 |= 8;
                        i2 = 8;
                        i3 = 6;
                        i6 = 4;
                        i4 = 5;
                    case 4:
                        list8 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), list8);
                        i8 |= 16;
                        i2 = 8;
                        i3 = 6;
                        i4 = 5;
                    case 5:
                        list7 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), list7);
                        i8 |= 32;
                        i2 = 8;
                        i3 = 6;
                    case 6:
                        map3 = (Map) beginStructure.decodeNullableSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), map3);
                        i8 |= 64;
                        i3 = i9;
                        i2 = 8;
                    case 7:
                        list6 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), list6);
                        i8 |= 128;
                        i3 = i9;
                    case 8:
                        cta2 = (Step.Cta) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, Step$Cta$$serializer.INSTANCE, cta2);
                        i8 |= 256;
                        i3 = i9;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str6 = str5;
            list = list7;
            str = str6;
            cta = cta2;
            list2 = list6;
            str2 = str3;
            list3 = list8;
            stepStyle = stepStyle3;
            map = map3;
            i = i8;
        }
        beginStructure.endStructure(serialDescriptor);
        return new Step(i, str2, str, stepStyle, illustration, list3, list, map, list2, cta, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Step value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        Step.write$Self$app_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
