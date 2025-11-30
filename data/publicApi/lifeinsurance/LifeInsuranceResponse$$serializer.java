package com.moneyfarm.data.publicApi.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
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

/* compiled from: LifeInsuranceResponse.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class LifeInsuranceResponse$$serializer implements GeneratedSerializer<LifeInsuranceResponse> {
    public static final LifeInsuranceResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private LifeInsuranceResponse$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        LifeInsuranceResponse$$serializer lifeInsuranceResponse$$serializer = new LifeInsuranceResponse$$serializer();
        INSTANCE = lifeInsuranceResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse", lifeInsuranceResponse$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement("proposal", false);
        pluginGeneratedSerialDescriptor.addElement(ProductIntroRoute.ProductIntroConfirmation.APPLICATION, false);
        pluginGeneratedSerialDescriptor.addElement("payment", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = LifeInsuranceResponse.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, lazyArr[1].getValue(), BuiltinSerializersKt.getNullable(LifeInsuranceResponse$Proposal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LifeInsuranceResponse$Application$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LifeInsuranceResponse$Payment$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final LifeInsuranceResponse deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        String str;
        LifeInsuranceResponse.Status status;
        LifeInsuranceResponse.Proposal proposal;
        LifeInsuranceResponse.Application application;
        LifeInsuranceResponse.Payment payment;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = LifeInsuranceResponse.$childSerializers;
        String str2 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            LifeInsuranceResponse.Status status2 = (LifeInsuranceResponse.Status) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            LifeInsuranceResponse.Proposal proposal2 = (LifeInsuranceResponse.Proposal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LifeInsuranceResponse$Proposal$$serializer.INSTANCE, null);
            status = status2;
            str = decodeStringElement;
            application = (LifeInsuranceResponse.Application) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LifeInsuranceResponse$Application$$serializer.INSTANCE, null);
            payment = (LifeInsuranceResponse.Payment) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LifeInsuranceResponse$Payment$$serializer.INSTANCE, null);
            proposal = proposal2;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            LifeInsuranceResponse.Status status3 = null;
            LifeInsuranceResponse.Proposal proposal3 = null;
            LifeInsuranceResponse.Application application2 = null;
            LifeInsuranceResponse.Payment payment2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    str2 = beginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (decodeElementIndex == 1) {
                    status3 = (LifeInsuranceResponse.Status) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), status3);
                    i2 |= 2;
                } else if (decodeElementIndex == 2) {
                    proposal3 = (LifeInsuranceResponse.Proposal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LifeInsuranceResponse$Proposal$$serializer.INSTANCE, proposal3);
                    i2 |= 4;
                } else if (decodeElementIndex == 3) {
                    application2 = (LifeInsuranceResponse.Application) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LifeInsuranceResponse$Application$$serializer.INSTANCE, application2);
                    i2 |= 8;
                } else {
                    if (decodeElementIndex != 4) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    payment2 = (LifeInsuranceResponse.Payment) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LifeInsuranceResponse$Payment$$serializer.INSTANCE, payment2);
                    i2 |= 16;
                }
            }
            i = i2;
            str = str2;
            status = status3;
            proposal = proposal3;
            application = application2;
            payment = payment2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new LifeInsuranceResponse(i, str, status, proposal, application, payment, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, LifeInsuranceResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        LifeInsuranceResponse.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
