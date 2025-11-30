package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: SIPPTransferIn.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/legacy/NewSIPPTransferIn.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class NewSIPPTransferIn$$serializer implements GeneratedSerializer<NewSIPPTransferIn> {
    public static final NewSIPPTransferIn$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private NewSIPPTransferIn$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        NewSIPPTransferIn$$serializer newSIPPTransferIn$$serializer = new NewSIPPTransferIn$$serializer();
        INSTANCE = newSIPPTransferIn$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.legacy.NewSIPPTransferIn", newSIPPTransferIn$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("supportedSubmissionType", true);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_POLICY_NUMBER, false);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, false);
        pluginGeneratedSerialDescriptor.addElement("fullAmount", false);
        pluginGeneratedSerialDescriptor.addElement(TransferOnlyRoute.ARG_VALUATION_DATE, false);
        pluginGeneratedSerialDescriptor.addElement("externalProviderId", false);
        pluginGeneratedSerialDescriptor.addElement("isFullTransfer", false);
        pluginGeneratedSerialDescriptor.addElement("isCrystallised", true);
        pluginGeneratedSerialDescriptor.addElement("hasBankruptcyOrder", false);
        pluginGeneratedSerialDescriptor.addElement("hasSafeguardedBenefits", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = NewSIPPTransferIn.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0092. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final NewSIPPTransferIn deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        boolean z;
        boolean z2;
        String str;
        String str2;
        boolean z3;
        BigDecimal bigDecimal;
        int i;
        String str3;
        String str4;
        boolean z4;
        BigDecimal bigDecimal2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = NewSIPPTransferIn.$childSerializers;
        int i2 = 9;
        int i3 = 3;
        int i4 = 0;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            BigDecimal bigDecimal3 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            BigDecimal bigDecimal4 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            String decodeStringElement3 = beginStructure.decodeStringElement(serialDescriptor, 4);
            String decodeStringElement4 = beginStructure.decodeStringElement(serialDescriptor, 5);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean decodeBooleanElement2 = beginStructure.decodeBooleanElement(serialDescriptor, 7);
            boolean decodeBooleanElement3 = beginStructure.decodeBooleanElement(serialDescriptor, 8);
            bigDecimal2 = bigDecimal4;
            str3 = decodeStringElement;
            z3 = beginStructure.decodeBooleanElement(serialDescriptor, 9);
            z = decodeBooleanElement2;
            z2 = decodeBooleanElement;
            str2 = decodeStringElement4;
            z4 = decodeBooleanElement3;
            str4 = decodeStringElement3;
            bigDecimal = bigDecimal3;
            str = decodeStringElement2;
            i = 1023;
        } else {
            int i5 = 2;
            boolean z5 = true;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            BigDecimal bigDecimal5 = null;
            BigDecimal bigDecimal6 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            boolean z9 = false;
            while (z5) {
                int i6 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z5 = false;
                        i2 = 9;
                        i3 = 3;
                        i5 = 2;
                    case 0:
                        str5 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i2 = 9;
                        i3 = 3;
                        i5 = 2;
                    case 1:
                        str6 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i4 |= 2;
                        i2 = 9;
                        i3 = 3;
                    case 2:
                        bigDecimal6 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), bigDecimal6);
                        i4 |= 4;
                        i2 = 9;
                        i3 = 3;
                    case 3:
                        bigDecimal5 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), bigDecimal5);
                        i4 |= 8;
                        i3 = i6;
                        i2 = 9;
                    case 4:
                        str7 = beginStructure.decodeStringElement(serialDescriptor, 4);
                        i4 |= 16;
                        i3 = i6;
                    case 5:
                        str8 = beginStructure.decodeStringElement(serialDescriptor, 5);
                        i4 |= 32;
                        i3 = i6;
                    case 6:
                        z7 = beginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i4 |= 64;
                        i3 = i6;
                    case 7:
                        z9 = beginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i4 |= 128;
                        i3 = i6;
                    case 8:
                        z8 = beginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i4 |= 256;
                        i3 = i6;
                    case 9:
                        z6 = beginStructure.decodeBooleanElement(serialDescriptor, i2);
                        i4 |= 512;
                        i3 = i6;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            z = z9;
            z2 = z7;
            str = str6;
            str2 = str8;
            z3 = z6;
            bigDecimal = bigDecimal6;
            i = i4;
            str3 = str5;
            str4 = str7;
            z4 = z8;
            bigDecimal2 = bigDecimal5;
        }
        beginStructure.endStructure(serialDescriptor);
        return new NewSIPPTransferIn(i, str3, str, bigDecimal, bigDecimal2, str4, str2, z2, z, z4, z3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, NewSIPPTransferIn value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        NewSIPPTransferIn.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
