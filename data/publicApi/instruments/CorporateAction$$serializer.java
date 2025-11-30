package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: CorporateAction.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/instruments/CorporateAction.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class CorporateAction$$serializer implements GeneratedSerializer<CorporateAction> {
    public static final CorporateAction$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CorporateAction$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CorporateAction$$serializer corporateAction$$serializer = new CorporateAction$$serializer();
        INSTANCE = corporateAction$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.instruments.CorporateAction", corporateAction$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("eventType", false);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("instrumentId", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("corporateActionType", false);
        pluginGeneratedSerialDescriptor.addElement("decisionStatus", true);
        pluginGeneratedSerialDescriptor.addElement("exDate", true);
        pluginGeneratedSerialDescriptor.addElement("effectiveDate", true);
        pluginGeneratedSerialDescriptor.addElement("payDate", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = CorporateAction.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) lazyArr[0].getValue()), StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[3].getValue(), lazyArr[4].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00aa. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final CorporateAction deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        String str2;
        String str3;
        String str4;
        CorporateActionType corporateActionType;
        CorporateActionStatus corporateActionStatus;
        String str5;
        CorporateActionEventType corporateActionEventType;
        CorporateActionDecisionStatus corporateActionDecisionStatus;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = CorporateAction.$childSerializers;
        int i2 = 7;
        CorporateActionEventType corporateActionEventType2 = null;
        if (beginStructure.decodeSequentially()) {
            CorporateActionEventType corporateActionEventType3 = (CorporateActionEventType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 1);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 2);
            CorporateActionStatus corporateActionStatus2 = (CorporateActionStatus) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            CorporateActionType corporateActionType2 = (CorporateActionType) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            CorporateActionDecisionStatus corporateActionDecisionStatus2 = (CorporateActionDecisionStatus) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str6 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            corporateActionStatus = corporateActionStatus2;
            str2 = decodeStringElement;
            corporateActionDecisionStatus = corporateActionDecisionStatus2;
            str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            str = str6;
            str5 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            corporateActionType = corporateActionType2;
            str4 = decodeStringElement2;
            i = 511;
            corporateActionEventType = corporateActionEventType3;
        } else {
            int i3 = 5;
            int i4 = 3;
            int i5 = 4;
            boolean z = true;
            int i6 = 0;
            CorporateActionDecisionStatus corporateActionDecisionStatus3 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            CorporateActionType corporateActionType3 = null;
            CorporateActionStatus corporateActionStatus3 = null;
            String str10 = null;
            String str11 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i4 = 3;
                        i5 = 4;
                        i3 = 5;
                    case 0:
                        corporateActionEventType2 = (CorporateActionEventType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), corporateActionEventType2);
                        i6 |= 1;
                        i2 = 7;
                        i4 = 3;
                        i5 = 4;
                        i3 = 5;
                    case 1:
                        i6 |= 2;
                        str10 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 = 7;
                        i5 = 4;
                        i3 = 5;
                    case 2:
                        str11 = beginStructure.decodeStringElement(serialDescriptor, 2);
                        i6 |= 4;
                        i2 = 7;
                        i5 = 4;
                        i3 = 5;
                    case 3:
                        corporateActionStatus3 = (CorporateActionStatus) beginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), corporateActionStatus3);
                        i6 |= 8;
                        i2 = 7;
                        i5 = 4;
                        i3 = 5;
                    case 4:
                        corporateActionType3 = (CorporateActionType) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), corporateActionType3);
                        i6 |= 16;
                        i2 = 7;
                        i3 = 5;
                    case 5:
                        corporateActionDecisionStatus3 = (CorporateActionDecisionStatus) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), corporateActionDecisionStatus3);
                        i6 |= 32;
                        i2 = 7;
                    case 6:
                        str8 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str8);
                        i6 |= 64;
                        i2 = 7;
                    case 7:
                        str9 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, StringSerializer.INSTANCE, str9);
                        i6 |= 128;
                    case 8:
                        str7 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str7);
                        i6 |= 256;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            String str12 = str10;
            str = str8;
            str2 = str12;
            String str13 = str11;
            str3 = str9;
            str4 = str13;
            CorporateActionStatus corporateActionStatus4 = corporateActionStatus3;
            corporateActionType = corporateActionType3;
            corporateActionStatus = corporateActionStatus4;
            str5 = str7;
            corporateActionEventType = corporateActionEventType2;
            corporateActionDecisionStatus = corporateActionDecisionStatus3;
            i = i6;
        }
        beginStructure.endStructure(serialDescriptor);
        return new CorporateAction(i, corporateActionEventType, str2, str4, corporateActionStatus, corporateActionType, corporateActionDecisionStatus, str, str3, str5, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, CorporateAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        CorporateAction.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
