package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* compiled from: CreatePaymentOrderRequest.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class CreatePaymentOrderRequest$$serializer implements GeneratedSerializer<CreatePaymentOrderRequest> {
    public static final CreatePaymentOrderRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CreatePaymentOrderRequest$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CreatePaymentOrderRequest$$serializer createPaymentOrderRequest$$serializer = new CreatePaymentOrderRequest$$serializer();
        INSTANCE = createPaymentOrderRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.payment.CreatePaymentOrderRequest", createPaymentOrderRequest$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("paymentMethod", false);
        pluginGeneratedSerialDescriptor.addElement("frequency", false);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, false);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.DESTINATION, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = CreatePaymentOrderRequest.$childSerializers;
        return new KSerializer[]{PaymentOrderPaymentMethod$$serializer.INSTANCE, PaymentOrderFrequency$$serializer.INSTANCE, lazyArr[2].getValue(), PaymentOrderDestination$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final CreatePaymentOrderRequest deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        PaymentOrderPaymentMethod paymentOrderPaymentMethod;
        PaymentOrderFrequency paymentOrderFrequency;
        BigDecimal bigDecimal;
        PaymentOrderDestination paymentOrderDestination;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = CreatePaymentOrderRequest.$childSerializers;
        PaymentOrderPaymentMethod paymentOrderPaymentMethod2 = null;
        if (beginStructure.decodeSequentially()) {
            PaymentOrderPaymentMethod paymentOrderPaymentMethod3 = (PaymentOrderPaymentMethod) beginStructure.decodeSerializableElement(serialDescriptor, 0, PaymentOrderPaymentMethod$$serializer.INSTANCE, null);
            PaymentOrderFrequency paymentOrderFrequency2 = (PaymentOrderFrequency) beginStructure.decodeSerializableElement(serialDescriptor, 1, PaymentOrderFrequency$$serializer.INSTANCE, null);
            bigDecimal = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            paymentOrderPaymentMethod = paymentOrderPaymentMethod3;
            paymentOrderDestination = (PaymentOrderDestination) beginStructure.decodeSerializableElement(serialDescriptor, 3, PaymentOrderDestination$$serializer.INSTANCE, null);
            i = 15;
            paymentOrderFrequency = paymentOrderFrequency2;
        } else {
            boolean z = true;
            int i2 = 0;
            PaymentOrderFrequency paymentOrderFrequency3 = null;
            BigDecimal bigDecimal2 = null;
            PaymentOrderDestination paymentOrderDestination2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    paymentOrderPaymentMethod2 = (PaymentOrderPaymentMethod) beginStructure.decodeSerializableElement(serialDescriptor, 0, PaymentOrderPaymentMethod$$serializer.INSTANCE, paymentOrderPaymentMethod2);
                    i2 |= 1;
                } else if (decodeElementIndex == 1) {
                    paymentOrderFrequency3 = (PaymentOrderFrequency) beginStructure.decodeSerializableElement(serialDescriptor, 1, PaymentOrderFrequency$$serializer.INSTANCE, paymentOrderFrequency3);
                    i2 |= 2;
                } else if (decodeElementIndex == 2) {
                    bigDecimal2 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), bigDecimal2);
                    i2 |= 4;
                } else {
                    if (decodeElementIndex != 3) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    paymentOrderDestination2 = (PaymentOrderDestination) beginStructure.decodeSerializableElement(serialDescriptor, 3, PaymentOrderDestination$$serializer.INSTANCE, paymentOrderDestination2);
                    i2 |= 8;
                }
            }
            i = i2;
            paymentOrderPaymentMethod = paymentOrderPaymentMethod2;
            paymentOrderFrequency = paymentOrderFrequency3;
            bigDecimal = bigDecimal2;
            paymentOrderDestination = paymentOrderDestination2;
        }
        beginStructure.endStructure(serialDescriptor);
        return new CreatePaymentOrderRequest(i, paymentOrderPaymentMethod, paymentOrderFrequency, bigDecimal, paymentOrderDestination, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, CreatePaymentOrderRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        CreatePaymentOrderRequest.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
