package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.utils.serializer.BigDecimalSerializer;
import java.math.BigDecimal;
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

/* compiled from: CorporateActionElectOptionUIModel.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes10.dex */
public final /* synthetic */ class CorporateActionElectOptionUIModel$$serializer implements GeneratedSerializer<CorporateActionElectOptionUIModel> {
    public static final int $stable;
    public static final CorporateActionElectOptionUIModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CorporateActionElectOptionUIModel$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CorporateActionElectOptionUIModel$$serializer corporateActionElectOptionUIModel$$serializer = new CorporateActionElectOptionUIModel$$serializer();
        INSTANCE = corporateActionElectOptionUIModel$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel", corporateActionElectOptionUIModel$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("availableCash", false);
        pluginGeneratedSerialDescriptor.addElement("totalQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("electedQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("electableQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("minElectableQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("quantityStepSize", false);
        pluginGeneratedSerialDescriptor.addElement("price", false);
        pluginGeneratedSerialDescriptor.addElement("cashMovementType", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = CorporateActionElectOptionUIModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BigDecimalSerializer.INSTANCE, BigDecimalSerializer.INSTANCE, BigDecimalSerializer.INSTANCE, BigDecimalSerializer.INSTANCE, BuiltinSerializersKt.getNullable(BigDecimalSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BigDecimalSerializer.INSTANCE), BigDecimalSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[8].getValue())};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x009b. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final CorporateActionElectOptionUIModel deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        CorporateActionElectionOptionEntity.CashMovementType cashMovementType;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        String str;
        BigDecimal bigDecimal5;
        BigDecimal bigDecimal6;
        BigDecimal bigDecimal7;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = CorporateActionElectOptionUIModel.$childSerializers;
        int i2 = 7;
        String str2 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            BigDecimal bigDecimal8 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 1, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal9 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal10 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 3, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal11 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 4, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal12 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal13 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, BigDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal14 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 7, BigDecimalSerializer.INSTANCE, null);
            bigDecimal2 = bigDecimal10;
            i = 511;
            bigDecimal3 = bigDecimal9;
            bigDecimal6 = bigDecimal8;
            cashMovementType = (CorporateActionElectionOptionEntity.CashMovementType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            bigDecimal4 = bigDecimal14;
            bigDecimal7 = bigDecimal13;
            bigDecimal5 = bigDecimal12;
            bigDecimal = bigDecimal11;
            str = decodeStringElement;
        } else {
            boolean z = true;
            int i3 = 0;
            CorporateActionElectionOptionEntity.CashMovementType cashMovementType2 = null;
            BigDecimal bigDecimal15 = null;
            BigDecimal bigDecimal16 = null;
            BigDecimal bigDecimal17 = null;
            BigDecimal bigDecimal18 = null;
            BigDecimal bigDecimal19 = null;
            BigDecimal bigDecimal20 = null;
            BigDecimal bigDecimal21 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                    case 0:
                        str2 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        i2 = 7;
                    case 1:
                        bigDecimal20 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 1, BigDecimalSerializer.INSTANCE, bigDecimal20);
                        i3 |= 2;
                        i2 = 7;
                    case 2:
                        bigDecimal21 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, BigDecimalSerializer.INSTANCE, bigDecimal21);
                        i3 |= 4;
                        i2 = 7;
                    case 3:
                        bigDecimal19 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 3, BigDecimalSerializer.INSTANCE, bigDecimal19);
                        i3 |= 8;
                        i2 = 7;
                    case 4:
                        bigDecimal18 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 4, BigDecimalSerializer.INSTANCE, bigDecimal18);
                        i3 |= 16;
                        i2 = 7;
                    case 5:
                        bigDecimal17 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, BigDecimalSerializer.INSTANCE, bigDecimal17);
                        i3 |= 32;
                        i2 = 7;
                    case 6:
                        bigDecimal15 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, BigDecimalSerializer.INSTANCE, bigDecimal15);
                        i3 |= 64;
                        i2 = 7;
                    case 7:
                        bigDecimal16 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i2, BigDecimalSerializer.INSTANCE, bigDecimal16);
                        i3 |= 128;
                    case 8:
                        cashMovementType2 = (CorporateActionElectionOptionEntity.CashMovementType) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), cashMovementType2);
                        i3 |= 256;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            BigDecimal bigDecimal22 = bigDecimal19;
            bigDecimal = bigDecimal18;
            bigDecimal2 = bigDecimal22;
            cashMovementType = cashMovementType2;
            bigDecimal3 = bigDecimal21;
            bigDecimal4 = bigDecimal16;
            str = str2;
            bigDecimal5 = bigDecimal17;
            bigDecimal6 = bigDecimal20;
            bigDecimal7 = bigDecimal15;
            i = i3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new CorporateActionElectOptionUIModel(i, str, bigDecimal6, bigDecimal3, bigDecimal2, bigDecimal, bigDecimal5, bigDecimal7, bigDecimal4, cashMovementType, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, CorporateActionElectOptionUIModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        CorporateActionElectOptionUIModel.write$Self$app_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
